package historiqueNotes;

import java.time.LocalDate;

public class Tuteur extends Person {
    private String descriptionDeLien;

    public Tuteur(int id, String nom, String prenom, LocalDate dateNaissance, String email, String telephone, String relation) {
        super(id, nom, prenom, dateNaissance, email, telephone);
        this.descriptionDeLien = relation;
    }

    public String getDescriptionDeLien() {
        return descriptionDeLien;
    }
}
