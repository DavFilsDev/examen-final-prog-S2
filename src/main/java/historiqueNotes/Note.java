package historiqueNotes;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

public class Note {
    private Etudiant etudiant;
    private Examen examen;
    private List<HistoriqueNotes> historiquesNotes = new ArrayList<>();

    public Note(Etudiant etudiant, Examen examen, double valeurInitiale, String motif, Instant date) {
        this.etudiant = etudiant;
        this.examen = examen;
        this.historiquesNotes.add(new HistoriqueNotes(valeurInitiale, motif, date));
    }

    public void addChange(double newValue, String motif, Instant date) {
        historiquesNotes.add(new HistoriqueNotes(newValue, motif, date));
    }

    public double getValeurNote(Instant t) {
        return historiquesNotes.stream()
                .filter(h -> !h.date.isAfter(t))
                .reduce((first, second) -> second)
                .map(h -> h.valeur)
                .orElse(0.0);
    }

    public Etudiant getEtudiant() {
        return etudiant;
    }
    public Examen getExamen() {
        return examen;
    }
}
