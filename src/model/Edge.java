
package model;

public class Edge {

    private String destination;
    private String transportMode;
    private double cost;
    private double duration;

    public Edge(String destination, String transportMode,
                double cost, double duration) {

        this.destination = destination;
        this.transportMode = transportMode;
        this.cost = cost;
        this.duration = duration;
    }

    public String getDestination() {
        return destination;
    }

    public String getTransportMode() {
        return transportMode;
    }

    public double getCost() {
        return cost;
    }

    public double getDuration() {
        return duration;
    }
}
