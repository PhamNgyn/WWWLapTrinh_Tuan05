package com.example.tuan05.servlet;

import com.example.tuan05.dao.DienThoaiDAO;
import com.example.tuan05.dao.NhaCungCapDAO;
import com.example.tuan05.model.DienThoai;
import com.example.tuan05.model.NhaCungCap;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.MultipartConfig;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.Part;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.util.List;
import java.util.UUID;
import java.util.regex.Pattern;

@WebServlet(name = "DienThoaiFormServlet", urlPatterns = {"/add"})
@MultipartConfig
public class DienThoaiFormServlet extends HttpServlet {
    private final DienThoaiDAO dtDAO = new DienThoaiDAO();
    private final NhaCungCapDAO nccDAO = new NhaCungCapDAO();

    private static final Pattern YEAR4 = Pattern.compile("^\\d{4}$");
    private static final Pattern CONF255 = Pattern.compile("^.{0,255}$", Pattern.DOTALL);
    private static final Pattern IMG_EXT = Pattern.compile("(?i).+\\.(png|jpg|jpeg)$");

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<NhaCungCap> nccs = nccDAO.findAll();
        req.setAttribute("nccs", nccs);
        req.getRequestDispatcher("/DienThoaiForm.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.setCharacterEncoding("UTF-8");
        String madt = req.getParameter("madt");
        String tendt = req.getParameter("tendt");
        String namsxStr = req.getParameter("namsx");
        String cauhinh = req.getParameter("cauhinh");
        String mancc = req.getParameter("mancc");
        Part img = req.getPart("hinhanh");

        String error = validate(madt, tendt, namsxStr, cauhinh, img);
        if (error != null) {
            req.setAttribute("error", error);
            doGet(req, resp);
            return;
        }
        int namsx = Integer.parseInt(namsxStr);

        String savedFileName = null;
        if (img != null && img.getSize() > 0) {
            String fileName = img.getSubmittedFileName();
            String ext = fileName.substring(fileName.lastIndexOf("."));
            String newName = UUID.randomUUID().toString().replace("-", "") + ext;
            String uploadPath = getServletContext().getRealPath("/uploads");
            new File(uploadPath).mkdirs();
            File dest = new File(uploadPath, newName);
            Files.copy(img.getInputStream(), dest.toPath());
            savedFileName = "uploads/" + newName;
        }

        DienThoai dt = new DienThoai(madt, tendt, namsx, cauhinh, mancc, savedFileName);
        dtDAO.insert(dt);
        req.setAttribute("message", "Đã thêm điện thoại thành công!");
        req.setAttribute("dt", dt);
        req.getRequestDispatcher("/KetQua.jsp").forward(req, resp);
    }

    private String validate(String madt, String tendt, String namsx, String cauhinh, Part img) {
        if (isBlank(madt) || isBlank(tendt) || isBlank(namsx) || isBlank(cauhinh)) {
            return "Vui lòng nhập đầy đủ Mã ĐT, Tên điện thoại, Năm sản xuất, Cấu hình.";
        }
        if (!YEAR4.matcher(namsx).matches()) {
            return "Năm sản xuất phải là số nguyên 4 chữ số (VD: 2024).";
        }
        if (!CONF255.matcher(cauhinh).matches()) {
            return "Thông tin cấu hình không quá 255 ký tự.";
        }
        if (img != null && img.getSize() > 0) {
            String fn = img.getSubmittedFileName();
            if (fn == null || !IMG_EXT.matcher(fn).matches()) {
                return "Hình ảnh chỉ chấp nhận đuôi png, jpg, jpeg.";
            }
        }
        return null;
    }

    private boolean isBlank(String s) {
        return s == null || s.trim().isEmpty();
    }
}
