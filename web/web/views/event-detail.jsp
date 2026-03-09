<%@page import="model.Event"%>
<%@page import="model.User"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    Event event = (Event) request.getAttribute("event");
    User user = (User) session.getAttribute("user");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Chi tiết sự kiện</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <a href="${pageContext.request.contextPath}/home" class="btn btn-secondary mb-3">Quay lại</a>

    <div class="card shadow">
        <div class="row g-0">
            <div class="col-md-5">
                <img src="<%= event.getImageUrl() %>" class="img-fluid rounded-start" alt="event">
            </div>
            <div class="col-md-7">
                <div class="card-body">
                    <h2><%= event.getTitle() %></h2>
                    <p><strong>Loại:</strong> <%= event.getCategoryName() %></p>
                    <p><strong>Địa điểm:</strong> <%= event.getLocation() %></p>
                    <p><strong>Ngày diễn ra:</strong> <%= event.getEventDate() %></p>
                    <p><strong>Giá vé:</strong> <%= event.getPrice() %> VNĐ</p>
                    <p><strong>Vé còn:</strong> <%= event.getAvailableTickets() %></p>
                    <p><%= event.getDescription() %></p>

                    <% if (user != null && "user".equals(user.getRole())) { %>
                    <form action="${pageContext.request.contextPath}/cart" method="post" class="mt-3">
                        <input type="hidden" name="action" value="add">
                        <input type="hidden" name="eventId" value="<%= event.getId() %>">
                        <div class="mb-3" style="max-width: 200px;">
                            <label>Số lượng vé</label>
                            <input type="number" name="quantity" value="1" min="1" max="<%= event.getAvailableTickets() %>" class="form-control" required>
                        </div>
                        <button class="btn btn-success">Thêm vào giỏ hàng</button>
                    </form>
                    <% } else if(user == null) { %>
                        <a href="${pageContext.request.contextPath}/login" class="btn btn-primary">Đăng nhập để đặt vé</a>
                    <% } %>
                </div>
            </div>
        </div>
    </div>
</div>
</body>
</html>
