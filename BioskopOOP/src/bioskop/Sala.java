package bioskop;

public class Sala {
    private int brojSale;
    private int kapacitet;

    public Sala(int brojSale, int kapacitet) {
        setBrojSale(brojSale);
        setKapacitet(kapacitet);
    }

    public int getBrojSale() {
        return brojSale;
    }

    public void setBrojSale(int brojSale) {
        if (brojSale > 0) {
            this.brojSale = brojSale;
        } else {
            this.brojSale = 1;
        }
    }

    public int getKapacitet() {
        return kapacitet;
    }

    public void setKapacitet(int kapacitet) {
        if (kapacitet > 0) {
            this.kapacitet = kapacitet;
        } else {
            this.kapacitet = 50;
        }
    }

    @Override
    public String toString() {
        return "Sala " + brojSale + " (Kapacitet: " + kapacitet + " mesta)";
    }
}