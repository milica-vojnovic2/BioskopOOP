package bioskop;

public class Projekcija3D extends Projekcija {
    private double cenaNaocara;

    public Projekcija3D(Film film, Sala sala, String vreme, double osnovnaCena, double cenaNaocara) {
        super(film, sala, vreme, osnovnaCena);
        setCenaNaocara(cenaNaocara);
    }

    public double getCenaNaocara() {
        return cenaNaocara;
    }

    public void setCenaNaocara(double cenaNaocara) {
        if (cenaNaocara >= 0) {
            this.cenaNaocara = cenaNaocara;
        } else {
            this.cenaNaocara = 150.0;
        }
    }

    @Override
    public double izracunajCenu() {
        return getOsnovnaCena() + cenaNaocara;
    }

    @Override
    public String toString() {
        return "[3D] " + super.toString() + " | Doplata za naočare: " + cenaNaocara + " RSD | Ukupna cena: " + izracunajCenu() + " RSD";
    }
}