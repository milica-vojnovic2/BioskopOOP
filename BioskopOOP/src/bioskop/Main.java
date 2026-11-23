package bioskop;

//za konzolu

public class Main {
    public static void main(String[] args) {
        Bioskop bioskop = new Bioskop("CineStar MegaMall");

        Film f1 = new Film("Avatar: Put vode", "SF / Avantura", 192);
        Film f2 = new Film("Oppenheimer", "Biografski / Drama", 180);

        Sala s1 = new Sala(1, 120);
        Sala s2 = new Sala(2, 90);

        Projekcija p1 = new Projekcija2D(f2, s2, "17:30", 500.0);
        Projekcija p2 = new Projekcija3D(f1, s1, "20:30", 600.0, 200.0);

        bioskop.dodajProjekciju(p1);
        bioskop.dodajProjekciju(p2);

        bioskop.prikaziRepertoar();

        System.out.println("\n PROCES REZERVACIJE:");
        bioskop.rezervisiKartu(p1, 14);
        bioskop.rezervisiKartu(p2, 8);

        bioskop.prikaziProdateKarte();

        System.out.println("\nTESTIRANJE POPUSTA:");
        Karta popustKarta = new Karta(p2, 9);
        double cenaSaPopustom = popustKarta.izracunajCenuSaPopustom(15.0);
        System.out.println("Redovna cena karte: " + popustKarta.getFinalnaCena() + " RSD");
        System.out.printf("Cena karte sa 15%% popusta: %.2f RSD%n", cenaSaPopustom);
    }
}