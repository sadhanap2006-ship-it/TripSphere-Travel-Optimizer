
package service;

import dao.TripDAO;
import model.Trip;

import java.util.ArrayList;
import java.util.Scanner;

public class SavedTripService {

    private TripDAO tripDAO;

    public SavedTripService() {
        tripDAO = new TripDAO();
    }

    // VIEW SAVED TRIPS

    public void viewSavedTrips(Scanner sc, int userId) {

        System.out.println("\n======================================");
        System.out.println("           MY SAVED TRIPS");
        System.out.println("======================================");

        ArrayList<Trip> trips =
                tripDAO.getTripsByUserId(userId);

        if (trips.isEmpty()) {

            System.out.println(
                    "You haven't saved any trips yet.");

            return;
        }

        System.out.println(
                "Total Saved Trips: " + trips.size());

        // DISPLAY TRIP LIST

        for (int i = 0; i < trips.size(); i++) {

            Trip trip = trips.get(i);

            System.out.println("\n--------------------------------------");

            System.out.println(
                    (i + 1) + ". " + trip.getTripName());

            System.out.println(
                    "   Trip ID: " + trip.getTripId());

            System.out.println(
                    "   Starting City: " + trip.getStartingCity());

            System.out.println(
                    "   Start Date: " + trip.getStartDate());

            System.out.println(
                    "   End Date: " + trip.getEndDate());

            System.out.println(
                    "   Status: " + trip.getStatus());
        }

        // SELECT A SAVED TRIP

        System.out.println("\n======================================");
        System.out.println("       VIEW COMPLETE TRIP DETAILS");
        System.out.println("======================================");

        System.out.println("0. Back to User Menu");

        int choice;

        while (true) {

            System.out.print(
                    "Select a trip number: ");

            try {

                choice = Integer.parseInt(
                        sc.nextLine().trim());

                if (choice == 0) {
                    return;
                }

                if (choice >= 1 && choice <= trips.size()) {
                    break;
                }

                System.out.println(
                        "Invalid selection! Please try again.");

            } catch (NumberFormatException e) {

                System.out.println(
                        "Please enter a valid number.");
            }
        }

        // DISPLAY SELECTED TRIP DETAILS

        Trip selectedTrip = trips.get(choice - 1);

        tripDAO.displayTripDetails(selectedTrip);

        System.out.println(
                "\nReturning to saved trips menu...");
    }
}
