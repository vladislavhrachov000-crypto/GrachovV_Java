package ua.university.controller;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;
import ua.university.Run;
import ua.university.model.Department;
import ua.university.model.Faculty;
import ua.university.model.Group;
import ua.university.model.University;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class JsonManagerTest {

    @TempDir
    Path tempDir;

    private final JsonManager jsonManager = new JsonManager();

    @Test
    void oldUniversityShouldEqualNewUniversityAfterWritingAndReadingFile() throws IOException {
        University oldUniversity = Run.createTypycalUniversity();
        Path file = tempDir.resolve("university.json");

        jsonManager.writeToFile(oldUniversity, file);
        assertTrue(Files.exists(file), "Файл json повинен бути створений");

        University newUniversity = jsonManager.readFromFile(file);

        assertTrue(oldUniversity.equals(newUniversity), "Університети повинні бути еквівалентні");
        assertEquals(oldUniversity.hashCode(), newUniversity.hashCode());
    }

    @Test
    void universityShouldBeRestoredFromJsonString() {
        University oldUniversity = Run.createTypycalUniversity();

        String json = jsonManager.toJson(oldUniversity);
        University newUniversity = jsonManager.fromJson(json);

        assertEquals(oldUniversity, newUniversity);
    }

    @Test
    void everySubdivisionShouldContainTwoLowerSubdivisions() {
        University university = Run.createTypycalUniversity();

        assertEquals(2, university.getChildren().size());
        for (Faculty faculty : university.getChildren()) {
            assertEquals(2, faculty.getChildren().size());
            for (Department department : faculty.getChildren()) {
                assertEquals(2, department.getChildren().size());
                for (Group group : department.getChildren()) {
                    assertEquals(2, group.getChildren().size());
                }
            }
        }
    }
}
