import java.util.ArrayList;
import java.util.List;

public class Ctenar {
    private String jmeno;
    private String prijmeni;
    private int vek;
    private List<Kniha> seznamPujcenychKnih;

    public Ctenar(String jmeno, String prijmeni, int vek) {
        this.jmeno = jmeno;
        this.prijmeni = prijmeni;
        this.vek = vek;
        this.seznamPujcenychKnih = new ArrayList<>();
    }

    public String getJmeno() { return jmeno; }
    public void setJmeno(String jmeno) { this.jmeno = jmeno; }

    public String getPrijmeni() { return prijmeni; }
    public void setPrijmeni(String prijmeni) { this.prijmeni = prijmeni; }

    public int getVek() { return vek; }
    public void setVek(int vek) { this.vek = vek; }

    public List<Kniha> getSeznamPujcenychKnih() { return seznamPujcenychKnih; }

    public void pridejKnihu(Kniha kniha) {
        seznamPujcenychKnih.add(kniha);
    }

    public void odeberKnihu(Kniha kniha) {
        seznamPujcenychKnih.remove(kniha);
    }

    @Override
    public String toString() {
        return jmeno + " " + prijmeni + " (" + vek + " let) – půjčené knihy: " + seznamPujcenychKnih.toString();
    }
}
