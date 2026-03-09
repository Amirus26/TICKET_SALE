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

@WebServlet("/admin/add-event")
public class AddEventController extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();
        User user = (User) session.getAttribute("user");
        if (user == null || !"admin".equals(user.getRole())) {
            response.sendRedirect(request.getContextPath() + "/login");
            return;
        }

        CategoryDAO categoryDAO = new CategoryDAO();
        request.setAttribute("categoryList", categoryDAO.getAllCategories());
        request.getRequestDispatcher("/views/add-event.jsp").forward(request, response);
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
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
        EventDAO eventDAO = new EventDAO();
        eventDAO.addEvent(event);

        response.sendRedirect(request.getContextPath() + "/web/admin/events");
    }
}

