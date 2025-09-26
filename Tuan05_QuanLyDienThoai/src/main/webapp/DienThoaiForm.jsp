<%@ page contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<%@ taglib prefix="c" uri="https://jakarta.ee/tags/core" %>
<!DOCTYPE html>
<html lang="vi">
<head>
  <meta charset="UTF-8">
  <title>Thêm điện thoại</title>
  <link rel="stylesheet" href="assets/style.css">
</head>
<body>
<div class="header"><a class="btn" href="index.jsp">Trang chủ</a> &nbsp; Thêm mới điện thoại</div>
<div class="container">
  <div class="card" style="max-width:720px;margin:auto">
    <c:if test="${not empty error}">
      <div class="badge" style="background:#ffcdd2;color:#b71c1c;margin-bottom:10px">${error}</div>
    </c:if>
    <form method="post" action="add" enctype="multipart/form-data">
      <div class="form-row">
        <label>Mã điện thoại *</label>
        <input class="input" name="madt" required />
      </div>
      <div class="form-row">
        <label>Tên điện thoại *</label>
        <input class="input" name="tendt" required />
      </div>
      <div class="form-row">
        <label>Năm sản xuất *</label>
        <input class="input" name="namsx" required pattern="\d{4}" title="4 chữ số (VD: 2024)"/>
      </div>
      <div class="form-row">
        <label>Cấu hình *</label>
        <textarea class="input" name="cauhinh" maxlength="255" required></textarea>
        <small>Tối đa 255 ký tự</small>
      </div>
      <div class="form-row">
        <label>Nhà cung cấp *</label>
        <select name="mancc" required>
          <c:forEach var="n" items="${nccs}">
            <option value="${n.mancc}">${n.mancc} - ${n.tennhacc}</option>
          </c:forEach>
        </select>
      </div>
      <div class="form-row">
        <label>Hình ảnh (png, jpg, jpeg)</label>
        <input class="input" type="file" name="hinhanh" accept=".png,.jpg,.jpeg"/>
      </div>
      <div class="row" style="justify-content: flex-end">
        <a class="btn secondary" href="ds">Hủy</a>
        <button class="btn" type="submit">Thêm</button>
      </div>
    </form>
  </div>
</div>
</body>
</html>
