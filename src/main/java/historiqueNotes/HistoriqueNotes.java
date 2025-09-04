package historiqueNotes;

import java.time.Instant;

public class HistoriqueNotes {
    double valeur;
    String motif;
    Instant date;

    HistoriqueNotes(double valeur, String motif, Instant date) {
        this.valeur = valeur;
        this.motif = motif;
        this.date = date;
    }
}
