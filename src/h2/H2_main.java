package h2;

/**
 * Hausaufgabe 2 – Schaltjahre
 *
 * Dieses Programm entscheidet, ob eine Jahreszahl ein Schaltjahr ist.
 * Die Formel ist exakt dieselbe, die jede Suchmaschine seit zwanzig Jahren ausspuckt,
 * aber immerhin dürfen wir sie hier noch einmal in Java abschreiben.
 */
public class H2_main {
    public static void main(String[] args) {
        int jahr = 2000; // darf selbstverständlich variiert werden – dynamische Werte laut Hinweis
        boolean schalt;

        // Eine der ältesten Regeln der Informatik: Wenn etwas durch 400 teilbar ist, hat es Glück.
        schalt = (jahr % 4 == 0) && ((jahr % 100 != 0) || (jahr % 400 == 0));

        // Exakt formatiert, damit kein Testskript wegen eines fehlenden Leerzeichens nervt.
        System.out.printf("%d ist%s ein Schaltjahr%n", jahr, schalt ? "" : " kein");
    }
}
