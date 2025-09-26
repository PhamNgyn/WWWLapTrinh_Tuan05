<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="https://jakarta.ee/tags/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Danh sách theo nhà cung cấp</title>
  <link rel="stylesheet" href="assets/style.css">
</head>
<body>
<div class="header"><a class="btn" href="index.jsp">Trang chủ</a> &nbsp; Danh sách điện thoại theo Nhà cung cấp</div>
<div class="container grid">
  <div class="card">
    <form class="search" method="get" action="ds">
      <input class="input" type="text" name="q" placeholder="Tìm NCC theo mã/tên/địa chỉ/sđt..." value="${param.q}"/>
    </form>
    <h4>Nhà cung cấp</h4>
    <ul>
      <c:forEach var="n" items="${nccs}">
        <li>
          <a href="ds?mancc=${n.mancc}" class="badge">${n.mancc}</a>
          <div><strong>${n.tennhacc}</strong></div>
          <div>${n.diachi}</div>
          <div>${n.sodienthoai}</div>
        </li>
      </c:forEach>
    </ul>
  </div>

  <div class="card">
    <h4>Điện thoại <c:if test="${not empty selectedMancc}">(Nhà cung cấp: ${selectedMancc})</c:if></h4>
    <table class="table">
      <thead>
      <tr>
        <th>Mã</th><th>Tên</th><th>Năm</th><th>Cấu hình</th><th>NCC</th><th>Hình</th>
      </tr>
      </thead>
      <tbody>
      <c:forEach var="d" items="${dts}">
        <tr>
          <td>${d.madt}</td>
          <td>${d.tendt}</td>
          <td>${d.namsanxuat}</td>
          <td>${d.cauhinh}</td>
          <td>${d.mancc}</td>
          <td>
            <c:choose>
              <c:when test="${not empty d.hinhanh}">
                <img class="thumb" src="${pageContext.request.contextPath}/${d.hinhanh}" alt="${d.tendt}"/>
              </c:when>
              <c:otherwise><span class="badge">No image</span></c:otherwise>
            </c:choose>
          </td>
        </tr>
      </c:forEach>
      </tbody>
    </table>
  </div>
</div>
</body>
</html>
