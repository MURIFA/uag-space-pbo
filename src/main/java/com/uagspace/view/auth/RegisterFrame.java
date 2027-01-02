/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.view.auth;

import com.uagspace.dao.UserDAO;
import com.uagspace.model.Dosen;
import com.uagspace.model.Mahasiswa;
import com.uagspace.model.ProdiPeminjam;
import com.uagspace.model.User;
import com.uagspace.util.UITheme;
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
import javax.swing.JComboBox;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JPasswordField;
import javax.swing.JScrollPane;
import javax.swing.JTextField;
import javax.swing.border.CompoundBorder;
import javax.swing.border.EmptyBorder;
import javax.swing.border.LineBorder;

/**
 *
 * @author USER
 */
public class RegisterFrame extends JFrame {

    private final UserDAO userDAO = new UserDAO();
    private JTextField txtIdPengguna;
    private JTextField txtNama;
    private JComboBox<String> cmbRole;
    private JComboBox<ProdiPeminjam> cmbProdi;
    private JPasswordField txtPassword;
    private JPasswordField txtKonfirmasi;
    private JCheckBox chkShowPassword;
    private JButton btnDaftar;

    public RegisterFrame() {
        setTitle("UAG SPACE — Registrasi Akun");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(980, 680);
        setMinimumSize(new Dimension(880, 580));
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        add(createSidePanel(), BorderLayout.WEST);
        add(createFormPanel(), BorderLayout.CENTER);

        getRootPane().setDefaultButton(btnDaftar);
    }

    private JPanel createSidePanel() {
        JPanel panel = new JPanel(new BorderLayout());
        panel.setPreferredSize(new Dimension(330, 0));
        panel.setBackground(UITheme.PRIMARY);
        panel.setBorder(new EmptyBorder(48, 32, 36, 32));

        JPanel content = new JPanel();
        content.setOpaque(false);
        content.setLayout(new BoxLayout(content, BoxLayout.Y_AXIS));

        JLabel lblBrand = new JLabel("UAG SPACE");
        lblBrand.setFont(new Font("SansSerif", Font.BOLD, 28));
        lblBrand.setForeground(Color.WHITE);

        JLabel lblInfo = new JLabel(
                "<html><div style='line-height: 1.6;'>"
                + "Buat akun civitas akademika untuk mulai mengajukan reservasi ruangan kampus."
                + "<br><br>Akun Admin dibuat langsung oleh pengelola sistem."
                + "</div></html>"
        );
        lblInfo.setFont(UITheme.FONT_BODY);
        lblInfo.setForeground(new Color(203, 213, 225));

        content.add(Box.createVerticalStrut(36));
        content.add(lblBrand);
        content.add(Box.createVerticalStrut(18));
        content.add(lblInfo);

        JButton btnBack = new JButton("Kembali ke Login");
        btnBack.setFont(UITheme.FONT_BOLD);
        btnBack.setForeground(Color.WHITE);
        btnBack.setBackground(UITheme.ACCENT);
        btnBack.setOpaque(true);
        btnBack.setBorderPainted(false);
        btnBack.setFocusPainted(false);
        btnBack.setPreferredSize(new Dimension(0, 40));
        btnBack.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnBack.addActionListener(e -> openLogin());

        panel.add(content, BorderLayout.NORTH);
        panel.add(btnBack, BorderLayout.SOUTH);
        return panel;
    }

