package dao;

import database.DBConnection;
import java.sql.*;
import java.util.*;

/** Administrative CRUD helpers. Callers must authenticate an ADMIN first. */
public class AdminDAO {
    private static final Map<String,String> TABLES = new HashMap<>();
    static { TABLES.put("DESTINATIONS","destinations"); TABLES.put("HOTELS","hotels"); TABLES.put("ATTRACTIONS","attractions"); TABLES.put("ROUTES","travel_routes"); }
    public boolean add(String type, Object... values) throws SQLException {
        String sql;
        switch(type) {
            case "DESTINATIONS": sql="INSERT INTO destinations(city_name,state_name,country,description,interest_tags,popularity_score,estimated_food_per_day,estimated_local_transport_per_day,status) VALUES(?,?,?,?,?,?,?,?, 'ACTIVE')"; break;
            case "HOTELS": sql="INSERT INTO hotels(destination_id,hotel_name,accommodation_type,estimated_price_per_night,website_url,status) VALUES(?,?,?,?,?,'ACTIVE')"; break;
            case "ATTRACTIONS": sql="INSERT INTO attractions(destination_id,attraction_name,category,estimated_entry_fee,estimated_visit_hours,description,status) VALUES(?,?,?,?,?,?, 'ACTIVE')"; break;
            case "ROUTES": sql="INSERT INTO travel_routes(from_location,to_location,transport_mode,estimated_cost,estimated_duration_hours) VALUES(?,?,?,?,?)"; break;
            default: throw new IllegalArgumentException("Unsupported type");
        }
        try(Connection c=DBConnection.getConnection(); PreparedStatement p=c.prepareStatement(sql)){ if(c==null)return false; for(int i=0;i<values.length;i++)p.setObject(i+1,values[i]); return p.executeUpdate()>0; }
    }
    public boolean update(String type,int id,String column,Object value) throws SQLException {
        Map<String,Set<String>> allowed=new HashMap<>(); allowed.put("DESTINATIONS",new HashSet<>(Arrays.asList("city_name","state_name","country","description","interest_tags","popularity_score","estimated_food_per_day","estimated_local_transport_per_day","status"))); allowed.put("HOTELS",new HashSet<>(Arrays.asList("destination_id","hotel_name","accommodation_type","estimated_price_per_night","website_url","status"))); allowed.put("ATTRACTIONS",new HashSet<>(Arrays.asList("destination_id","attraction_name","category","estimated_entry_fee","estimated_visit_hours","description","status"))); allowed.put("ROUTES",new HashSet<>(Arrays.asList("from_location","to_location","transport_mode","estimated_cost","estimated_duration_hours","status")));
        String table=TABLES.get(type); if(table==null||!allowed.get(type).contains(column))throw new IllegalArgumentException("Invalid field");
        String key=type.equals("DESTINATIONS")?"destination_id":type.equals("HOTELS")?"hotel_id":type.equals("ATTRACTIONS")?"attraction_id":"route_id";
        try(Connection c=DBConnection.getConnection();PreparedStatement p=c.prepareStatement("UPDATE "+table+" SET "+column+"=? WHERE "+key+"=?")){if(c==null)return false;p.setObject(1,value);p.setInt(2,id);return p.executeUpdate()>0;}
    }
    public List<String> list(String type) throws SQLException { String table=TABLES.get(type);if(table==null)throw new IllegalArgumentException("Invalid type"); List<String> rows=new ArrayList<>();try(Connection c=DBConnection.getConnection();Statement s=c.createStatement();ResultSet r=s.executeQuery("SELECT * FROM "+table)){while(r.next())rows.add(r.getString(1)+" | "+r.getString(2));}return rows; }
    public boolean deactivate(String type,int id)throws SQLException{return update(type,id,"status","INACTIVE");}
}
