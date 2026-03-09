<%@page import="java.util.List"%>
<%@page import="model.CartItem"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    List<CartItem> cart = (List<CartItem>) session.getAttribute("cart");
    double total = 0;
    if (cart != null) {
        for (CartItem item : cart) {
            total += item.getSubtotal();
        }
    }
%>
<!DOCTYPE html>
<html>
<head>
    <title>Giỏ hàng</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <h2>Giỏ hàng</h2>

    <% if(request.getAttribute("error") != null) { %>
        <div class="alert alert-danger"><%= request.getAttribute("error") %></div>
    <% } %>

    <a href="${pageContext.request.contextPath}/home" class="btn btn-secondary mb-3">Tiếp tục mua vé</a>

    <% if (cart == null || cart.isEmpty()) { %>
        <div class="alert alert-info">Giỏ hàng đang trống.</div>
    <% } else { %>
        <table class="table table-bordered">
            <thead>
                <tr>
                    <th>Tên sự kiện</th>
                    <th>Giá vé</th>
                    <th>Số lượng</th>
                    <th>Tạm tính</th>
                    <th>Thao tác</th>
                </tr>
            </thead>
            <tbody>
            <% for (CartItem item : cart) { %>
                <tr>
                    <td><%= item.getEvent().getTitle() %></td>
                    <td><%= item.getEvent().getPrice() %></td>
                    <td>
                        <form action="${pageContext.request.contextPath}/cart" method="post" class="d-flex">
                            <input type="hidden" name="action" value="update">
                            <input type="hidden" name="eventId" value="<%= item.getEvent().getId() %>">
                            <input type="number" name="quantity" value="<%= item.getQuantity() %>" min="1" class="form-control me-2" style="width:100px;">
                            <button class="btn btn-warning btn-sm">Cập nhật</button>
                        </form>
                    </td>
                    <td><%= item.getSubtotal() %></td>
                    <td>
                        <form action="${pageContext.request.contextPath}/cart" method="post">
                            <input type="hidden" name="action" value="remove">
                            <input type="hidden" name="eventId" value="<%= item.getEvent().getId() %>">
                            <button class="btn btn-danger btn-sm">Xóa</button>
                        </form>
                    </td>
                </tr>
            <% } %>
            </tbody>
        </table>

        <h4>Tổng tiền: <%= total %> VNĐ</h4>

        <form action="${pageContext.request.contextPath}/checkout" method="post">
            <button class="btn btn-success">Xác nhận đặt vé</button>
        </form>
    <% } %>
</div>
</body>
</html>
