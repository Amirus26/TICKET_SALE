package controller;


import dao.EventDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Event;
import model.User;


@WebServlet("/admin/events")
public class AdminEventListController extends HttpServlet {
   @Override
   protected void doGet(HttpServletRequest request, HttpServletResponse response)
           throws ServletException, IOException {
       HttpSession session = request.getSession();
       User user = (User) session.getAttribute("user");


       if (user == null || !"admin".equals(user.getRole())) {
           response.sendRedirect(request.getContextPath() + "/login");
           return;
       }


       EventDAO eventDAO = new EventDAO();
       List<Event> eventList = eventDAO.getAllEvents();
       request.setAttribute("eventList", eventList);
       request.getRequestDispatcher("/web/views/admin-event-list.jsp").forward(request, response);
   }
}
