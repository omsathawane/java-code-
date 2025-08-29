public class Evil {
    public static void main(String[] args) {
        int num=12;
        int count=0;

        while(num>0)
        {
            int rem = num%2;
            if(rem==1){
                count++;
            }
            num/=2;
        }
        if(count%2==0)
        {
            System.out.println("Evil");
        }
        else{
            System.out.println("not evil");
        }
    }
    
}
