
package dao;

import database.DBConnection;
import model.Destination;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;

public class DestinationDAO {

    public ArrayList<Destination> getAllDestinations() {

        ArrayList<Destination> destinations = new ArrayList<>();

        String query = "SELECT * FROM destinations WHERE status = 'ACTIVE'";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Destination destination = new Destination(
                    rs.getInt("destination_id"),
                    rs.getString("city_name"),
                    rs.getString("state_name"),
                    rs.getString("country"),
                    rs.getString("description"),
                    rs.getString("interest_tags"),
                    rs.getDouble("popularity_score"),
                    rs.getDouble("estimated_food_per_day"),
                    rs.getDouble("estimated_local_transport_per_day"),
                    rs.getString("status")
                );

                destinations.add(destination);
            }

        } catch (SQLException e) {
            System.out.println("Error retrieving destinations!");
            e.printStackTrace();
        }

        return destinations;
    }
}
