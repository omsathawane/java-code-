import java.util.Scanner;
public class Armstrong {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int count =0;
        int temp = num;
        int sum=0;
        while(num>0){
            count++;
            num/=10;
        }
        System.out.println("the count is "  + count);
        num = temp;
        while(num>0)
        {
            int last = num%10;
            int product=1;
            for(int i =1; i<=count; i++){
                product*=last;
                
            }
            sum = sum+product;
            num/=10;

        }
        if(sum==temp){
                System.out.println("armstrong");
            }
            else{
                System.out.println("not an armstrong");
            }
    }
    
}
