
package dao;

import database.DBConnection;
import model.TravelRoute;

import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;

import java.util.ArrayList;

public class TravelRouteDAO {

    public ArrayList<TravelRoute> getAllRoutes() {

        ArrayList<TravelRoute> routes = new ArrayList<>();

        String query = "SELECT * FROM travel_routes";

        try (
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(query);
            ResultSet rs = ps.executeQuery()
        ) {

            while (rs.next()) {

                TravelRoute route = new TravelRoute(
                    rs.getInt("route_id"),
                    rs.getString("from_location"),
                    rs.getString("to_location"),
                    rs.getString("transport_mode"),
                    rs.getDouble("estimated_cost"),
                    rs.getDouble("estimated_duration_hours")
                );

                routes.add(route);
            }

        } catch (SQLException e) {

            System.out.println("Error retrieving travel routes!");
            e.printStackTrace();
        }

        return routes;
    }
}
