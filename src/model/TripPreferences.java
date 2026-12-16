
package model;

public class TripPreferences {

    private String startingCity;
    private double budget;
    private int durationDays;
    private String interests;
    private String accommodationType;

    public TripPreferences(String startingCity,
                           double budget,
                           int durationDays,
                           String interests,
                           String accommodationType) {

        this.startingCity = startingCity;
        this.budget = budget;
        this.durationDays = durationDays;
        this.interests = interests;
        this.accommodationType = accommodationType;
    }

    public String getStartingCity() {
        return startingCity;
    }

    public double getBudget() {
        return budget;
    }

    public int getDurationDays() {
        return durationDays;
    }

    public String getInterests() {
        return interests;
    }

    public String getAccommodationType() {
        return accommodationType;
    }
}
