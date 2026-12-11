Q5. Display the number pattern

Logic:
Use nested loops. Each row starts from its row number and prints increasing values up to that row number, matching the pattern in the journal.

Eclipse note:
 The supplied pattern image appears as rows: 1; 2 1 2; 3 2 1 2 3; 4 3 2 1 2 3 4. Use this corrected code to match the image exactly.

Main source file: NumberPattern.java

Sample output:
1
1 2 2
1 2 3 2 3
1 2 3 4 2 3 4

Q5 – Pattern code matching the supplied image (use this version)
class NumberPattern {
    public static void main(String[] args) {
        for (int i = 1; i <= 4; i++) {
            for (int j = i; j >= 1; j--) {
                System.out.print(j + " ");
            }
            for (int j = 2; j <= i; j++) {
                System.out.print(j + " ");
            }
            System.out.println();
        }
    }
}
Output:
1
2 1 2
3 2 1 2 3
4 3 2 1 2 3 4
