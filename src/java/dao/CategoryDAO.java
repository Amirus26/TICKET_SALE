package dao;


import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.util.ArrayList;
import java.util.List;
import model.Category;
import utils.DBConnection;


public class CategoryDAO {
   public List<Category> getAllCategories() {
       List<Category> list = new ArrayList<>();
       String sql = "SELECT * FROM categories";
       try (Connection conn = DBConnection.getConnection();
            PreparedStatement ps = conn.prepareStatement(sql);
            ResultSet rs = ps.executeQuery()) {
          
           while (rs.next()) {
               Category c = new Category(
                       rs.getInt("id"),
                       rs.getString("name")
               );
               list.add(c);
           }
       } catch (Exception e) {
           e.printStackTrace();
       }
       return list;
   }
}
