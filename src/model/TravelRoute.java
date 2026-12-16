
package model;

public class TravelRoute {

    private int routeId;
    private String fromLocation;
    private String toLocation;
    private String transportMode;
    private double estimatedCost;
    private double estimatedDurationHours;

    public TravelRoute(int routeId, String fromLocation,
                       String toLocation, String transportMode,
                       double estimatedCost,
                       double estimatedDurationHours) {

        this.routeId = routeId;
        this.fromLocation = fromLocation;
        this.toLocation = toLocation;
        this.transportMode = transportMode;
        this.estimatedCost = estimatedCost;
        this.estimatedDurationHours = estimatedDurationHours;
    }

    public int getRouteId() {
        return routeId;
    }

    public String getFromLocation() {
        return fromLocation;
    }

    public String getToLocation() {
        return toLocation;
    }

    public String getTransportMode() {
        return transportMode;
    }

    public double getEstimatedCost() {
        return estimatedCost;
    }

    public double getEstimatedDurationHours() {
        return estimatedDurationHours;
    }
}
