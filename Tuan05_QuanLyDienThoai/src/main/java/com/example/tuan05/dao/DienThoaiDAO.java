package com.example.tuan05.dao;

import com.example.tuan05.model.DienThoai;
import com.example.tuan05.util.DBUtil;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

public class DienThoaiDAO {

    public List<DienThoai> listAll() {
        List<DienThoai> list = new ArrayList<>();
        String sql = "SELECT MADT, TENDT, NAMSANXUAT, CAUHINH, MANCC, HINHANH FROM DIENTHOAI ORDER BY TENDT";
        try (Connection cn = DBUtil.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(map(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public List<DienThoai> listByNcc(String mancc) {
        List<DienThoai> list = new ArrayList<>();
        String sql = "SELECT MADT, TENDT, NAMSANXUAT, CAUHINH, MANCC, HINHANH FROM DIENTHOAI WHERE MANCC=? ORDER BY TENDT";
        try (Connection cn = DBUtil.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, mancc);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public List<DienThoai> search(String keyword) {
        List<DienThoai> list = new ArrayList<>();
        String like = "%" + keyword + "%";
        String sql = "SELECT MADT, TENDT, NAMSANXUAT, CAUHINH, MANCC, HINHANH FROM DIENTHOAI " +
                "WHERE MADT LIKE ? OR TENDT LIKE ? OR CAUHINH LIKE ? ORDER BY TENDT";
        try (Connection cn = DBUtil.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, like);
            ps.setString(2, like);
            ps.setString(3, like);
            try (ResultSet rs = ps.executeQuery()) {
                while (rs.next()) list.add(map(rs));
            }
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
        return list;
    }

    public void insert(DienThoai dt) {
        String sql = "INSERT INTO DIENTHOAI (MADT, TENDT, NAMSANXUAT, CAUHINH, MANCC, HINHANH) VALUES (?, ?, ?, ?, ?, ?)";
        try (Connection cn = DBUtil.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, dt.getMadt());
            ps.setString(2, dt.getTendt());
            ps.setInt(3, dt.getNamsanxuat());
            ps.setString(4, dt.getCauhinh());
            ps.setString(5, dt.getMancc());
            ps.setString(6, dt.getHinhanh());
            ps.executeUpdate();
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    public boolean delete(String madt) {
        String sql = "DELETE FROM DIENTHOAI WHERE MADT=?";
        try (Connection cn = DBUtil.getConnection();
             PreparedStatement ps = cn.prepareStatement(sql)) {
            ps.setString(1, madt);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            throw new RuntimeException(e);
        }
    }

    private DienThoai map(ResultSet rs) throws SQLException {
        return new DienThoai(
                rs.getString("MADT"),
                rs.getString("TENDT"),
                rs.getInt("NAMSANXUAT"),
                rs.getString("CAUHINH"),
                rs.getString("MANCC"),
                rs.getString("HINHANH")
        );
    }
}
