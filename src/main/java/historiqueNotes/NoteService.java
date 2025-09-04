package historiqueNotes;

import java.time.Instant;
import java.util.List;
import java.util.stream.Collectors;

public class NoteService {

    private List<Note> notes;

    public NoteService(List<Note> notes) {
        this.notes = notes;
    }

    public double getExamGrade(Examen examen, Etudiant etudiant, Instant t) {
        return notes.stream()
                .filter(note -> note.getExamen().equals(examen) && note.getEtudiant().equals(etudiant))
                .mapToDouble(note -> note.getValeurNote(t))
                .findFirst()
                .getAsDouble();
    }

    public double getCourseGrade(Matiere matiere, Etudiant etudiant, Instant t) {
        List<Note> notesEtudiant = notes.stream()
                .filter(note -> note.getExamen().getMatiere().equals(matiere) && note.getEtudiant().equals(etudiant))
                .collect(Collectors.toList());

        double NoteTotal = 0;
        int totalCoefficient = 0;
        for (Note note : notesEtudiant) {
            double valeur = note.getValeurNote(t);
            int coefficient = note.getExamen().getCoefficient();
            NoteTotal += valeur * coefficient;
            totalCoefficient += coefficient;
        }

        return (totalCoefficient > 0) ? NoteTotal / totalCoefficient : 0.0;
    }
}