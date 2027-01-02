/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.model;

/**
 *
 * @author USER
 */
public abstract class User {
    private String idPengguna, nama, password;
    private Role role;
    private ProdiPeminjam prodi;
    public User(String idPengguna, String nama, String password, Role role, ProdiPeminjam 
prodi) {
        this.idPengguna = idPengguna; this.nama = nama;
        this.password = password; this.role = role; this.prodi = prodi;
    }
    public abstract String getLabelRole();
    public String getIdPengguna() { return idPengguna; }
    public String getNama() { return nama; }
    public String getPassword() { return password; }
    public void setPassword(String password) { this.password = password; }
    public Role getRole() { return role; }
    public ProdiPeminjam getProdi() { return prodi; }
}
