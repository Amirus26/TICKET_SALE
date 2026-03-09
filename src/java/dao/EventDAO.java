package dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;
import model.Event;
import utils.DBConnection;


public class EventDAO {


   public List<Event> getAllEvents() {
       List<Event> list = new ArrayList<>();
       String sql = "SELECT e.*, c.name AS category_name FROM events e LEFT JOIN categories c ON e.category_id = c.id ORDER BY e.id DESC";
       try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {


           while (rs.next()) {
               Event e = new Event();
               e.setId(rs.getInt("id"));
               e.setCategoryId(rs.getInt("category_id"));
               e.setCategoryName(rs.getString("category_name"));
               e.setTitle(rs.getString("title"));
               e.setDescription(rs.getString("description"));
               e.setLocation(rs.getString("location"));
               e.setEventDate(rs.getTimestamp("event_date"));
               e.setPrice(rs.getDouble("price"));
               e.setAvailableTickets(rs.getInt("available_tickets"));
               e.setImageUrl(rs.getString("image_url"));
               list.add(e);
           }
       } catch (Exception ex) {
           ex.printStackTrace();
       }
       return list;
   }


   public Event getEventById(int id) {
       String sql = "SELECT e.*, c.name AS category_name FROM events e LEFT JOIN categories c ON e.category_id = c.id WHERE e.id = ?";
       try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {
          
           ps.setInt(1, id);
           ResultSet rs = ps.executeQuery();


           if (rs.next()) {
               Event e = new Event();
               e.setId(rs.getInt("id"));
               e.setCategoryId(rs.getInt("category_id"));
               e.setCategoryName(rs.getString("category_name"));
               e.setTitle(rs.getString("title"));
               e.setDescription(rs.getString("description"));
               e.setLocation(rs.getString("location"));
               e.setEventDate(rs.getTimestamp("event_date"));
               e.setPrice(rs.getDouble("price"));
               e.setAvailableTickets(rs.getInt("available_tickets"));
               e.setImageUrl(rs.getString("image_url"));
               return e;
           }
       } catch (Exception ex) {
           ex.printStackTrace();
       }
       return null;
   }


   public boolean addEvent(Event event) {
       String sql = "INSERT INTO events(category_id, title, description, location, event_date, price, available_tickets, image_url) VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
       try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {


           ps.setInt(1, event.getCategoryId());
           ps.setString(2, event.getTitle());
           ps.setString(3, event.getDescription());
           ps.setString(4, event.getLocation());
           ps.setTimestamp(5, event.getEventDate());
           ps.setDouble(6, event.getPrice());
           ps.setInt(7, event.getAvailableTickets());
           ps.setString(8, event.getImageUrl());


           return ps.executeUpdate() > 0;
       } catch (Exception ex) {
           ex.printStackTrace();
       }
       return false;
   }


   public boolean updateEvent(Event event) {
       String sql = "UPDATE events SET category_id=?, title=?, description=?, location=?, event_date=?, price=?, available_tickets=?, image_url=? WHERE id=?";
       try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {


           ps.setInt(1, event.getCategoryId());
           ps.setString(2, event.getTitle());
           ps.setString(3, event.getDescription());
           ps.setString(4, event.getLocation());
           ps.setTimestamp(5, event.getEventDate());
           ps.setDouble(6, event.getPrice());
           ps.setInt(7, event.getAvailableTickets());
           ps.setString(8, event.getImageUrl());
           ps.setInt(9, event.getId());


           return ps.executeUpdate() > 0;
       } catch (Exception ex) {
           ex.printStackTrace();
       }
       return false;
   }


   public boolean deleteEvent(int id) {
       String sql = "DELETE FROM events WHERE id=?";
       try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {


           ps.setInt(1, id);
           return ps.executeUpdate() > 0;
       } catch (Exception ex) {
           ex.printStackTrace();
       }
       return false;
   }


   public boolean updateAvailableTickets(int eventId, int newQuantity) {
       String sql = "UPDATE events SET available_tickets = ? WHERE id = ?";
       try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql)) {


           ps.setInt(1, newQuantity);
           ps.setInt(2, eventId);
           return ps.executeUpdate() > 0;
       } catch (Exception e) {
           e.printStackTrace();
       }
       return false;
   }
}
