package model;

public class Node implements Comparable<Node> {

    private String location;
    private double distance;

    public Node(String location, double distance) {
        this.location = location;
        this.distance = distance;
    }

    public String getLocation() {
        return location;
    }

    public double getDistance() {
        return distance;
    }

    @Override
    public int compareTo(Node other) {
        return Double.compare(this.distance, other.distance);
    }
}