package Project;
import java.util.Comparator;

public class CommitteeMembersComparator implements Comparator<Committee<?>> {
    @Override
    public int compare(Committee<?> c1, Committee<?> c2){
        return c1.getMembers().getCount() - c2.getMembers().getCount();
    }
}