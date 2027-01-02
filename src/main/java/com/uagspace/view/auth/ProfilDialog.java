/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.view.auth;

import com.uagspace.config.Session;
import com.uagspace.dao.UserDAO;
import com.uagspace.model.User;
import com.uagspace.util.UITheme;
import java.awt.BorderLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.awt.Frame;
import java.awt.GridLayout;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JCheckBox;
import javax.swing.JDialog;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JSeparator;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 *
 * @author USER
 */
public class ProfilDialog extends JDialog {

    private final UserDAO userDAO = new UserDAO();
    private JPasswordField txtOldPass;
    private JPasswordField txtNewPass;
    private JPasswordField txtConfirmPass;

    public ProfilDialog(Frame owner) {
        super(owner, "Profil Akun — UAG SPACE", true);
        setSize(480, 560);
        setResizable(false);
        setLocationRelativeTo(owner);
        setLayout(new BorderLayout());

        add(createHeader(), BorderLayout.NORTH);
        add(createBody(), BorderLayout.CENTER);
        add(createFooter(), BorderLayout.SOUTH);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.PRIMARY);
        header.setBorder(new EmptyBorder(16, 22, 16, 22));

        JLabel title = new JLabel("Informasi Akun & Keamanan");
        title.setFont(UITheme.FONT_SUBTITLE);
        title.setForeground(Color.WHITE);
        header.add(title, BorderLayout.WEST);
        return header;
    }

    private JPanel createBody() {
        JPanel body = new JPanel();
        body.setBackground(UITheme.CARD);
        body.setLayout(new BoxLayout(body, BoxLayout.Y_AXIS));
        body.setBorder(new EmptyBorder(20, 24, 16, 24));

        User user = Session.getUser();
        String id = (user != null) ? user.getIdPengguna() : "-";
        String nama = (user != null) ? user.getNama() : "Guest";
        String role = (user != null) ? user.getLabelRole() : "-";
        String prodi = (user != null && user.getProdi() != null)
                ? user.getProdi().toString()
                : "Administrator Sistem";

        JPanel infoCard = new JPanel(new GridLayout(4, 2, 8, 8));
        infoCard.setBackground(UITheme.BACKGROUND);
        infoCard.setBorder(new CompoundBorder(
                new LineBorder(new Color(226, 232, 240), 1, true),
                new EmptyBorder(12, 14, 12, 14)
        ));
        infoCard.setMaximumSize(new Dimension(Integer.MAX_VALUE, 125));
        infoCard.setAlignmentX(LEFT_ALIGNMENT);

        addInfoRow(infoCard, "ID Pengguna", id);
        addInfoRow(infoCard, "Nama Lengkap", nama);
        addInfoRow(infoCard, "Role", role);
        addInfoRow(infoCard, "Program Studi", prodi);

        JLabel lblUbah = new JLabel("Ubah Password");
        lblUbah.setFont(UITheme.FONT_SUBTITLE);
        lblUbah.setForeground(UITheme.TEXT_DARK);
        lblUbah.setAlignmentX(LEFT_ALIGNMENT);

        txtOldPass = createPasswordField();
        txtNewPass = createPasswordField();
        txtConfirmPass = createPasswordField();

        JCheckBox chkShow = new JCheckBox("Tampilkan semua password");
        chkShow.setFont(new Font("SansSerif", Font.PLAIN, 12));
        chkShow.setForeground(UITheme.TEXT_MUTED);
        chkShow.setOpaque(false);
        chkShow.setFocusPainted(false);
        chkShow.setAlignmentX(LEFT_ALIGNMENT);
        char defaultEcho = txtOldPass.getEchoChar();
        chkShow.addActionListener(e -> {
            char echo = chkShow.isSelected() ? (char) 0 : defaultEcho;
            txtOldPass.setEchoChar(echo);
            txtNewPass.setEchoChar(echo);
            txtConfirmPass.setEchoChar(echo);
        });

        body.add(infoCard);
        body.add(Box.createVerticalStrut(16));
        body.add(new JSeparator());
        body.add(Box.createVerticalStrut(14));
        body.add(lblUbah);
        body.add(Box.createVerticalStrut(10));

        body.add(createFieldLabel("Password Lama"));
        body.add(Box.createVerticalStrut(4));
        body.add(txtOldPass);
        body.add(Box.createVerticalStrut(10));

        body.add(createFieldLabel("Password Baru (minimal 6 karakter)"));
        body.add(Box.createVerticalStrut(4));
        body.add(txtNewPass);
        body.add(Box.createVerticalStrut(10));

        body.add(createFieldLabel("Konfirmasi Password Baru"));
        body.add(Box.createVerticalStrut(4));
        body.add(txtConfirmPass);
        body.add(Box.createVerticalStrut(8));
        body.add(chkShow);

        return body;
    }

    private JPanel createFooter() {
        JPanel footer = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 12));
        footer.setBackground(UITheme.BACKGROUND);
        footer.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, new Color(226, 232, 240)));

        JButton btnClose = new JButton("Tutup");
        btnClose.setFont(UITheme.FONT_BOLD);
        btnClose.setFocusPainted(false);
        btnClose.setPreferredSize(new Dimension(96, 36));
        btnClose.addActionListener(e -> dispose());

        JButton btnSave = new JButton("Simpan Password");
        btnSave.setFont(UITheme.FONT_BOLD);
        btnSave.setForeground(Color.WHITE);
        btnSave.setBackground(UITheme.ACCENT);
        btnSave.setOpaque(true);
        btnSave.setBorderPainted(false);
        btnSave.setFocusPainted(false);
        btnSave.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnSave.setPreferredSize(new Dimension(160, 36));
        btnSave.addActionListener(e -> handleChangePassword());

        footer.add(btnClose);
        footer.add(btnSave);
        return footer;
    }

    private void handleChangePassword() {
        User user = Session.getUser();
        if (user == null) {
            JOptionPane.showMessageDialog(this, "Sesi login tidak ditemukan.", "Error", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String oldPass = new String(txtOldPass.getPassword());
        String newPass = new String(txtNewPass.getPassword());
        String confirmPass = new String(txtConfirmPass.getPassword());

        if (oldPass.isEmpty() || newPass.isEmpty() || confirmPass.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Semua kolom password wajib diisi.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (newPass.length() < 6) {
            JOptionPane.showMessageDialog(this, "Password baru minimal 6 karakter.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (!newPass.equals(confirmPass)) {
            JOptionPane.showMessageDialog(this, "Konfirmasi password baru tidak cocok.", "Validasi", JOptionPane.WARNING_MESSAGE);
            return;
        }

        if (userDAO.authenticate(user.getIdPengguna(), oldPass) == null) {
            JOptionPane.showMessageDialog(this, "Password lama yang Anda masukkan salah.", "Verifikasi Gagal", JOptionPane.ERROR_MESSAGE);
            return;
        }

        if (userDAO.updatePassword(user.getIdPengguna(), newPass)) {
            JOptionPane.showMessageDialog(this, "Password berhasil diperbarui.", "Berhasil", JOptionPane.INFORMATION_MESSAGE);
            txtOldPass.setText("");
            txtNewPass.setText("");
            txtConfirmPass.setText("");
        } else {
            JOptionPane.showMessageDialog(this, "Gagal memperbarui password di database.", "Error", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void addInfoRow(JPanel container, String key, String value) {
        JLabel lblKey = new JLabel(key);
        lblKey.setFont(UITheme.FONT_BOLD);
        lblKey.setForeground(UITheme.TEXT_MUTED);

        JLabel lblVal = new JLabel(value);
        lblVal.setFont(UITheme.FONT_BODY);
        lblVal.setForeground(UITheme.TEXT_DARK);

        container.add(lblKey);
        container.add(lblVal);
    }

    private JLabel createFieldLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(UITheme.FONT_BOLD);
        lbl.setForeground(UITheme.TEXT_DARK);
        lbl.setAlignmentX(LEFT_ALIGNMENT);
        return lbl;
    }

    private JPasswordField createPasswordField() {
        JPasswordField pf = new JPasswordField();
        pf.setFont(UITheme.FONT_BODY);
        pf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 34));
        pf.setAlignmentX(LEFT_ALIGNMENT);
        pf.setBorder(new CompoundBorder(
                new LineBorder(new Color(203, 213, 225), 1, true),
                new EmptyBorder(4, 10, 4, 10)
        ));
        return pf;
    }
}