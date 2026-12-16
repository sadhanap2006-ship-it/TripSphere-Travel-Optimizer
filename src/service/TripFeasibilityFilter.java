
package service;

import model.TripEstimate;
import model.TripPreferences;

import java.util.ArrayList;

public class TripFeasibilityFilter {

    public ArrayList<TripEstimate> filterFeasibleTrips(
            ArrayList<TripEstimate> estimates,
            TripPreferences preferences) {

        ArrayList<TripEstimate> feasibleTrips = new ArrayList<>();

        double budget = preferences.getBudget();

        // Allow approximately 8 hours of travel per trip day.
        double maximumTravelHours =
                preferences.getDurationDays() * 8.0;

        for (TripEstimate estimate : estimates) {

            if (estimate == null) {
                continue;
            }

            boolean withinBudget =
                    estimate.getTotalCost() <= budget;

            boolean withinDuration =
                    estimate.getEstimatedTravelHours()
                    <= maximumTravelHours;

            if (withinBudget && withinDuration) {
                feasibleTrips.add(estimate);
            }
        }

        return feasibleTrips;
    }
}
