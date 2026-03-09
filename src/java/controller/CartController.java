package controller;

import dao.EventDAO;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.CartItem;
import model.Event;
import model.User;

@WebServlet("/cart")
public class CartController extends HttpServlet {

    @SuppressWarnings("unchecked")
    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.getRequestDispatcher("/web/views/cart.jsp").forward(request, response);
    }

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("user");
        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        String action = request.getParameter("action");
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
        if (cart == null) {
            cart = new ArrayList<>();
        }

        if ("add".equals(action)) {
            int eventId = Integer.parseInt(request.getParameter("eventId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            EventDAO eventDAO = new EventDAO();
            Event event = eventDAO.getEventById(eventId);

            boolean found = false;
            for (CartItem item : cart) {
                if (item.getEvent().getId() == eventId) {
                    item.setQuantity(item.getQuantity() + quantity);
                    found = true;
                    break;
                }
            }

            if (!found && event != null) {
                cart.add(new CartItem(event, quantity));
            }
        } else if ("update".equals(action)) {
            int eventId = Integer.parseInt(request.getParameter("eventId"));
            int quantity = Integer.parseInt(request.getParameter("quantity"));

            for (CartItem item : cart) {
                if (item.getEvent().getId() == eventId) {
                    item.setQuantity(quantity);
                    break;
                }
            }
        } else if ("remove".equals(action)) {
            int eventId = Integer.parseInt(request.getParameter("eventId"));
            cart.removeIf(item -> item.getEvent().getId() == eventId);
        }

        session.setAttribute("cart", cart);
        response.sendRedirect("cart");
    }
}

