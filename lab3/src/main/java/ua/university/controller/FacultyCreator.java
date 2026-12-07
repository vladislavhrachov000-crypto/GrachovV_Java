package ua.university.controller;

import ua.university.model.Faculty;

public class FacultyCreator extends UnitCreator<Faculty> {

    private final DepartmentCreator departmentCreator;
    private final int departmentCount;

    public FacultyCreator(HumanCreator headCreator, DepartmentCreator departmentCreator, int departmentCount) {
        super("Факультет", headCreator);
        this.departmentCreator = departmentCreator;
        this.departmentCount = departmentCount;
    }

    @Override
    public Faculty create() {
        Faculty unit = new Faculty(nextName(), headCreator.create());
        for (int i = 0; i < departmentCount; i++) {
            unit.add(departmentCreator.create());
        }
        return unit;
    }
}
