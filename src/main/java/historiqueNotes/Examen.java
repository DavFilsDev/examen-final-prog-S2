package historiqueNotes;

import java.time.Instant;

public class Examen {
    private int id;
    private String titre;
    private Matiere matiere;
    private Instant date;
    private int coefficient;

    public Examen(int id, String titre, Matiere matiere, Instant date, int coefficient) {
        this.id = id;
        this.titre = titre;
        this.matiere = matiere;
        this.date = date;
        this.coefficient = coefficient;
    }

    public int getId() {
        return id;
    }
    public String getTitre() {
        return titre;
    }
    public Matiere getMatiere() {
        return matiere;
    }
    public Instant getDate() {
        return date;
    }
    public int getCoefficient() {
        return coefficient;
    }
}
