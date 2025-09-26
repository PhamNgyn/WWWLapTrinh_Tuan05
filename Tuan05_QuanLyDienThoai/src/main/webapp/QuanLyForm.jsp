<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="https://jakarta.ee/tags/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Quản lý - Xóa điện thoại</title>
  <link rel="stylesheet" href="assets/style.css">
</head>
<body>
<div class="header"><a class="btn" href="index.jsp">Trang chủ</a> &nbsp; Quản lý điện thoại</div>
<div class="container">
  <div class="card">
    <c:if test="${not empty message}">
      <div class="badge" style="background:#E3F2FD;color:#0D47A1;margin-bottom:10px">${message}</div>
    </c:if>
    <table class="table">
      <thead>
      <tr>
        <th>Mã</th><th>Tên</th><th>Năm</th><th>NCC</th><th>Hình</th><th>Hành động</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="d" items="${dts}">
        <tr>
          <td>${d.madt}</td>
          <td>${d.tendt}</td>
          <td>${d.namsanxuat}</td>
          <td>${d.mancc}</td>
          <td>
            <c:choose>
              <c:when test="${not empty d.hinhanh}"><img class="thumb" src="${pageContext.request.contextPath}/${d.hinhanh}" alt="${d.tendt}"/></c:when>
              <c:otherwise><span class="badge">No image</span></c:otherwise>
            </c:choose>
          </td>
          <td>
            <form method="post" action="manage" onsubmit="return confirm('Xóa ${d.madt}?')">
              <input type="hidden" name="action" value="delete"/>
              <input type="hidden" name="madt" value="${d.madt}"/>
              <button class="btn danger" type="submit">Xóa</button>
            </form>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </div>
</div>
</body>
</html>
