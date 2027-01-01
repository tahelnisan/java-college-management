package Project;

import java.util.ArrayList;

public class Doctor extends Lecturer implements Comparable<Doctor> {
    private static final long serialVersionUID = 1L;
    private PublicationsManager publications = new PublicationsManager();

    public Doctor(String name, int id, String degreeName, double salary, Department department) {
        super(name, id, AcademicTitle.PHD, degreeName, salary, department);
    }

    @Override
    public AcademicTitle getTitle() {
        return AcademicTitle.PHD;
    }

    public void addPublication(String title) {
        publications.add(title);
    }

    public int getPublicationsCount() {
        return publications.getCount();
    }

    @Override
    public String toString() {
        StringBuffer res = new StringBuffer();
        res.append(super.toString());
        res.append(" Publications: [");
        ArrayList<String> all = publications.getAll();
        for (int i = 0; i < publications.getCount(); i++) {
            res.append(all.get(i));
            if (i < publications.getCount() - 1) res.append(", ");
        }
        res.append("]");
        return res.toString();
    }

    @Override
    public int compareTo(Doctor other) {
        return this.getPublicationsCount() - other.getPublicationsCount();
    }

    public PublicationsManager getPublications() { return publications; }
}