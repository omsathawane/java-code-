import java.util.Scanner;
public class voting {
    public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.println("Enter Your Age");
    int age = sc.nextInt();

    if(age>=21 && age >=18)
    {
        System.out.println("eligible for both voting and driving license");
    }
    else if(age>=21)
    {
        System.out.println("eligible for driving license");
    }
    else if (age>=18)
    {
        System.out.println("eligible for voting ");
    }
    else
    {
        System.out.println("not eligible for both");
    }

    }

}
