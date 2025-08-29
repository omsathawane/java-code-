import java.util.Scanner;
public class Buzz
{
	public static void main (String[] args)
	{
		Scanner sc = new Scanner (System.in);
		int num = sc.nextInt();

		if(num%10==7 || num%7==0){
			System.out.println("its a Buzz");
		}
		else {
			System.out.println("not a buzz");
		}
	}
}
