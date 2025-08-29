import java.util.Scanner;
public class Spy {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num  = sc.nextInt();
        int sum = 0;
        int product = 1;
        while(num>0)
        {
            int last=num%10;
            sum = sum + last;
            product *= last;
            num/=10;
        }

        if(sum==product)
        {
            System.out.println("Spy");
        }
        else{
            System.out.println("not spy");
        }



    }
    
}
