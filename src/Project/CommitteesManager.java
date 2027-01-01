package Project;


public class CommitteesManager extends EntityManager<Committee<?>> {
    private static final long serialVersionUID = 1L;

    public CommitteesManager(){
        super();
    }

    @Override
    public String getEntityName(Committee<?> com){
        return com.getName();
    }
}