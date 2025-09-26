package com.example.tuan05.servlet;

import com.example.tuan05.dao.DienThoaiDAO;
import com.example.tuan05.model.DienThoai;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "QuanLyFormServlet", urlPatterns = {"/manage"})
public class QuanLyFormServlet extends HttpServlet {
    private final DienThoaiDAO dao = new DienThoaiDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        List<DienThoai> list = dao.listAll();
        req.setAttribute("dts", list);
        req.getRequestDispatcher("/QuanLyForm.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = req.getParameter("action");
        if ("delete".equalsIgnoreCase(action)) {
            String madt = req.getParameter("madt");
            boolean ok = dao.delete(madt);
            req.setAttribute("message", ok ? "Đã xóa: " + madt : "Không tìm thấy: " + madt);
        }
        doGet(req, resp);
    }
}
