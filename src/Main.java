import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Knihovna knihovna = new Knihovna();
        Scanner sc = new Scanner(System.in);

        // Ukázková data
        Autor autor1 = new Autor("Karel", "Čapek", 1890);
        Autor autor2 = new Autor("Božena", "Němcová", 1820);

        Kniha k1 = new Kniha("R.U.R.", autor1, 1920, "1111", 250);
        Kniha k2 = new Kniha("Babička", autor2, 1855, "2222", 300);

        knihovna.pridejKnihu(k1);
        knihovna.pridejKnihu(k2);

        Ctenar c1 = new Ctenar("Jan", "Novák", 25);
        knihovna.zaregistrujCtenare(c1);

        boolean run = true;
        while (run) {
            System.out.println("\n=== MENU KNIHOVNY ===");
            System.out.println("1. Přidat knihu");
            System.out.println("2. Přidat čtenáře");
            System.out.println("3. Vypsat knihy");
            System.out.println("4. Vypsat čtenáře");
            System.out.println("5. Vypůjčit knihu");
            System.out.println("6. Vrátit knihu");
            System.out.println("7. Vyhledat knihu podle názvu");
            System.out.println("0. Konec");
            System.out.print("Volba: ");
            int volba = sc.nextInt();
            sc.nextLine();

            switch (volba) {
                case 1 -> {
                    System.out.print("Název: ");
                    String nazev = sc.nextLine();
                    System.out.print("Autor jméno: ");
                    String aj = sc.nextLine();
                    System.out.print("Autor příjmení: ");
                    String ap = sc.nextLine();
                    System.out.print("Rok narození autora: ");
                    int rn = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Rok vydání: ");
                    int rv = sc.nextInt();
                    sc.nextLine();
                    System.out.print("ISBN: ");
                    String isbn = sc.nextLine();
                    System.out.print("Počet stran: ");
                    int ps = sc.nextInt();
                    sc.nextLine();
                    Autor a = new Autor(aj, ap, rn);
                    Kniha k = new Kniha(nazev, a, rv, isbn, ps);
                    knihovna.pridejKnihu(k);
                }
                case 2 -> {
                    System.out.print("Jméno: ");
                    String j = sc.nextLine();
                    System.out.print("Příjmení: ");
                    String p = sc.nextLine();
                    System.out.print("Věk: ");
                    int v = sc.nextInt();
                    sc.nextLine();
                    knihovna.zaregistrujCtenare(new Ctenar(j, p, v));
                }
                case 3 -> knihovna.vypisKnihy();
                case 4 -> knihovna.vypisCtenare();
                case 5 -> {
                    System.out.print("Jméno čtenáře: ");
                    String jmeno = sc.nextLine();
                    System.out.print("Název knihy: ");
                    String nazevKnihy = sc.nextLine();

                    Ctenar ctenar = null;
                    for (Ctenar c : knihovna.getSeznamCtenaru()) {
                        if (c.getJmeno().equalsIgnoreCase(jmeno)) {
                            ctenar = c;
                            break;
                        }
                    }

                    Kniha kniha = null;
                    for (Kniha k : knihovna.vyhledejPodleNazvu(nazevKnihy)) {
                        kniha = k;
                        break;
                    }

                    if (ctenar != null && kniha != null)
                        knihovna.vypujcKnihu(ctenar, kniha);
                    else
                        System.out.println("Čtenář nebo kniha nenalezena.");
                }
                case 6 -> {
                    System.out.print("Jméno čtenáře: ");
                    String jmeno = sc.nextLine();
                    System.out.print("Název knihy: ");
                    String nazevKnihy = sc.nextLine();

                    Ctenar ctenar = null;
                    for (Ctenar c : knihovna.getSeznamCtenaru()) {
                        if (c.getJmeno().equalsIgnoreCase(jmeno)) {
                            ctenar = c;
                            break;
                        }
                    }

                    if (ctenar == null) {
                        System.out.println("Čtenář nenalezen.");
                        break;
                    }

                    Kniha kniha = null;
                    for (Kniha k : ctenar.getSeznamPujcenychKnih()) {
                        if (k.getNazev().equalsIgnoreCase(nazevKnihy)) {
                            kniha = k;
                            break;
                        }
                    }

                    if (kniha != null)
                        knihovna.vratKnihu(ctenar, kniha);
                    else
                        System.out.println("Tento čtenář tuto knihu nemá.");
                }
                case 7 -> {
                    System.out.print("Zadej název knihy: ");
                    String nazev = sc.nextLine();
                    var vysl = knihovna.vyhledejPodleNazvu(nazev);
                    if (vysl.isEmpty()) System.out.println("Kniha nenalezena.");
                    else vysl.forEach(System.out::println);
                }
                case 0 -> run = false;
                default -> System.out.println("Neplatná volba.");
            }
        }
    }
}
