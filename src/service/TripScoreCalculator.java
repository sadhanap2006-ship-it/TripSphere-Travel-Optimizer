
package service;

import model.TripEstimate;
import model.TripPreferences;
import model.Destination;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class TripScoreCalculator {

    public double calculateScore(
            TripEstimate trip,
            TripPreferences preferences) {

        Destination destination = trip.getDestination();

        // BUDGET SCORE
        double budgetRatio =
                trip.getTotalCost() / preferences.getBudget();

        double budgetScore;

        if (budgetRatio <= 0.70) {
            budgetScore = 100;
        } else if (budgetRatio <= 1.0) {
            budgetScore = ((1.0 - budgetRatio) / 0.30) * 100;
        } else {
            budgetScore = 0;
        }

        // DURATION SCORE
        double maximumTravelHours =
                preferences.getDurationDays() * 8.0;

        double durationScore =
                100 - (trip.getEstimatedTravelHours()
                / maximumTravelHours) * 100;

        durationScore = Math.max(0,
                Math.min(100, durationScore));

        // STRICT INTEREST MATCHING
        String userInterests =
                preferences.getInterests().toLowerCase().trim();

        String destinationTags =
                destination.getInterestTags() == null
                ? ""
                : destination.getInterestTags().toLowerCase();

        Set<String> selectedInterests =
                new HashSet<>(Arrays.asList(
                    userInterests.split("[,;]")
                ));

        Set<String> destinationInterests =
                new HashSet<>(Arrays.asList(
                    destinationTags.split("[,;]")
                ));

        selectedInterests.removeIf(String::isBlank);
        destinationInterests.removeIf(String::isBlank);

        double interestScore = 0;

        if (selectedInterests.contains("all")) {
            interestScore = 100;
        } else if (!selectedInterests.isEmpty()) {

            int matches = 0;

            for (String interest : selectedInterests) {
                if (destinationInterests.contains(interest.trim())) {
                    matches++;
                }
            }

            interestScore =
                    (matches * 100.0) / selectedInterests.size();
        }

        // POPULARITY SCORE
        double popularityScore =
                destination.getPopularityScore();

        if (popularityScore <= 10) {
            popularityScore *= 10;
        }

        popularityScore = Math.max(0,
                Math.min(100, popularityScore));

        // WEIGHTED SCORE
        return (budgetScore * 0.40)
                + (durationScore * 0.25)
                + (interestScore * 0.25)
                + (popularityScore * 0.10);
    }
}
