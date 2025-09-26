package com.example.tuan05.servlet;

import com.example.tuan05.dao.DienThoaiDAO;
import com.example.tuan05.dao.NhaCungCapDAO;
import com.example.tuan05.model.DienThoai;
import com.example.tuan05.model.NhaCungCap;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

import java.io.IOException;
import java.util.List;

@WebServlet(name = "DanhSachDienThoaiNCCServlet", urlPatterns = {"/ds"})
public class DanhSachDienThoaiNCCServlet extends HttpServlet {
    private final NhaCungCapDAO nccDAO = new NhaCungCapDAO();
    private final DienThoaiDAO dtDAO = new DienThoaiDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String mancc = req.getParameter("mancc");
        String q = req.getParameter("q");

        List<NhaCungCap> nccs = (q != null && !q.isBlank()) ? nccDAO.search(q) : nccDAO.findAll();
        req.setAttribute("nccs", nccs);

        List<DienThoai> dts;
        if (mancc != null && !mancc.isBlank()) {
            dts = dtDAO.listByNcc(mancc);
            req.setAttribute("selectedMancc", mancc);
        } else {
            dts = dtDAO.listAll();
        }
        req.setAttribute("dts", dts);
        req.getRequestDispatcher("/DanhSachDienThoaiNCC.jsp").forward(req, resp);
    }
}
