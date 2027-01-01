package Project;

import java.io.Serializable;
import java.util.ArrayList;

public class Lecturer implements Serializable {
    private static final long serialVersionUID = 1L;

    public enum AcademicTitle {
        BACHELOR_DEGREE, MASTER_DEGREE, PHD, PROFESSOR
    }

    private String name;
    private int id;
    private AcademicTitle title;
    private String degreeName;
    private double salary;
    private Department department;

    private CommitteesManager committees = new CommitteesManager();

    public Lecturer(String name, int id, AcademicTitle title, String degreeName, double salary, Department department) {
        setName(name);
        setId(id);
        setTitle(title);
        setDegreeName(degreeName);
        setSalary(salary);
        setDepartment(department);
    }

    public void addCommittee(Committee<?> com) {
        committees.add(com);
    }

    public void removeCommittee(String committeeName) {
        committees.remove(committeeName);
    }

    @Override
    public String toString() {
        StringBuffer res = new StringBuffer();
        res.append("Lecturer Name: ").append(name)
                .append(" ID: ").append(id)
                .append(" Title: ").append(getTitle())
                .append(" Degree: ").append(degreeName)
                .append(" Salary: ").append(salary);
        if (this.department != null) {
            res.append(" Department: ").append(department.getName());
        }
        if (committees.getCount() > 0) {
            res.append(" Member of Committees: [");
            ArrayList<Committee<?>> all = committees.getAll();
            for (int i = 0; i < committees.getCount(); i++) {
                res.append(all.get(i).getName());
                if (i < committees.getCount() - 1) res.append(", ");
            }
            res.append("]");
        }
        return res.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Lecturer)) return false;
        Lecturer other = (Lecturer) obj;
        return this.id == other.id;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public int getId() { return id; }
    public void setId(int id) { this.id = id; }
    public AcademicTitle getTitle() { return title; }
    public void setTitle(AcademicTitle title) { this.title = title; }
    public String getDegreeName() { return degreeName; }
    public void setDegreeName(String degreeName) { this.degreeName = degreeName; }
    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }
    public Department getDepartment() { return department; }
    public void setDepartment(Department department) { this.department = department; }
    public CommitteesManager getCommittees() { return committees; }
}