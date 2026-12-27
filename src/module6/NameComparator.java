package module6;

import java.util.Comparator;

/**
 * Compares two students by name, A to Z. Upper and lower case are treated
 * the same. If two names match, the lower roll number goes first.
 */
public class NameComparator implements Comparator<Student> {

    @Override
    public int compare(Student first, Student second) {
        int result = first.getName().compareToIgnoreCase(second.getName());
        if (result == 0) {
            result = Integer.compare(first.getRollno(), second.getRollno());
        }
        return result;
    }
}
