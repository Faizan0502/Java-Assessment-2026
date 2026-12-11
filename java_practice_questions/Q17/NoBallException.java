import java.util.Scanner;
class NoBallException extends Exception {
    NoBallException(String message) {
        super(message);
    }
}
class CricketOver {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int total = 0;
        for (int ball = 1; ball <= 6; ball++) {
            System.out.print("Runs on ball " + ball + " (-1 for No Ball): ");
            int runs = sc.nextInt();
            try {
                if (runs == -1) {
                    throw new NoBallException("No Ball! Extra 1 run added.");
                }
                if (runs < 0 || runs > 6) {
                    System.out.println("Invalid input. Enter 0 to 6 or -1.");
                    ball--;
                    continue;
                }
                total += runs;
            } catch (NoBallException e) {
                System.out.println(e.getMessage());
                total += 1;
            }
        }
        System.out.println("Total runs in over = " + total);
        sc.close();
    }
}
