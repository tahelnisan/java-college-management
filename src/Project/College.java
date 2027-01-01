package Project;

import java.io.Serializable;
import java.util.ArrayList;

public class College implements Serializable {
    private static final long serialVersionUID = 1L;

    private String collegeName;

    private LecturersManager lecturersManager = new LecturersManager();
    private DepartmentsManager departmentsManager = new DepartmentsManager();
    private CommitteesManager committeesManager = new CommitteesManager();

    public College(String collegeName) {
        setCollegeName(collegeName);
    }

    public void addLecturer(Lecturer lec) throws DuplicateEntityException {
        if (lecturersManager.isExist(lec.getName())) {
            throw new DuplicateEntityException("Lecturer already exists: " + lec.getName());
        }
        lecturersManager.add(lec);
        if (lec.getDepartment() != null) {
            lec.getDepartment().addLecturer(lec);
        }
    }

    public void addDepartment(String name, int numOfStudents) throws DuplicateEntityException {
        if (departmentsManager.isExist(name)) {
            throw new DuplicateEntityException("Department already exists: " + name);
        }
        Department dep = new Department(name, numOfStudents);
        departmentsManager.add(dep);
    }


    public void addCommittee(Committee<?> com) throws DuplicateEntityException {
        if (committeesManager.isExist(com.getName())) {
            throw new DuplicateEntityException("Committee already exists: " + com.getName());
        }
        committeesManager.add(com);
    }

    public void updateHeadOfCommittee(Committee<?> com, Doctor headOfCom) throws InvalidChairmanException {
        if (com.isMember(headOfCom.getName())) {
            throw new InvalidChairmanException("Head of committee cannot be a member of the committee: " + headOfCom.getName());
        }
        com.setHeadOfCom(headOfCom);
    }

    public void addLecturerToDepartment(Lecturer lec, Department dep) throws DuplicateEntityException {
        if (lec.getDepartment() != null) {
            throw new DuplicateEntityException("Lecturer is already assigned to a department: " + lec.getName());
        }
        dep.addLecturer(lec);
        lec.setDepartment(dep);
    }


    @SuppressWarnings("unchecked")
    public void addLecturerToCom(Lecturer lec, Committee<?> com) throws DuplicateEntityException, InvalidChairmanException {
        if (lec.equals(com.getHeadOfCom())) {
            throw new InvalidChairmanException("Head of committee cannot be a member of the committee: " + lec.getName());
        }
        if (com.isMember(lec.getName())) {
            throw new DuplicateEntityException("Lecturer is already a member of this committee: " + lec.getName());
        }


        Lecturer.AcademicTitle allowed = com.getAllowedTitleType();
        if (allowed == Lecturer.AcademicTitle.PHD) {

            if (lec.getTitle() != Lecturer.AcademicTitle.PHD) {
                throw new InvalidChairmanException("Homogeneity Error: This committee only accepts Doctors!");
            }
        } else if (allowed == Lecturer.AcademicTitle.PROFESSOR) {

            if (lec.getTitle() != Lecturer.AcademicTitle.PROFESSOR) {
                throw new InvalidChairmanException("Homogeneity Error: This committee only accepts Professors!");
            }
        } else if (allowed == Lecturer.AcademicTitle.BACHELOR_DEGREE) {

            if (lec.getTitle() != Lecturer.AcademicTitle.BACHELOR_DEGREE && lec.getTitle() != Lecturer.AcademicTitle.MASTER_DEGREE) {
                throw new InvalidChairmanException("Homogeneity Error: This committee only accepts Regular Lecturers (Bachelor/Master)!");
            }
        }


        ((Committee<Lecturer>) com).addMember(lec);
        lec.addCommittee(com);
    }

    public void removeLecFromCom(Lecturer lec, Committee<?> com) throws EntityNotFoundException {
        if (!com.isMember(lec.getName())) {
            throw new EntityNotFoundException("Lecturer is not a member of this committee: " + lec.getName());
        }
        com.removeMember(lec.getName());
        lec.removeCommittee(com.getName());
    }

    public Lecturer findLecturer(String name) {
        return lecturersManager.find(name);
    }

    public Department findDepartment(String name) {
        return departmentsManager.find(name);
    }

    public Committee<?> findCommittee(String name) {
        return committeesManager.find(name);
    }

    @SuppressWarnings("unchecked")
    public void duplicateCommittee(Committee<?> com) throws DuplicateEntityException {
        String newName = com.getName() + "-new";
        if (committeesManager.isExist(newName)){
            throw new DuplicateEntityException("Committee already exist: " + newName);
        }
        Doctor newHeadOfCom = com.getHeadOfCom();

        Committee<Lecturer> newCom = new Committee<>(newName, newHeadOfCom, com.getAllowedTitleType());
        ArrayList<?> members = com.getMembers().getAll();
        for (Object member : members) {
            newCom.addMember((Lecturer) member);
        }

        committeesManager.add(newCom);
    }

    public String toString(String type) {
        StringBuffer res = new StringBuffer();
        if (type.equals("lecturer")) {
            ArrayList<Lecturer> all = lecturersManager.getAll();
            int count = lecturersManager.getCount();
            res.append("All Lecturers:\n");
            for (int i = 0; i < count; i++) {
                res.append(i + 1).append(". ").append(all.get(i)).append("\n");
            }
        } else if (type.equals("committee")) {
            ArrayList<Committee<?>> all = committeesManager.getAll();
            int count = committeesManager.getCount();
            res.append("All Committees:\n");
            for (int i = 0; i < count; i++) {
                res.append(i + 1).append(". ").append(all.get(i)).append("\n");
            }
        }
        return res.toString();
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true;
        if (!(obj instanceof College)) return false;
        College other = (College) obj;
        return this.collegeName.equals(other.collegeName);
    }

    public String getCollegeName() { return collegeName; }
    public void setCollegeName(String collegeName) { this.collegeName = collegeName; }

    public LecturersManager getLecturersManager() { return lecturersManager; }
    public DepartmentsManager getDepartmentsManager() { return departmentsManager; }
    public CommitteesManager getCommitteesManager() { return committeesManager; }
}