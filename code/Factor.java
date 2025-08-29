import java.util.Scanner;
public class Factor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter The Number:");
        int num = sc.nextInt();
        int sum = 0;
        System.out.println("The Factors are");
        for (int din=1; din<=num; din++)
        {
            if (num%din==0)
            {
               System.out.println(din);
               sum = sum + din;
            }
        }
       System.out.println("Sum =" +sum);

    }
}
