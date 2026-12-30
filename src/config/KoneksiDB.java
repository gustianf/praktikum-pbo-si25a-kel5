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
 package config;
    import java.sql.Connection;
    import java.sql.DriverManager;
    import java.sql.SQLException;

public class KoneksiDB {
    private static final String URL = "jdbc:mysql://localhost:3306/db_parkir_si";
    private static final String USER = "root";
    private static final String PASSWORD = "";

    public static Connection getKoneksi() throws SQLException {
        return DriverManager.getConnection(URL, USER, PASSWORD);
    }
}