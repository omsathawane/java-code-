import java.util.Scanner;
public class IfelseIf {
    public static void main (String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number");
        double per = sc.nextDouble();

        if (per>0 && per<35){
            System.out.println("Suicide Mat Karna");
        }
        else if (per>35 && per < 60){
            System.out.println("First Class");
        }
        else if (per>60 && per <85){
            System.out.println("good job");
        }
    

        
    }
}