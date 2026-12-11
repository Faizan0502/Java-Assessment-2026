import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.Scanner;
class StringOccurrence {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        System.out.print("Enter string to search: ");
        String target = sc.nextLine();
        try (BufferedReader br =
                 new BufferedReader(new FileReader("Myfile.txt"))) {
            String line;
            while ((line = br.readLine()) != null) {
                int position = 0;
                while ((position = line.indexOf(target, position)) != -1) {
                    count++;
                    position += target.length();
                }
            }
            System.out.println("Occurrences = " + count);
        } catch (IOException e) {
            System.out.println("File error: " + e.getMessage());
        }
        sc.close();
    }
}
