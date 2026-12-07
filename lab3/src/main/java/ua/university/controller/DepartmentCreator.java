package ua.university.controller;

import ua.university.model.Department;

public class DepartmentCreator extends UnitCreator<Department> {

    private final GroupCreator groupCreator;
    private final int groupCount;

    public DepartmentCreator(HumanCreator headCreator, GroupCreator groupCreator, int groupCount) {
        super("Кафедра", headCreator);
        this.groupCreator = groupCreator;
        this.groupCount = groupCount;
    }

    @Override
    public Department create() {
        Department unit = new Department(nextName(), headCreator.create());
        for (int i = 0; i < groupCount; i++) {
            unit.add(groupCreator.create());
        }
        return unit;
    }
}
