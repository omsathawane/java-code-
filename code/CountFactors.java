import java.util.Scanner;
public class CountFactors {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number:");
        int num = sc.nextInt();
        int count = 0;

        System.out.println("The Factors are:");
        for (int din = 1; din <= num; din++) {
            if (num % din == 0) {
                System.out.println(din);
                count++;
            }
        }

        System.out.println("The count of factors is: " + count);

       int base = num;
       int raise = count;
       int power= 1;
       for ( int i =0; i< raise; i++)
       {
        power= power*base;
       }
       System.out.println(power);
    }
}
