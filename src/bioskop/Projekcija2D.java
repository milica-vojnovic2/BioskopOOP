package bioskop;

public class Projekcija2D extends Projekcija {

    public Projekcija2D(Film film, Sala sala, String vreme, double osnovnaCena) {
        super(film, sala, vreme, osnovnaCena);
    }

    @Override
    public double izracunajCenu() {
        return getOsnovnaCena();
    }

    @Override
    public String toString() {
        return "[2D] " + super.toString() + " | Cena: " + izracunajCenu() + " RSD";
    }
}