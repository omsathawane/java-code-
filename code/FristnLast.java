public class FristnLast {
    public static void main(String[] args) {
        
            int num=1234;
            String res=num+"";
            int count=res.length();
            int first=0;
            int last=0;
            int sum=0;
            if(count>2){
                last = num%10;
                num/=10;
                while(num>0){
                    first=num%10;
                    num/=10;
                }
                sum=last+first;
            }
            System.out.println(sum);
    }
    
}
