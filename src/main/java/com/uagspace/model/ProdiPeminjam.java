/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.model;

/**
 *
 * @author USER
 */
public enum ProdiPeminjam {
     MANAJEMEN("Manajemen"),
    MANAJEMEN_BISNIS("Manajemen Bisnis"),
    SISTEM_INFORMASI("Sistem Informasi"),
    ILMU_KOMPUTER("Ilmu Komputer"),
    PSIKOLOGI("Psikologi"),
    ILMU_KOMUNIKASI("Ilmu Komunikasi"),
    SASTRA_INGGRIS("Sastra Inggris"),
    TEKNIK_INDUSTRI("Teknik Industri"),
    UMUM("Umum (Non-Civitas UAG)");
    private final String label;
    ProdiPeminjam(String label) { this.label = label; }
    @Override public String toString() { return label; }
}
