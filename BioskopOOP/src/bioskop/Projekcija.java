package bioskop;

public abstract class Projekcija {
    protected Film film;
    protected Sala sala;
    protected String vreme;
    protected double osnovnaCena;

    public Projekcija(Film film, Sala sala, String vreme, double osnovnaCena) {
        setFilm(film);
        setSala(sala);
        setVreme(vreme);
        setOsnovnaCena(osnovnaCena);
    }

    // Apstraktna metoda - polimorfizam
    public abstract double izracunajCenu();

    public Film getFilm() {
        return film;
    }

    public void setFilm(Film film) {
        if (film != null) {
            this.film = film;
        }
    }

    public Sala getSala() {
        return sala;
    }

    public void setSala(Sala sala) {
        if (sala != null) {
            this.sala = sala;
        }
    }

    public String getVreme() {
        return vreme;
    }

    public void setVreme(String vreme) {
        this.vreme = vreme;
    }

    public double getOsnovnaCena() {
        return osnovnaCena;
    }

    public void setOsnovnaCena(double osnovnaCena) {
        if (osnovnaCena > 0) {
            this.osnovnaCena = osnovnaCena;
        } else {
            this.osnovnaCena = 500.0;
        }
    }

    @Override
    public String toString() {
        return film + " | " + sala + " | Vreme: " + vreme;
    }
}