package CRUD.GUI;

import CRUD.DB.TransaksiDB;
import CRUD.Model.Transaksi;
import java.awt.*;
import java.awt.event.*;
import java.sql.Date;
import java.util.ArrayList;
import javax.swing.*;
import javax.swing.table.*;

public class TransaksiCrud extends JFrame {

    private TransaksiDB db = new TransaksiDB();
    private int selectedId = -1;

    private JTable table;
    private DefaultTableModel tableModel;
    private JTextField txtIdAnggota, txtNamaAnggota, txtAngkatan, txtFakultas;
    private JTextField txtDepartemen, txtStrata, txtProgramStudi, txtSeleksiMasuk;
    private JTextField txtKodeEksemplar, txtJudul, txtNamaPengarang, txtPenerbit;
    private JTextField txtTempatTerbit, txtTglPinjam, txtTglHarusKembali, txtTglKembali;
    private JTextField txtNikPetugas, txtNamaPetugas;
    private JButton btnTambah, btnUpdate, btnHapus, btnBersihkan, btnCari;
    private JTextField txtCari;
    private JLabel statusLabel;

    static Icon makeIcon(String type) {
        return new Icon() {
            public int getIconWidth() {
                return 14;
            }

            public int getIconHeight() {
                return 14;
            }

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

    public TransaksiCrud() {
        setTitle("Manajemen Transaksi Peminjaman");
        setSize(1200, 680);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(0, 0));

        // ===== WARNA =====
        Color headerBg = new Color(35, 41, 82);
        Color formBg = new Color(92, 107, 192);
        Color fieldBg = new Color(110, 125, 210);
        Color bodyBg = new Color(245, 247, 250);
        Color white = Color.WHITE;
        Color btnBlue = new Color(33, 90, 168);
        Color btnYellow = new Color(230, 160, 20);
        Color btnRed = new Color(210, 40, 40);
        Color btnGray = new Color(150, 160, 175);
        Color borderColor = new Color(210, 215, 225);
        Color labelColor = Color.WHITE;
        Color slate = new Color(100, 110, 130);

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
                g2.drawRoundRect(4, 3, 28, 30, 3, 3);
                g2.drawLine(9, 3, 9, 33);
                g2.drawLine(12, 10, 28, 10);
                g2.drawLine(12, 15, 28, 15);
                g2.drawLine(12, 20, 22, 20);
                g2.drawLine(20, 25, 30, 25);
                g2.drawLine(25, 20, 25, 30);
            }

            public Dimension getPreferredSize() {
                return new Dimension(36, 36);
            }
        };
        iconPanel.setOpaque(false);

        JLabel titleLbl = new JLabel("Manajemen Transaksi Peminjaman");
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

        // ===== FORM CARD — rounded, biru-ungu =====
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
        formCard.setBorder(BorderFactory.createEmptyBorder(14, 16, 14, 16));

        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(4, 6, 4, 6);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Inisialisasi semua field
        txtIdAnggota = styledField(fieldBg);
        txtNamaAnggota = styledField(fieldBg);
        txtAngkatan = styledField(fieldBg);
        txtFakultas = styledField(fieldBg);
        txtDepartemen = styledField(fieldBg);
        txtStrata = styledField(fieldBg);
        txtProgramStudi = styledField(fieldBg);
        txtSeleksiMasuk = styledField(fieldBg);
        txtKodeEksemplar = styledField(fieldBg);
        txtJudul = styledField(fieldBg);
        txtNamaPengarang = styledField(fieldBg);
        txtPenerbit = styledField(fieldBg);
        txtTempatTerbit = styledField(fieldBg);
        txtTglPinjam = styledField(fieldBg);
        txtTglHarusKembali = styledField(fieldBg);
        txtTglKembali = styledField(fieldBg);
        txtNikPetugas = styledField(fieldBg);
        txtNamaPetugas = styledField(fieldBg);

        // Lebar label sedikit dikurangi agar form lebih sempit
        int labelWidth = 110; // sebelumnya 120
        String[] lbls1 = {"ID Anggota", "Nama Anggota", "Angkatan", "Fakultas",
            "Departemen", "Strata", "Program Studi", "Seleksi Masuk", "Kode Eksemplar"};
        JTextField[] flds1 = {txtIdAnggota, txtNamaAnggota, txtAngkatan, txtFakultas,
            txtDepartemen, txtStrata, txtProgramStudi, txtSeleksiMasuk, txtKodeEksemplar};

