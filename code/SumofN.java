import java.util.Scanner;

public class SumofN {
    public static void main(String[] args) {
    Scanner sc = new Scanner (System.in);
    int start = 0;
    System.out.println("enter the ending number");
    int end = sc.nextInt();
    int sum = 0;
    for(int i =0; i <= end; i++)
    {
        sum += i;
    }
        System.out.println(sum);
}
   
    
}
