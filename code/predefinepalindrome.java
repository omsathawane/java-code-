public class predefinepalindrome {
    public static void main(String[] args) {
        int num = 1234;
        String res="";
        int temp=num;

        while(num>0){
            int rem=num%10;
            res=res+rem;
            num/=10;
        }
        System.out.println(res);
    }
    
}
