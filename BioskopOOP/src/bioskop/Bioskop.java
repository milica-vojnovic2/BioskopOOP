package bioskop;

import java.util.ArrayList;

public class Bioskop {
    private String nazivBioskopa;
    private ArrayList<Projekcija> projekcije;
    private ArrayList<Karta> prodateKarte;

    public Bioskop(String nazivBioskopa) {
        this.nazivBioskopa = nazivBioskopa;
        this.projekcije = new ArrayList<>();
        this.prodateKarte = new ArrayList<>();
    }

    public void dodajProjekciju(Projekcija p) {
        if (p != null) {
            projekcije.add(p);
        }
    }

    public void rezervisiKartu(Projekcija p, int sediste) {
        if (p != null) {
            Karta k = new Karta(p, sediste);
            prodateKarte.add(k);
            System.out.println("Uspešno izdata: " + k);
        }
    }

    public void prikaziRepertoar() {
        System.out.println("REPERTOAR ZA " + nazivBioskopa.toUpperCase() + " ===");
        for (int i = 0; i < projekcije.size(); i++) {
            System.out.println((i + 1) + ". " + projekcije.get(i));
        }
    }
    
    public ArrayList<Projekcija> getProjekcije() {
        return projekcije;
    }
    
    public ArrayList<Karta> getProdateKarte() {
        return prodateKarte;
    }

    public void prikaziProdateKarte() {
        System.out.println("\n EVIDENCIJA PRODATIH KARATA");
        if (prodateKarte.isEmpty()) {
            System.out.println("Nema prodate karte.");
        } else {
            for (Karta k : prodateKarte) {
                System.out.println(k);
            }
        }
    }
}