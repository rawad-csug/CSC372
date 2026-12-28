package module6;

import java.util.ArrayList;

/**
 * Driver class. Stores 10 students in an ArrayList, then prints the list
 * unsorted, sorted by name, and sorted by roll number.
 * Extra test cases follow, including invalid input.
 */
public class StudentSortDriver {

    public static void main(String[] args) {
        runTest("Test case 1: Mixed-up order", mixedStudents());
        runTest("Test case 2: Already sorted", sortedStudents());
        runTest("Test case 3: Reverse order", reversedStudents());
        runTest("Test case 4: Duplicate names and mixed upper/lower case", duplicateNameStudents());

        System.out.println("=== Test case 5: Invalid input ===");
        tryToCreate("Student with roll number -5", -5, "Omar Diaz", "12 Oak St, Denver, CO");
        tryToCreate("Student with blank name", 11, "   ", "12 Oak St, Denver, CO");
        tryToCreate("Student with blank address", 12, "Omar Diaz", "");
    }

    /** Prints the list unsorted, then sorts and prints it by name and by roll number. */
    private static void runTest(String title, ArrayList<Student> students) {
        System.out.println("=== " + title + " (" + students.size() + " students) ===");
        printStudents("Unsorted list:", students);

        SelectionSort.sort(students, new NameComparator());
        printStudents("Sorted by name:", students);

        SelectionSort.sort(students, new RollNoComparator());
        printStudents("Sorted by roll number:", students);
    }

    /** Prints a heading and one row for each student. */
    private static void printStudents(String heading, ArrayList<Student> students) {
        System.out.println(heading);
        System.out.printf("%-8s %-16s %s%n", "Roll No", "Name", "Address");
        for (Student student : students) {
            System.out.println(student);
        }
        System.out.println();
    }

    /** Tries to create a student and prints the error message if the input is invalid. */
    private static void tryToCreate(String description, int rollno, String name, String address) {
        try {
            System.out.println(new Student(rollno, name, address));
        } catch (IllegalArgumentException e) {
            System.out.println(description + " -> Error: " + e.getMessage());
        }
    }

    private static ArrayList<Student> mixedStudents() {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(107, "Maya Lopez", "418 Pine St, Denver, CO"));
        students.add(new Student(102, "Ethan Brooks", "77 Lake Ave, Boulder, CO"));
        students.add(new Student(110, "Aisha Khan", "2301 Elm Dr, Aurora, CO"));
        students.add(new Student(104, "Tyler Reed", "56 Maple Ct, Golden, CO"));
        students.add(new Student(101, "Priya Patel", "913 Cedar Ln, Austin, TX"));
        students.add(new Student(109, "Carlos Vega", "640 Birch Rd, Tucson, AZ"));
        students.add(new Student(103, "Hannah Stone", "28 River Way, Salem, OR"));
        students.add(new Student(106, "Jordan Ellis", "1500 Hill St, Omaha, NE"));
        students.add(new Student(108, "Bianca Rossi", "325 Park Blvd, Reno, NV"));
        students.add(new Student(105, "Samuel Wright", "89 Sunset Dr, Tampa, FL"));
        return students;
    }

    private static ArrayList<Student> sortedStudents() {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(1, "Adam Cole", "10 First St, Denver, CO"));
        students.add(new Student(2, "Bella Cruz", "20 Second St, Denver, CO"));
        students.add(new Student(3, "Caleb Ford", "30 Third St, Denver, CO"));
        students.add(new Student(4, "Diana Hart", "40 Fourth St, Denver, CO"));
        students.add(new Student(5, "Elias King", "50 Fifth St, Denver, CO"));
        students.add(new Student(6, "Fiona Lane", "60 Sixth St, Denver, CO"));
        students.add(new Student(7, "Gavin Moss", "70 Seventh St, Denver, CO"));
        students.add(new Student(8, "Holly Nash", "80 Eighth St, Denver, CO"));
        students.add(new Student(9, "Isaac Page", "90 Ninth St, Denver, CO"));
        students.add(new Student(10, "Julia Quinn", "100 Tenth St, Denver, CO"));
        return students;
    }

    /** Uses the sorted students, added from last to first. */
    private static ArrayList<Student> reversedStudents() {
        ArrayList<Student> sorted = sortedStudents();
        ArrayList<Student> students = new ArrayList<>();
        for (int i = sorted.size() - 1; i >= 0; i--) {
            students.add(sorted.get(i));
        }
        return students;
    }

    private static ArrayList<Student> duplicateNameStudents() {
        ArrayList<Student> students = new ArrayList<>();
        students.add(new Student(209, "Sam Lee", "14 Aspen St, Boise, ID"));
        students.add(new Student(203, "Nina Gomez", "82 Grove Ave, Mesa, AZ"));
        students.add(new Student(201, "Sam Lee", "367 Canyon Rd, Provo, UT"));
        students.add(new Student(210, "alex Turner", "5 Harbor Dr, Tacoma, WA"));
        students.add(new Student(206, "Zoe Adams", "731 Mill St, Dallas, TX"));
        students.add(new Student(204, "Sam Lee", "290 Valley Ct, Helena, MT"));
        students.add(new Student(208, "Nina Gomez", "48 Orchard Ln, Fresno, CA"));
        students.add(new Student(202, "Brian Hall", "615 Summit Dr, Topeka, KS"));
        students.add(new Student(207, "derek Young", "99 Meadow Way, Tulsa, OK"));
        students.add(new Student(205, "Alex Turner", "1206 Spruce St, Eugene, OR"));
        return students;
    }
}
