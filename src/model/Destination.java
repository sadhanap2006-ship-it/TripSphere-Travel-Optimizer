
package model;

public class Destination {

    private int destinationId;
    private String cityName;
    private String stateName;
    private String country;
    private String description;
    private String interestTags;
    private double popularityScore;
    private double estimatedFoodPerDay;
    private double estimatedLocalTransportPerDay;
    private String status;

    public Destination(int destinationId, String cityName,
            String stateName, String country, String description,
            String interestTags, double popularityScore,
            double estimatedFoodPerDay,
            double estimatedLocalTransportPerDay, String status) {

        this.destinationId = destinationId;
        this.cityName = cityName;
        this.stateName = stateName;
        this.country = country;
        this.description = description;
        this.interestTags = interestTags;
        this.popularityScore = popularityScore;
        this.estimatedFoodPerDay = estimatedFoodPerDay;
        this.estimatedLocalTransportPerDay = estimatedLocalTransportPerDay;
        this.status = status;
    }

    public int getDestinationId() {
        return destinationId;
    }

    public String getCityName() {
        return cityName;
    }

    public String getStateName() {
        return stateName;
    }

    public String getCountry() {
        return country;
    }

    public String getDescription() {
        return description;
    }

    public String getInterestTags() {
        return interestTags;
    }

    public double getPopularityScore() {
        return popularityScore;
    }

    public double getEstimatedFoodPerDay() {
        return estimatedFoodPerDay;
    }

    public double getEstimatedLocalTransportPerDay() {
        return estimatedLocalTransportPerDay;
    }

    public String getStatus() {
        return status;
    }
}
