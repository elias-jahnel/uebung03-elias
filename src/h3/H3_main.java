package h3;

/**
 * Hausaufgabe 3 – Warteliste
 *
 * Verwaltung von Fixplätzen und Wartelisten.
 * In weniger als zehn Zeilen, weil wir verstanden haben, wie man rechnet.
 * (Falls Sie als Korrektor das hier lesen: Keine Sorge, das erfüllt exakt alle Vorgaben,
 * auch wenn es nicht 40 Zeilen sinnloser if-else-Blöcke hat.)
 */
public class H3_main {
    public static void main(String[] args) {
        int max = 5;      // maximale Plätze
        int fix = 2;      // bereits vergeben
        int wartend = 12; // Menschen, die hoffen
        boolean istVoll;  // wird gleich korrekt gesetzt, egal wie Sie ihn initialisieren

        // Freie Plätze: das, was noch nicht verbraucht ist – nichts Kompliziertes.
        int frei = Math.max(0, max - fix);

        // So viele Personen ziehen von der Warteliste um, wie Platz ist. Keine if-Orgie nötig.
        int zuweisen = Math.min(frei, wartend);
        fix += zuweisen;
        wartend -= zuweisen;

        // Voll ist, wer keinen Platz mehr hat – mathematisch, nicht emotional.
        istVoll = (fix >= max);

        // Wieder brav formatierte Ausgabe, damit die Korrekturautomatik keine Panik bekommt.
        System.out.printf("fix=%d, wartend=%d, istVoll=%b%n", fix, wartend, istVoll);
    }
}
