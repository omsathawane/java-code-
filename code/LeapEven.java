import java.util.Scanner;
public class LeapEven {
    public static void main(String[] args) {
        
            Scanner sc = new Scanner (System.in);
        System.out.println("Enter the Starting year");
        int start = sc.nextInt();
        System.out.println("Enter the Ending year");
        int end = sc.nextInt();
         System.out.println("the leap years are");
            for(int i =start; i<=end; i++){
                if(i%4==0 && i%100 !=0 || i%400==0){
                if(i%2==0){
                    System.out.println(i);
                }
                }
        }

         System.out.println("Odd leap years:");
        for (int i = start; i <= end; i++) {
            if ((i % 4 == 0 && i % 100 != 0) || i % 400 == 0) {
                if (i % 2 != 0) {
                    System.out.println(i);
                }
            }
            System.out.println();
        }
    }
}