    private JScrollPane createFormPanel() {
        JPanel wrapper = new JPanel(new GridBagLayout());
        wrapper.setBackground(UITheme.BACKGROUND);

        JPanel card = new JPanel();
        card.setBackground(UITheme.CARD);
        card.setLayout(new BoxLayout(card, BoxLayout.Y_AXIS));
        card.setPreferredSize(new Dimension(480, 640));
        card.setBorder(new CompoundBorder(
                new LineBorder(new Color(226, 232, 240), 1, true),
                new EmptyBorder(28, 34, 28, 34)
        ));

        JLabel lblTitle = new JLabel("Daftar Akun Baru");
        lblTitle.setFont(UITheme.FONT_TITLE);
        lblTitle.setForeground(UITheme.TEXT_DARK);
        lblTitle.setAlignmentX(LEFT_ALIGNMENT);

        JLabel lblSub = new JLabel("Lengkapi data diri Anda sesuai identitas kampus.");
        lblSub.setFont(UITheme.FONT_BODY);
        lblSub.setForeground(UITheme.TEXT_MUTED);
        lblSub.setAlignmentX(LEFT_ALIGNMENT);

        txtIdPengguna = createTextField();
        txtNama = createTextField();

        cmbRole = new JComboBox<>(new String[]{"Mahasiswa", "Dosen"});
        cmbRole.setFont(UITheme.FONT_BODY);
        cmbRole.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        cmbRole.setAlignmentX(LEFT_ALIGNMENT);

        cmbProdi = new JComboBox<>(ProdiPeminjam.values());
        cmbProdi.setFont(UITheme.FONT_BODY);
        cmbProdi.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        cmbProdi.setAlignmentX(LEFT_ALIGNMENT);

        txtPassword = createPasswordField();
        txtKonfirmasi = createPasswordField();

        chkShowPassword = new JCheckBox("Tampilkan password");
        chkShowPassword.setFont(new Font("SansSerif", Font.PLAIN, 12));
        chkShowPassword.setForeground(UITheme.TEXT_MUTED);
        chkShowPassword.setOpaque(false);
        chkShowPassword.setFocusPainted(false);
        chkShowPassword.setAlignmentX(LEFT_ALIGNMENT);
        char defaultEcho = txtPassword.getEchoChar();
        chkShowPassword.addActionListener(e -> {
            char echo = chkShowPassword.isSelected() ? (char) 0 : defaultEcho;
            txtPassword.setEchoChar(echo);
            txtKonfirmasi.setEchoChar(echo);
        });

        btnDaftar = new JButton("Daftar Sekarang");
        btnDaftar.setFont(UITheme.FONT_BOLD);
        btnDaftar.setForeground(Color.WHITE);
        btnDaftar.setBackground(UITheme.PRIMARY);
        btnDaftar.setOpaque(true);
        btnDaftar.setBorderPainted(false);
        btnDaftar.setFocusPainted(false);
        btnDaftar.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btnDaftar.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btnDaftar.setPreferredSize(new Dimension(400, 42));
        btnDaftar.setAlignmentX(LEFT_ALIGNMENT);
        btnDaftar.addActionListener(e -> handleRegister());

        card.add(lblTitle);
        card.add(Box.createVerticalStrut(4));
        card.add(lblSub);
        card.add(Box.createVerticalStrut(18));

        card.add(createFieldLabel("ID Pengguna (NIM / NIDN)"));
        card.add(Box.createVerticalStrut(4));
        card.add(txtIdPengguna);
        card.add(Box.createVerticalStrut(12));

        card.add(createFieldLabel("Nama Lengkap"));
        card.add(Box.createVerticalStrut(4));
        card.add(txtNama);
        card.add(Box.createVerticalStrut(12));

        card.add(createFieldLabel("Status / Role"));
        card.add(Box.createVerticalStrut(4));
        card.add(cmbRole);
        card.add(Box.createVerticalStrut(12));

        card.add(createFieldLabel("Program Studi / Instansi"));
        card.add(Box.createVerticalStrut(4));
        card.add(cmbProdi);
        card.add(Box.createVerticalStrut(12));

        card.add(createFieldLabel("Password (minimal 6 karakter)"));
        card.add(Box.createVerticalStrut(4));
        card.add(txtPassword);
        card.add(Box.createVerticalStrut(12));

        card.add(createFieldLabel("Konfirmasi Password"));
        card.add(Box.createVerticalStrut(4));
        card.add(txtKonfirmasi);
        card.add(Box.createVerticalStrut(8));
        card.add(chkShowPassword);
        card.add(Box.createVerticalStrut(18));
        card.add(btnDaftar);

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(16, 16, 16, 16);
        wrapper.add(card, gbc);

        JScrollPane scroll = new JScrollPane(wrapper);
        scroll.setBorder(null);
        scroll.getVerticalScrollBar().setUnitIncrement(16);
        return scroll;
    }

    private void handleRegister() {
        String idPengguna = txtIdPengguna.getText().trim();
        String nama = txtNama.getText().trim();
        String roleDipilih = (String) cmbRole.getSelectedItem();
        ProdiPeminjam prodi = (ProdiPeminjam) cmbProdi.getSelectedItem();
        String password = new String(txtPassword.getPassword());
        String konfirmasi = new String(txtKonfirmasi.getPassword());

        if (idPengguna.isEmpty() || nama.isEmpty() || password.isEmpty() || konfirmasi.isEmpty()) {
            JOptionPane.showMessageDialog(
                    this,
                    "Semua kolom wajib diisi.",
                    "Validasi Registrasi",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (password.length() < 6) {
            JOptionPane.showMessageDialog(
                    this,
                    "Password minimal harus 6 karakter.",
                    "Validasi Registrasi",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (!password.equals(konfirmasi)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Konfirmasi password tidak cocok.",
                    "Validasi Registrasi",
                    JOptionPane.WARNING_MESSAGE
            );
            return;
        }

        if (userDAO.existsById(idPengguna)) {
            JOptionPane.showMessageDialog(
                    this,
                    "ID Pengguna '" + idPengguna + "' sudah terdaftar. Silakan login.",
                    "ID Sudah Terdaftar",
                    JOptionPane.ERROR_MESSAGE
            );
            return;
        }

        User newUser = "Dosen".equals(roleDipilih)
                ? new Dosen(idPengguna, nama, password, prodi)
                : new Mahasiswa(idPengguna, nama, password, prodi);

        if (userDAO.insert(newUser)) {
            JOptionPane.showMessageDialog(
                    this,
                    "Registrasi berhasil! Silakan login menggunakan akun Anda.",
                    "Berhasil",
                    JOptionPane.INFORMATION_MESSAGE
            );
            openLogin();
        } else {
            JOptionPane.showMessageDialog(
                    this,
                    "Gagal menyimpan akun ke database. Periksa koneksi PostgreSQL Anda.",
                    "Registrasi Gagal",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }

    private void openLogin() {
        new LoginFrame().setVisible(true);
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
        tf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        tf.setAlignmentX(LEFT_ALIGNMENT);
        tf.setBorder(new CompoundBorder(
                new LineBorder(new Color(203, 213, 225), 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));
        return tf;
    }

    private JPasswordField createPasswordField() {
        JPasswordField pf = new JPasswordField();
        pf.setFont(UITheme.FONT_BODY);
        pf.setMaximumSize(new Dimension(Integer.MAX_VALUE, 36));
        pf.setAlignmentX(LEFT_ALIGNMENT);
        pf.setBorder(new CompoundBorder(
                new LineBorder(new Color(203, 213, 225), 1, true),
                new EmptyBorder(5, 10, 5, 10)
        ));
        return pf;
    }
}