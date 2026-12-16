
package model;

public class Attraction {

    private int attractionId;
    private int destinationId;
    private String attractionName;
    private String category;
    private double estimatedEntryFee;
    private double estimatedVisitHours;
    private String description;

    public Attraction(int attractionId, int destinationId,
                      String attractionName, String category,
                      double estimatedEntryFee,
                      double estimatedVisitHours,
                      String description) {

        this.attractionId = attractionId;
        this.destinationId = destinationId;
        this.attractionName = attractionName;
        this.category = category;
        this.estimatedEntryFee = estimatedEntryFee;
        this.estimatedVisitHours = estimatedVisitHours;
        this.description = description;
    }

    public int getAttractionId() {
        return attractionId;
    }

    public int getDestinationId() {
        return destinationId;
    }

    public String getAttractionName() {
        return attractionName;
    }

    public String getCategory() {
        return category;
    }

    public double getEstimatedEntryFee() {
        return estimatedEntryFee;
    }

    public double getEstimatedVisitHours() {
        return estimatedVisitHours;
    }

    public String getDescription() {
        return description;
    }
}
