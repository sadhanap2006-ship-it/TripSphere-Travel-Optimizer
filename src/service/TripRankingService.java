
package service;

import model.TripEstimate;
import model.TripPreferences;

import java.util.ArrayList;
import java.util.Comparator;

public class TripRankingService {

    private TripScoreCalculator scoreCalculator =
            new TripScoreCalculator();

    public ArrayList<TripEstimate> rankTrips(
            ArrayList<TripEstimate> feasibleTrips,
            TripPreferences preferences) {

        // Sort trips by recommendation score
        feasibleTrips.sort(
            Comparator.comparingDouble(
                (TripEstimate trip) ->
                    scoreCalculator.calculateScore(
                        trip, preferences
                    )
            ).reversed()
        );

        return feasibleTrips;
    }

    public double getTripScore(
            TripEstimate estimate,
            TripPreferences preferences) {

        return scoreCalculator.calculateScore(
            estimate, preferences
        );
    }
}
