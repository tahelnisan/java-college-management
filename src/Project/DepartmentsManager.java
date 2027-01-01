package Project;

public class DepartmentsManager extends EntityManager<Department> {
    private static final long serialVersionUID = 1L;

    public DepartmentsManager() {
        super();
    }

    @Override
    public String getEntityName(Department dep) {
        return dep.getName();
    }
}