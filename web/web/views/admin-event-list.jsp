<%@page import="java.util.List"%>
<%@page import="model.Event"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%
    List<Event> eventList = (List<Event>) request.getAttribute("eventList");
%>
<!DOCTYPE html>
<html>
<head>
    <title>Quản lý sự kiện</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-4">
    <div class="d-flex justify-content-between mb-3">
        <h2>Quản lý sự kiện</h2>
        <div>
            <a href="${pageContext.request.contextPath}/admin/add-event" class="btn btn-success">Thêm sự kiện</a>
            <a href="${pageContext.request.contextPath}/home" class="btn btn-secondary">Trang chủ</a>
        </div>
    </div>

    <table class="table table-bordered table-striped">
        <thead class="table-dark">
            <tr>
                <th>ID</th>
                <th>Tên sự kiện</th>
                <th>Loại</th>
                <th>Địa điểm</th>
                <th>Giá</th>
                <th>Vé còn</th>
                <th>Thao tác</th>
            </tr>
        </thead>
        <tbody>
        <% 
            // Thêm lớp khiên bảo vệ NullPointerException
            if(eventList != null && !eventList.isEmpty()) {
                for(Event e : eventList) { 
        %>
            <tr>
                <td><%= e.getId() %></td>
                <td><strong><%= e.getTitle() %></strong></td>
                <td><span class="badge bg-info text-dark"><%= e.getCategoryName() %></span></td>
                <td><%= e.getLocation() %></td>
                <td><%= e.getPrice() %> đ</td>
                <td><%= e.getAvailableTickets() %></td>
                <td>
                    <a href="${pageContext.request.contextPath}/admin/edit-event?id=<%= e.getId() %>" class="btn btn-warning btn-sm">Sửa</a>
                    <a href="${pageContext.request.contextPath}/admin/delete-event?id=<%= e.getId() %>" class="btn btn-danger btn-sm" onclick="return confirm('Bạn có chắc muốn xóa?')">Xóa</a>
                </td>
            </tr>
        <% 
                }
            } else { 
        %>
            <tr>
                <td colspan="7" class="text-center text-muted py-3">Hiện chưa có sự kiện nào trong hệ thống.</td>
            </tr>
        <% 
            } 
        %>
        </tbody>
    </table>
</div>
</body>
</html>