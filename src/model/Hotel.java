package model;

public class Hotel {

    private int hotelId;
    private int destinationId;
    private String hotelName;
    private String accommodationType;
    private double estimatedPricePerNight;
    private String websiteUrl;

    public Hotel(int hotelId, int destinationId,
                 String hotelName, String accommodationType,
                 double estimatedPricePerNight) {

        this.hotelId = hotelId;
        this.destinationId = destinationId;
        this.hotelName = hotelName;
        this.accommodationType = accommodationType;
        this.estimatedPricePerNight = estimatedPricePerNight;
        this.websiteUrl = null;
    }

    public Hotel(int hotelId, int destinationId, String hotelName, String accommodationType, double estimatedPricePerNight, String websiteUrl) {
        this(hotelId, destinationId, hotelName, accommodationType, estimatedPricePerNight);
        this.websiteUrl = websiteUrl;
    }

    public int getHotelId() {
        return hotelId;
    }

    public int getDestinationId() {
        return destinationId;
    }

    public String getHotelName() {
        return hotelName;
    }

    public String getAccommodationType() {
        return accommodationType;
    }

    public double getEstimatedPricePerNight() {
        return estimatedPricePerNight;
    }
    public String getWebsiteUrl() { return websiteUrl; }
}
