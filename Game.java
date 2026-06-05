import javax.swing.JOptionPane;
public class Game{
    public static void main(String[] args){
    Kahraman kahramanlar[]=new Kahraman[3];

        for (int i = 0; i < kahramanlar.length; i++) {

            kahramanlar[i] = new Kahraman();

            JOptionPane.showMessageDialog(null,
                    (i + 1) + ". Karakter maceraya başlıyor!",
                    "Karakter Değişimi", JOptionPane.INFORMATION_MESSAGE);
            while (kahramanlar[i].getSaglik() > 0) {
                kahramanlar[i].yuru();
                Canavar canavar = new Canavar(50, 10);
                kahramanlar[i].Secim(canavar);
            }

            if (i < 2) {
                JOptionPane.showMessageDialog(null,
                        (i + 1) + ". Karakter elendi. Sıradaki kahraman hazırlanıyor...");
            }
        }

        JOptionPane.showMessageDialog(null, "Tüm kahramanlar öldü. Oyun Sona Erdi!");
    }
    }

