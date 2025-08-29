import java.util.Scanner;

public class palindromefibo {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int temp = num;
        int rev = 0;

        while(temp>0)
        {
            rev=rev*10+temp%10;
            temp/=10;
        }

        if(num==rev)
        {
            for(int i = 0; i<=num; i++){
                int n1=0;
                int n2=0;
                int ans = n1+n2;
                n1=n2;
                n2=ans;

                while(true)
                {
                    if(n1==num)
                    {
                        System.out.println("Its a Fibonacci");
                        break;
                    }
                    else if (n1>num){
                        System.out.println("not");
                    }
                    
                    
                }

            }
            System.out.println("its a palindrome");
        }
        else{
            System.out.println("not a palindrome");
        }
    }
}
