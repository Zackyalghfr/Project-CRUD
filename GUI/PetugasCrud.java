package CRUD.GUI;

import CRUD.DB.PetugasDB;
import CRUD.Model.Petugas;
import java.awt.*;
import java.awt.event.*;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.*;

public class PetugasCrud extends JFrame {

    private PetugasDB db = new PetugasDB();

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtNikPetugas, txtNamaPetugas, txtNomorHp;
    private JTextField txtUsername, txtPassword;
    private JButton btnTambah, btnUpdate, btnHapus, btnBersihkan, btnCari;
    private JTextField txtCari;
    private JLabel statusLabel;

    static Icon makeIcon(String type) {
        return new Icon() {
            public int getIconWidth()  { return 14; }
            public int getIconHeight() { return 14; }
            public void paintIcon(Component c, Graphics g, int x, int y) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(1.8f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                switch (type) {
                    case "add":
                        g2.drawLine(x + 7, y + 2, x + 7, y + 12);
                        g2.drawLine(x + 2, y + 7, x + 12, y + 7);
                        break;
                    case "edit":
                        g2.drawLine(x + 2, y + 12, x + 5, y + 9);
                        g2.drawLine(x + 5, y + 9, x + 11, y + 3);
                        g2.drawLine(x + 9, y + 3, x + 11, y + 5);
                        break;
                    case "delete":
                        g2.drawLine(x + 3, y + 3, x + 11, y + 11);
                        g2.drawLine(x + 11, y + 3, x + 3, y + 11);
                        break;
                    case "clear":
                        g2.drawOval(x + 2, y + 2, 10, 10);
                        g2.drawLine(x + 7, y + 5, x + 7, y + 8);
                        break;
                    case "search":
                        g2.drawOval(x + 1, y + 1, 9, 9);
                        g2.drawLine(x + 9, y + 9, x + 13, y + 13);
                        break;
                }
                g2.dispose();
            }
        };
    }

