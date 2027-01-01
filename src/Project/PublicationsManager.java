package Project;

public class PublicationsManager extends EntityManager<String> {
    private static final long serialVersionUID = 1L;

    public PublicationsManager() {
        super();
    }

    @Override
    public String getEntityName(String publication) {
        return publication;
    }
}