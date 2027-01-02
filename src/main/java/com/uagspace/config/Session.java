/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.config;
import com.uagspace.model.Role;
import com.uagspace.model.User;

/**
 *
 * @author USER
 */
public final class Session {
    private static User currentUser;
    private Session() {}
    public static void setUser(User u) { currentUser = u; }
    public static User getUser() { return currentUser; }
    public static boolean isAdmin() { return currentUser != null && currentUser.getRole() == 
Role.ADMIN; }
    public static void clear() { currentUser = null; }
}
