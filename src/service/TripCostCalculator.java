
package service;

import model.Destination;
import model.Hotel;
import model.Attraction;
import model.TravelRoute;
import model.TripPreferences;
import model.TripEstimate;
import model.Graph;
import model.Edge;
import model.PathResult;

import java.util.ArrayList;

public class TripCostCalculator {

    public TripEstimate calculateCost(
            Destination destination,
            TripPreferences preferences,
            ArrayList<Hotel> hotels,
            ArrayList<Attraction> attractions,
            ArrayList<TravelRoute> routes) {

        // BUILD GRAPH

        Graph graph = new Graph();

        for (TravelRoute route : routes) {

            graph.addEdge(
                route.getFromLocation(),
                new Edge(
                    route.getToLocation(),
                    route.getTransportMode(),
                    route.getEstimatedCost(),
                    route.getEstimatedDurationHours()
                )
            );
        }

        String startingCity = preferences.getStartingCity();
        String destinationCity = destination.getCityName();

        // CHEAPEST OUTWARD AND RETURN ROUTES

        PathResult outwardCost =
                graph.calculateShortestPath(
                    startingCity, destinationCity, true
                );

        PathResult returnCost =
                graph.calculateShortestPath(
                    destinationCity, startingCity, true
                );

        // FASTEST OUTWARD AND RETURN ROUTES

        PathResult outwardTime =
                graph.calculateShortestPath(
                    startingCity, destinationCity, false
                );

        PathResult returnTime =
                graph.calculateShortestPath(
                    destinationCity, startingCity, false
                );

        // CHECK ROUTE AVAILABILITY

        if (!outwardCost.isReachable()
                || !returnCost.isReachable()
                || !outwardTime.isReachable()
                || !returnTime.isReachable()) {

            return null;
        }

        // TRANSPORT COST

        double transportCost =
                outwardCost.getTotalCost()
                + returnCost.getTotalCost();

        // TRAVEL TIME

        double travelHours =
                outwardTime.getTotalDuration()
                + returnTime.getTotalDuration();

        // SELECT HOTEL

        int nights = preferences.getDurationDays() - 1;

        Hotel selectedHotel = findHotel(
            destination.getDestinationId(),
            preferences.getAccommodationType(),
            hotels
        );

        if (selectedHotel == null) {
            return null;
        }

        double accommodationCost =
                selectedHotel.getEstimatedPricePerNight() * nights;

        // FOOD COST

        double foodCost =
                destination.getEstimatedFoodPerDay()
                * preferences.getDurationDays();

        // LOCAL TRANSPORT COST

        double localTransportCost =
                destination.getEstimatedLocalTransportPerDay()
                * preferences.getDurationDays();

        // ATTRACTION COST

        double attractionCost = 0;

        for (Attraction attraction : attractions) {

            if (attraction.getDestinationId()
                    == destination.getDestinationId()) {

                attractionCost +=
                        attraction.getEstimatedEntryFee();
            }
        }

        // CREATE ESTIMATE WITH SELECTED HOTEL

        return new TripEstimate(
            destination,
            selectedHotel,
            transportCost,
            accommodationCost,
            foodCost,
            localTransportCost,
            attractionCost,
            travelHours
        );
    }

    // FIND PREFERRED HOTEL OR CHEAPEST AVAILABLE HOTEL

    private Hotel findHotel(
            int destinationId,
            String accommodationType,
            ArrayList<Hotel> hotels) {

        Hotel preferredHotel = null;
        Hotel cheapestHotel = null;

        for (Hotel hotel : hotels) {

            if (hotel.getDestinationId() == destinationId) {

                double price =
                        hotel.getEstimatedPricePerNight();

                // Find cheapest available hotel

                if (cheapestHotel == null
                        || price < cheapestHotel.getEstimatedPricePerNight()) {

                    cheapestHotel = hotel;
                }

                // Find cheapest hotel matching preferred type

                if (hotel.getAccommodationType()
                        .equalsIgnoreCase(accommodationType)) {

                    if (preferredHotel == null
                            || price < preferredHotel.getEstimatedPricePerNight()) {

                        preferredHotel = hotel;
                    }
                }
            }
        }

        // Prefer requested accommodation type.
        // Otherwise, use the cheapest available hotel.

        return preferredHotel != null
                ? preferredHotel
                : cheapestHotel;
    }
}
