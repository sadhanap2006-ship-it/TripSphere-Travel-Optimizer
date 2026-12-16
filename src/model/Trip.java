
package model;

import java.time.LocalDate;

public class Trip {

    private int tripId;
    private int userId;
    private String tripName;
    private String startingCity;
    private double totalBudget;
    private LocalDate startDate;
    private LocalDate endDate;
    private String status;

    public Trip(
            int tripId,
            int userId,
            String tripName,
            String startingCity,
            double totalBudget,
            LocalDate startDate,
            LocalDate endDate,
            String status) {

        this.tripId = tripId;
        this.userId = userId;
        this.tripName = tripName;
        this.startingCity = startingCity;
        this.totalBudget = totalBudget;
        this.startDate = startDate;
        this.endDate = endDate;
        this.status = status;
    }

    public int getTripId() {
        return tripId;
    }

    public int getUserId() {
        return userId;
    }

    public String getTripName() {
        return tripName;
    }

    public String getStartingCity() {
        return startingCity;
    }

    public double getTotalBudget() {
        return totalBudget;
    }

    public LocalDate getStartDate() {
        return startDate;
    }

    public LocalDate getEndDate() {
        return endDate;
    }

    public String getStatus() {
        return status;
    }
}
