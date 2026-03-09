package controller;


import dao.EventDAO;
import java.io.IOException;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Event;


@WebServlet("/event-detail")
public class EventDetailController extends HttpServlet {
   @Override
   protected void doGet(HttpServletRequest request, HttpServletResponse response)
           throws ServletException, IOException {
       int id = Integer.parseInt(request.getParameter("id"));
       EventDAO eventDAO = new EventDAO();
       Event event = eventDAO.getEventById(id);


       request.setAttribute("event", event);
       request.getRequestDispatcher("/web/views/event-detail.jsp").forward(request, response);
   }
}
