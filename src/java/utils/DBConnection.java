package utils;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;

public class DBConnection {
    
    // ĐÃ SỬA: Đổi databaseName thành EventTicketDB (Tên database chuẩn mà bạn đã chạy thành công)
    private static final String URL = 
            "jdbc:sqlserver://localhost:1433;databaseName=EventTicketDB;encrypt=false";
    
    private static final String USER = "sa";
    private static final String PASSWORD = "123456"; // Nếu pass SQL của bạn khác thì nhớ đổi lại chỗ này
    
    public static Connection getConnection() {
        Connection conn = null;
        try {
            Class.forName("com.microsoft.sqlserver.jdbc.SQLServerDriver");
            conn = DriverManager.getConnection(URL, USER, PASSWORD);
            System.out.println("Connected to SQL Server!");
        } catch (ClassNotFoundException | SQLException e) {
            System.out.println("Lỗi kết nối DBConnection: " + e.getMessage());
            e.printStackTrace();
        }
        return conn;
    }
    
    // Tôi thêm hàm main này để bạn test trực tiếp xem file đã kết nối thành công chưa
    public static void main(String[] args) {
        Connection conn = DBConnection.getConnection();
        if (conn != null) {
            System.out.println("Tuyệt vời! Kết nối thành công.");
        } else {
            System.out.println("Kết nối thất bại. Kiểm tra lại tên DB và Mật khẩu.");
        }
    }
}