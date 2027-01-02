/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.model;

/**
 *
 * @author USER
 */
public class Admin extends User {
    public Admin(String id, String nama, String pwd) {
        super(id, nama, pwd, Role.ADMIN, null);
    }
    @Override public String getLabelRole() { return "Admin"; }
}
