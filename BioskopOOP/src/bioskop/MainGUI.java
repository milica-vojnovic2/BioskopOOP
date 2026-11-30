package bioskop;

import javax.swing.*;
import java.awt.*;
import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import java.util.ArrayList;

public class MainGUI extends JFrame {
    private Bioskop bioskop;
    private JTextPane textPane;

 
    class BackgroundJPanel extends JPanel {
        private Image pozadinaSlika;

        public BackgroundJPanel() {
            java.net.URL imgURL = getClass().getResource("/bioskop/BioskopPozadinaOOP2.png");
            if (imgURL != null) {
                pozadinaSlika = new ImageIcon(imgURL).getImage();
            } else {
                System.out.println("Slika nije pronađena u paketu bioskop!");
            }
        }

        @Override
        protected void paintComponent(Graphics g) {
            super.paintComponent(g);
            if (pozadinaSlika != null) {
                g.drawImage(pozadinaSlika, 0, 0, getWidth(), getHeight(), this);
            }
        }
    }

    public MainGUI() {
        bioskop = new Bioskop("CineStar");
        ucitajInicijalnePodatke();

        setTitle("CineStar - Upravljanje Bioskopom");
        setSize(800, 550);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);

        BackgroundJPanel glavniPanel = new BackgroundJPanel();
        glavniPanel.setLayout(new BorderLayout(10, 10));
       
        glavniPanel.setBorder(BorderFactory.createEmptyBorder(75, 110, 75, 110));

      
        textPane = new JTextPane();
        textPane.setOpaque(false);
        textPane.setEditable(false);
        textPane.putClientProperty(JTextPane.HONOR_DISPLAY_PROPERTIES, Boolean.TRUE);
        
       
        textPane.setFont(new Font("Segoe UI", Font.BOLD, 12));
        textPane.setForeground(new Color(50, 15, 5)); 

        JScrollPane scrollPane = new JScrollPane(textPane);
        scrollPane.setOpaque(false);
        scrollPane.getViewport().setOpaque(false);
        scrollPane.setBorder(null);
        glavniPanel.add(scrollPane, BorderLayout.CENTER);

        JPanel dugmadiPanel = new JPanel();
        dugmadiPanel.setLayout(new GridLayout(1, 3, 15, 0));
        dugmadiPanel.setOpaque(false);

       
        Color dugmePozadina = new Color(255, 255, 0);
        Color dugmeTekst = new Color(20, 20, 20);

        JButton btnRepertoar = kreirajDugme("Repertoar", dugmePozadina, dugmeTekst);
        JButton btnRezervisi = kreirajDugme("Rezerviši", dugmePozadina, dugmeTekst);
        JButton btnKarte = kreirajDugme("Prodate Karte", dugmePozadina, dugmeTekst);

        dugmadiPanel.add(btnRepertoar);
        dugmadiPanel.add(btnRezervisi);
        dugmadiPanel.add(btnKarte);

        glavniPanel.add(dugmadiPanel, BorderLayout.SOUTH);
        add(glavniPanel);

        btnRepertoar.addActionListener(e -> prikaziRepertoarGUI());
        btnRezervisi.addActionListener(e -> rezervisiKartuGUI());
        btnKarte.addActionListener(e -> prikaziProdateKarteGUI());

