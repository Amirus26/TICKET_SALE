<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Đặt vé thành công</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.3/dist/css/bootstrap.min.css" rel="stylesheet">
</head>
<body>
<div class="container mt-5 text-center">
    <div class="card shadow p-5">
        <h2 class="text-success">Đặt vé thành công!</h2>
        <p>Cảm ơn bạn đã đặt vé trên hệ thống.</p>
        <a href="${pageContext.request.contextPath}/home" class="btn btn-primary">Về trang chủ</a>
    </div>
</div>
</body>
</html>
