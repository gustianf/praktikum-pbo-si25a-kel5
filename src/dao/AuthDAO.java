/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 * Proyek   : Praktikum PBO Kelompok 5 - Sistem Parkir & Kendaraan Kampus
 * Prodi    : Sistem Informasi UNIGAL 2026
 * @author  : Rizqy Gustian Firdaus 7020250004
 * Peran    : Arsitek DB & Auth
 */
package dao;

import config.KoneksiDB;
import model.UserSession;
import java.sql.*;

public class AuthDAO {
    public boolean login(String username, String password) throws SQLException {
        String sql = "SELECT id_user, nama_lengkap FROM tb_users "
                   + "WHERE username = ? AND password = SHA2(?, 256)";

        try (Connection conn = KoneksiDB.getKoneksi();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, username);
            ps.setString(2, password);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    UserSession.mulai(rs.getInt("id_user"),
                                      rs.getString("nama_lengkap"));
                    return true;
                }
                return false;
            }
        }
    }
}