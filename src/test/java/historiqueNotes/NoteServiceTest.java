package historiqueNotes;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.time.Instant;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class NoteServiceTest {

    private Etudiant etudiant;
    private Matiere matiere;
    private Examen examen1, examen2;
    private Note note1, note2;
    private NoteService noteService;
    private Instant now;

    @BeforeEach
    void setUp() {
        Enseignant enseignant = new Enseignant(1, "Rakoto", "Jean", LocalDate.of(1980, 5, 12), "rakoto@univ.mg", "0321234567", "Back-end");
        Tuteur tuteur = new Tuteur(1, "Randria", "Hery", LocalDate.of(1975, 3, 2), "hery@tutor.mg", "0331112233", "Père");
        etudiant = new Etudiant(1, "Rabe", "Tojo", LocalDate.of(2003, 1, 15), "tojo@student.mg", "0344455566", "K1", tuteur);
        matiere = new Matiere(1, "PROG2", 6, enseignant);
        examen1 = new Examen(1, "Devoir maison", matiere, Instant.parse("2025-05-10T10:00:00Z"), 2);
        examen2 = new Examen(2, "Examen final", matiere, Instant.parse("2025-06-15T08:00:00Z"), 3);
        note1 = new Note(etudiant, examen1, 12, "Première note", Instant.parse("2025-05-10T12:00:00Z"));
        note1.addChange(14, "Correction après réclamation", Instant.parse("2025-05-11T09:00:00Z"));
        note2 = new Note(etudiant, examen2, 10, "Première note", Instant.parse("2025-06-15T12:00:00Z"));

        List<Note> notes = new ArrayList<>();
        notes.add(note1);
        notes.add(note2);

        noteService = new NoteService(notes);
        now = Instant.parse("2025-07-01T00:00:00Z");
    }

    @Test
    void testGetExamGrade_noteInitial() {
        double valeurNote = noteService.getExamGrade(examen1, etudiant, Instant.parse("2025-05-10T13:00:00Z"));
        assertEquals(12, valeurNote);
    }

    @Test
    void testGetExamGrade_apresCorrection() {
        double valeurNote = noteService.getExamGrade(examen1, etudiant, now);
        assertEquals(14, valeurNote);
    }

    @Test
    void testGetCourseGrade() {
        double noteMatiere = noteService.getCourseGrade(matiere, etudiant, now);
        // (14*2 + 10*3) / 5 = 11.6
        assertEquals(11.6, noteMatiere, 0.01);
    }

    @Test
    void testGetCourseGrade_pasDeNote() {
        Matiere matierePasDenote = new Matiere(2, "Math", 4, new Enseignant(2, "Rasoa", "Lala", LocalDate.of(1985, 7, 22), "lala@univ.mg", "0328889999", "Math"));
        double resultat = noteService.getCourseGrade(matierePasDenote, etudiant, now);
        assertEquals(0.0, resultat);
    }
}