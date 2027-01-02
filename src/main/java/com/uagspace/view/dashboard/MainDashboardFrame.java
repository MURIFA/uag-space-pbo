/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.uagspace.view.dashboard;

import com.uagspace.config.Session;
import com.uagspace.model.User;
import com.uagspace.util.UITheme;
import com.uagspace.view.auth.LoginFrame;
import com.uagspace.view.auth.ProfilDialog;
import com.uagspace.view.peminjaman.CekKetersediaanPanel;
import com.uagspace.view.peminjaman.PersetujuanPeminjamanPanel;
import com.uagspace.view.peminjaman.RiwayatPeminjamanPanel;
import com.uagspace.view.ruangan.DaftarRuanganPanel;
import com.uagspace.view.ruangan.ManajemenRuanganPanel;
import java.awt.BorderLayout;
import java.awt.CardLayout;
import java.awt.Color;
import java.awt.Cursor;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.awt.Font;
import java.lang.reflect.Method;
import java.util.LinkedHashMap;
import java.util.Map;
import javax.swing.BorderFactory;
import javax.swing.Box;
import javax.swing.BoxLayout;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JSeparator;
import javax.swing.SwingConstants;
import javax.swing.border.EmptyBorder;

/**
 *
 * @author USER
 */
public class MainDashboardFrame extends JFrame {

    private static final String CARD_DAFTAR_RUANGAN = "DAFTAR_RUANGAN";
    private static final String CARD_CEK_KETERSEDIAAN = "CEK_KETERSEDIAAN";
    private static final String CARD_RIWAYAT = "RIWAYAT";
    private static final String CARD_PERSETUJUAN = "PERSETUJUAN";
    private static final String CARD_MANAJEMEN_RUANGAN = "MANAJEMEN_RUANGAN";

    private final CardLayout cardLayout = new CardLayout();
    private final JPanel contentPanel = new JPanel(cardLayout);
    private final Map<String, JPanel> panelMap = new LinkedHashMap<>();
    private final Map<String, JButton> navButtonMap = new LinkedHashMap<>();

    public MainDashboardFrame() {
        setTitle("UAG SPACE — Campus Room Reservation System");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setSize(1280, 720);
        setMinimumSize(new Dimension(1024, 620));
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        initContentPanels();
        add(createHeader(), BorderLayout.NORTH);
        add(createSidebar(), BorderLayout.WEST);
        add(contentPanel, BorderLayout.CENTER);

        showPage(CARD_DAFTAR_RUANGAN);
    }

    private void initContentPanels() {
        contentPanel.setBackground(UITheme.BACKGROUND);

        registerPanel(CARD_DAFTAR_RUANGAN, new DaftarRuanganPanel());
        registerPanel(CARD_CEK_KETERSEDIAAN, new CekKetersediaanPanel());
        registerPanel(CARD_RIWAYAT, new RiwayatPeminjamanPanel());

        if (Session.isAdmin()) {
            registerPanel(CARD_PERSETUJUAN, new PersetujuanPeminjamanPanel());
            registerPanel(CARD_MANAJEMEN_RUANGAN, new ManajemenRuanganPanel());
        }
    }

    private void registerPanel(String key, JPanel panel) {
        panelMap.put(key, panel);
        contentPanel.add(panel, key);
    }

