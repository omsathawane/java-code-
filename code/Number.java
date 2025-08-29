import java.util.Scanner;
public class Number {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        int num=sc.nextInt();
        
        if(num%2==0)
        {
            if(num%5==0){
                System.out.println("divisible by both");
            }
            else if(num%3==0) {
                System.out.println("the number is divisble by 2 & 3");
                
            }
            else{
            System.out.println("number is divisible by 2");
            }
        }
        else if(num%3==0)
        {
            if(num%5==0)
            {
            System.out.println("number is divisible by 3 & 5");
            }
            else if(num%2==0){
            System.out.println("number is divisible by 2 & 3");
            }
            else {
                System.out.println("the number is divible by 3");
            }
        }
        else if(num%5==0)
        {
            System.out.println("the number is divisible by 5");
        }
        else
        {
            System.out.println("the number is not divisible by 2,3,5");
        }

    }
    
}
