package Project;
import java.util.Comparator;

public class CommitteePublicationsComparator implements Comparator<Committee<?>>{
    @Override
    public int compare(Committee<?> c1, Committee<?> c2) {
        return c1.getTotalPublications() - c2.getTotalPublications();
    }
}