
package model;

public class TripEstimate {

    private Destination destination;
    private Hotel selectedHotel;

    private double transportCost;
    private double accommodationCost;
    private double foodCost;
    private double localTransportCost;
    private double attractionCost;

    private double totalCost;
    private double estimatedTravelHours;

    // Existing constructor retained for compatibility
    public TripEstimate(
            Destination destination,
            double transportCost,
            double accommodationCost,
            double foodCost,
            double localTransportCost,
            double attractionCost,
            double estimatedTravelHours) {

        this(
            destination,
            null,
            transportCost,
            accommodationCost,
            foodCost,
            localTransportCost,
            attractionCost,
            estimatedTravelHours
        );
    }

    // New constructor with selected hotel
    public TripEstimate(
            Destination destination,
            Hotel selectedHotel,
            double transportCost,
            double accommodationCost,
            double foodCost,
            double localTransportCost,
            double attractionCost,
            double estimatedTravelHours) {

        this.destination = destination;
        this.selectedHotel = selectedHotel;

        this.transportCost = transportCost;
        this.accommodationCost = accommodationCost;
        this.foodCost = foodCost;
        this.localTransportCost = localTransportCost;
        this.attractionCost = attractionCost;

        this.totalCost =
                transportCost
                + accommodationCost
                + foodCost
                + localTransportCost
                + attractionCost;

        this.estimatedTravelHours = estimatedTravelHours;
    }

    public Destination getDestination() {
        return destination;
    }

    public Hotel getSelectedHotel() {
        return selectedHotel;
    }

    public double getTransportCost() {
        return transportCost;
    }

    public double getAccommodationCost() {
        return accommodationCost;
    }

    public double getFoodCost() {
        return foodCost;
    }

    public double getLocalTransportCost() {
        return localTransportCost;
    }

    public double getAttractionCost() {
        return attractionCost;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public double getEstimatedTravelHours() {
        return estimatedTravelHours;
    }
}
