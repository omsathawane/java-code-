public class Strong {
    public static void main(String[] args) {
        System.out.println("Enter the Number");
        int num = 28;
        int temp = num;
        int sum=0;

        while(num>0){
            int rem= num%10;
            int fact=1;
            for(int i=1; i<=rem; i++){
                fact*=i;
            }
            sum+=fact;
            num/=10;
        }
        if(sum==temp){
            System.out.println("Strong");
        }
        else{
            System.out.println("not strong");
        }
    }
    
}
