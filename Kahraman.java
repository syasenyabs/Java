import javax.swing.JOptionPane;
public class Kahraman implements Hareket{

        private int saglik;
        private int tecrube;
        private int bolumzorlugu;
        public int mesafe;

    public Kahraman() {
             this.saglik = 100;
             this.tecrube = 3;
             this.bolumzorlugu = 5;
        }

        public Kahraman(int saglik, int tecrube, int bolumzorlugu) {
            this.saglik = saglik;
            this.tecrube = tecrube;
            this.bolumzorlugu = bolumzorlugu;
        }

        public void information(int saglik, int tecrube) {
            JOptionPane.showMessageDialog(null, "Saglik durumu:" + saglik + " tecrübe durumu:"
                    + tecrube, "info message", JOptionPane.INFORMATION_MESSAGE);
        }

        public void Secim(Canavar gelencanavar) {
            String canavarBilgi = "Canavar HP: " + gelencanavar.saglikpuani + "\nSaldırı: " + gelencanavar.atakpuani;
            int yendinOdul = 10;
            int yenildinHasar = 20;
            int choice = Integer.parseInt(JOptionPane.showInputDialog("Secimini yap 1-savas 2-kac"));
            switch (choice) {
                case 1:
                    int kahramanHasar = (int) (Math.random() * 20) + 1;
                    int canavarHasar = gelencanavar.getAtakpuani();
                    gelencanavar.saglikpuani -= kahramanHasar;
                    gelencanavar.olum();
                    if (gelencanavar.olduMu()) {
                        JOptionPane.showMessageDialog(null, "💀 Canavar öldü! Oyun bitti!");
                        System.exit(0); }
                        else if (gelencanavar.saglikpuani > 0) {
                            this.saglik -= canavarHasar;
                        }

                        JOptionPane.showMessageDialog(null,
                                "Sen canavara " + kahramanHasar + " hasar verdin\n" +
                                        "Canavar sana " + canavarHasar + " hasar verdi\n\n" +
                                        "Senin HP: " + this.saglik +
                                        "\nCanavar HP: " + gelencanavar.saglikpuani
                        );
                        break;
                        case 2:
                            this.saglik -= 5;
                            JOptionPane.showMessageDialog(null, "Kaçtınız! Mevcut saglik: " + this.saglik);
                            this.kac();
                            break;
                        default:
                            JOptionPane.showMessageDialog(null, "HATALI GİRİS");
                            break;
                    }
                    olum();
            }

            public void yuru () {
                int x = (int) (Math.random() * 101);
                this.mesafe += x;
                System.out.println("İlerlenen mesafe:" + mesafe);
            }

            public void savas () {
                System.out.println("Savaş metodu tetiklendi!");
                int buyuhasari = (int) (Math.random() * 50);
                this.tecrube += 20;
                JOptionPane.showMessageDialog(null,
                        "✨ BÜYÜ YAPILDI! ✨\nCanavara " + buyuhasari + " hasar verdin!",
                        "Savaş", JOptionPane.WARNING_MESSAGE);
                if (this.saglik > 10) {
                    this.saglik += 10; // Yendin, ödül can
                    JOptionPane.showMessageDialog(null, "Zafer! Mevcut sağlık: " + this.saglik);
                } else {
                    this.saglik -= 20; // Yenildin
                    JOptionPane.showMessageDialog(null, "Büyün yetmedi, hasar aldın! Sağlık: " + this.saglik);
                }
                olum();
            }

            public void kac () {
                System.out.println("Kaçma metodu tetiklendi!");
                this.saglik -= 5; // Kaçma cezası
                JOptionPane.showMessageDialog(null,
                        "Tabanları yağladın! Korkaklık bedeli -5 HP. Kalan HP: " + this.saglik);
            }

            public void olum () {
                if (this.saglik <= 0) {
                    JOptionPane.showMessageDialog(null,
                            "Maalesef Öldünüz. KAYBETTİN!!!");
                }
            }

            public int getSaglik () {
                return this.saglik;
            }
        }
