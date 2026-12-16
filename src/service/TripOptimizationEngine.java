
package service;

import model.Destination;
import model.Hotel;
import model.Attraction;
import model.TravelRoute;
import model.TripEstimate;
import model.TripPreferences;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class TripOptimizationEngine {

    private DestinationPairGenerator destinationGenerator =
            new DestinationPairGenerator();

    private TripCostCalculator costCalculator =
            new TripCostCalculator();

    private TripFeasibilityFilter feasibilityFilter =
            new TripFeasibilityFilter();

    private TripRankingService rankingService =
            new TripRankingService();

    private boolean matchesInterest(
            Destination destination,
            String userInterests) {

        if (userInterests == null
                || userInterests.equalsIgnoreCase("all")) {
            return true;
        }

        String tags = destination.getInterestTags();

        if (tags == null) {
            return false;
        }

        Set<String> destinationTags = new HashSet<>();

        for (String tag : tags.split("[,;]")) {
            destinationTags.add(normalize(tag));
        }

        for (String interest : userInterests.split("[,;]")) {

            String normalizedInterest = normalize(interest);

            if (destinationTags.contains(normalizedInterest)) {
                return true;
            }
        }

        return false;
    }

    private String normalize(String value) {

        String word = value.trim().toLowerCase();

        switch (word) {
            case "beaches":
                return "beach";

            case "mountains":
                return "nature";

            case "nature":
                return "nature";

            case "history":
            case "heritage":
                return "heritage";

            case "temple":
            case "culture":
                return "culture";

            default:
                return word;
        }
    }

    public ArrayList<TripEstimate> optimizeTrips(
            TripPreferences preferences,
            ArrayList<Destination> destinations,
            ArrayList<Hotel> hotels,
            ArrayList<Attraction> attractions,
            ArrayList<TravelRoute> routes) {

        ArrayList<Destination> availableDestinations =
                destinationGenerator.generateDestinations(destinations);

        ArrayList<TripEstimate> estimates = new ArrayList<>();

        // STEP 1: FILTER BY USER INTEREST

        for (Destination destination : availableDestinations) {

            if (!matchesInterest(
                    destination,
                    preferences.getInterests())) {
                continue;
            }

            // STEP 2: CALCULATE COST

            TripEstimate estimate =
                    costCalculator.calculateCost(
                            destination,
                            preferences,
                            hotels,
                            attractions,
                            routes
                    );

            if (estimate != null) {
                estimates.add(estimate);
            }
        }

        // STEP 3: FILTER BY BUDGET AND DURATION

        ArrayList<TripEstimate> feasibleTrips =
                feasibilityFilter.filterFeasibleTrips(
                        estimates,
                        preferences
                );

        // STEP 4: RANK MATCHING DESTINATIONS

        ArrayList<TripEstimate> rankedTrips =
                rankingService.rankTrips(
                        feasibleTrips,
                        preferences
                );

        // STEP 5: RETURN ONLY TOP 2

        if (rankedTrips.size() > 2) {
            return new ArrayList<>(
                    rankedTrips.subList(0, 2)
            );
        }

        return rankedTrips;
    }
}
