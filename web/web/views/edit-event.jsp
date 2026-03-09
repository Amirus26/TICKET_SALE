<%@page import="java.util.List"%>
<%@page import="model.Category"%>
<%@page import="model.Event"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    Event event = (Event) request.getAttribute("event");
    List<Category> categoryList = (List<Category>) request.getAttribute("categoryList");
    String eventDateFormatted = event.getEventDate().toString().replace(" ", "T").substring(0,16);
%>
<!DOCTYPE html>
<html>
<head>
    <title>Sửa sự kiện</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <div class="card shadow p-4">
        <h2>Sửa sự kiện</h2>
        <form action="${pageContext.request.contextPath}/admin/edit-event" method="post">
            <input type="hidden" name="id" value="<%= event.getId() %>">

            <div class="mb-3">
                <label>Loại sự kiện</label>
                <select name="categoryId" class="form-control" required>
                    <% for(Category c : categoryList) { %>
                        <option value="<%= c.getId() %>" <%= c.getId() == event.getCategoryId() ? "selected" : "" %>><%= c.getName() %></option>
                    <% } %>
                </select>
            </div>

            <div class="mb-3">
                <label>Tên sự kiện</label>
                <input type="text" name="title" class="form-control" value="<%= event.getTitle() %>" required>
            </div>

            <div class="mb-3">
                <label>Mô tả</label>
                <textarea name="description" class="form-control" rows="4"><%= event.getDescription() %></textarea>
            </div>

            <div class="mb-3">
                <label>Địa điểm</label>
                <input type="text" name="location" class="form-control" value="<%= event.getLocation() %>" required>
            </div>

            <div class="mb-3">
                <label>Ngày giờ diễn ra</label>
                <input type="datetime-local" name="eventDate" class="form-control" value="<%= eventDateFormatted %>" required>
            </div>

            <div class="mb-3">
                <label>Giá vé</label>
                <input type="number" step="0.01" name="price" class="form-control" value="<%= event.getPrice() %>" required>
            </div>

            <div class="mb-3">
                <label>Số lượng vé</label>
                <input type="number" name="availableTickets" class="form-control" value="<%= event.getAvailableTickets() %>" required>
            </div>

            <div class="mb-3">
                <label>Link ảnh</label>
                <input type="text" name="imageUrl" class="form-control" value="<%= event.getImageUrl() %>">
            </div>

            <button class="btn btn-primary">Cập nhật</button>
            <a href="${pageContext.request.contextPath}/admin/events" class="btn btn-secondary">Quay lại</a>
        </form>
    </div>
</div>
</body>
</html>
