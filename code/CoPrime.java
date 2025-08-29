import java.util.Scanner;
public class CoPrime {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = sc.nextInt();
        int din = 2;
         while(num>din){
            if(num%din==0){
                break;
            }
            din++;
         }

         if(num==din){
            System.err.println("Co prime");
         }
         else{
            System.out.println("not a co prime");
         }
    }
    
}
