package ua.university.controller;

import ua.university.model.University;

public class UniversityCreator extends UnitCreator<University> {

    private final FacultyCreator facultyCreator;
    private final int facultyCount;

    public UniversityCreator(HumanCreator headCreator, FacultyCreator facultyCreator, int facultyCount) {
        super("Університет", headCreator);
        this.facultyCreator = facultyCreator;
        this.facultyCount = facultyCount;
    }

    @Override
    public University create() {
        University unit = new University(nextName(), headCreator.create());
        for (int i = 0; i < facultyCount; i++) {
            unit.add(facultyCreator.create());
        }
        return unit;
    }
}
