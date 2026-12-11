import java.util.Scanner;
class Distance {
    int feet, inches;
    Distance(int f, int i) {
        feet = f;
        inches = i;
    }
    void get_value(Scanner sc) {
        System.out.print("Enter feet and inches: ");
        feet = sc.nextInt();
        inches = sc.nextInt();
    }
    void show_distance() {
        System.out.println(feet + " feet " + inches + " inches");
    }
    double centi() {
        return (feet * 12 + inches) * 2.54;
    }
    void display() {
        System.out.println("Distance in centimetres = " + centi() + " cm");
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Distance d1 = new Distance(5, 6);
        Distance d2 = new Distance(6, 2);
        d1.show_distance();
        d1.display();
        d2.show_distance();
        d2.display();
        sc.close();
    }
}
