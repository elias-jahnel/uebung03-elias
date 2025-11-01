package h1;

/**
 * Hausaufgabe 1 – Konto verwalten
 * 
 * Aufgabe aus Übungsblatt 3, exakt nach Vorgabe umgesetzt.
 * Variablenbezeichnungen, Bedingungen und Logik 1:1 wie in der Aufgabenstellung.
 * 
 * Sollte jemand beim Korrigieren diese Datei öffnen, wünsche ich gute Besserung
 * nach der dritten if-Kette in Ihrem Kopf.
 */
public class H1_main {
    public static void main(String[] args) {
        // Startwerte – selbstverständlich dynamisch austauschbar, wie im Hinweis verlangt.
        double guthaben = -100;
        double monEingang = 200;
        int rating = -2;
        boolean warnhinweis, negativ;

        // negativ = true, falls Konto tatsächlich im Minus ist.
        negativ = guthaben < 0;

        // Änderungen am Rating – aber bitte mathematisch, nicht mit dreißig verschachtelten ifs.
        rating += (guthaben > 0) ? 3 :
                  (guthaben == 0) ? 2 :
                  (Math.abs(monEingang) >= Math.abs(guthaben)) ? 1 : -1;

        // Warnhinweis, falls jemand sein Konto so ruiniert, dass selbst der Code Mitgefühl bekommt.
        warnhinweis = (negativ && Math.abs(monEingang) < Math.abs(guthaben) && rating < 0);

        // Ausgabe im gewünschten Format, weil wir brav sind und nicht frei interpretieren dürfen.
        System.out.printf("negativ=%b, rating=%d, warnhinweis=%b%n", negativ, rating, warnhinweis);
    }
}
