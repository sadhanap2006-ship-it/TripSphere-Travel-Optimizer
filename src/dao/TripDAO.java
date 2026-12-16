
package dao;

import database.DBConnection;
import model.Attraction;
import model.TripEstimate;
import model.Trip;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.sql.Date;

import java.util.ArrayList;
import java.time.LocalDate;

public class TripDAO {

    // SAVE A NEW TRIP

    public boolean saveTrip(
            int userId,
            String tripName,
            String startingCity,
            double budget,
            LocalDate startDate,
            LocalDate endDate,
            TripEstimate selectedTrip,
            ArrayList<ArrayList<Attraction>> dailyItinerary) {

        String tripSQL =
                "INSERT INTO trips "
                + "(user_id, trip_name, starting_city, "
                + "total_budget, start_date, end_date) "
                + "VALUES (?, ?, ?, ?, ?, ?)";

        String destinationSQL =
                "INSERT INTO trip_destinations "
                + "(trip_id, destination_id, stop_order) "
                + "VALUES (?, ?, ?)";

        String itinerarySQL =
                "INSERT INTO itineraries "
                + "(trip_destination_id, attraction_id, "
                + "activity_name, activity_date, estimated_cost) "
                + "VALUES (?, ?, ?, ?, ?)";

        Connection connection = null;

        try {

            connection = DBConnection.getConnection();

            if (connection == null) {
                return false;
            }

            connection.setAutoCommit(false);

            int tripId;

            // 1. INSERT TRIP

            try (PreparedStatement statement =
                    connection.prepareStatement(
                            tripSQL,
                            Statement.RETURN_GENERATED_KEYS)) {

                statement.setInt(1, userId);
                statement.setString(2, tripName);
                statement.setString(3, startingCity);
                statement.setDouble(4, budget);
                statement.setDate(5, Date.valueOf(startDate));
                statement.setDate(6, Date.valueOf(endDate));

                statement.executeUpdate();

                try (ResultSet result =
                        statement.getGeneratedKeys()) {

                    if (!result.next()) {
                        throw new Exception(
                                "Unable to retrieve trip ID.");
                    }

                    tripId = result.getInt(1);
                }
            }

            // 2. INSERT SELECTED DESTINATION

            int tripDestinationId;

            try (PreparedStatement statement =
                    connection.prepareStatement(
                            destinationSQL,
                            Statement.RETURN_GENERATED_KEYS)) {

                statement.setInt(1, tripId);

                statement.setInt(
                        2,
                        selectedTrip.getDestination().getDestinationId());

                statement.setInt(3, 1);

                statement.executeUpdate();

                try (ResultSet result =
                        statement.getGeneratedKeys()) {

                    if (!result.next()) {
                        throw new Exception(
                                "Unable to retrieve destination ID.");
                    }

                    tripDestinationId = result.getInt(1);
                }
            }

            // 3. INSERT DAY-WISE ITINERARY

            try (PreparedStatement statement =
                    connection.prepareStatement(itinerarySQL)) {

                for (int day = 0;
                     day < dailyItinerary.size();
                     day++) {

                    LocalDate activityDate =
                            startDate.plusDays(day);

                    for (Attraction attraction :
                            dailyItinerary.get(day)) {

                        statement.setInt(
                                1, tripDestinationId);

                        statement.setInt(
                                2, attraction.getAttractionId());

                        statement.setString(
                                3, attraction.getAttractionName());

                        statement.setDate(
                                4, Date.valueOf(activityDate));

                        statement.setDouble(
                                5, attraction.getEstimatedEntryFee());

                        statement.addBatch();
                    }
                }

                statement.executeBatch();
            }

            // 4. INSERT EXPENSE RECORDS

            insertExpense(
                    connection,
                    tripId,
                    "TRANSPORT",
                    selectedTrip.getTransportCost(),
                    startDate,
                    "Estimated travel transportation cost");

            insertExpense(
                    connection,
                    tripId,
                    "ACCOMMODATION",
                    selectedTrip.getAccommodationCost(),
                    startDate,
                    "Estimated hotel accommodation cost");

            insertExpense(
                    connection,
                    tripId,
                    "FOOD",
                    selectedTrip.getFoodCost(),
                    startDate,
                    "Estimated food expenses");

            insertExpense(
                    connection,
                    tripId,
                    "ACTIVITIES",
                    selectedTrip.getAttractionCost(),
                    startDate,
                    "Estimated attraction entry fees");

            insertExpense(
                    connection,
                    tripId,
                    "OTHER",
                    selectedTrip.getLocalTransportCost(),
                    startDate,
                    "Estimated local transportation cost");

            connection.commit();

            System.out.println("\nTrip saved successfully!");
            System.out.println("Your Trip ID: " + tripId);

            return true;

        } catch (Exception e) {

            System.out.println(
                    "Trip saving failed: " + e.getMessage());

            if (connection != null) {

                try {
                    connection.rollback();
                } catch (Exception rollbackError) {
                    System.out.println(
                            "Rollback failed: "
                            + rollbackError.getMessage());
                }
            }

            return false;

        } finally {

            if (connection != null) {

                try {
                    connection.setAutoCommit(true);
                    connection.close();
                } catch (Exception e) {
                    System.out.println(
                            "Database closing error.");
                }
            }
        }
    }


