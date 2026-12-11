import java.util.Scanner;
class Circle {
    static final double pi = 3.14159;
    double r, a;
    void cal_area() {
        a = pi * r * r;
    }
    void display() {
        System.out.println("Radius = " + r);
        System.out.println("Area = " + a);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Circle obj = new Circle();
        System.out.print("Enter radius: ");
        obj.r = sc.nextDouble();
        obj.cal_area();
        obj.display();
        sc.close();
    }
}
