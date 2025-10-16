import java.util.ArrayList;
import java.util.List;

public class Knihovna {
    private List<Kniha> seznamKnih;
    private List<Ctenar> seznamCtenaru;

    public Knihovna() {
        seznamKnih = new ArrayList<>();
        seznamCtenaru = new ArrayList<>();
    }

    public void pridejKnihu(Kniha kniha) { seznamKnih.add(kniha); }
    public void odeberKnihu(Kniha kniha) { seznamKnih.remove(kniha); }

    public void zaregistrujCtenare(Ctenar ctenar) { seznamCtenaru.add(ctenar); }
    public void odeberCtenare(Ctenar ctenar) { seznamCtenaru.remove(ctenar); }

    public void vypujcKnihu(Ctenar ctenar, Kniha kniha) {
        if (seznamKnih.contains(kniha)) {
            ctenar.pridejKnihu(kniha);
            seznamKnih.remove(kniha);
            System.out.println("Kniha \"" + kniha.getNazev() + "\" byla půjčena čtenáři " + ctenar.getJmeno());
        } else {
            System.out.println("Kniha není dostupná!");
        }
    }

    public void vratKnihu(Ctenar ctenar, Kniha kniha) {
        if (ctenar.getSeznamPujcenychKnih().contains(kniha)) {
            ctenar.odeberKnihu(kniha);
            seznamKnih.add(kniha);
            System.out.println("Kniha \"" + kniha.getNazev() + "\" byla vrácena.");
        } else {
            System.out.println("Tento čtenář tuto knihu nemá.");
        }
    }

    // Vyhledávání
    public List<Kniha> vyhledejPodleNazvu(String nazev) {
        List<Kniha> nalezene = new ArrayList<>();
        for (Kniha k : seznamKnih)
            if (k.getNazev().equalsIgnoreCase(nazev))
                nalezene.add(k);
        return nalezene;
    }

    public List<Kniha> vyhledejPodleAutora(String jmeno) {
        List<Kniha> nalezene = new ArrayList<>();
        for (Kniha k : seznamKnih)
            if (k.getAutor().getJmeno().equalsIgnoreCase(jmeno) ||
                    k.getAutor().getPrijmeni().equalsIgnoreCase(jmeno))
                nalezene.add(k);
        return nalezene;
    }

    public Kniha vyhledejPodleISBN(String isbn) {
        for (Kniha k : seznamKnih)
            if (k.getIsbn().equals(isbn))
                return k;
        return null;
    }

    public void vypisKnihy() {
        if (seznamKnih.isEmpty())
            System.out.println("Knihovna je prázdná.");
        else
            seznamKnih.forEach(System.out::println);
    }

    public void vypisCtenare() {
        if (seznamCtenaru.isEmpty())
            System.out.println("Žádní registrovaní čtenáři.");
        else
            seznamCtenaru.forEach(System.out::println);
    }

    public List<Ctenar> getSeznamCtenaru() { return seznamCtenaru; }
}
