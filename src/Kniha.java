public class Kniha {
    private String nazev;
    private Autor autor;
    private int rokVydani;
    private String isbn;
    private int pocetStran;

    public Kniha(String nazev, Autor autor, int rokVydani, String isbn, int pocetStran) {
        this.nazev = nazev;
        this.autor = autor;
        this.rokVydani = rokVydani;
        this.isbn = isbn;
        this.pocetStran = pocetStran;
    }

    public String getNazev() { return nazev; }
    public void setNazev(String nazev) { this.nazev = nazev; }

    public Autor getAutor() { return autor; }
    public void setAutor(Autor autor) { this.autor = autor; }

    public int getRokVydani() { return rokVydani; }
    public void setRokVydani(int rokVydani) { this.rokVydani = rokVydani; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public int getPocetStran() { return pocetStran; }
    public void setPocetStran(int pocetStran) { this.pocetStran = pocetStran; }

    @Override
    public String toString() {
        return "Název: " + nazev +
                ", Autor: [" + autor + "]" +
                ", Rok vydání: " + rokVydani +
                ", ISBN: " + isbn +
                ", Počet stran: " + pocetStran;
    }
}