        String[] lbls2 = {"Judul", "Nama Pengarang", "Penerbit", "Tempat Terbit",
            "Tgl Pinjam", "Tgl Harus Kembali", "Tgl Kembali", "NIK Petugas", "Nama Petugas"};
        JTextField[] flds2 = {txtJudul, txtNamaPengarang, txtPenerbit, txtTempatTerbit,
            txtTglPinjam, txtTglHarusKembali, txtTglKembali, txtNikPetugas, txtNamaPetugas};

        for (int i = 0; i < lbls1.length; i++) {
            gbc.gridx = 0;
            gbc.gridy = i;
            gbc.weightx = 0;
            JLabel l1 = new JLabel(lbls1[i]);
            l1.setFont(new Font("Segoe UI", Font.BOLD, 11));
            l1.setForeground(labelColor);
            l1.setPreferredSize(new Dimension(labelWidth, 26));
            formCard.add(l1, gbc);

            gbc.gridx = 1;
            gbc.weightx = 1.0;
            formCard.add(flds1[i], gbc);

            gbc.gridx = 2;
            gbc.weightx = 0;
            JLabel l2 = new JLabel(lbls2[i]);
            l2.setFont(new Font("Segoe UI", Font.BOLD, 11));
            l2.setForeground(labelColor);
            l2.setPreferredSize(new Dimension(labelWidth, 26));
            formCard.add(l2, gbc);

            gbc.gridx = 3;
            gbc.weightx = 1.0;
            formCard.add(flds2[i], gbc);
        }

        // Hint format tanggal
        JLabel hintTgl = new JLabel("* Format tanggal: YYYY-MM-DD");
        hintTgl.setFont(new Font("Segoe UI", Font.ITALIC, 10));
        hintTgl.setForeground(new Color(200, 210, 240));
        gbc.gridx = 0;
        gbc.gridy = lbls1.length;
        gbc.gridwidth = 4;
        gbc.weightx = 1.0;
        formCard.add(hintTgl, gbc);
        gbc.gridwidth = 1;

        // ===== BUTTONS =====
        JPanel btnRow = new JPanel(new FlowLayout(FlowLayout.CENTER, 8, 10));
        btnRow.setBackground(bodyBg);

        btnTambah = styledBtn("  Tambah", makeIcon("add"), btnBlue);
        btnUpdate = styledBtn("  Update", makeIcon("edit"), btnYellow);
        btnHapus = styledBtn("  Hapus", makeIcon("delete"), btnRed);
        btnBersihkan = styledBtn("  Reset", makeIcon("clear"), btnGray);

        btnRow.add(btnTambah);
        btnRow.add(btnUpdate);
        btnRow.add(btnHapus);
        btnRow.add(btnBersihkan);

        // Wrapper form agar ada padding & tidak terlalu lebar
        JPanel formWrapper = new JPanel(new BorderLayout());
        formWrapper.setBackground(bodyBg);
        formWrapper.setBorder(BorderFactory.createEmptyBorder(12, 12, 6, 20)); // kurangi padding kanan
        formWrapper.add(formCard, BorderLayout.CENTER);

        JPanel leftPane = new JPanel(new BorderLayout());
        leftPane.setBackground(bodyBg);
        leftPane.add(formWrapper, BorderLayout.CENTER);
        leftPane.add(btnRow, BorderLayout.SOUTH);
        // LEBAR FORM DIKURANGI: dari 580 menjadi 520
        leftPane.setPreferredSize(new Dimension(520, 0));

        // ===== TABLE =====
        String[] cols = {
            "ID",
            "ID Anggota",
            "Nama Anggota",
            "Angkatan",
            "Fakultas",
            "Departemen",
            "Strata",
            "Program Studi",
            "Seleksi Masuk",
            "Kode Eksemplar",
            "Judul",
            "Nama Pengarang",
            "Penerbit",
            "Tempat Terbit",
            "Tgl Pinjam",
            "Tgl Harus Kembali",
            "Tgl Kembali",
            "NIK Petugas",
            "Nama Petugas"
        };
        tableModel = new DefaultTableModel(cols, 0) {
            public boolean isCellEditable(int r, int c) {
                return false;
            }
        };
        table = new JTable(tableModel);
        table.setFont(new Font("Segoe UI", Font.PLAIN, 12));
        table.setRowHeight(30);
        table.setShowGrid(true);
        table.setGridColor(new Color(226, 232, 240));
        table.setSelectionBackground(new Color(219, 234, 254));
        table.setSelectionForeground(new Color(30, 64, 175));
        table.setAutoResizeMode(JTable.AUTO_RESIZE_OFF);

