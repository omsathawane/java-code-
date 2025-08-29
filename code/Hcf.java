import java.util.Scanner;
public class Hcf {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n1 = sc.nextInt();
        int n2 = sc.nextInt();
        int small = n1<n2 ? n1:n2;

        while(true)
        {
            if (n1%small==0 && n2%small==0){
                System.out.println(small);
                break;
            }
            small--;
        }

    }
    
}
