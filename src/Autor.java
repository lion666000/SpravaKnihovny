public class Autor {
    private String jmeno;
    private String prijmeni;
    private int rokNarozeni;

    public Autor(String jmeno, String prijmeni, int rokNarozeni) {
        this.jmeno = jmeno;
        this.prijmeni = prijmeni;
        this.rokNarozeni = rokNarozeni;
    }

    public String getJmeno() { return jmeno; }
    public void setJmeno(String jmeno) { this.jmeno = jmeno; }

    public String getPrijmeni() { return prijmeni; }
    public void setPrijmeni(String prijmeni) { this.prijmeni = prijmeni; }

    public int getRokNarozeni() { return rokNarozeni; }
    public void setRokNarozeni(int rokNarozeni) { this.rokNarozeni = rokNarozeni; }

    @Override
    public String toString() {
        return "Jméno: " + jmeno + ", Příjmení: " + prijmeni + ", Rok narození: " + rokNarozeni;
    }
}
