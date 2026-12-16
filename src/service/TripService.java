
package service;

import dao.TripDAO;
import model.Attraction;
import model.TripEstimate;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.Scanner;

public class TripService {

    private TripDAO tripDAO;

    public TripService() {
        tripDAO = new TripDAO();
    }

    // SAVE USER'S SELECTED TRIP

    public boolean saveTrip(
            Scanner sc,
            int userId,
            String startingCity,
            double budget,
            int durationDays,
            TripEstimate selectedTrip,
            ArrayList<ArrayList<Attraction>> dailyItinerary) {

        System.out.println("\n======================================");
        System.out.println("          SAVE YOUR TRIP");
        System.out.println("======================================");

        System.out.print("Enter a name for your trip: ");

        String tripName = sc.nextLine().trim();

        if (tripName.isEmpty() || tripName.length() > 100) {
            System.out.println(
                    "Trip name must contain 1 to 100 characters.");
            return false;
        }

        LocalDate startDate;

        while (true) {

            System.out.print(
                    "Enter trip start date (YYYY-MM-DD): ");

            String dateInput = sc.nextLine().trim();

            try {

                startDate = LocalDate.parse(dateInput);

                if (startDate.isBefore(LocalDate.now())) {
                    System.out.println(
                            "Please enter today or a future date.");
                    continue;
                }

                break;

            } catch (Exception e) {

                System.out.println(
                        "Invalid date. Please use YYYY-MM-DD.");
            }
        }

        LocalDate endDate = startDate.plusDays(durationDays - 1);

        System.out.println(
                "\nTrip end date: " + endDate);

        System.out.println(
                "\nSaving your trip...");

        boolean saved = tripDAO.saveTrip(
                userId,
                tripName,
                startingCity,
                budget,
                startDate,
                endDate,
                selectedTrip,
                dailyItinerary
        );

        if (saved) {

            System.out.println(
                    "Your trip has been saved successfully!");

        } else {

            System.out.println(
                    "Unable to save your trip.");
        }

        return saved;
    }
}
