package controller;


import dao.EventDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Event;


@WebServlet({"/home", "/"})
public class HomeController extends HttpServlet {
   @Override
   protected void doGet(HttpServletRequest request, HttpServletResponse response)
           throws ServletException, IOException {
       EventDAO eventDAO = new EventDAO();
       List<Event> eventList = eventDAO.getAllEvents();
       request.setAttribute("eventList", eventList);
       request.getRequestDispatcher("/web/views/home.jsp").forward(request, response);
   }
}
