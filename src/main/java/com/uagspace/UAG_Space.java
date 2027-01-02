/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.uagspace;
import com.uagspace.view.auth.LoginFrame;
import javax.swing.SwingUtilities;
import javax.swing.UIManager;

/**
 *
 * @author USER
 */
public class UAG_Space {
    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new LoginFrame().setVisible(true));
    }
}
