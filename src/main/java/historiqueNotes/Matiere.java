package historiqueNotes;

public class Matiere {
    private int id;
    private String label;
    private int credits;
    private Enseignant enseignant;

    public Matiere(int id, String label, int credits, Enseignant teacher) {
        this.id = id;
        this.label = label;
        this.credits = credits;
        this.enseignant = teacher;
    }

    public int getId() {
        return id;
    }
    public String getLabel() {
        return label;
    }
    public int getCredits() {
        return credits;
    }
    public Enseignant getEnseignant() {
        return enseignant;
    }
}
