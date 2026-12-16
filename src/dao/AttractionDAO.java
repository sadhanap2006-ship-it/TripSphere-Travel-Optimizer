
package dao;

import database.DBConnection;
import model.Attraction;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;

public class AttractionDAO {

    public ArrayList<Attraction> getAllAttractions() {

        ArrayList<Attraction> attractions = new ArrayList<>();

        String query = "SELECT * FROM attractions WHERE status = 'ACTIVE'";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                Attraction attraction = new Attraction(
                    rs.getInt("attraction_id"),
                    rs.getInt("destination_id"),
                    rs.getString("attraction_name"),
                    rs.getString("category"),
                    rs.getDouble("estimated_entry_fee"),
                    rs.getDouble("estimated_visit_hours"),
                    rs.getString("description")
                );

                attractions.add(attraction);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving attractions!");
            e.printStackTrace();
        }

        return attractions;
    }
}
