package ua.university.controller;

import ua.university.model.Group;

public class GroupCreator extends UnitCreator<Group> {

    private final StudentCreator studentCreator;
    private final int studentCount;

    public GroupCreator(HumanCreator headCreator, StudentCreator studentCreator, int studentCount) {
        super("Група", headCreator);
        this.studentCreator = studentCreator;
        this.studentCount = studentCount;
    }

    @Override
    public Group create() {
        Group unit = new Group(nextName(), headCreator.create());
        for (int i = 0; i < studentCount; i++) {
            unit.add(studentCreator.create());
        }
        return unit;
    }
}
