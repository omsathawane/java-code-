import java.util.Scanner;
public class unique {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the Number");
        int num = sc.nextInt();
        int flag = 0; 
       
        for(int i = 0; i <= 9; i++) {
            int count = 0;
            int t = num;

            while(t > 0) {
                int last = t % 10;
                if(last == i) {
                    count++;
                }
                t = t / 10;
            }

            if(count > 1) { 
                flag = 1;
                break;
            }
        }

        if(flag == 0) {
            System.out.println(" is a Unique Number");
        } else {
            System.out.println(" is NOT a Unique Number");
        }
    }
}