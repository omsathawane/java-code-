import java.util.Scanner;
public class Palindrome {
    public static void main(String[] args) {
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter the Number");
        int num=sc.nextInt();
        int rev = 0;
        for (int temp = num; temp!=0; temp/=10)
        {
            rev=rev*10+(temp%10);
        }
        System.out.println(rev);

        if(rev==num)
        {
            System.out.println("its a Palindrome");
        }
        else{
            System.out.println("its not a palindrome");
        }

    }

    
}
