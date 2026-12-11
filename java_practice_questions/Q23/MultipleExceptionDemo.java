import java.util.Scanner;
class MultipleExceptionDemo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] values = {10, 20, 30, 40, 50};
        try {
            System.out.print("Enter first number: ");
            String aText = sc.nextLine();
            System.out.print("Enter second number: ");
            String bText = sc.nextLine();
            int a = Integer.parseInt(aText);
            int b = Integer.parseInt(bText);
            System.out.println("Division = " + (a / b));
            System.out.print("Enter array index (0 to 4): ");
            int index = Integer.parseInt(sc.nextLine());
            System.out.println("Array value = " + values[index]);
        } catch (ArithmeticException e) {
            System.out.println("Error: Cannot divide by zero.");
        } catch (NumberFormatException e) {
            System.out.println("Error: Please enter valid integers.");
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("Error: Array index is out of range.");
        } finally {
            sc.close();
            System.out.println("Program completed.");
        }
    }
}
