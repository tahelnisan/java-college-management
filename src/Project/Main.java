package Project;

import java.io.*;
import java.util.Scanner;

public class Main {
    private static final String FILE_NAME = "college_data.ser";

    public static void main(String[] args) {

        Scanner scn = new Scanner(System.in);
        int choice;
        College college = null;


        File file = new File(FILE_NAME);
        if (file.exists()) {
            try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(file))) {
                college = (College) ois.readObject();
                System.out.println("System data loaded successfully from file!");
            } catch (Exception e) {
                System.out.println("Failed to load existing data. Creating a new system...");
            }
        }

        if (college == null) {
            String collegeName = getStrFromUser(scn, "Enter your college name: ");
            college = new College(collegeName);
        }

        do {
            printMenu();
            choice = getIntFromUser(scn, "Enter your choice: ");
            switch (choice) {
                case 0:

                    try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
                        oos.writeObject(college);
                        System.out.println("System data saved successfully!");
                    } catch (IOException e) {
                        System.out.println("Error saving system data: " + e.getMessage());
                    }
                    System.out.println("Exiting the system...");
                    break;
                case 1:
                    addLecturerInput(scn, college);
                    break;
                case 2:
                    addCommitteeInput(scn, college);
                    break;
                case 3:
                    addMemberToCommitteeInput(scn, college);
                    break;
                case 4:
                    updateHeadOfComInput(scn, college);
                    break;
                case 5:
                    removeMemberInput(scn, college);
                    break;
                case 6:
                    addDepartmentInput(scn, college);
                    break;
                case 7:
                    addLecturerToDepartmentInput(scn, college);
                    break;
                case 8:
                    displayAverageSalary(college);
                    break;
                case 9:
                    displayAverageSalarySpecific(scn, college);
                    break;
                case 10:
                    if (college.getLecturersManager().getCount() == 0) {
                        System.out.println("No lecturers in the system...");
                    } else {
                        System.out.println(college.toString("lecturer"));
                    }
                    break;
                case 11:
                    if (college.getCommitteesManager().getCount() == 0) {
                        System.out.println("No committees in the system...");
                    } else {
                        System.out.println(college.toString("committee"));
                    }
                    break;
                case 12:
                    addPublication(scn,college);
                    break;
                case 13:
                    if (noLec(college)) break;
                    compareDocotrs(scn,college);
                    break;
                case 14:
                    if (noCom(college)) break;
                    compareCommittees(scn, college);
                    break;
                case 15:
                    if (noCom(college)) break;
                    duplicateCommittee(scn, college);
                    break;
                default:
                    System.out.println("Invalid choice! Option not implemented yet or out of range.");
                    break;
            }
        } while (choice != 0);
        scn.close();
    }

    public static void addLecturerInput(Scanner scn, College college) {
        String name = getStrFromUser(scn, "Enter lecturer's name: ");
        if (college.findLecturer(name) != null) {
            System.out.println("Lecturer already exists: " + name);
            return;
        }

        int id = getIntFromUser(scn, "Enter lecturer's id: ");
        String degree = getStrFromUser(scn, "Enter degree: ");
        int salary = getIntFromUser(scn, "Enter lecturer's salary: ");
        String department = getStrFromUser(scn, "Enter department (optional - press enter to skip): ");
        Department dep = college.findDepartment(department);
        if (dep == null && !department.isEmpty()) {
            System.out.println("Department not found, lecturer will be added without a department.");
        }

        int kind = getIntFromUser(scn, "Select lecturer kind (1-Lecturer / 2-Doctor / 3-Professor): ");
        Lecturer lec;
        if (kind == 2) {
            lec = new Doctor(name, id, degree, salary, dep);
        } else if (kind == 3) {
            String certifyingBody = getStrFromUser(scn, "Enter the certifying body: ");
            lec = new Professor(name, id, degree, salary, dep, certifyingBody);
        } else {
            String title = titleValidation(scn);
            lec = new Lecturer(name, id, Lecturer.AcademicTitle.valueOf(title), degree, salary, dep);
        }

        try {
            college.addLecturer(lec);
            System.out.println("Added successfully!");
        } catch (DuplicateEntityException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void addDepartmentInput(Scanner scn, College college) {
        String name = getStrFromUser(scn, "Enter department's name: ");
        int numOfStudents = getIntFromUser(scn, "Enter the number of students in the department: ");
        try {
            college.addDepartment(name, numOfStudents);
            System.out.println("Added successfully!");
        } catch (DuplicateEntityException e) {
            System.out.println(e.getMessage());
        }
    }


    public static void addCommitteeInput(Scanner scn, College college) {
        if (noLec(college)) return;
        String name = getStrFromUser(scn, "Enter committee's name: ");
        Doctor headOfCom = doctorValidation(scn, college);

        System.out.println("Select committee homogeneity type:");
        System.out.println("1 - Regular Lecturers (Bachelor/Master)");
        System.out.println("2 - Only Doctors");
        System.out.println("3 - Only Professors");
        int type = getIntFromUser(scn, "Enter choice: ");


        Committee<?> com;
        if (type == 2) {
            com = new Committee<Doctor>(name, headOfCom, Lecturer.AcademicTitle.PHD);
        } else if (type == 3) {
            com = new Committee<Professor>(name, headOfCom, Lecturer.AcademicTitle.PROFESSOR);
        } else {
            com = new Committee<Lecturer>(name, headOfCom, Lecturer.AcademicTitle.BACHELOR_DEGREE);
        }

        try {
            college.addCommittee(com);
            System.out.println("Added successfully!");
        } catch (DuplicateEntityException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void addMemberToCommitteeInput(Scanner scn, College college) {
        if (noLec(college) || noCom(college)) return;
        Lecturer lec = lecValidation(scn, college);
        Committee<?> com = committeeValidation(scn, college);
        try {
            college.addLecturerToCom(lec, com);
            System.out.println("Added successfully!");
        } catch (DuplicateEntityException | InvalidChairmanException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void updateHeadOfComInput(Scanner scn, College college) {
        if (noLec(college) || noCom(college)) return;
        Committee<?> com = committeeValidation(scn, college);
        Doctor headOfCom = doctorValidation(scn, college);
        try {
            college.updateHeadOfCommittee(com, headOfCom);
            System.out.println("Updated successfully!");
        } catch (InvalidChairmanException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void removeMemberInput(Scanner scn, College college) {
        if (noLec(college) || noCom(college)) return;
        Committee<?> com = committeeValidation(scn, college);
        Lecturer lec = lecValidation(scn, college);
        try {
            college.removeLecFromCom(lec, com);
            System.out.println("Removed successfully!");
        } catch (EntityNotFoundException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void addLecturerToDepartmentInput(Scanner scn, College college) {
        if (noLec(college) || noDep(college)) return;
        Lecturer lec = lecValidation(scn, college);
        Department dep = departmentValidation(scn, college);
        try {
            college.addLecturerToDepartment(lec, dep);
            System.out.println("Added successfully!");
        } catch (DuplicateEntityException e) {
            System.out.println(e.getMessage());
        }
    }

    public static void displayAverageSalary(College college) {
        System.out.println("The average salary is: " + college.getLecturersManager().getAvrageSalery());
    }

    public static void displayAverageSalarySpecific(Scanner scn, College college) {
        if (noDep(college)) return;
        Department dep = departmentValidation(scn, college);
        System.out.println("The average salary of specific department is: " + dep.getLecAvgSalary());
    }

    public static void addPublication(Scanner scn,College college){
        Doctor doc = doctorValidation(scn, college);
        String title = getStrFromUser(scn, "Enter publication title: ");
        doc.addPublication(title);
        System.out.println("Added Successfully!");
    }

    public static void compareDocotrs(Scanner scn, College college){
        Doctor doc1 = doctorValidation(scn, college);
        Doctor doc2 = doctorValidation(scn, college);
        int result = doc1.compareTo(doc2);
        if (result>0){
            System.out.println(doc1.getName()+ " has more publications!");
        }
        else if (result<0){
            System.out.println(doc2.getName() + " has more publications!");
        }
        else{
            System.out.println("Both have the same number of publications!");
        }
    }

    public static void compareCommittees(Scanner scn, College college){
        int compareType = getIntFromUser(scn, "Enter how whould you like to compare: (1- by members count / 2- by publications count)");
        while (compareType != 1 && compareType != 2){
            System.out.println("Invalid choice!");
            compareType = getIntFromUser(scn, "Compare by: (1- members count / 2- publications count): ");
        }
        Committee<?> com1 = committeeValidation(scn, college);
        Committee<?> com2 = committeeValidation(scn, college);
        int result = 0;
        switch(compareType){
            case 1:
                result = new CommitteeMembersComparator().compare(com1, com2);
                break;
            case 2:
                result = new CommitteePublicationsComparator().compare(com1, com2);
                break;
            default:
                return;
        }
        if (result>0){
            System.out.println(com1.getName() + " is bigger!");
        }
        else if (result <0){
            System.out.println(com2.getName() + " is bigger!");
        }
        else{
            System.out.println("Both committees are equal!");
        }
    }

    public static void duplicateCommittee(Scanner scn , College college){
        Committee<?> com = committeeValidation(scn, college);
        try{
            college.duplicateCommittee(com);
            System.out.println("Committee duplicated successfully as: " + com.getName() + "-new");
        }
        catch (DuplicateEntityException e){
            System.out.println(e.getMessage());
        }
    }

    public static Lecturer lecValidation(Scanner scn, College college, String lecName) {
        Lecturer lec = college.findLecturer(lecName);
        while (lec == null) {
            System.out.println("Lecturer not found...");
            lecName = getStrFromUser(scn, "Enter lecturer: ");
            lec = college.findLecturer(lecName);
        }
        return lec;
    }

    public static Lecturer lecValidation(Scanner scn, College college) {
        String lecName = getStrFromUser(scn, "Enter lecturer: ");
        return lecValidation(scn, college, lecName);
    }

    public static Doctor doctorValidation(Scanner scn, College college) {
        Lecturer lec = lecValidation(scn, college);
        while (!(lec instanceof Doctor)) {
            System.out.println("Lecturer must have a PHD or PROFESSOR title...");
            lec = lecValidation(scn, college);
        }
        return (Doctor) lec;
    }

    public static Department departmentValidation(Scanner scn, College college) {
        String depName = getStrFromUser(scn, "Enter the department: ");
        Department dep = college.findDepartment(depName);
        while (dep == null) {
            System.out.println("Department not found in the system...");
            depName = getStrFromUser(scn, "Enter department: ");
            dep = college.findDepartment(depName);
        }
        return dep;
    }

    public static Committee<?> committeeValidation(Scanner scn, College college) {
        String comName = getStrFromUser(scn, "Enter the committee name: ");
        Committee<?> com = college.findCommittee(comName);
        while (com == null) {
            System.out.println("Committee not found in the system...");
            comName = getStrFromUser(scn, "Enter other committee name: ");
            com = college.findCommittee(comName);
        }
        return com;
    }

    public static String titleValidation(Scanner scn) {
        String title = getStrFromUser(scn, "Enter lecturer's title (BACHELOR_DEGREE/ MASTER_DEGREE): ");
        while (!title.equals("BACHELOR_DEGREE") && !title.equals("MASTER_DEGREE")) {
            System.out.println("Invalid title, please try again...");
            title = getStrFromUser(scn, "Enter lecturer's title (BACHELOR_DEGREE/ MASTER_DEGREE): ");
        }
        return title;
    }

    public static int getIntFromUser(Scanner scn, String msg) {
        System.out.print(msg);
        while (true) {
            try {
                int num = scn.nextInt();
                scn.nextLine();
                return num;
            } catch (java.util.InputMismatchException e) {
                System.out.println("Invalid input, please enter a number: ");
                scn.nextLine();
                System.out.print(msg);
            }
        }
    }

    public static String getStrFromUser(Scanner scn, String msg) {
        System.out.print(msg);
        return scn.nextLine();
    }

    public static boolean noLec(College college) {
        if (college.getLecturersManager().getCount() == 0) {
            System.out.println("Add lecturers before selecting this option...");
            return true;
        }
        return false;
    }

    public static boolean noCom(College college) {
        if (college.getCommitteesManager().getCount() == 0) {
            System.out.println("Add Committee before selecting this option...");
            return true;
        }
        return false;
    }

    public static boolean noDep(College college) {
        if (college.getDepartmentsManager().getCount() == 0) {
            System.out.println("Add Department before selecting this option...");
            return true;
        }
        return false;
    }

    public static void printMenu() {
        System.out.println("\n--- Menu ---");
        System.out.println("0 - Exit");
        System.out.println("1 - Add a lecturer");
        System.out.println("2 - Add a committee");
        System.out.println("3 - Assign lecturer to committee");
        System.out.println("4 - Update Head of committee");
        System.out.println("5 - Remove member from committee");
        System.out.println("6 - Add a department");
        System.out.println("7 - Assign lecturer to department");
        System.out.println("8 - Show average salary of all lecturers");
        System.out.println("9 - Show average salary of department");
        System.out.println("10 - Show all lecturers");
        System.out.println("11 - Show all committees");
        System.out.println("12 - Add Publication to lecturer");
        System.out.println("13 - Compare between doctors/professors");
        System.out.println("14 - Compare between committees");
        System.out.println("15 - Duplicate committee");
    }
}