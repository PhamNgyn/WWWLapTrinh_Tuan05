<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="https://jakarta.ee/tags/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Kết quả</title>
  <link rel="stylesheet" href="assets/style.css">
</head>
<body>
<div class="header"><a class="btn" href="index.jsp">Trang chủ</a> &nbsp; Kết quả</div>
<div class="container">
  <div class="card" style="max-width:720px;margin:auto">
    <div class="badge" style="background:#E8F5E9;color:#1B5E20">${message}</div>
    <h3>Thông tin đã thêm</h3>
    <ul>
      <li><strong>Mã:</strong> ${dt.madt}</li>
      <li><strong>Tên:</strong> ${dt.tendt}</li>
      <li><strong>Năm SX:</strong> ${dt.namsanxuat}</li>
      <li><strong>Cấu hình:</strong> ${dt.cauhinh}</li>
      <li><strong>Nhà cung cấp:</strong> ${dt.mancc}</li>
      <li><strong>Hình ảnh:</strong>
        <c:choose>
          <c:when test="${not empty dt.hinhanh}">
            <img class="thumb" src="${pageContext.request.contextPath}/${dt.hinhanh}" alt="${dt.tendt}"/>
          </c:when>
          <c:otherwise><span class="badge">No image</span></c:otherwise>
        </c:choose>
      </li>
    </ul>
    <div class="row" style="gap:8px">
      <a class="btn" href="ds">Xem danh sách</a>
      <a class="btn secondary" href="add">Thêm tiếp</a>
    </div>
  </div>
</div>
</body>
</html>