    private JPanel createHeader() {
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(UITheme.PRIMARY);
        header.setPreferredSize(new Dimension(0, 62));
        header.setBorder(new EmptyBorder(10, 22, 10, 22));

        JPanel brandPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 6));
        brandPanel.setOpaque(false);

        JLabel lblBrand = new JLabel("UAG SPACE");
        lblBrand.setFont(UITheme.FONT_TITLE);
        lblBrand.setForeground(Color.WHITE);

        JLabel lblSub = new JLabel("|  Campus Room Reservation");
        lblSub.setFont(UITheme.FONT_BODY);
        lblSub.setForeground(new Color(203, 213, 225));

        brandPanel.add(lblBrand);
        brandPanel.add(lblSub);

        User user = Session.getUser();
        String userText;
        if (user != null) {
            String prodiText = (user.getProdi() != null) ? " - " + user.getProdi() : "";
            userText = user.getNama() + " (" + user.getLabelRole() + prodiText + ")";
        } else {
            userText = "Mode Preview (Guest)";
        }

        JLabel lblUser = new JLabel(userText);
        lblUser.setFont(UITheme.FONT_BODY);
        lblUser.setForeground(Color.WHITE);

        JButton btnProfil = createHeaderButton("Profil", UITheme.ACCENT);
        btnProfil.addActionListener(e -> new ProfilDialog(this).setVisible(true));

        JButton btnLogout = createHeaderButton("Logout", UITheme.STATUS_TERBOOKING);
        btnLogout.addActionListener(e -> handleLogout());

        JPanel rightPanel = new JPanel(new FlowLayout(FlowLayout.RIGHT, 10, 5));
        rightPanel.setOpaque(false);
        rightPanel.add(lblUser);
        rightPanel.add(Box.createHorizontalStrut(6));
        rightPanel.add(btnProfil);
        rightPanel.add(btnLogout);

        header.add(brandPanel, BorderLayout.WEST);
        header.add(rightPanel, BorderLayout.EAST);
        return header;
    }

    private JPanel createSidebar() {
        JPanel sidebar = new JPanel();
        sidebar.setPreferredSize(new Dimension(245, 0));
        sidebar.setBackground(UITheme.CARD);
        sidebar.setLayout(new BoxLayout(sidebar, BoxLayout.Y_AXIS));
        sidebar.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createMatteBorder(0, 0, 0, 1, new Color(226, 232, 240)),
                new EmptyBorder(20, 14, 20, 14)
        ));

        sidebar.add(createSectionLabel("MENU UTAMA"));
        sidebar.add(Box.createVerticalStrut(8));
        sidebar.add(createNavButton("Daftar Ruangan", CARD_DAFTAR_RUANGAN));
        sidebar.add(Box.createVerticalStrut(6));
        sidebar.add(createNavButton("Cek Ketersediaan", CARD_CEK_KETERSEDIAAN));
        sidebar.add(Box.createVerticalStrut(6));
        sidebar.add(createNavButton("Riwayat Peminjaman", CARD_RIWAYAT));

        if (Session.isAdmin()) {
            sidebar.add(Box.createVerticalStrut(18));
            JSeparator sep = new JSeparator();
            sep.setMaximumSize(new Dimension(Integer.MAX_VALUE, 1));
            sidebar.add(sep);
            sidebar.add(Box.createVerticalStrut(16));

            sidebar.add(createSectionLabel("MENU ADMIN"));
            sidebar.add(Box.createVerticalStrut(8));
            sidebar.add(createNavButton("Persetujuan Pinjam", CARD_PERSETUJUAN));
            sidebar.add(Box.createVerticalStrut(6));
            sidebar.add(createNavButton("Manajemen Ruangan", CARD_MANAJEMEN_RUANGAN));
        }

        sidebar.add(Box.createVerticalGlue());
        return sidebar;
    }

    private JLabel createSectionLabel(String text) {
        JLabel lbl = new JLabel(text);
        lbl.setFont(new Font("SansSerif", Font.BOLD, 11));
        lbl.setForeground(UITheme.TEXT_MUTED);
        lbl.setBorder(new EmptyBorder(0, 10, 0, 0));
        lbl.setAlignmentX(LEFT_ALIGNMENT);
        return lbl;
    }

    private JButton createNavButton(String text, String cardKey) {
        JButton btn = new JButton(text);
        btn.setFont(UITheme.FONT_BOLD);
        btn.setHorizontalAlignment(SwingConstants.LEFT);
        btn.setBorder(new EmptyBorder(10, 14, 10, 14));
        btn.setMaximumSize(new Dimension(Integer.MAX_VALUE, 42));
        btn.setPreferredSize(new Dimension(210, 42));
        btn.setAlignmentX(LEFT_ALIGNMENT);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.addActionListener(e -> showPage(cardKey));

        navButtonMap.put(cardKey, btn);
        return btn;
    }

    private JButton createHeaderButton(String text, Color bg) {
        JButton btn = new JButton(text);
        btn.setFont(UITheme.FONT_BOLD);
        btn.setForeground(Color.WHITE);
        btn.setBackground(bg);
        btn.setOpaque(true);
        btn.setBorderPainted(false);
        btn.setFocusPainted(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(88, 32));
        return btn;
    }

    public void showPage(String cardKey) {
        if (!panelMap.containsKey(cardKey)) {
            return;
        }
        cardLayout.show(contentPanel, cardKey);
        updateActiveNavStyle(cardKey);
        tryRefreshPanel(panelMap.get(cardKey));
    }

    private void updateActiveNavStyle(String activeKey) {
        for (Map.Entry<String, JButton> entry : navButtonMap.entrySet()) {
            JButton btn = entry.getValue();
            boolean isActive = entry.getKey().equals(activeKey);
            btn.setBackground(isActive ? UITheme.PRIMARY : UITheme.CARD);
            btn.setForeground(isActive ? Color.WHITE : UITheme.TEXT_DARK);
        }
    }

    private void tryRefreshPanel(JPanel panel) {
        if (panel == null) {
            return;
        }
        try {
            Method refreshMethod = panel.getClass().getMethod("refreshData");
            refreshMethod.invoke(panel);
        } catch (NoSuchMethodException ignored) {
            // Panel belum mendefinisikan refreshData(); aman dilewati
        } catch (Exception ex) {
            ex.printStackTrace();
        }
    }

    private void handleLogout() {
        int confirm = JOptionPane.showConfirmDialog(
                this,
                "Yakin ingin keluar dari akun ini?",
                "Konfirmasi Logout",
                JOptionPane.YES_NO_OPTION
        );
        if (confirm == JOptionPane.YES_OPTION) {
            Session.clear();
            new LoginFrame().setVisible(true);
            dispose();
        }
    }
}