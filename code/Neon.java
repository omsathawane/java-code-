import java.util.Scanner;
public class Neon {
    public static void main(String[] args) {
        Scanner sc = new Scanner (System.in);
        int num = sc.nextInt();
        int num2= num*num;
        int sum=0;
        while(num2>0)
        {
            int digit = num2%10;
            sum = digit+sum;
            num2/=10;
        }
        
        if (sum==num)
        {
            System.out.println("neon");
        }
        else{
            System.out.println("not neon");
        }
    

    }
    
}