        prikaziRepertoarGUI();
    }

    private JButton kreirajDugme(String tekst, Color pozadina, Color tekstBoja) {
        JButton btn = new JButton(tekst);
        btn.setBackground(pozadina);
        btn.setForeground(tekstBoja);
        btn.setFont(new Font("Segoe UI", Font.BOLD, 13));
        btn.setFocusPainted(false);
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
      
        btn.setBorder(BorderFactory.createLineBorder(new Color(160, 110, 50), 1));
        return btn;
    }

    private void ucitajInicijalnePodatke() {
        
        Film f1 = new Film("🎥 Avatar: Put vode", "SF / Avantura", 192);
        Film f2 = new Film("🎥 Oppenheimer", "Biografski / Drama", 180);
        Film f3 = new Film("🎥 Dina: Drugi deo", "SF / Akcija", 166);
        Film f4 = new Film("🎥 Džon Vik 4", "Akcija / Triler", 169);
        Film f5 = new Film("🎥 Barbie", "Komedija / Fantazija", 114);

        Sala s1 = new Sala(1, 120);
        Sala s2 = new Sala(2, 90);
        Sala s3 = new Sala(3, 100);

        Projekcija p1 = new Projekcija2D(f2, s2, "17:30", 500.0);
        Projekcija p2 = new Projekcija3D(f1, s1, "20:30", 600.0, 200.0);
        Projekcija p3 = new Projekcija3D(f3, s1, "19:00", 650.0, 200.0);
        Projekcija p4 = new Projekcija2D(f4, s3, "21:45", 550.0);
        Projekcija p5 = new Projekcija2D(f5, s3, "16:00", 450.0);

        bioskop.dodajProjekciju(p1);
        bioskop.dodajProjekciju(p2);
        bioskop.dodajProjekciju(p3);
        bioskop.dodajProjekciju(p4);
        bioskop.dodajProjekciju(p5);
    }

    private void postaviTekstCentrirano(String tekst) {
        javax.swing.text.StyledDocument doc = textPane.getStyledDocument();
        textPane.setText(tekst);
        javax.swing.text.SimpleAttributeSet center = new javax.swing.text.SimpleAttributeSet();
        javax.swing.text.StyleConstants.setAlignment(center, javax.swing.text.StyleConstants.ALIGN_CENTER);
        doc.setParagraphAttributes(0, doc.getLength(), center, false);
    }

    private void prikaziRepertoarGUI() {
        StringBuilder sb = new StringBuilder("🍿🎥🎬 AKTUELNI REPERTOAR 🍿🎥🎬 \n\n");
        ArrayList<Projekcija> projekcije = bioskop.getProjekcije();
        for (int i = 0; i < projekcije.size(); i++) {
            sb.append((i + 1) + ". " + projekcije.get(i).toString() + "\n\n");
        }
        postaviTekstCentrirano(sb.toString().trim());
    }

    private void rezervisiKartuGUI() {
        ArrayList<Projekcija> projekcije = bioskop.getProjekcije();
        if (projekcije.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Nema dostupnih projekcija!", "Greška", JOptionPane.ERROR_MESSAGE);
            return;
        }

        String izborStr = JOptionPane.showInputDialog(this, "Unesite redni broj projekcije (1 do " + projekcije.size() + "):");
        if (izborStr == null) return;

        try {
            int izbor = Integer.parseInt(izborStr) - 1;
            if (izbor >= 0 && izbor < projekcije.size()) {
                Projekcija izabranaProjekcija = projekcije.get(izbor);

                String sedisteStr = JOptionPane.showInputDialog(this, "Unesite broj sedišta:");
                if (sedisteStr == null) return;
                int sediste = Integer.parseInt(sedisteStr);

                bioskop.rezervisiKartu(izabranaProjekcija, sediste);
                JOptionPane.showMessageDialog(this, "Karta je uspešno rezervisana!", "Uspeh", JOptionPane.INFORMATION_MESSAGE);
                prikaziProdateKarteGUI();
            } else {
                JOptionPane.showMessageDialog(this, "Neispravan redni broj projekcije!", "Greška", JOptionPane.ERROR_MESSAGE);
            }
        } catch (NumberFormatException ex) {
            JOptionPane.showMessageDialog(this, "Molimo unesite validan broj!", "Greška", JOptionPane.ERROR_MESSAGE);
        }
    }

    private void prikaziProdateKarteGUI() {
        StringBuilder sb = new StringBuilder("EVIDENCIJA PRODATIH KARATA \n\n");
        ArrayList<Karta> karte = bioskop.getProdateKarte();
        if (karte.isEmpty()) {
            sb.append("Trenutno nema prodatih karata.");
        } else {
            for (int i = 0; i < karte.size(); i++) {
                sb.append((i + 1) + ". " + karte.get(i).toString() + "\n");
            }
        }
        postaviTekstCentrirano(sb.toString().trim());
    }

    public static void main(String[] args) {
        EventQueue.invokeLater(() -> {
            new MainGUI().setVisible(true);
        });
    }
}