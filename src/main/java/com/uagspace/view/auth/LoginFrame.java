/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.view.auth;

import com.uagspace.config.Session;
import com.uagspace.dao.UserDAO;
import com.uagspace.model.User;
import com.uagspace.util.UITheme;
import com.uagspace.view.dashboard.MainDashboardFrame;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.Font;
import java.awt.GridBagConstraints;
import java.awt.GridBagLayout;
import java.awt.Insets;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JTextField;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 *
 * @author USER
 */
public class LoginFrame extends JFrame {

    private final UserDAO userDAO = new UserDAO();
    private JTextField txtIdPengguna;
    private JPasswordField txtPassword;
    private JCheckBox chkShowPassword;
    private JButton btnLogin;

    public LoginFrame() {
        setTitle("UAG SPACE — Login");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 580);
        setMinimumSize(new Dimension(880, 520));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createBrandingPanel(), BorderLayout.WEST);
        add(createFormPanel(), BorderLayout.CENTER);

        getRootPane().setDefaultButton(btnLogin);
    }

    private JPanel createBrandingPanel() {
        JPanel panel = new JPanel();
        panel.setPreferredSize(new Dimension(380, 0));
        panel.setBackground(UITheme.PRIMARY);
        panel.setLayout(new BorderLayout());
        panel.setBorder(new EmptyBorder(48, 36, 40, 36));

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel lblBrand = new JLabel("UAG SPACE");
        lblBrand.setFont(new Font("SansSerif", Font.BOLD, 30));
        lblBrand.setForeground(Color.WHITE);

        JLabel lblTagline = new JLabel("<html>Sistem Reservasi Ruangan Kampus<br>Terintegrasi & Bebas Bentrok</html>");
        lblTagline.setFont(new Font("SansSerif", Font.PLAIN, 14));
        lblTagline.setForeground(new Color(203, 213, 225));

        JPanel accentLine = new JPanel();
        accentLine.setBackground(UITheme.ACCENT);
        accentLine.setMaximumSize(new Dimension(72, 4));
        accentLine.setPreferredSize(new Dimension(72, 4));
        accentLine.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblFeatures = new JLabel(
                "<html><div style='line-height: 1.7;'>"
                + "&bull; Cek ketersediaan ruang Lantai 2, 18, dan Khusus<br>"
                + "&bull; Deteksi bentrok otomatis termasuk ruang 201+202<br>"
                + "&bull; Pengajuan, persetujuan admin, dan cetak bukti"
                + "</div></html>"
        );
        lblFeatures.setFont(UITheme.FONT_BODY);
        lblFeatures.setForeground(new Color(226, 232, 240));

        content.add(Box.createVerticalStrut(40));
        content.add(lblBrand);
        content.add(Box.createVerticalStrut(12));
        content.add(accentLine);
        content.add(Box.createVerticalStrut(16));
        content.add(lblTagline);
        content.add(Box.createVerticalStrut(36));
        content.add(lblFeatures);

        JLabel lblFooter = new JLabel("Universitas Ary Ginanjar (UAG)");
        lblFooter.setFont(new Font("SansSerif", Font.PLAIN, 12));
        lblFooter.setForeground(new Color(148, 163, 184));

        panel.add(content, BorderLayout.NORTH);
        panel.add(lblFooter, BorderLayout.SOUTH);
        return panel;
    }

    private JPanel createFormPanel() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(UITheme.BACKGROUND);

        JPanel card = new JPanel();
        card.setBackground(UITheme.CARD);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(420, 450));
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(226, 232, 240), 1, true),
                new EmptyBorder(36, 36, 32, 36)
        ));

        JLabel lblTitle = new JLabel("Masuk ke Akun");
        lblTitle.setFont(UITheme.FONT_TITLE);
        lblTitle.setForeground(UITheme.TEXT_DARK);
        lblTitle.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblSub = new JLabel("Gunakan NIM, NIDN, atau NIP yang terdaftar.");
        lblSub.setFont(UITheme.FONT_BODY);
        lblSub.setForeground(UITheme.TEXT_MUTED);
        lblSub.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblId = createFieldLabel("ID Pengguna (NIM / NIDN / NIP)");
        txtIdPengguna = createTextField();

        JLabel lblPass = createFieldLabel("Password");
        txtPassword = createPasswordField();

        chkShowPassword = new JCheckBox("Tampilkan password");
        chkShowPassword.setFont(new Font("SansSerif", Font.PLAIN, 12));
        chkShowPassword.setForeground(UITheme.TEXT_MUTED);
        chkShowPassword.setOpaque(false);
        chkShowPassword.setFocusPainted(false);
        chkShowPassword.setAlignmentX(LEFT_ALIGNMENT);
        char defaultEcho = txtPassword.getEchoChar();
        chkShowPassword.addActionListener(e ->
                txtPassword.setEchoChar(chkShowPassword.isSelected() ? (char) 0 : defaultEcho)
        );

        btnLogin = createPrimaryButton("Masuk", UITheme.PRIMARY);
        btnLogin.addActionListener(e -> handleLogin());

        JButton btnRegister = new JButton("Belum punya akun? Daftar sekarang");
        btnRegister.setFont(UITheme.FONT_BOLD);
        btnRegister.setForeground(UITheme.ACCENT);
        btnRegister.setBorderPainted(false);
        btnRegister.setContentAreaFilled(false);
        btnRegister.setFocusPainted(false);
        btnRegister.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnRegister.setAlignmentX(LEFT_ALIGNMENT);
        btnRegister.setBorder(new EmptyBorder(8, 0, 0, 0));
        btnRegister.addActionListener(e -> {
            new RegisterFrame().setVisible(true);
            dispose();
        });

        card.add(lblTitle);
        card.add(Box.createVerticalStrut(6));
        card.add(lblSub);
        card.add(Box.createVerticalStrut(26));
        card.add(lblId);
        card.add(Box.createVerticalStrut(6));
        card.add(txtIdPengguna);
        card.add(Box.createVerticalStrut(16));
        card.add(lblPass);
        card.add(Box.createVerticalStrut(6));
        card.add(txtPassword);
        card.add(Box.createVerticalStrut(8));
        card.add(chkShowPassword);
        card.add(Box.createVerticalStrut(22));
        card.add(btnLogin);
        card.add(Box.createVerticalStrut(14));
        card.add(btnRegister);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(16, 16, 16, 16);
        wrapper.add(card, gbc);
        return wrapper;
    }

    private void handleLogin() {
        String idPengguna = txtIdPengguna.getText().trim();
        String password = new String(txtPassword.getPassword());

        if (idPengguna.isEmpty() || password.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "ID Pengguna dan Password tidak boleh kosong.",
                    "Validasi Login",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        User user = userDAO.authenticate(idPengguna, password);
        if (user == null) {
            JOptionPane.showMessageDialog(
                    this,
                    "ID Pengguna atau Password salah, atau koneksi database bermasalah.",
                    "Login Gagal",
                    JOptionPane.ERROR_MESSAGE
            );
            txtPassword.setText("");
            txtPassword.requestFocusInWindow();
            return;
        }

        Session.setUser(user);
        new MainDashboardFrame().setVisible(true);
        dispose();
    }

    private JLabel createFieldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(UITheme.FONT_BOLD);
        lbl.setForeground(UITheme.TEXT_DARK);
        lbl.setAlignmentX(LEFT_ALIGNMENT);
        return lbl;
    }

    private JTextField createTextField() {
        JTextField tf = new JTextField();
        tf.setFont(UITheme.FONT_BODY);
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        tf.setPreferredSize(new Dimension(340, 38));
        tf.setAlignmentX(LEFT_ALIGNMENT);
        tf.setBorder(new CompoundBorder(
                new LineBorder(new Color(203, 213, 225), 1, true),
                new EmptyBorder(6, 10, 6, 10)
        ));
        return tf;
    }

    private JPasswordField createPasswordField() {
        JPasswordField pf = new JPasswordField();
        pf.setFont(UITheme.FONT_BODY);
        pf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 38));
        pf.setPreferredSize(new Dimension(340, 38));
        pf.setAlignmentX(LEFT_ALIGNMENT);
        pf.setBorder(new CompoundBorder(
                new LineBorder(new Color(203, 213, 225), 1, true),
                new EmptyBorder(6, 10, 6, 10)
        ));
        return pf;
    }

    private JButton createPrimaryButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(UITheme.FONT_BOLD);
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btn.setPreferredSize(new Dimension(340, 42));
        btn.setAlignmentX(LEFT_ALIGNMENT);
        return btn;
    }
}