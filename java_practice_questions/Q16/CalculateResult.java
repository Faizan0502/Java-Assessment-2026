interface CalculateResult {
    int calculateTotal();
    double calculatePercentage();
    String calculateGrade();
}
class Student implements CalculateResult {
    String name;
    int[] marks;
    Student(String name, int[] marks) {
        this.name = name;
        this.marks = marks;
    }
    public int calculateTotal() {
        int total = 0;
        for (int mark : marks) {
            total += mark;
        }
        return total;
    }
    public double calculatePercentage() {
        return calculateTotal() / (double) marks.length;
    }
    public String calculateGrade() {
        double p = calculatePercentage();
        if (p >= 75) return "Distinction";
        else if (p >= 60) return "First Class";
        else if (p >= 40) return "Pass";
        else return "Fail";
    }
    public static void main(String[] args) {
        int[] marks = {80, 75, 90, 70, 85};
        Student s = new Student("Faiz", marks);
        System.out.println("Name = " + s.name);
        System.out.println("Total Marks = " + s.calculateTotal());
        System.out.println("Percentage = " + s.calculatePercentage() + "%");
        System.out.println("Grade = " + s.calculateGrade());
    }
}
