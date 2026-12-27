package module6;

/**
 * Holds the information for one student: roll number, name and address.
 * Invalid values are rejected when the student is created.
 */
public class Student {

    private final int rollno;
    private final String name;
    private final String address;

    public Student(int rollno, String name, String address) {
        if (rollno <= 0) {
            throw new IllegalArgumentException("Roll number must be greater than 0.");
        }
        if (name == null || name.isBlank()) {
            throw new IllegalArgumentException("Name can't be blank.");
        }
        if (address == null || address.isBlank()) {
            throw new IllegalArgumentException("Address can't be blank.");
        }
        this.rollno = rollno;
        this.name = name.trim();
        this.address = address.trim();
    }

    public int getRollno() {
        return rollno;
    }

    public String getName() {
        return name;
    }

    public String getAddress() {
        return address;
    }

    /** Returns the student as one lined-up row: roll number, name, address. */
    @Override
    public String toString() {
        return String.format("%-8d %-16s %s", rollno, name, address);
    }
}
