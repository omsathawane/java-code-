import java.util.Scanner;
public class powerr {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int base = sc.nextInt();
        int raise = sc.nextInt();
        int power=1;

        while(raise>0)
        {
            power*=base;
            raise --;
        }
        System.out.println(power);
    }
    
}
