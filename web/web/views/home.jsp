<%@page import="java.util.List"%>
<%@page import="model.Event"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    List<Event> eventList = (List<Event>) request.getAttribute("eventList");
    User user = (User) session.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Trang chủ</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<nav class="navbar navbar-expand-lg navbar-dark bg-dark">
    <div class="container">
        <a class="navbar-brand" href="${pageContext.request.contextPath}/home">Event Ticket</a>
        <div>
            <% if (user == null) { %>
                <a href="${pageContext.request.contextPath}/login" class="btn btn-light btn-sm">Đăng nhập</a>
                <a href="${pageContext.request.contextPath}/register" class="btn btn-warning btn-sm">Đăng ký</a>
            <% } else { %>
                <span class="text-white me-3">Xin chào, <%= user.getFullName() %></span>
                <% if("admin".equals(user.getRole())) { %>
                    <a href="${pageContext.request.contextPath}/admin/events" class="btn btn-info btn-sm">Quản trị</a>
                <% } else { %>
                    <a href="${pageContext.request.contextPath}/cart" class="btn btn-success btn-sm">Giỏ hàng</a>
                <% } %>
                <a href="${pageContext.request.contextPath}/logout" class="btn btn-danger btn-sm">Đăng xuất</a>
            <% } %>
        </div>
    </div>
</nav>

<div class="container mt-4">
    <h2 class="mb-4">Danh sách sự kiện</h2>
    <div class="row">
        <% for(Event e : eventList) { %>
            <div class="col-md-4 mb-4">
                <div class="card h-100 shadow">
                    <img src="<%= e.getImageUrl() %>" class="card-img-top" alt="event">
                    <div class="card-body">
                        <h5 class="card-title"><%= e.getTitle() %></h5>
                        <p><strong>Loại:</strong> <%= e.getCategoryName() %></p>
                        <p><strong>Địa điểm:</strong> <%= e.getLocation() %></p>
                        <p><strong>Giá:</strong> <%= e.getPrice() %> VNĐ</p>
                        <p><strong>Vé còn:</strong> <%= e.getAvailableTickets() %></p>
                        <a href="${pageContext.request.contextPath}/event-detail?id=<%= e.getId() %>" class="btn btn-primary">Xem chi tiết</a>
                    </div>
                </div>
            </div>
        <% } %>
    </div>
</div>
</body>
</html>
