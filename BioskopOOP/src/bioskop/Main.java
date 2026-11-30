package bioskop;

public class Main {
    public static void main(String[] args) {
        Bioskop bioskop = new Bioskop("CineStar Zrenjanin");

        // Repertoar filmova
        Film f1 = new Film("🎥 Avatar: Put vode", "SF / Avantura", 192);
        Film f2 = new Film("🎥 Oppenheimer", "Biografski / Drama", 180);
        Film f3 = new Film("🎥 Dina: Drugi deo", "SF / Akcija", 166);
        Film f4 = new Film("🎥 Džon Vik 4", "Akcija / Triler", 169);
        Film f5 = new Film("🎥 Barbie", "Komedija / Fantazija", 114);

        // sale
        Sala s1 = new Sala(1, 120);
        Sala s2 = new Sala(2, 90);
        Sala s3 = new Sala(3, 100);

        // projekcije za sve filmove (2D i 3D)
        Projekcija p1 = new Projekcija2D(f2, s2, "17:30", 500.0);
        Projekcija p2 = new Projekcija3D(f1, s1, "20:30", 600.0, 200.0);
        Projekcija p3 = new Projekcija3D(f3, s1, "19:00", 650.0, 200.0);
        Projekcija p4 = new Projekcija2D(f4, s3, "21:45", 550.0);
        Projekcija p5 = new Projekcija2D(f5, s3, "16:00", 450.0);

        // projekcije u bioskop
        bioskop.dodajProjekciju(p1);
        bioskop.dodajProjekciju(p2);
        bioskop.dodajProjekciju(p3);
        bioskop.dodajProjekciju(p4);
        bioskop.dodajProjekciju(p5);

        bioskop.prikaziRepertoar();

        System.out.println("\n PROCES REZERVACIJE:");
        bioskop.rezervisiKartu(p1, 14);
        bioskop.rezervisiKartu(p2, 8);
        bioskop.rezervisiKartu(p3, 22);

        bioskop.prikaziProdateKarte();

        System.out.println("\nTESTIRANJE POPUSTA:");
        Karta popustKarta = new Karta(p2, 9);
        double cenaSaPopustom = popustKarta.izracunajCenuSaPopustom(15.0);
        System.out.println("Redovna cena karte: " + popustKarta.getFinalnaCena() + " RSD");
        System.out.printf("Cena karte sa 15%% popusta: %.2f RSD%n", cenaSaPopustom);
    }
}