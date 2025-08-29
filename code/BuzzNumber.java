import java.util.Scanner;
public class BuzzNumber {
public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter the Number");
    int num = sc.nextInt();
    int find = 7;
     
    while(num<0)
    {
        int last = num%10;
        if (num==find){
            System.out.println("Buzz number");
        }
    }

    if (num%7==0){
        System.out.println("buzz number");
    }
    else {
        System.out.println("not a buzz number ");
    }
}
    
}
