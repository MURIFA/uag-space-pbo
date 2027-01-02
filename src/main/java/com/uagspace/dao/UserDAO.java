/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.dao;

import com.uagspace.config.DatabaseConfig;
import com.uagspace.model.Admin;
import com.uagspace.model.Dosen;
import com.uagspace.model.Mahasiswa;
import com.uagspace.model.ProdiPeminjam;
import com.uagspace.model.Role;
import com.uagspace.model.User;
import com.uagspace.util.PasswordUtil;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

/**
 *
 * @author USER
 */
public class UserDAO implements BaseDAO<User, String> {
    public User authenticate(String idPengguna, String plainPassword) {
        String sql = "SELECT id_pengguna, nama, password, role, prodi FROM users WHERE id_pengguna = ?";
        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, idPengguna);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next() && PasswordUtil.verify(plainPassword, rs.getString("password"))) {
                    return mapUser(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    public boolean existsById(String idPengguna) {
        String sql = "SELECT 1 FROM users WHERE id_pengguna = ?";
        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, idPengguna);
            try (ResultSet rs = ps.executeQuery()) {
                return rs.next();
            }
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean insert(User u) {
        String sql = "INSERT INTO users (id_pengguna, nama, password, role, prodi) VALUES (?, ?, ?, ?, ?)";
        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getIdPengguna());
            ps.setString(2, u.getNama());
            ps.setString(3, PasswordUtil.hash(u.getPassword()));
            ps.setString(4, u.getRole().name());
            ps.setString(5, u.getProdi() != null ? u.getProdi().name() : null);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean update(User u) {
        String sql = "UPDATE users SET nama = ?, role = ?, prodi = ? WHERE id_pengguna = ?";
        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, u.getNama());
            ps.setString(2, u.getRole().name());
            ps.setString(3, u.getProdi() != null ? u.getProdi().name() : null);
            ps.setString(4, u.getIdPengguna());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    public boolean updatePassword(String idPengguna, String newPlainPassword) {
        String sql = "UPDATE users SET password = ? WHERE id_pengguna = ?";
        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, PasswordUtil.hash(newPlainPassword));
            ps.setString(2, idPengguna);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public boolean delete(String id) {
        String sql = "DELETE FROM users WHERE id_pengguna = ?";
        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    @Override
    public User findById(String id) {
        String sql = "SELECT id_pengguna, nama, password, role, prodi FROM users WHERE id_pengguna = ?";
        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql)) {
            ps.setString(1, id);
            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    return mapUser(rs);
                }
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    @Override
    public List<User> findAll() {
        List<User> list = new ArrayList<>();
        String sql = "SELECT id_pengguna, nama, password, role, prodi FROM users ORDER BY nama ASC";
        try (Connection c = DatabaseConfig.getConnection();
             PreparedStatement ps = c.prepareStatement(sql);
             ResultSet rs = ps.executeQuery()) {
            while (rs.next()) {
                list.add(mapUser(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return list;
    }

    private User mapUser(ResultSet rs) throws SQLException {
        String idPengguna = rs.getString("id_pengguna");
        String nama = rs.getString("nama");
        String passwordHash = rs.getString("password");
        Role role = Role.valueOf(rs.getString("role"));

        String prodiStr = rs.getString("prodi");
        ProdiPeminjam prodi = (prodiStr != null && !prodiStr.isBlank())
                ? ProdiPeminjam.valueOf(prodiStr)
                : null;

        return switch (role) {
            case ADMIN -> new Admin(idPengguna, nama, passwordHash);
            case DOSEN -> new Dosen(idPengguna, nama, passwordHash, prodi);
            case MAHASISWA -> new Mahasiswa(idPengguna, nama, passwordHash, prodi);
        };
    }
}
