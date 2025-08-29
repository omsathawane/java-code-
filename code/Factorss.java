import java.util.Scanner;
public class Factorss {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int din = 1;
        while(din<=num)
        {
            if(num%din==0){
                System.out.println(din);
            }
            din++;
        }
    }
    
}
