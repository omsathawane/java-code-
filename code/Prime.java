import java.util.Scanner;
public class Prime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int din = 2;
        int rev=0;

        while (din<num)
        {
            if (num%din==0)
            {
                break;
            }
             din++;
        }
        if(num==din)
        {
            System.out.println("prime");
        }
        else{
            System.out.println("its not a prime");
        }

        
    }
}
