package bioskop;

public class Karta implements Placanje {
    private Projekcija projekcija;
    private int brojSedista;
    private double finalnaCena;

    public Karta(Projekcija projekcija, int brojSedista) {
        setProjekcija(projekcija);
        setBrojSedista(brojSedista);
        this.finalnaCena = projekcija.izracunajCenu();
    }

    public Projekcija getProjekcija() {
        return projekcija;
    }

    public void setProjekcija(Projekcija projekcija) {
        if (projekcija != null) {
            this.projekcija = projekcija;
        }
    }

    public int getBrojSedista() {
        return brojSedista;
    }

    public void setBrojSedista(int brojSedista) {
        if (brojSedista > 0) {
            this.brojSedista = brojSedista;
        } else {
            this.brojSedista = 1;
        }
    }

    public double getFinalnaCena() {
        return finalnaCena;
    }

    @Override
    public double izracunajCenuSaPopustom(double popustProcenat) {
        if (popustProcenat > 0 && popustProcenat <= 100) {
            return finalnaCena - (finalnaCena * popustProcenat / 100.0);
        }
        return finalnaCena;
    }

    @Override
    public String toString() {
        return "Karta [Film: " + projekcija.getFilm().getNaziv() + 
               ", Vreme: " + projekcija.getVreme() + 
               ", Sedište: " + brojSedista + 
               ", Cena: " + finalnaCena + " RSD]";
    }
}