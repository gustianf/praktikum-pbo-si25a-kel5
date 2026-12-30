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
package model;

public class UserSession {
    private static int idUser;
    private static String namaLengkap;

    public static void mulai(int id, String nama) {
        idUser = id;
        namaLengkap = nama;
    }

    public static int getIdUser() { return idUser; }
    public static String getNamaLengkap() { return namaLengkap; }

    public static void hapus() {
        idUser = 0;
        namaLengkap = null;
    }
}