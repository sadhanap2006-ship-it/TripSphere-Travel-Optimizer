
package model;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import java.util.PriorityQueue;

public class Graph {

    private HashMap<String, ArrayList<Edge>> adjacencyList;

    public Graph() {
        adjacencyList = new HashMap<>();
    }

    // ADD LOCATION
    public void addLocation(String location) {
        adjacencyList.putIfAbsent(location, new ArrayList<>());
    }

    // ADD ROUTE
    public void addEdge(String from, Edge edge) {

        addLocation(from);
        addLocation(edge.getDestination());

        adjacencyList.get(from).add(edge);
    }

    // DISPLAY GRAPH
    public void displayGraph() {

        for (Map.Entry<String, ArrayList<Edge>> entry
                : adjacencyList.entrySet()) {

            System.out.println("\n" + entry.getKey() + " connects to:");

            for (Edge edge : entry.getValue()) {

                System.out.println(
                    " -> " + edge.getDestination() +
                    " | " + edge.getTransportMode() +
                    " | Rs. " + edge.getCost() +
                    " | " + edge.getDuration() + " hours"
                );
            }
        }
    }

    // FIND LOCATION
    private String findLocation(String input) {

        for (String location : adjacencyList.keySet()) {

            if (location.equalsIgnoreCase(input)) {
                return location;
            }
        }

        if (input.equalsIgnoreCase("Rameshwaram")) {
            return "Rameswaram";
        }

        return null;
    }

    // DIJKSTRA'S ALGORITHM
    public PathResult calculateShortestPath(
            String start, String end, boolean useCost) {

        start = findLocation(start);
        end = findLocation(end);

        if (start == null || end == null) {
            return new PathResult(
                new ArrayList<>(), 0, 0, false
            );
        }

        HashMap<String, Double> distances = new HashMap<>();

        HashMap<String, String> previousLocation = new HashMap<>();

        HashMap<String, Edge> previousEdge = new HashMap<>();

        PriorityQueue<Node> queue = new PriorityQueue<>();

        // INITIALIZE DISTANCES
        for (String location : adjacencyList.keySet()) {
            distances.put(location, Double.MAX_VALUE);
        }

        distances.put(start, 0.0);

        queue.add(new Node(start, 0.0));

        // DIJKSTRA
        while (!queue.isEmpty()) {

            Node current = queue.poll();

            String currentLocation = current.getLocation();

            if (current.getDistance() >
                    distances.get(currentLocation)) {
                continue;
            }

            if (currentLocation.equals(end)) {
                break;
            }

            for (Edge edge : adjacencyList.get(currentLocation)) {

                String neighbour = edge.getDestination();

                double weight = useCost
                        ? edge.getCost()
                        : edge.getDuration();

                double newDistance =
                        distances.get(currentLocation) + weight;

                if (newDistance < distances.get(neighbour)) {

                    distances.put(neighbour, newDistance);

                    previousLocation.put(neighbour, currentLocation);

                    previousEdge.put(neighbour, edge);

                    queue.add(new Node(neighbour, newDistance));
                }
            }
        }

        // CHECK REACHABILITY
        if (distances.get(end) == Double.MAX_VALUE) {

            return new PathResult(
                new ArrayList<>(), 0, 0, false
            );
        }

        // RECONSTRUCT PATH AND CALCULATE BOTH VALUES
        ArrayList<String> path = new ArrayList<>();

        double totalCost = 0;
        double totalDuration = 0;

        String current = end;

        path.add(0, current);

        while (!current.equals(start)) {

            Edge edge = previousEdge.get(current);

            if (edge == null) {
                return new PathResult(
                    new ArrayList<>(), 0, 0, false
                );
            }

            totalCost += edge.getCost();

            totalDuration += edge.getDuration();

            current = previousLocation.get(current);

            path.add(0, current);
        }

        return new PathResult(
            path, totalCost, totalDuration, true
        );
    }

    // DISPLAY SHORTEST PATH
    public void findShortestPath(
            String start, String end, boolean useCost) {

        PathResult result =
                calculateShortestPath(start, end, useCost);

        if (!result.isReachable()) {
            System.out.println("Location or route not found!");
            return;
        }

        System.out.println("\n===== OPTIMAL ROUTE =====");

        for (int i = 0; i < result.getPath().size(); i++) {

            System.out.print(result.getPath().get(i));

            if (i < result.getPath().size() - 1) {
                System.out.print(" -> ");
            }
        }

        System.out.println();

        System.out.println(
            "Total estimated cost: Rs. " + result.getTotalCost()
        );

        System.out.println(
            "Total estimated duration: " +
            result.getTotalDuration() + " hours"
        );
    }

    // GET ADJACENCY LIST
    public HashMap<String, ArrayList<Edge>> getAdjacencyList() {
        return adjacencyList;
    }
}
