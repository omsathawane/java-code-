import java.util.Scanner;
public class Harshad {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num=sc.nextInt();
        int sum = 0;
        int temp = num;
        while(num>0){
            int last = num%10;
            sum = sum+last;
            num/=10;
        }

        if(temp%sum==0){
            System.out.println("Harshad");
        }
        else{
            System.out.println("not a harshad");
        }
    }
    
}
