package module6;

import java.util.ArrayList;
import java.util.Comparator;

/**
 * Selection sort. It goes through the list one spot at a time, finds the
 * smallest student in the rest of the list, and swaps that student into
 * the current spot. The comparator decides what "smallest" means, so the
 * same method can sort by name or by roll number.
 */
public class SelectionSort {

    /**
     * Sorts the list in place. The comparator decides the order, so the
     * same method can sort by name or by roll number.
     */
    public static void sort(ArrayList<Student> students, Comparator<Student> comparator) {
        for (int i = 0; i < students.size() - 1; i++) {
            // Find the smallest student in the unsorted part of the list
            int smallest = i;
            for (int j = i + 1; j < students.size(); j++) {
                if (comparator.compare(students.get(j), students.get(smallest)) < 0) {
                    smallest = j;
                }
            }

            // Swap it into position i
            if (smallest != i) {
                Student temp = students.get(i);
                students.set(i, students.get(smallest));
                students.set(smallest, temp);
            }
        }
    }
}
