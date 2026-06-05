import javax.swing.*;
import java.awt.*;
import java.awt.event.*;
import java.net.URL;
import java.util.Random;

public class OyunEkrani extends JFrame {
    private int kahramanCan = 100, canavarCan = 200;
    private int kahramanX = 80, canavarX = 450;
    private int kahramanY = 150, canavarY = 150;

    private int mevcutKahramanNo = 1;
    private final int TOPLAM_KAHRAMAN = 3;

    private JProgressBar kahramanBar, canavarBar;
    private JTextArea logAlani;
    private Image[] kahramanResimleri = new Image[3];
    private Image canavarImg;
    private boolean animasyonCalisiyor = false;
    private Random rnd = new Random();

    public OyunEkrani() {
        setTitle("Zindan Savaslari - +5 Can Yenileme Modu");
        setSize(800, 700);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLayout(new BorderLayout());
        setLocationRelativeTo(null);

        resimleriResourcesdanYukle();

        JPanel oyunAlani = new JPanel() {
            @Override
            protected void paintComponent(Graphics g) {
                super.paintComponent(g);
                g.setColor(new Color(25, 25, 30));
                g.fillRect(0, 0, getWidth(), getHeight());

                if (kahramanCan > 0) {
                    Image currentHero = kahramanResimleri[mevcutKahramanNo - 1];
                    if (currentHero != null) g.drawImage(currentHero, kahramanX, kahramanY, 200, 200, this);
                }

                if (canavarCan > 0 && canavarImg != null) {
                    g.drawImage(canavarImg, canavarX, canavarY, 220, 220, this);
                }
            }
        };
        add(oyunAlani, BorderLayout.CENTER);

        // --- GUI PANELİ ---
        JPanel ustPanel = new JPanel(new GridLayout(1, 2, 40, 0));
        kahramanBar = barOlustur(Color.GREEN, "KAHRAMAN " + mevcutKahramanNo, 100);
        canavarBar = barOlustur(Color.RED, "CANAVAR", 200);
        ustPanel.add(kahramanBar);
        ustPanel.add(canavarBar);
        add(ustPanel, BorderLayout.NORTH);

        logAlani = new JTextArea(10, 30);
        logAlani.setEditable(false);
        logAlani.setBackground(Color.BLACK);
        logAlani.setForeground(Color.YELLOW);

        JButton btnSavas = new JButton("SALDIR!");
        JButton btnPas = new JButton("PAS GEÇ (+5 CAN)"); // Yazıyı güncelledik

        btnSavas.setFont(new Font("Tahoma", Font.BOLD, 20));
        btnPas.setFont(new Font("Tahoma", Font.BOLD, 20));

        btnSavas.addActionListener(e -> {
            if (!animasyonCalisiyor && canavarCan > 0) {
                animasyonCalisiyor = true;
                firla(true);
            }
        });

        btnPas.addActionListener(e -> {
            if (!animasyonCalisiyor && kahramanCan > 0) {
                // BURADA AYARLIYORUZ: Canı 5 artır ama 100'ü geçmesin
                kahramanCan = Math.min(100, kahramanCan + 5);
                kahramanBar.setValue(kahramanCan);
                logYaz("Dinlendin ve güç topladın! +5 Can kazandın.");

                animasyonCalisiyor = true;
                canavarSirasi(); // Sırayı canavara devrediyoruz
            }
        });

        JPanel butonPanel = new JPanel(new GridLayout(1, 2, 10, 10));
        butonPanel.add(btnSavas);
        butonPanel.add(btnPas);

        JPanel altPanel = new JPanel(new BorderLayout());
        altPanel.add(new JScrollPane(logAlani), BorderLayout.CENTER);
        altPanel.add(butonPanel, BorderLayout.SOUTH);
        add(altPanel, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void resimleriResourcesdanYukle() {
        String[] heroNames = {"Kahraman.jpg", "Gaston.jpg", "Kedi.jpg"};
        for (int i = 0; i < 3; i++) {
            kahramanResimleri[i] = resourceGetir(heroNames[i]);
        }
        canavarImg = resourceGetir("Canavar.jpg");
    }

    private Image resourceGetir(String path) {
        URL url = getClass().getResource("/" + path);
        return (url != null) ? new ImageIcon(url).getImage() : null;
    }

    private void firla(boolean kahramanMi) {
        Timer t = new Timer(15, new ActionListener() {
            int adim = 0;
            public void actionPerformed(ActionEvent e) {
                if (adim < 15) {
                    if (kahramanMi) kahramanX += 15; else canavarX -= 15;
                } else if (adim < 30) {
                    if (kahramanMi) kahramanX -= 15; else canavarX += 15;
                } else {
                    ((Timer)e.getSource()).stop();
                    hasarHesapla(kahramanMi);
                    durumKontrol(kahramanMi);
                }
                adim++;
                repaint();
            }
        });
        t.start();
    }

    private void hasarHesapla(boolean kahramanVurdu) {
        int hasar = rnd.nextInt(20) + 25;
        if (kahramanVurdu) {
            canavarCan = Math.max(0, canavarCan - hasar);
            canavarBar.setValue(canavarCan);
            logYaz("Kahraman " + hasar + " vurdu! Canavar HP: " + canavarCan);
        } else {
            kahramanCan = Math.max(0, kahramanCan - hasar);
            kahramanBar.setValue(kahramanCan);
            logYaz("Canavar vurdu: -" + hasar + " HP.");
        }
    }

    private void durumKontrol(boolean kahramanVurdu) {
        if (kahramanVurdu && canavarCan <= 0) {
            JOptionPane.showMessageDialog(null, "TEBRİKLER! KAZANDINIZ!");
            System.exit(0);
        } else if (!kahramanVurdu && kahramanCan <= 0) {
            yeniHeroGelsin();
        } else if (kahramanVurdu) {
            canavarSirasi();
        } else {
            animasyonCalisiyor = false;
        }
    }

    private void yeniHeroGelsin() {
        if (mevcutKahramanNo < TOPLAM_KAHRAMAN) {
            mevcutKahramanNo++;
            kahramanX = -250;
            kahramanCan = 100;
            kahramanBar.setValue(100);
            kahramanBar.setString("KAHRAMAN " + mevcutKahramanNo);
            logYaz("Kahraman düştü! Yeni hero savaşa giriyor.");
            Timer kayma = new Timer(20, e -> {
                if (kahramanX < 80) { kahramanX += 15; repaint(); }
                else { ((Timer)e.getSource()).stop(); animasyonCalisiyor = false; }
            });
            kayma.start();
        } else {
            JOptionPane.showMessageDialog(null, "Tüm kahramanlar öldü... Kaybettiniz.");
            System.exit(0);
        }
    }

    private void canavarSirasi() {
        Timer gecikme = new Timer(600, e -> firla(false));
        gecikme.setRepeats(false);
        gecikme.start();
    }

    private JProgressBar barOlustur(Color c, String s, int max) {
        JProgressBar b = new JProgressBar(0, max);
        b.setValue(max); b.setForeground(c); b.setStringPainted(true); b.setString(s);
        return b;
    }

    private void logYaz(String s) {
        logAlani.append(">> " + s + "\n");
        logAlani.setCaretPosition(logAlani.getDocument().getLength());
    }

    public static void main(String[] args) { new OyunEkrani(); }
}
