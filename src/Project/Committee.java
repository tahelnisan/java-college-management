package Project;

import java.io.Serializable;
import java.util.ArrayList;

public class Committee<T extends Lecturer> implements Serializable {
    private static final long serialVersionUID = 1L;

    private String name;
    private Doctor headOfCom;


    private Lecturer.AcademicTitle allowedTitleType;

    private EntityManager<T> members = new EntityManager<T>() {
        private static final long serialVersionUID = 1L;
        @Override
        public String getEntityName(T entity) {
            return entity.getName();
        }
    };


    public Committee(String name, Doctor headOfCom, Lecturer.AcademicTitle allowedTitleType) {
        setName(name);
        setHeadOfCom(headOfCom);
        this.allowedTitleType = allowedTitleType;
    }

    public void addMember(T lecturer) {
        members.add(lecturer);
    }

    public void removeMember(String name) {
        members.remove(name);
    }

    public boolean isMember(String lec) {
        return members.isExist(lec);
    }

    public int getTotalPublications(){
        int total = 0;
        ArrayList<T> membersList = members.getAll();
        for (T member : membersList) {
            if (member instanceof Doctor){
                total += ((Doctor) member).getPublicationsCount();
            }
        }
        return total;
    }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public EntityManager<T> getMembers() { return members; }
    public Doctor getHeadOfCom() { return headOfCom; }
    public void setHeadOfCom(Doctor headOfCom) { this.headOfCom = headOfCom; }


    public Lecturer.AcademicTitle getAllowedTitleType() { return allowedTitleType; }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof Committee)) return false;
        Committee<?> other = (Committee<?>) obj;
        return this.name.equals(other.getName());
    }

    @Override
    public String toString() {
        StringBuffer res = new StringBuffer();
        res.append("Committee [ Name: ").append(name)
                .append(", Head of committee: ").append(headOfCom.getName())
                .append(", Members: ");
        ArrayList<T> all = members.getAll();
        for (int i = 0; i < members.getCount(); i++) {
            res.append(i + 1).append(". ").append(all.get(i)).append(" ");
        }
        res.append("]");
        return res.toString();
    }
}