    // INSERT EXPENSE RECORD

    private void insertExpense(
            Connection connection,
            int tripId,
            String category,
            double amount,
            LocalDate expenseDate,
            String description) throws Exception {

        if (amount <= 0) {
            return;
        }

        String sql =
                "INSERT INTO expenses "
                + "(trip_id, category, amount, "
                + "expense_date, description) "
                + "VALUES (?, ?, ?, ?, ?)";

        try (PreparedStatement statement =
                connection.prepareStatement(sql)) {

            statement.setInt(1, tripId);
            statement.setString(2, category);
            statement.setDouble(3, amount);
            statement.setDate(
                    4, Date.valueOf(expenseDate));
            statement.setString(5, description);

            statement.executeUpdate();
        }
    }


    // GET ALL SAVED TRIPS FOR A USER

    public ArrayList<Trip> getTripsByUserId(int userId) {

        ArrayList<Trip> trips = new ArrayList<>();

        String sql =
                "SELECT trip_id, user_id, trip_name, starting_city, "
                + "total_budget, start_date, end_date, status "
                + "FROM trips "
                + "WHERE user_id = ? "
                + "ORDER BY trip_id DESC";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                return trips;
            }

            try (PreparedStatement statement =
                    connection.prepareStatement(sql)) {

                statement.setInt(1, userId);

                try (ResultSet result = statement.executeQuery()) {

                    while (result.next()) {

                        Trip trip = new Trip(
                                result.getInt("trip_id"),
                                result.getInt("user_id"),
                                result.getString("trip_name"),
                                result.getString("starting_city"),
                                result.getDouble("total_budget"),
                                result.getDate("start_date").toLocalDate(),
                                result.getDate("end_date").toLocalDate(),
                                result.getString("status")
                        );

                        trips.add(trip);
                    }
                }
            }

        } catch (Exception e) {

            System.out.println(
                    "Error retrieving saved trips: "
                    + e.getMessage());
        }

        return trips;
    }


    // DISPLAY COMPLETE DETAILS OF A SAVED TRIP

    public void displayTripDetails(Trip trip) {

        System.out.println("\n======================================");
        System.out.println("          COMPLETE TRIP DETAILS");
        System.out.println("======================================");

        System.out.println("Trip ID: " + trip.getTripId());
        System.out.println("Trip Name: " + trip.getTripName());
        System.out.println("Starting City: " + trip.getStartingCity());
        System.out.println("Start Date: " + trip.getStartDate());
        System.out.println("End Date: " + trip.getEndDate());
        System.out.println("Status: " + trip.getStatus());

        System.out.printf(
                "User Budget: Rs. %.2f%n",
                trip.getTotalBudget());

        // DESTINATION AND ITINERARY

        String itinerarySQL =
                "SELECT d.city_name, td.stop_order, "
                + "i.activity_name, i.activity_date, "
                + "i.activity_time, i.estimated_cost "
                + "FROM trip_destinations td "
                + "JOIN destinations d "
                + "ON td.destination_id = d.destination_id "
                + "LEFT JOIN itineraries i "
                + "ON td.trip_destination_id = i.trip_destination_id "
                + "WHERE td.trip_id = ? "
                + "ORDER BY td.stop_order, "
                + "i.activity_date, i.activity_time";

        try (Connection connection = DBConnection.getConnection()) {

            if (connection == null) {
                System.out.println(
                        "Unable to connect to database.");
                return;
            }

            System.out.println("\n--------------------------------------");
            System.out.println("       DESTINATION AND ITINERARY");
            System.out.println("--------------------------------------");

            try (PreparedStatement statement =
                    connection.prepareStatement(itinerarySQL)) {

                statement.setInt(1, trip.getTripId());

                try (ResultSet result = statement.executeQuery()) {

                    String previousDestination = "";
                    LocalDate previousDate = null;
                    boolean foundDestination = false;
                    boolean foundActivity = false;

                    while (result.next()) {

                        foundDestination = true;

                        String destination =
                                result.getString("city_name");

                        if (!destination.equals(previousDestination)) {

                            System.out.println(
                                    "\nDestination: " + destination);

                            previousDestination = destination;
                            previousDate = null;
                        }

                        String activityName =
                                result.getString("activity_name");

                        if (activityName == null) {
                            continue;
                        }

                        foundActivity = true;

                        Date sqlDate =
                                result.getDate("activity_date");

                        LocalDate activityDate =
                                sqlDate.toLocalDate();

                        if (!activityDate.equals(previousDate)) {

                            System.out.println(
                                    "\nDate: " + activityDate);

                            previousDate = activityDate;
                        }

                        System.out.println(
                                "  Activity: " + activityName);

                        java.sql.Time activityTime =
                                result.getTime("activity_time");

                        if (activityTime != null) {

                            System.out.println(
                                    "  Time: " + activityTime);
                        }

                        System.out.printf(
                                "  Estimated Cost: Rs. %.2f%n",
                                result.getDouble("estimated_cost"));
                    }

                    if (!foundDestination) {

                        System.out.println(
                                "No destination details found.");

                    } else if (!foundActivity) {

                        System.out.println(
                                "No itinerary activities saved.");
                    }
                }
            }

            // EXPENSE BREAKDOWN

            String expenseSQL =
                    "SELECT category, amount, expense_date, description "
                    + "FROM expenses "
                    + "WHERE trip_id = ? "
                    + "ORDER BY expense_id";

            System.out.println("\n--------------------------------------");
            System.out.println("          EXPENSE BREAKDOWN");
            System.out.println("--------------------------------------");

            double totalExpenses = 0;

            try (PreparedStatement statement =
                    connection.prepareStatement(expenseSQL)) {

                statement.setInt(1, trip.getTripId());

                try (ResultSet result = statement.executeQuery()) {

                    boolean foundExpense = false;

                    while (result.next()) {

                        foundExpense = true;

                        String category =
                                result.getString("category");

                        double amount =
                                result.getDouble("amount");

                        Date expenseDate =
                                result.getDate("expense_date");

                        String description =
                                result.getString("description");

                        System.out.printf(
                                "%n%s: Rs. %.2f%n",
                                category,
                                amount);

                        System.out.println(
                                "Date: " + expenseDate);

                        if (description != null) {

                            System.out.println(
                                    "Description: " + description);
                        }

                        totalExpenses += amount;
                    }

                    if (!foundExpense) {

                        System.out.println(
                                "No expense records found.");
                    }
                }
            }

            System.out.println("\n======================================");
            System.out.println("          TRIP COST SUMMARY");
            System.out.println("======================================");

            System.out.printf(
                    "Total Estimated Expenditure: Rs. %.2f%n",
                    totalExpenses);

            System.out.printf(
                    "Remaining Budget: Rs. %.2f%n",
                    trip.getTotalBudget() - totalExpenses);

            System.out.println("\n======================================");
            System.out.println("       END OF TRIP DETAILS");
            System.out.println("======================================");

        } catch (Exception e) {

            System.out.println(
                    "Unable to retrieve trip details: "
                    + e.getMessage());
        }
    }
}
