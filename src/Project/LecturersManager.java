package Project;

public class LecturersManager extends EntityManager<Lecturer>{
    private static final long serialVersionUID = 1L;

    public LecturersManager(){
        super();
    }

    @Override
    public String getEntityName(Lecturer lec){
        return lec.getName();
    }

    public double getAvrageSalery() {
        if (getCount() == 0) {
            return 0.0;
        }
        double sumOfSalery = 0.0;
        for (Lecturer lec : entities) {
            sumOfSalery += lec.getSalary();
        }
        return sumOfSalery / getCount();
    }
}