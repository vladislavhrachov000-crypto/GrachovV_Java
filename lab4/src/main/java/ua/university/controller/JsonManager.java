package ua.university.controller;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import ua.university.model.University;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;

/**
 * Відповідає за запис університету у формат json, збереження у файл,
 * зчитування файлу та відновлення об'єкта University.
 */
public class JsonManager {

    private final Gson gson = new GsonBuilder().setPrettyPrinting().create();

    public String toJson(University university) {
        return gson.toJson(university);
    }

    public University fromJson(String json) {
        return gson.fromJson(json, University.class);
    }

    public void writeToFile(University university, Path path) throws IOException {
        Files.writeString(path, toJson(university), StandardCharsets.UTF_8);
    }

    public University readFromFile(Path path) throws IOException {
        String json = Files.readString(path, StandardCharsets.UTF_8);
        return fromJson(json);
    }
}
