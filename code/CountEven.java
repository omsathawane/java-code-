import java.util.Scanner;

public class CountEven {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter start number: ");
        int start = sc.nextInt();

        System.out.print("Enter end number: ");
        int end = sc.nextInt();

        System.out.println("Even numbers from " + start + " to " + end + ":");
        int count=0;
        int countodd=0;
        for (int i = start; i <= end; i++) {
            if (i % 2 == 0) {
                System.out.println(i);
                count++;
            }
            else {
                countodd++;
            }
        }
        System.out.println("Total Count of even number is"+count);
         System.out.println("Total Count of odd number is"+countodd);

    }
}
