import java.util.Scanner;
public class largest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the first number");
        int n1=sc.nextInt();
        System.out.println("Enter the Second number");
        int n2=sc.nextInt();
        System.out.println("Enter the Third Number");
        int n3=sc.nextInt();

        int ans= (n1>n2 ? n1:n2)>n3 ? (n1>n2 ? n1:n2) : n3;
        System.out.println("the largest among three is" +ans);
    }
}
