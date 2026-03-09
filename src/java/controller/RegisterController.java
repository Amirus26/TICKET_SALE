package controller;


import dao.UserDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import model.User;


@WebServlet("/register")
public class RegisterController extends HttpServlet {


   @Override
   protected void doGet(HttpServletRequest request, HttpServletResponse response)
           throws ServletException, IOException {
       request.getRequestDispatcher("/web/views/register.jsp").forward(request, response);
   }


   @Override
   protected void doPost(HttpServletRequest request, HttpServletResponse response)
           throws ServletException, IOException {
       request.setCharacterEncoding("UTF-8");


       String fullName = request.getParameter("fullName");
       String email = request.getParameter("email");
       String password = request.getParameter("password");


       UserDAO userDAO = new UserDAO();


       if (userDAO.checkEmailExists(email)) {
           request.setAttribute("error", "Email đã tồn tại!");
           request.getRequestDispatcher("/web/views/register.jsp").forward(request, response);
           return;
       }


       User user = new User(fullName, email, password, "user");
       boolean result = userDAO.register(user);


       if (result) {
           response.sendRedirect("login");
       } else {
           request.setAttribute("error", "Đăng ký thất bại!");
           request.getRequestDispatcher("/web/views/register.jsp").forward(request, response);
       }
   }
}
