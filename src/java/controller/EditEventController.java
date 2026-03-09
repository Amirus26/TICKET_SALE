package controller;

import dao.CategoryDAO;
import dao.EventDAO;
import java.io.IOException;
import java.sql.Timestamp;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.Event;
import model.User;

@WebServlet("/admin/edit-event")
public class EditEventController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        int id = Integer.parseInt(request.getParameter("id"));
        EventDAO eventDAO = new EventDAO();
        CategoryDAO categoryDAO = new CategoryDAO();

        request.setAttribute("event", eventDAO.getEventById(id));
        request.setAttribute("categoryList", categoryDAO.getAllCategories());
        request.getRequestDispatcher("/web/views/edit-event.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int id = Integer.parseInt(request.getParameter("id"));
        int categoryId = Integer.parseInt(request.getParameter("categoryId"));
        String title = request.getParameter("title");
        String description = request.getParameter("description");
        String location = request.getParameter("location");
        String dateTimeStr = request.getParameter("eventDate");
        double price = Double.parseDouble(request.getParameter("price"));
        int availableTickets = Integer.parseInt(request.getParameter("availableTickets"));
        String imageUrl = request.getParameter("imageUrl");

        Timestamp eventDate = Timestamp.valueOf(dateTimeStr.replace("T", " ") + ":00");

        Event event = new Event(categoryId, title, description, location, eventDate, price, availableTickets, imageUrl);
        event.setId(id);

        EventDAO eventDAO = new EventDAO();
        eventDAO.updateEvent(event);

        response.sendRedirect(request.getContextPath() + "/admin/events");
    }
}

