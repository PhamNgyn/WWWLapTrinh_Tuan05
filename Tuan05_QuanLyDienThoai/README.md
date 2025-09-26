# Tuan05_QuanLyDienThoai (Servlet/JSP + JSTL + MariaDB)

## Yêu cầu môi trường
- Java 17+
- Maven 3.9+
- Tomcat 10+ (Jakarta Servlet 6)
- MariaDB 10.6+

## Hướng dẫn chạy nhanh
1. Import project Maven.
2. Tạo CSDL & dữ liệu mẫu:
   ```sql
   SOURCE db.sql;
   ```
3. Cấu hình kết nối trong `src/main/resources/db.properties` (user/password).
4. `mvn clean package`
5. Deploy file `target/Tuan05_QuanLyDienThoai.war` lên Tomcat.
6. Truy cập: `http://localhost:8080/Tuan05_QuanLyDienThoai/`

## Chức năng
- Danh sách điện thoại theo nhà cung cấp (`/ds`) + tìm kiếm NCC theo mã/tên/địa chỉ/sđt
- Thêm điện thoại (`/add`) — có upload ảnh (png/jpg/jpeg), ràng buộc regex phía client & kiểm tra server
- Quản lý/xóa điện thoại (`/manage`)

> Ảnh upload sẽ được lưu vào thư mục `uploads` trong webapp khi chạy ở chế độ exploded trên Tomcat.
