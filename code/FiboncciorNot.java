import java.util.Scanner;
public class FiboncciorNot {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num =sc.nextInt();
        int n1=0,n2=1,res;
        while (true)
        {
            res=n1+n2;
            if(n1==num)
            {
                System.out.println("Its Fibonacci No:");
                break;
            }
            else if (n1>num)
            {
                System.out.println("Not a Fibonacci");
                break;
            }
            n1=n2;
            n2=res;
        }
    }
}
