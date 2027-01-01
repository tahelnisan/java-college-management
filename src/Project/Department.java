package Project;

import java.io.Serializable;
import java.util.ArrayList;

public class Department implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private int numOfStudents;
    private LecturersManager lecturers = new LecturersManager();

    public Department(String name, int numOfStudents) {
        setName(name);
        setNumOfStudents(numOfStudents);
    }

    public void addLecturer(Lecturer lecturer) {
        lecturers.add(lecturer);
    }

    public double getLecAvgSalary() {
        return lecturers.getAvrageSalery();
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getNumOfStudents() { return numOfStudents; }
    public void setNumOfStudents(int numOfStudents) { this.numOfStudents = numOfStudents; }
    public LecturersManager getLecturers() { return lecturers; }
    public void setLecturers(LecturersManager lecturers) { this.lecturers = lecturers; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Department)) return false;
        Department other = (Department) obj;
        return this.name.equals(other.name);
    }

    @Override
    public String toString() {
        StringBuffer res = new StringBuffer();
        res.append("Department [ Name: ").append(name)
                .append(", Number of students: ").append(numOfStudents)
                .append(", Lecturers: ");
        ArrayList<Lecturer> all = lecturers.getAll();
        for (int i = 0; i < lecturers.getCount(); i++) {
            res.append(i + 1).append(".").append(all.get(i)).append(" ");
        }
        res.append("]");
        return res.toString();
    }
}