    public PetugasCrud() {
        setTitle("Manajemen Data Petugas");
        setSize(1100, 660);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));

        // ===== WARNA (sama seperti BukuCrud & CopyCrud) =====
        Color headerBg    = new Color(35, 41, 82);
        Color formBg      = new Color(92, 107, 192);
        Color fieldBg     = new Color(110, 125, 210);
        Color bodyBg      = new Color(245, 247, 250);
        Color white       = Color.WHITE;
        Color btnBlue     = new Color(33, 90, 168);
        Color btnYellow   = new Color(230, 160, 20);
        Color btnRed      = new Color(210, 40, 40);
        Color btnGray     = new Color(150, 160, 175);
        Color borderColor = new Color(210, 215, 225);
        Color labelColor  = Color.WHITE;
        Color slate       = new Color(100, 110, 130);

        getContentPane().setBackground(bodyBg);

        // ===== HEADER =====
        JPanel header = new JPanel(new BorderLayout());
        header.setBackground(headerBg);
        header.setBorder(BorderFactory.createEmptyBorder(12, 20, 12, 20));

        JPanel headerLeft = new JPanel(new FlowLayout(FlowLayout.LEFT, 10, 0));
        headerLeft.setOpaque(false);

        JPanel iconPanel = new JPanel() {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g;
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                g2.setStroke(new BasicStroke(2f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
                g2.drawOval(10, 3, 14, 14);
                g2.drawArc(4, 18, 26, 16, 0, 180);
            }
            public Dimension getPreferredSize() { return new Dimension(36, 36); }
        };
        iconPanel.setOpaque(false);

        JLabel titleLbl = new JLabel("Manajemen Data Petugas");
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 18));
        titleLbl.setForeground(Color.WHITE);

        headerLeft.add(iconPanel);
        headerLeft.add(titleLbl);

        JLabel subLbl = new JLabel();
        subLbl.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        subLbl.setForeground(new Color(147, 197, 253));

        header.add(headerLeft, BorderLayout.WEST);
        header.add(subLbl, BorderLayout.EAST);
        add(header, BorderLayout.NORTH);

        // ===== BODY =====
        JPanel body = new JPanel(new GridLayout(1, 2, 1, 0));
        body.setBackground(new Color(200, 205, 215));
        body.setBorder(BorderFactory.createEmptyBorder(0, 0, 0, 0));

        // ===== LEFT PANEL =====
        JPanel leftPanel = new JPanel(new BorderLayout());
        leftPanel.setBackground(bodyBg);
        leftPanel.setBorder(BorderFactory.createEmptyBorder(20, 20, 15, 20));

        // Form Card — rounded corner, background biru-ungu
        JPanel formCard = new JPanel(new GridBagLayout()) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(formBg);
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 16, 16);
                g2.setColor(new Color(70, 85, 170));
                g2.setStroke(new BasicStroke(1f));
                g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, 16, 16);
                g2.dispose();
            }
        };
        formCard.setOpaque(false);
        formCard.setBorder(BorderFactory.createEmptyBorder(20, 20, 20, 20));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(7, 5, 7, 5);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        String[] lbls = {"NIK Petugas", "Nama Petugas", "Nomor HP", "Username", "Password"};
        txtNikPetugas  = createTextField(fieldBg);
        txtNamaPetugas = createTextField(fieldBg);
        txtNomorHp     = createTextField(fieldBg);
        txtUsername    = createTextField(fieldBg);
        txtPassword    = createTextField(fieldBg);
        JTextField[] flds = {txtNikPetugas, txtNamaPetugas, txtNomorHp, txtUsername, txtPassword};

        for (int i = 0; i < lbls.length; i++) {
            gbc.gridx = 0; gbc.gridy = i; gbc.weightx = 0;
            JLabel l = new JLabel(lbls[i]);
            l.setFont(new Font("Segoe UI", Font.PLAIN, 13));
            l.setForeground(labelColor);
            l.setPreferredSize(new Dimension(110, 28));
            formCard.add(l, gbc);

            gbc.gridx = 1; gbc.weightx = 1.0;
            formCard.add(flds[i], gbc);
        }

        // Wrapper agar form tidak terlalu lebar
        JPanel formWrapper = new JPanel(new BorderLayout());
        formWrapper.setBackground(bodyBg);
        formWrapper.setBorder(BorderFactory.createEmptyBorder(10, 30, 10, 30));
        formWrapper.add(formCard, BorderLayout.CENTER);

        // Panel Tombol
        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.LEFT, 8, 12));
        btnPanel.setBackground(bodyBg);

        btnTambah    = createButton("  Tambah", makeIcon("add"),    btnBlue);
        btnUpdate    = createButton("  Update", makeIcon("edit"),   btnYellow);
        btnHapus     = createButton("  Hapus",  makeIcon("delete"), btnRed);
        btnBersihkan = createButton("  Reset",  makeIcon("clear"),  btnGray);

        btnPanel.add(btnTambah);
        btnPanel.add(btnUpdate);
        btnPanel.add(btnHapus);
        btnPanel.add(btnBersihkan);

        leftPanel.add(formWrapper, BorderLayout.CENTER);
        leftPanel.add(btnPanel, BorderLayout.SOUTH);

        // ===== RIGHT PANEL =====
        JPanel rightPanel = new JPanel(new BorderLayout());
        rightPanel.setBackground(bodyBg);
        rightPanel.setBorder(BorderFactory.createEmptyBorder(20, 15, 15, 20));

        // Search bar
        JPanel searchPanel = new JPanel(new BorderLayout(8, 0));
        searchPanel.setBackground(bodyBg);
        searchPanel.setBorder(BorderFactory.createEmptyBorder(0, 0, 12, 0));

        txtCari = new JTextField();
        txtCari.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        txtCari.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor),
                BorderFactory.createEmptyBorder(5, 10, 5, 10)
        ));
        txtCari.setPreferredSize(new Dimension(0, 36));
        txtCari.putClientProperty("placeholder", "Cari nama / NIK / HP...");

        btnCari = createButton("  Cari", makeIcon("search"), btnBlue);
        btnCari.setPreferredSize(new Dimension(90, 36));

        searchPanel.add(txtCari, BorderLayout.CENTER);
        searchPanel.add(btnCari, BorderLayout.EAST);

        // Tabel
        String[] cols = {"NIK Petugas", "Nama Petugas", "Nomor HP", "Username", "Password"};
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) { return false; }
        };
        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(30);
        table.setShowGrid(true);
        table.setGridColor(new Color(230, 233, 238));
        table.setSelectionBackground(new Color(210, 225, 255));
        table.setSelectionForeground(new Color(26, 60, 110));
        table.setIntercellSpacing(new Dimension(1, 1));

        table.getColumnModel().getColumn(0).setPreferredWidth(140);
        table.getColumnModel().getColumn(1).setPreferredWidth(170);
        table.getColumnModel().getColumn(2).setPreferredWidth(110);
        table.getColumnModel().getColumn(3).setPreferredWidth(120);
        table.getColumnModel().getColumn(4).setPreferredWidth(110);
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        JTableHeader th = table.getTableHeader();
        th.setFont(new Font("Segoe UI", Font.BOLD, 12));
        th.setReorderingAllowed(false);
        th.setDefaultRenderer(new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                JLabel lbl = (JLabel) super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                lbl.setBackground(headerBg);
                lbl.setForeground(Color.WHITE);
                lbl.setFont(new Font("Segoe UI", Font.BOLD, 12));
                lbl.setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                lbl.setOpaque(true);
                return lbl;
            }
        });

        table.setDefaultRenderer(Object.class, new DefaultTableCellRenderer() {
            public Component getTableCellRendererComponent(JTable t, Object v,
                    boolean sel, boolean foc, int row, int col) {
                Component c = super.getTableCellRendererComponent(t, v, sel, foc, row, col);
                if (!sel) {
                    c.setBackground(row % 2 == 0 ? white : new Color(248, 250, 253));
                }
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return c;
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createLineBorder(borderColor));
        scroll.getViewport().setBackground(white);

        rightPanel.add(searchPanel, BorderLayout.NORTH);
        rightPanel.add(scroll, BorderLayout.CENTER);

        body.add(leftPanel);
        body.add(rightPanel);
        add(body, BorderLayout.CENTER);

        // ===== STATUS BAR =====
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 15, 5));
        statusBar.setBackground(new Color(230, 233, 240));
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, borderColor));
        statusLabel = new JLabel("Memuat data...");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        statusLabel.setForeground(slate);
        statusBar.add(statusLabel);
        add(statusBar, BorderLayout.SOUTH);

        // ===== EVENT HANDLERS =====
        btnTambah.addActionListener(e    -> tambah());
        btnUpdate.addActionListener(e    -> update());
        btnHapus.addActionListener(e     -> hapus());
        btnBersihkan.addActionListener(e -> bersihkan());
        btnCari.addActionListener(e      -> cari());
        txtCari.addActionListener(e      -> cari());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) { isiForm(); }
        });

        loadData();
    }

    // Helper: text field rounded
    private JTextField createTextField(Color bgColor) {
        return new RoundedTextField(bgColor, 8);
    }

    // Helper: tombol rounded
    private JButton createButton(String text, Icon icon, Color color) {
        JButton btn = new JButton(text, icon) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
                g2.dispose();
            }
            protected void paintBorder(Graphics g) {}
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(110, 38));
        btn.setIconTextGap(5);
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) { btn.setBackground(color.darker()); btn.repaint(); }
            public void mouseExited(MouseEvent e)  { btn.setBackground(color); btn.repaint(); }
        });
        return btn;
    }

    // ===== LOGIC METHODS =====
    private void loadData() {
        tableModel.setRowCount(0);
        ArrayList<Petugas> list = db.getAll();
        for (Petugas p : list) {
            tableModel.addRow(new Object[]{
                p.getNikPetugas(), p.getNamaPetugas(), p.getNomorHp(),
                p.getUsername(), p.getPassword()
            });
        }
        statusLabel.setText("Total data: " + tableModel.getRowCount() + " petugas");
    }

    private void isiForm() {
        int row = table.getSelectedRow();
        if (row < 0) return;
        txtNikPetugas.setText(tableModel.getValueAt(row, 0).toString());
        txtNamaPetugas.setText(tableModel.getValueAt(row, 1).toString());
        txtNomorHp.setText(tableModel.getValueAt(row, 2).toString());
        txtUsername.setText(tableModel.getValueAt(row, 3).toString());
        txtPassword.setText(tableModel.getValueAt(row, 4).toString());
        txtNikPetugas.setEditable(false);
    }

    private void tambah() {
        if (txtNikPetugas.getText().isEmpty() || txtNamaPetugas.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Silahkan lengkapi data terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (txtNomorHp.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nomor HP wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Long.parseLong(txtNikPetugas.getText());
            Long.parseLong(txtNomorHp.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "NIK dan Nomor HP harus berupa angka!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

         ArrayList<Petugas> semuaData = db.getAll();
        for (Petugas existing : semuaData) {
            if (existing.getNikPetugas().equals(txtNikPetugas.getText())) {
                JOptionPane.showMessageDialog(this,
                        "NIK Petugas '" + txtNikPetugas.getText() + "' sudah digunakan oleh: " + existing.getNamaPetugas() + "!\nGunakan NIK yang berbeda.",
                        "NIK Duplikat", JOptionPane.WARNING_MESSAGE);
                txtNikPetugas.requestFocus();
                txtNikPetugas.selectAll();
                return;
            }
        }


        ArrayList<Petugas> noHp = db.getAll();
        for (Petugas existing : noHp) {
            if (existing.getNomorHp().equals(txtNomorHp.getText())) {
                JOptionPane.showMessageDialog(this,
                        "Nomor HP '" + txtNomorHp.getText() + "' sudah digunakan oleh: " + existing.getNamaPetugas() + "!\nGunakan Nomor HP yang berbeda.",
                        "NIK Duplikat", JOptionPane.WARNING_MESSAGE);
                txtNikPetugas.requestFocus();
                txtNikPetugas.selectAll();
                return;
            }
        }

        Petugas p = new Petugas(txtNikPetugas.getText(), txtNamaPetugas.getText(),
                txtUsername.getText(), txtPassword.getText(), txtNomorHp.getText());
        if (db.tambah(p)) {
            JOptionPane.showMessageDialog(this, "Data berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadData(); bersihkan();
        }
    }

    private void update() {
        if (txtNikPetugas.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int row = table.getSelectedRow();
        boolean noChange =
                tableModel.getValueAt(row, 1).toString().equals(txtNamaPetugas.getText()) &&
                tableModel.getValueAt(row, 2).toString().equals(txtNomorHp.getText()) &&
                tableModel.getValueAt(row, 3).toString().equals(txtUsername.getText()) &&
                tableModel.getValueAt(row, 4).toString().equals(txtPassword.getText());
        if (noChange) {
            JOptionPane.showMessageDialog(this, "Tidak ada data yang diubah!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Long.parseLong(txtNikPetugas.getText());
            Long.parseLong(txtNomorHp.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "NIK dan Nomor HP harus berupa angka!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Petugas p = new Petugas(txtNikPetugas.getText(), txtNamaPetugas.getText(),
                txtUsername.getText(), txtPassword.getText(), txtNomorHp.getText());
        if (db.update(p)) {
            JOptionPane.showMessageDialog(this, "Data berhasil diupdate!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadData(); bersihkan();
        }
    }

    private void hapus() {
        if (txtNikPetugas.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this,
                "Yakin hapus petugas: " + txtNamaPetugas.getText() + "?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (ok != JOptionPane.YES_OPTION) return;
        if (db.hapus(txtNikPetugas.getText())) {
            JOptionPane.showMessageDialog(this, "Data berhasil dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadData(); bersihkan();
        }
    }

    private void cari() {
        String keyword = txtCari.getText().trim();
        if (keyword.isEmpty()) { loadData(); return; }
        if (keyword.length() < 2) {
            JOptionPane.showMessageDialog(this, "Keyword minimal 2 karakter!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        tableModel.setRowCount(0);
        ArrayList<Petugas> hasil = db.cari(keyword);
        if (hasil.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data '" + keyword + "' tidak ditemukan!", "Info", JOptionPane.INFORMATION_MESSAGE);
            loadData(); return;
        }
        for (Petugas p : hasil) {
            tableModel.addRow(new Object[]{
                p.getNikPetugas(), p.getNamaPetugas(), p.getNomorHp(),
                p.getUsername(), p.getPassword()
            });
        }
        statusLabel.setText("Hasil pencarian: " + tableModel.getRowCount() + " data");
    }

    private void bersihkan() {
        txtNikPetugas.setText(""); txtNikPetugas.setEditable(true);
        txtNamaPetugas.setText(""); txtNomorHp.setText("");
        txtUsername.setText(""); txtPassword.setText("");
        txtCari.setText("");
        table.clearSelection();
        loadData();
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); } catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new PetugasCrud().setVisible(true));
    }

    // ===== ROUNDED TEXT FIELD =====
    static class RoundedTextField extends JTextField {
        private Color bgColor;
        private int radius;

        public RoundedTextField(Color bgColor, int radius) {
            this.bgColor = bgColor;
            this.radius  = radius;
            setOpaque(false);
            setForeground(Color.WHITE);
            setCaretColor(Color.WHITE);
            setFont(new Font("Segoe UI", Font.PLAIN, 13));
            setBorder(BorderFactory.createEmptyBorder(5, 10, 5, 10));
            setPreferredSize(new Dimension(200, 32));
        }

        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(bgColor);
            g2.fillRoundRect(0, 0, getWidth(), getHeight(), radius, radius);
            g2.dispose();
            super.paintComponent(g);
        }

        protected void paintBorder(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(140, 155, 220));
            g2.setStroke(new BasicStroke(1f));
            g2.drawRoundRect(0, 0, getWidth() - 1, getHeight() - 1, radius, radius);
            g2.dispose();
        }
    }
}