        int[] widths = {
            50, 100, 150, 80, 120,
            120, 80, 150, 120,
            120, 180, 150, 120,
            120, 100, 120, 100,
            100, 120
        };
        for (int i = 0; i < widths.length; i++) {
            table.getColumnModel().getColumn(i).setPreferredWidth(widths[i]);
        }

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
                    c.setBackground(row % 2 == 0 ? white : new Color(248, 250, 252));
                }
                setBorder(BorderFactory.createEmptyBorder(0, 8, 0, 8));
                return c;
            }
        });

        JScrollPane scroll = new JScrollPane(table);
        scroll.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createEmptyBorder(12, 6, 12, 12),
                BorderFactory.createLineBorder(borderColor)
        ));
        scroll.getViewport().setBackground(white);

        // Search bar
        JPanel searchRow = new JPanel(new FlowLayout(FlowLayout.LEFT, 6, 8));
        searchRow.setBackground(bodyBg);
        JLabel lCari = new JLabel("Cari:");
        lCari.setFont(new Font("Segoe UI", Font.BOLD, 12));
        lCari.setForeground(slate);
        txtCari = new JTextField();
        txtCari.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        txtCari.setBorder(BorderFactory.createCompoundBorder(
                BorderFactory.createLineBorder(borderColor),
                BorderFactory.createEmptyBorder(4, 8, 4, 8)
        ));
        txtCari.setPreferredSize(new Dimension(220, 32));
        btnCari = styledBtn("  Cari", makeIcon("search"), btnBlue);
        btnCari.setPreferredSize(new Dimension(90, 32));
        searchRow.add(lCari);
        searchRow.add(txtCari);
        searchRow.add(btnCari);

        JPanel rightPane = new JPanel(new BorderLayout());
        rightPane.setBackground(bodyBg);
        rightPane.add(searchRow, BorderLayout.NORTH);
        rightPane.add(scroll, BorderLayout.CENTER);

        JSplitPane split = new JSplitPane(JSplitPane.HORIZONTAL_SPLIT, leftPane, rightPane);
        // SESUAIKAN DIVIDER LOCATION dengan lebar form baru
        split.setDividerLocation(530);
        split.setDividerSize(4);
        split.setBorder(null);
        split.setOpaque(false);
        add(split, BorderLayout.CENTER);

        // ===== STATUS BAR =====
        JPanel statusBar = new JPanel(new FlowLayout(FlowLayout.LEFT, 12, 4));
        statusBar.setBackground(new Color(226, 232, 240));
        statusBar.setBorder(BorderFactory.createMatteBorder(1, 0, 0, 0, borderColor));
        statusLabel = new JLabel("Memuat data...");
        statusLabel.setFont(new Font("Segoe UI", Font.PLAIN, 11));
        statusLabel.setForeground(slate);
        statusBar.add(statusLabel);
        add(statusBar, BorderLayout.SOUTH);

        // ===== EVENTS =====
        btnTambah.addActionListener(e -> tambah());
        btnUpdate.addActionListener(e -> update());
        btnHapus.addActionListener(e -> hapus());
        btnBersihkan.addActionListener(e -> bersihkan());
        btnCari.addActionListener(e -> cari());
        txtCari.addActionListener(e -> cari());

        table.addMouseListener(new MouseAdapter() {
            public void mouseClicked(MouseEvent e) {
                isiForm();
            }
        });

        loadData();
    }

    // Helper: field rounded
    private JTextField styledField(Color bgColor) {
        return new RoundedTextField(bgColor, 8);
    }

    // Helper: tombol rounded
    private JButton styledBtn(String text, Icon icon, Color color) {
        JButton btn = new JButton(text, icon) {
            protected void paintComponent(Graphics g) {
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(getBackground());
                g2.fillRoundRect(0, 0, getWidth(), getHeight(), 8, 8);
                super.paintComponent(g);
                g2.dispose();
            }

            protected void paintBorder(Graphics g) {
            }
        };
        btn.setFont(new Font("Segoe UI", Font.BOLD, 12));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setContentAreaFilled(false);
        btn.setCursor(Cursor.getPredefinedCursor(Cursor.HAND_CURSOR));
        btn.setPreferredSize(new Dimension(115, 36));
        btn.setIconTextGap(6);
        btn.addMouseListener(new MouseAdapter() {
            public void mouseEntered(MouseEvent e) {
                btn.setBackground(color.darker());
                btn.repaint();
            }

            public void mouseExited(MouseEvent e) {
                btn.setBackground(color);
                btn.repaint();
            }
        });
        return btn;
    }

    // ===== LOGIC =====
    private void loadData() {
        tableModel.setRowCount(0);
        ArrayList<Transaksi> list = db.getAll();
        for (Transaksi t : list) {
            tableModel.addRow(new Object[]{
                t.getId(),
                t.getIdAnggota(),
                t.getNamaAnggota(),
                t.getAngkatan(),
                t.getFakultas(),
                t.getDepartemen(),
                t.getStrata(),
                t.getProgramStudi(),
                t.getSeleksiMasuk(),
                t.getKodeEksemplar(),
                t.getJudul(),
                t.getNamaPengarang(),
                t.getPenerbit(),
                t.getTempatTerbit(),
                t.getTglPinjam(),
                t.getTglHarusKembali(),
                t.getTglKembali(),
                t.getNikPetugas(),
                t.getNamaPetugas()
            });
        }
        statusLabel.setText("Total data: " + tableModel.getRowCount() + " transaksi");
    }

    private void isiForm() {
        int row = table.getSelectedRow();
        if (row < 0) {
            return;
        }
        selectedId = (int) tableModel.getValueAt(row, 0);

        ArrayList<Transaksi> list = db.getAll();
        Transaksi t = list.stream()
                .filter(tr -> tr.getId() == selectedId)
                .findFirst().orElse(null);
        if (t == null) {
            return;
        }

        txtIdAnggota.setText(t.getIdAnggota());
        txtNamaAnggota.setText(t.getNamaAnggota());
        txtAngkatan.setText(String.valueOf(t.getAngkatan()));
        txtFakultas.setText(t.getFakultas());
        txtDepartemen.setText(t.getDepartemen());
        txtStrata.setText(t.getStrata());
        txtProgramStudi.setText(t.getProgramStudi());
        txtSeleksiMasuk.setText(t.getSeleksiMasuk());
        txtKodeEksemplar.setText(t.getKodeEksemplar());
        txtJudul.setText(t.getJudul());
        txtNamaPengarang.setText(t.getNamaPengarang());
        txtPenerbit.setText(t.getPenerbit());
        txtTempatTerbit.setText(t.getTempatTerbit());
        txtTglPinjam.setText(t.getTglPinjam() != null ? t.getTglPinjam().toString() : "");
        txtTglHarusKembali.setText(t.getTglHarusKembali() != null ? t.getTglHarusKembali().toString() : "");
        txtTglKembali.setText(t.getTglKembali() != null ? t.getTglKembali().toString() : "");
        txtNikPetugas.setText(t.getNikPetugas());
        txtNamaPetugas.setText(t.getNamaPetugas());
    }

    private void tambah() {
        if (txtIdAnggota.getText().isEmpty() || txtKodeEksemplar.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Silahkan lengkapi data terlebih dahulu", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (txtTglPinjam.getText().isEmpty() || txtTglHarusKembali.getText().isEmpty()) {
            JOptionPane.showMessageDialog(this, "Tanggal Pinjam dan Harus Kembali wajib diisi!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            Long.parseLong(txtIdAnggota.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "ID Anggota harus berupa angka!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int angkatan;
        try {
            angkatan = Integer.parseInt(txtAngkatan.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Angkatan harus berupa angka!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Date tglPinjam, tglHarusKembali;
        Date tglKembali = null;
        try {
            tglPinjam = Date.valueOf(txtTglPinjam.getText());
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Format Tgl Pinjam salah! Gunakan YYYY-MM-DD", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            tglHarusKembali = Date.valueOf(txtTglHarusKembali.getText());
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Format Tgl Harus Kembali salah! Gunakan YYYY-MM-DD", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!txtTglKembali.getText().isEmpty()) {
            try {
                tglKembali = Date.valueOf(txtTglKembali.getText());
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, "Format Tgl Kembali salah! Gunakan YYYY-MM-DD", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        Transaksi t = new Transaksi(0,
                txtIdAnggota.getText(), txtNamaAnggota.getText(), angkatan,
                txtFakultas.getText(), txtDepartemen.getText(), txtStrata.getText(),
                txtProgramStudi.getText(), txtSeleksiMasuk.getText(),
                txtKodeEksemplar.getText(), txtJudul.getText(), txtNamaPengarang.getText(),
                txtPenerbit.getText(), txtTempatTerbit.getText(),
                tglPinjam, tglHarusKembali, tglKembali,
                txtNikPetugas.getText(), txtNamaPetugas.getText()
        );
        if (db.tambah(t)) {
            JOptionPane.showMessageDialog(this, "Transaksi berhasil ditambahkan!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            bersihkan();
        }
    }

    private void update() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int angkatan;
        try {
            angkatan = Integer.parseInt(txtAngkatan.getText());
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(this, "Angkatan harus berupa angka!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        Date tglPinjam, tglHarusKembali;
        Date tglKembali = null;
        try {
            tglPinjam = Date.valueOf(txtTglPinjam.getText());
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Format Tgl Pinjam salah! Gunakan YYYY-MM-DD", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        try {
            tglHarusKembali = Date.valueOf(txtTglHarusKembali.getText());
        } catch (IllegalArgumentException e) {
            JOptionPane.showMessageDialog(this, "Format Tgl Harus Kembali salah! Gunakan YYYY-MM-DD", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        if (!txtTglKembali.getText().isEmpty()) {
            try {
                tglKembali = Date.valueOf(txtTglKembali.getText());
            } catch (IllegalArgumentException e) {
                JOptionPane.showMessageDialog(this, "Format Tgl Kembali salah! Gunakan YYYY-MM-DD", "Peringatan", JOptionPane.WARNING_MESSAGE);
                return;
            }
        }
        int row = table.getSelectedRow();
        String tglKembaliTabel = tableModel.getValueAt(row, 16) != null
                ? tableModel.getValueAt(row, 16).toString() : "";
        boolean tidakAdaPerubahan
                = tableModel.getValueAt(row, 1).toString().equals(txtIdAnggota.getText())
                && tableModel.getValueAt(row, 2).toString().equals(txtNamaAnggota.getText())
                && tableModel.getValueAt(row, 3).toString().equals(txtAngkatan.getText())
                && tableModel.getValueAt(row, 4).toString().equals(txtFakultas.getText())
                && tableModel.getValueAt(row, 5).toString().equals(txtDepartemen.getText())
                && tableModel.getValueAt(row, 6).toString().equals(txtStrata.getText())
                && tableModel.getValueAt(row, 7).toString().equals(txtProgramStudi.getText())
                && tableModel.getValueAt(row, 8).toString().equals(txtSeleksiMasuk.getText())
                && tableModel.getValueAt(row, 9).toString().equals(txtKodeEksemplar.getText())
                && tableModel.getValueAt(row, 10).toString().equals(txtJudul.getText())
                && tableModel.getValueAt(row, 11).toString().equals(txtNamaPengarang.getText())
                && tableModel.getValueAt(row, 12).toString().equals(txtPenerbit.getText())
                && tableModel.getValueAt(row, 13).toString().equals(txtTempatTerbit.getText())
                && tableModel.getValueAt(row, 14).toString().equals(txtTglPinjam.getText())
                && tableModel.getValueAt(row, 15).toString().equals(txtTglHarusKembali.getText())
                && tglKembaliTabel.equals(txtTglKembali.getText())
                && tableModel.getValueAt(row, 17).toString().equals(txtNikPetugas.getText())
                && tableModel.getValueAt(row, 18).toString().equals(txtNamaPetugas.getText());
        if (tidakAdaPerubahan) {
            JOptionPane.showMessageDialog(this, "Tidak ada data yang diubah!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }

        Transaksi t = new Transaksi(selectedId,
                txtIdAnggota.getText(), txtNamaAnggota.getText(), angkatan,
                txtFakultas.getText(), txtDepartemen.getText(), txtStrata.getText(),
                txtProgramStudi.getText(), txtSeleksiMasuk.getText(),
                txtKodeEksemplar.getText(), txtJudul.getText(), txtNamaPengarang.getText(),
                txtPenerbit.getText(), txtTempatTerbit.getText(),
                tglPinjam, tglHarusKembali, tglKembali,
                txtNikPetugas.getText(), txtNamaPetugas.getText()
        );
        if (db.update(t)) {
            JOptionPane.showMessageDialog(this, "Transaksi berhasil diupdate!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            bersihkan();
        }
    }

    private void hapus() {
        if (selectedId == -1) {
            JOptionPane.showMessageDialog(this, "Pilih data dari tabel terlebih dahulu!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        int ok = JOptionPane.showConfirmDialog(this,
                "Yakin hapus transaksi ini?",
                "Konfirmasi", JOptionPane.YES_NO_OPTION, JOptionPane.WARNING_MESSAGE);
        if (ok != JOptionPane.YES_OPTION) {
            return;
        }
        if (db.hapus(selectedId)) {
            JOptionPane.showMessageDialog(this, "Transaksi berhasil dihapus!", "Sukses", JOptionPane.INFORMATION_MESSAGE);
            bersihkan();
            loadData();
        }
    }

    private void cari() {
        String keyword = txtCari.getText().trim();
        if (keyword.isEmpty()) {
            loadData();
            return;
        }
        if (keyword.length() < 2) {
            JOptionPane.showMessageDialog(this, "Keyword minimal 2 karakter!", "Peringatan", JOptionPane.WARNING_MESSAGE);
            return;
        }
        tableModel.setRowCount(0);
        ArrayList<Transaksi> hasil = db.cari(keyword);
        if (hasil.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Data '" + keyword + "' tidak ditemukan!", "Info", JOptionPane.INFORMATION_MESSAGE);
            loadData();
            return;
        }
        for (Transaksi t : hasil) {
            tableModel.addRow(new Object[]{
                t.getId(),
                t.getIdAnggota(),
                t.getNamaAnggota(),
                t.getAngkatan(),
                t.getFakultas(),
                t.getKodeEksemplar(),
                t.getJudul(),
                t.getTglPinjam(),
                t.getTglHarusKembali(),
                t.getTglKembali(),
                t.getNikPetugas(),
                t.getNamaPetugas()
            });
        }
        statusLabel.setText("Hasil pencarian: " + tableModel.getRowCount() + " data");
    }

    private void bersihkan() {
        selectedId = -1;
        txtIdAnggota.setText("");
        txtNamaAnggota.setText("");
        txtAngkatan.setText("");
        txtFakultas.setText("");
        txtDepartemen.setText("");
        txtStrata.setText("");
        txtProgramStudi.setText("");
        txtSeleksiMasuk.setText("");
        txtKodeEksemplar.setText("");
        txtJudul.setText("");
        txtNamaPengarang.setText("");
        txtPenerbit.setText("");
        txtTempatTerbit.setText("");
        txtTglPinjam.setText("");
        txtTglHarusKembali.setText("");
        txtTglKembali.setText("");
        txtNikPetugas.setText("");
        txtNamaPetugas.setText("");
        txtCari.setText("");
        table.clearSelection();
    }

    public static void main(String[] args) {
        try {
            UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
        } catch (Exception ignored) {
        }
        SwingUtilities.invokeLater(() -> new TransaksiCrud().setVisible(true));
    }

    // ===== ROUNDED TEXT FIELD =====
    static class RoundedTextField extends JTextField {

        private Color bgColor;
        private int radius;

        public RoundedTextField(Color bgColor, int radius) {
            this.bgColor = bgColor;
            this.radius = radius;
            setOpaque(false);
            setForeground(Color.WHITE);
            setCaretColor(Color.WHITE);
            setFont(new Font("Segoe UI", Font.PLAIN, 11));
            setBorder(BorderFactory.createEmptyBorder(4, 8, 4, 8));
            setPreferredSize(new Dimension(150, 28));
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
