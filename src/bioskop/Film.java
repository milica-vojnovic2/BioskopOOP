package bioskop;

public class Film {
    private String naziv;
    private String zanr;
    private int trajanjeMinuta;

    public Film(String naziv, String zanr, int trajanjeMinuta) {
        setNaziv(naziv);
        setZanr(zanr);
        setTrajanjeMinuta(trajanjeMinuta);
    }

    public String getNaziv() {
        return naziv;
    }

    public void setNaziv(String naziv) {
        if (naziv != null && !naziv.trim().isEmpty()) {
            this.naziv = naziv;
        } else {
            this.naziv = "Nepoznat film";
        }
    }

    public String getZanr() {
        return zanr;
    }

    public void setZanr(String zanr) {
        this.zanr = zanr;
    }

    public int getTrajanjeMinuta() {
        return trajanjeMinuta;
    }

    public void setTrajanjeMinuta(int trajanjeMinuta) {
        if (trajanjeMinuta > 0) {
            this.trajanjeMinuta = trajanjeMinuta;
        } else {
            this.trajanjeMinuta = 90;
        }
    }

    @Override
    public String toString() {
        return naziv + " (" + zanr + ", " + trajanjeMinuta + " min)";
    }
}