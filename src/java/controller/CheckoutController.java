package controller;

import dao.OrderDAO;
import java.io.IOException;
import java.util.List;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import model.CartItem;
import model.User;

@WebServlet("/checkout")
public class CheckoutController extends HttpServlet {

    @SuppressWarnings("unchecked")
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession();

        User user = (User) session.getAttribute("user");
        List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");

        if (user == null) {
            response.sendRedirect("login");
            return;
        }

        if (cart == null || cart.isEmpty()) {
            response.sendRedirect("cart");
            return;
        }

        OrderDAO orderDAO = new OrderDAO();
        boolean result = orderDAO.createOrder(user.getId(), cart);

        if (result) {
            session.removeAttribute("cart");
            response.sendRedirect("order-success");
        } else {
            request.setAttribute("error", "Đặt vé thất bại! Có thể số lượng vé không đủ.");
            request.getRequestDispatcher("/web/views/cart.jsp").forward(request, response);
        }
    }
}

