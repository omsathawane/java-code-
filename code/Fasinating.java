public class Fasinating {
    public static void main(String[] args) {
        int num = 273;
        int count =(int)Math.log10(num)+1;
        System.out.println(count);
        if(count==3)
        {
            String res = "";
            for(int i =1; i<=count; i++)
            {
                res = res + num*i;
            }
            System.out.println(res);
            int temp=Integer.parseInt(res);
            System.out.println(temp);

            boolean flag = true;
            
            for(int i=1; i<=9; i++)
            {
                int unicount=0;
                int t=temp;
                while(t>0){
                    int last = t%10;
                    if(last==i){
                        unicount++;
                    }
                    t/=10;
                }
                if(unicount>1 || unicount==0){
                    flag=false;
                    break;
                }
            }

            if(flag){
                System.out.println("Fasinating");
            }
            else{
                System.out.println("invalid");
            }

        }
    }
    
}
