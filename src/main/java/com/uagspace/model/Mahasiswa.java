/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.model;

/**
 *
 * @author USER
 */
public class Mahasiswa extends User {
    public Mahasiswa(String id, String nama, String pwd, ProdiPeminjam prodi) {
        super(id, nama, pwd, Role.MAHASISWA, prodi);
    }
    @Override public String getLabelRole() { return "Mahasiswa"; }
}
