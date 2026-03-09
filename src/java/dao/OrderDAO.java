package dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.List;
import model.CartItem;
import utils.DBConnection;


public class OrderDAO {


   public boolean createOrder(int userId, List<CartItem> cart) {
       Connection conn = null;
       PreparedStatement psOrder = null;
       PreparedStatement psDetail = null;
       PreparedStatement psUpdateTicket = null;
       ResultSet rs = null;


       try {
           conn = DBConnection.getConnection();
           conn.setAutoCommit(false);


           double totalAmount = 0;
           for (CartItem item : cart) {
               totalAmount += item.getSubtotal();
           }


           String sqlOrder = "INSERT INTO orders(user_id, total_amount, status) VALUES (?, ?, ?)";
           psOrder = conn.prepareStatement(sqlOrder, PreparedStatement.RETURN_GENERATED_KEYS);
           psOrder.setInt(1, userId);
           psOrder.setDouble(2, totalAmount);
           psOrder.setString(3, "CONFIRMED");
           psOrder.executeUpdate();


           rs = psOrder.getGeneratedKeys();
           int orderId = 0;
           if (rs.next()) {
               orderId = rs.getInt(1);
           }


           String sqlDetail = "INSERT INTO order_details(order_id, event_id, quantity, price, subtotal) VALUES (?, ?, ?, ?, ?)";
           psDetail = conn.prepareStatement(sqlDetail);


           String sqlUpdate = "UPDATE events SET available_tickets = available_tickets - ? WHERE id = ? AND available_tickets >= ?";
           psUpdateTicket = conn.prepareStatement(sqlUpdate);


           for (CartItem item : cart) {
               psDetail.setInt(1, orderId);
               psDetail.setInt(2, item.getEvent().getId());
               psDetail.setInt(3, item.getQuantity());
               psDetail.setDouble(4, item.getEvent().getPrice());
               psDetail.setDouble(5, item.getSubtotal());
               psDetail.executeUpdate();


               psUpdateTicket.setInt(1, item.getQuantity());
               psUpdateTicket.setInt(2, item.getEvent().getId());
               psUpdateTicket.setInt(3, item.getQuantity());


               int updatedRows = psUpdateTicket.executeUpdate();
               if (updatedRows == 0) {
                   conn.rollback();
                   return false;
               }
           }


           conn.commit();
           return true;


       } catch (Exception e) {
           e.printStackTrace();
           try {
               if (conn != null) conn.rollback();
           } catch (Exception ex) {
               ex.printStackTrace();
           }
       } finally {
           try { if (rs != null) rs.close(); } catch (Exception e) {}
           try { if (psOrder != null) psOrder.close(); } catch (Exception e) {}
           try { if (psDetail != null) psDetail.close(); } catch (Exception e) {}
           try { if (psUpdateTicket != null) psUpdateTicket.close(); } catch (Exception e) {}
           try { if (conn != null) conn.close(); } catch (Exception e) {}
       }
       return false;
   }
}