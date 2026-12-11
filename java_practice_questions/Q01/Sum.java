import java.util.Scanner;
class Sum {
    int number;
    void accept(int n) {
        number = n;
    }
    int calculateSum() {
        int n = Math.abs(number);
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Sum obj = new Sum();
        System.out.print("Enter a number: ");
        obj.accept(sc.nextInt());
        System.out.println("Sum of digits = " + obj.calculateSum());
        sc.close();
    }
}
