import java.util.Scanner;

public class Java_Test_0002_Final_14502_Aditya {
     public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a number of Rows:");
        int rows = sc.nextInt();
        for (int i = 1; i <= rows; i++) {

            // spaces
            for (int s = 1; s <= rows- i; s++) {
                System.out.print("  ");
            }

            // increasing numbers
            for (int j = 1; j <= i; j++) {
                System.out.print(j + " ");
            }

            // decreasing numbers
            for (int j = i - 1; j >= 1; j--) {
                System.out.print(j + " ");
            }

            System.out.println();
        }
     }
}