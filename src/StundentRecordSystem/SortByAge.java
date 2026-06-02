package StundentRecordSystem;

// SortByAge.java
import java.util.Comparator;

public class SortByAge
        implements Comparator<Student> {

    @Override
    public int compare(Student s1,
                       Student s2) {

        return Integer.compare(
                s1.getAge(),
                s2.getAge()
        );
    }
}
