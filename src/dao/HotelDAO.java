
package dao;

import database.DBConnection;
import model.Hotel;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;

public class HotelDAO {

    public ArrayList<Hotel> getAllHotels() {

        ArrayList<Hotel> hotels = new ArrayList<>();

        String query = "SELECT * FROM hotels WHERE status = 'ACTIVE'";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Hotel hotel = new Hotel(
                    rs.getInt("hotel_id"),
                    rs.getInt("destination_id"),
                    rs.getString("hotel_name"),
                    rs.getString("accommodation_type"),
                    rs.getDouble("estimated_price_per_night"),
                    rs.getString("website_url")
                );

                hotels.add(hotel);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving hotels!");
            e.printStackTrace();
        }

        return hotels;
    }
}
