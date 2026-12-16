
package model;

import java.util.ArrayList;

public class PathResult {

    private ArrayList<String> path;
    private double totalCost;
    private double totalDuration;
    private boolean reachable;

    public PathResult(ArrayList<String> path,
                      double totalCost,
                      double totalDuration,
                      boolean reachable) {

        this.path = path;
        this.totalCost = totalCost;
        this.totalDuration = totalDuration;
        this.reachable = reachable;
    }

    public ArrayList<String> getPath() {
        return path;
    }

    public double getTotalCost() {
        return totalCost;
    }

    public double getTotalDuration() {
        return totalDuration;
    }

    public boolean isReachable() {
        return reachable;
    }
}
