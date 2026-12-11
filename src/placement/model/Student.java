package placement.model;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class Student extends User {
    private final String department;
    private final int[] marks;
    private final Set<String> skills;

    public Student(int id, String firstName, String lastName, String department, int[] marks, Set<String> skills) {
        super(id, firstName, lastName);
        this.department = department;
        this.marks = marks.clone();
        this.skills = new HashSet<>(skills);
    }

    @Override
    public void showProfile() {
        System.out.println("\n========== STUDENT PROFILE ==========");
        System.out.println("ID         : " + getId());
        System.out.println("Name       : " + getFirstName() + " " + getLastName());
        System.out.println("Department : " + department);
        System.out.println("Marks      : " + Arrays.toString(marks));
        System.out.printf("Average    : %.2f%%%n", getAverage());
        System.out.println("Skills     : " + skills);
        System.out.println("=====================================");
    }

    public String getDepartment() {
        return department;
    }

    public int[] getMarks() {
        return marks.clone();
    }

    public Set<String> getSkills() {
        return new HashSet<>(skills);
    }

    public double getAverage() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return (double) total / marks.length;
    }
}
