package CRUD.GUI;

import java.awt.*;
import java.awt.event.*;
import java.awt.geom.RoundRectangle2D;
import javax.swing.*;

public class MainMenu extends JFrame {

    private static final Color HEADER_BG = new Color(55,  61, 129);
    private static final Color PAGE_BG   = new Color(235, 237, 242);
    private static final Color HERO_C1   = new Color(10,  38,  65);
    private static final Color HERO_C2   = new Color(15,  95, 120);
    private static final Color CARD1_C1  = new Color(72,  80, 160);
    private static final Color CARD1_C2  = new Color(120, 135, 255);
    private static final Color CARD2_C1  = new Color(50, 160, 155);
    private static final Color CARD2_C2  = new Color(30, 110, 105);
    private static final Color CARD3_C1  = new Color(8,   35,  65);
    private static final Color CARD3_C2  = new Color(18, 105, 170);
    private static final Color CARD4_C1  = new Color(155, 195, 225);
    private static final Color CARD4_C2  = new Color(100, 130, 158);

    public MainMenu() {
        setTitle("Sistem Informasi Perpustakaan");
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setExtendedState(JFrame.MAXIMIZED_BOTH);
        setMinimumSize(new Dimension(900, 650));

        JPanel root = new JPanel(new BorderLayout());
        root.setBackground(PAGE_BG);

        // ══════════════════════════════════════════════════════
        // HEADER
        // ══════════════════════════════════════════════════════
        JPanel header = new JPanel(new FlowLayout(FlowLayout.LEFT, 20, 0));
        header.setBackground(HEADER_BG);
        header.setPreferredSize(new Dimension(0, 75));

        // Logo: 3 bar vertikal sesuai desain (tinggi berbeda: sedang-pendek-panjang)
        // Dibungkus JPanel agar bisa diatur ukuran dan alignment-nya
        JPanel logoPanel = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                Graphics2D g2 = (Graphics2D) g.create();
                g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
                g2.setColor(Color.WHITE);
                int panelH = getHeight();
                // Bar 1: tinggi sedang
                int h1 = (int)(panelH * 0.60);
                // Bar 2: paling pendek
                int h2 = (int)(panelH * 0.42);
                // Bar 3: paling tinggi
                int h3 = (int)(panelH * 0.80);
                int barW = 7, gap = 5;
                // Semua bar rata bawah
                int baseline = panelH - 2;
                g2.fillRoundRect(0,           baseline - h1, barW, h1, 3, 3);
                g2.fillRoundRect(barW + gap,  baseline - h2, barW, h2, 3, 3);
                g2.fillRoundRect((barW+gap)*2, baseline - h3, barW, h3, 3, 3);
                g2.dispose();
            }
            @Override
            public Dimension getPreferredSize() { return new Dimension(32, 38); }
        };
        logoPanel.setOpaque(false);

        JLabel titleLbl = new JLabel("Sistem Informasi Perpustakaan");
        titleLbl.setForeground(Color.WHITE);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 22));

        // Wrapper: BoxLayout horizontal — tidak ada padding otomatis seperti FlowLayout
        JPanel headerInner = new JPanel();
        headerInner.setLayout(new BoxLayout(headerInner, BoxLayout.X_AXIS));
        headerInner.add(Box.createHorizontalStrut(16));
        headerInner.setOpaque(false);
        headerInner.add(logoPanel);
        headerInner.add(Box.createHorizontalStrut(12));
        headerInner.add(titleLbl);


        // Vertikal center di header
        header.setLayout(new GridBagLayout());
        GridBagConstraints ghc = new GridBagConstraints();
        ghc.anchor = GridBagConstraints.WEST;
        ghc.weightx = 1.0;
        header.add(headerInner, ghc);

        root.add(header, BorderLayout.NORTH);

        // ══════════════════════════════════════════════════════
        // BODY
        // ══════════════════════════════════════════════════════
        JPanel body = new JPanel(new BorderLayout());
        body.setBackground(PAGE_BG);

        // ── Hero Banner ────────────────────────────────────────
        JPanel heroOuter = new JPanel(new BorderLayout());
        heroOuter.setOpaque(false);
        heroOuter.setBorder(BorderFactory.createEmptyBorder(28, 44, 16, 44));

        GradientPanel hero = new GradientPanel(HERO_C1, HERO_C2, 22);
        hero.setLayout(new GridBagLayout());
        hero.setPreferredSize(new Dimension(0, 145));

        JPanel heroInner = new JPanel();
        heroInner.setOpaque(false);
        heroInner.setLayout(new BoxLayout(heroInner, BoxLayout.Y_AXIS));

        JLabel heroTitle = new JLabel("Selamat Datang");
        heroTitle.setAlignmentX(Component.CENTER_ALIGNMENT);
        heroTitle.setForeground(Color.WHITE);
        heroTitle.setFont(new Font("Segoe UI", Font.BOLD, 34));

        JLabel heroSub = new JLabel(
            "Kelola operasional perpustakaan dengan lebih mudah dan terstruktur");
        heroSub.setAlignmentX(Component.CENTER_ALIGNMENT);
        heroSub.setForeground(new Color(185, 215, 235));
        heroSub.setFont(new Font("Segoe UI", Font.PLAIN, 16));

        heroInner.add(heroTitle);
        heroInner.add(Box.createVerticalStrut(8));
        heroInner.add(heroSub);
        hero.add(heroInner);
        heroOuter.add(hero);
        body.add(heroOuter, BorderLayout.NORTH);

        // ── Grid 2×2 ──────────────────────────────────────────
        JPanel grid = new JPanel(new GridLayout(2, 2, 24, 18));
        grid.setOpaque(false);
        grid.setBorder(BorderFactory.createEmptyBorder(6, 44, 12, 44));

        grid.add(buildCard("Manajemen Anggota",
            "Data mahasiswa dan anggota perpustakaan",
            CARD1_C1, CARD1_C2, CardIcon.MEMBER,
            e -> new CopyCrud().setVisible(true)));

        grid.add(buildCard("Manajemen Buku",
            "Data koleksi buku perpustakaan",
            CARD2_C1, CARD2_C2, CardIcon.BOOK,
            e -> new BukuCrud().setVisible(true)));

        grid.add(buildCard("Manajemen Petugas",
            "Data petugas perpustakaan",
            CARD3_C1, CARD3_C2, CardIcon.STAFF,
            e -> new PetugasCrud().setVisible(true)));

        grid.add(buildCard("Transaksi Peminjaman",
            "Data peminjaman dan pengembalian buku",
            CARD4_C1, CARD4_C2, CardIcon.TRANSACTION,
            e -> new TransaksiCrud().setVisible(true)));

        body.add(grid, BorderLayout.CENTER);

        // ── Footer ────────────────────────────────────────────
        JLabel footer = new JLabel("Sistem Informasi Perpustakaan", SwingConstants.CENTER);
        footer.setFont(new Font("Segoe UI", Font.PLAIN, 14));
        footer.setForeground(new Color(140, 140, 140));
        footer.setBorder(BorderFactory.createEmptyBorder(8, 0, 18, 0));
        body.add(footer, BorderLayout.SOUTH);

        root.add(body, BorderLayout.CENTER);
        add(root);
    }

    enum CardIcon { MEMBER, BOOK, STAFF, TRANSACTION }

    // ══════════════════════════════════════════════════════════
    // Bangun kartu menu
    // Layout: null — posisi dihitung ulang di ComponentListener
    // ══════════════════════════════════════════════════════════
    private JPanel buildCard(
            String titleText, String descText,
            Color c1, Color c2,
            CardIcon icon,
            ActionListener action) {

        GradientPanel card = new GradientPanel(c1, c2, 20);
        card.setLayout(null);

        JLabel titleLbl = new JLabel(titleText);
        titleLbl.setForeground(Color.WHITE);
        titleLbl.setFont(new Font("Segoe UI", Font.BOLD, 20));
        card.add(titleLbl);

        JLabel descLbl = new JLabel(descText);
        descLbl.setForeground(new Color(210, 230, 255));
        descLbl.setFont(new Font("Segoe UI", Font.PLAIN, 13));
        card.add(descLbl);

        IconPanel iconPanel = new IconPanel(icon);
        card.add(iconPanel);

        // Tombol panah kecil (32px) sesuai desain
        ArrowButton arrowBtn = new ArrowButton(32);
        arrowBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        arrowBtn.addActionListener(action);
        card.add(arrowBtn);

        card.addComponentListener(new ComponentAdapter() {
            @Override
            public void componentResized(ComponentEvent e) {
                int w = card.getWidth(), h = card.getHeight();

                // Ikon: lebar tetap proporsional, tinggi mengisi sebagian kartu
                int iconH = (int)(h * 0.72);
                int iconW = iconH;
                // Posisi ikon: kanan tengah, sedikit lebih ke dalam dari tepi
                int iconX = w - iconW - (int)(w * 0.06);
                int iconY = (h - iconH) / 2;
                iconPanel.setBounds(iconX, iconY, iconW, iconH);

                // Teks: kiri, tidak menimpa ikon
                int textAreaW = iconX - 24;
                titleLbl.setBounds(24, (int)(h * 0.22), textAreaW, 32);
                descLbl.setBounds(24,  (int)(h * 0.22) + 36, textAreaW, 22);

                // Tombol panah: pojok kanan bawah, 32×32
                int btnSize = 32;
                arrowBtn.setBounds(w - btnSize - 18, h - btnSize - 16, btnSize, btnSize);
            }
        });

        return card;
    }

    // ══════════════════════════════════════════════════════════
    // Tombol panah — ukuran bisa diset via konstruktor
    // ══════════════════════════════════════════════════════════
    static class ArrowButton extends JComponent {
        private final int size;
        private boolean hovered = false;
        private boolean pressed = false;
        private final java.util.List<ActionListener> listeners = new java.util.ArrayList<>();

        ArrowButton(int size) {
            this.size = size;
            setOpaque(false);
            setPreferredSize(new Dimension(size, size));
            addMouseListener(new MouseAdapter() {
                @Override public void mouseEntered(MouseEvent e)  { hovered = true;  repaint(); }
                @Override public void mouseExited(MouseEvent e)   { hovered = false; pressed = false; repaint(); }
                @Override public void mousePressed(MouseEvent e)  { pressed = true;  repaint(); }
                @Override public void mouseReleased(MouseEvent e) {
                    if (pressed && contains(e.getPoint())) {
                        ActionEvent ae = new ActionEvent(ArrowButton.this,
                            ActionEvent.ACTION_PERFORMED, "click");
                        for (ActionListener l : listeners) l.actionPerformed(ae);
                    }
                    pressed = false; repaint();
                }
            });
        }

        public void addActionListener(ActionListener l) { listeners.add(l); }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);

            int w = getWidth(), h = getHeight();

            // Lingkaran putih
            g2.setColor(pressed  ? new Color(195, 195, 195)
                       : hovered ? new Color(232, 232, 232)
                       :           Color.WHITE);
            g2.fillOval(0, 0, w - 1, h - 1);

            // Panah → — proporsional terhadap ukuran tombol
            g2.setColor(new Color(55, 65, 170));
            float stroke = w * 0.075f;
            g2.setStroke(new BasicStroke(stroke, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            int cx = w / 2, cy = h / 2;
            int arm = (int)(w * 0.22);
            g2.drawLine(cx - arm, cy, cx + arm, cy);           // batang
            g2.drawLine(cx + arm - (int)(arm*0.7), cy - (int)(arm*0.7), cx + arm, cy); // atas
            g2.drawLine(cx + arm - (int)(arm*0.7), cy + (int)(arm*0.7), cx + arm, cy); // bawah

            g2.dispose();
        }
    }

    // ══════════════════════════════════════════════════════════
    // Panel gradien rounded
    // ══════════════════════════════════════════════════════════
    static class GradientPanel extends JPanel {
        private final Color c1, c2;
        private final int arc;

        GradientPanel(Color c1, Color c2, int arc) {
            this.c1 = c1; this.c2 = c2; this.arc = arc;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setPaint(new GradientPaint(0, 0, c1, getWidth(), getHeight(), c2));
            g2.fill(new RoundRectangle2D.Float(0, 0, getWidth(), getHeight(), arc, arc));
            g2.dispose();
            super.paintComponent(g);
        }

        @Override public boolean isOpaque() { return false; }
    }

    // ══════════════════════════════════════════════════════════
    // Panel ikon kartu
    // ══════════════════════════════════════════════════════════
    static class IconPanel extends JPanel {
        private final CardIcon type;

        IconPanel(CardIcon type) {
            this.type = type;
            setOpaque(false);
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            Graphics2D g2 = (Graphics2D) g.create();
            g2.setRenderingHint(RenderingHints.KEY_ANTIALIASING, RenderingHints.VALUE_ANTIALIAS_ON);
            g2.setColor(new Color(255, 255, 255, 165));
            int w = getWidth(), h = getHeight();
            switch (type) {
                case MEMBER      -> drawMember(g2, w, h);
                case BOOK        -> drawBook(g2, w, h);
                case STAFF       -> drawStaff(g2, w, h);
                case TRANSACTION -> drawTransaction(g2, w, h);
            }
            g2.dispose();
        }

        // Orang: kepala bulat + badan (setengah-oval bawah)
        private void drawMember(Graphics2D g, int w, int h) {
            int r  = (int)(w * 0.22);
            int cx = w / 2;
            int ht = (int)(h * 0.08);
            g.fillOval(cx - r, ht, r * 2, r * 2);
            int bodyY = ht + r * 2 + (int)(h * 0.04);
            int bodyW = (int)(r * 3.2);
            int bodyH = h - bodyY - (int)(h * 0.05);
            g.fillRoundRect(cx - bodyW / 2, bodyY, bodyW, bodyH, bodyW, bodyH);
        }

        // Buku: persegi panjang + 2 garis horizontal di tengah
        private void drawBook(Graphics2D g, int w, int h) {
            int bw = (int)(w * 0.62), bh = (int)(h * 0.75);
            int bx = (w - bw) / 2, by = (h - bh) / 2;
            // Rounded corner kanan lebih besar (seperti cover buku)
            g.fill(new RoundRectangle2D.Float(bx, by, bw, bh, 14, 14));
            // Garis tulisan
            g.setColor(new Color(0, 0, 0, 85));
            float sw = bw * 0.055f;
            g.setStroke(new BasicStroke(sw, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            int lx1 = bx + (int)(bw * 0.17);
            int lx2 = bx + (int)(bw * 0.83);
            int ly1 = by + (int)(bh * 0.36);
            int ly2 = by + (int)(bh * 0.57);
            g.drawLine(lx1, ly1, lx2, ly1);
            g.drawLine(lx1, ly2, lx2 - (int)(bw * 0.20), ly2);
        }

        // Petugas: kepala + baju + tas/koper
        private void drawStaff(Graphics2D g, int w, int h) {
            int r  = (int)(w * 0.18);
            int cx = w / 2;
            int ht = (int)(h * 0.04);
            // Kepala
            g.fillOval(cx - r, ht, r * 2, r * 2);
            int bodyY = ht + r * 2 + (int)(h * 0.03);
            // Baju (persegi panjang atas)
            int bodyW = (int)(r * 3.0);
            int bodyH = (int)(h * 0.28);
            g.fillRoundRect(cx - bodyW / 2, bodyY, bodyW, bodyH, 12, 12);
            // Koper (di kanan bawah badan)
            int kw = (int)(r * 2.4), kh = (int)(h * 0.25);
            int kx = cx + (int)(r * 0.1), ky = bodyY + (int)(bodyH * 0.65);
            g.fillRoundRect(kx, ky, kw, kh, 10, 10);
            // Gagang koper
            g.setColor(new Color(255, 255, 255, 165));
            g.setStroke(new BasicStroke(2.5f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            int gx = kx + (int)(kw * 0.20), gw = (int)(kw * 0.60), gh = (int)(kh * 0.35);
            g.drawRoundRect(gx, ky - gh, gw, gh, 5, 5);
        }

        // Dokumen + centang
        private void drawTransaction(Graphics2D g, int w, int h) {
            int dw = (int)(w * 0.62), dh = (int)(h * 0.75);
            int dx = (w - dw) / 2, dy = (h - dh) / 2;
            g.fill(new RoundRectangle2D.Float(dx, dy, dw, dh, 14, 14));
            // Garis teks
            g.setColor(new Color(0, 0, 0, 85));
            float sw = dw * 0.055f;
            g.setStroke(new BasicStroke(sw, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            int lx1 = dx + (int)(dw * 0.17);
            int lx2 = dx + (int)(dw * 0.83);
            int ly1 = dy + (int)(dh * 0.28);
            int ly2 = dy + (int)(dh * 0.46);
            g.drawLine(lx1, ly1, lx2, ly1);
            g.drawLine(lx1, ly2, lx2 - (int)(dw * 0.25), ly2);
            // Centang di pojok kanan bawah
            g.setColor(new Color(0, 0, 0, 95));
            g.setStroke(new BasicStroke(sw * 1.1f, BasicStroke.CAP_ROUND, BasicStroke.JOIN_ROUND));
            int ckx = dx + (int)(dw * 0.55);
            int cky = dy + (int)(dh * 0.60);
            int arm = (int)(dw * 0.16);
            g.drawLine(ckx,       cky + arm / 2, ckx + arm / 2, cky + arm);
            g.drawLine(ckx + arm / 2, cky + arm, ckx + arm * 2, cky - arm / 3);
        }
    }

    public static void main(String[] args) {
        try { UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName()); }
        catch (Exception ignored) {}
        SwingUtilities.invokeLater(() -> new MainMenu().setVisible(true));
    }
}