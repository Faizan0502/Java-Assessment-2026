import java.util.ArrayList;
class StudentRecord {
    int rollNo;
    String name;
    double marks;
    StudentRecord(int rollNo, String name, double marks) {
        this.rollNo = rollNo;
        this.name = name;
        this.marks = marks;
    }
    void display() {
        System.out.println(rollNo + " | " + name + " | " + marks);
    }
}
class StudentManagement {
    public static void main(String[] args) {
        ArrayList<StudentRecord> list = new ArrayList<>();
        // Add records
        list.add(new StudentRecord(1, "Aamir", 85));
        list.add(new StudentRecord(2, "Faiz", 90));
        // Display
        System.out.println("All Students:");
        for (StudentRecord s : list) s.display();
        // Search by roll number
        int searchRoll = 2;
        for (StudentRecord s : list) {
            if (s.rollNo == searchRoll) {
                System.out.println("Found: " + s.name);
            }
        }
        // Update marks
        for (StudentRecord s : list) {
            if (s.rollNo == 2) s.marks = 95;
        }
        System.out.println("After update:");
        for (StudentRecord s : list) s.display();
        // Delete record
        list.removeIf(s -> s.rollNo == 1);
        System.out.println("After delete:");
        for (StudentRecord s : list) s.display();
    }
}
