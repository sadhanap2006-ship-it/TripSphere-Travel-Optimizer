package model;
public class NearbyHospital {
    private final String name,address,contact,website; private final Double distance; private final Boolean emergency;
    public NearbyHospital(String name,String address,String contact,String website,Double distance,Boolean emergency){this.name=name;this.address=address;this.contact=contact;this.website=website;this.distance=distance;this.emergency=emergency;}
    public String getName(){return name;} public String getAddress(){return address;} public String getContact(){return contact;} public String getWebsite(){return website;} public Double getDistance(){return distance;} public Boolean getEmergency(){return emergency;}
}
