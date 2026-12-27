package module6;

import java.util.Comparator;

/** Compares two students by roll number, lowest to highest. */
public class RollNoComparator implements Comparator<Student> {

    @Override
    public int compare(Student first, Student second) {
        return Integer.compare(first.getRollno(), second.getRollno());
    }
}
