import java.util.Scanner;
public class Leap {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        System.out.println("Enter the Starting year");
        int start = sc.nextInt();
        System.out.println("Enter the Ending year");
        int end = sc.nextInt();
         System.out.println("the leap years are");
            for(int i =start; i<=end; i++){
                if(i%4==0 && i%100 !=0 || i%400==0){
               System.out.println(i);
            }
        }    
    }
}
