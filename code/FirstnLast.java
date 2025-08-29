public class FirstnLast {
    public static void main(String[] args) {
        int num=1234;
        int count=0;
        int rev=0;
        int temp=num;
        int sum=0;
        int first =0;
        int last=0;
        while(num>0)
        {
            int last1=num%10;
            count++;
            num/=10;
        }
        System.out.println("the count is "+count);

        if(count>2){
        last=temp%10;
        temp/=10;

        while(temp>0){
            int num2 = temp%10;
            rev=rev*10+num2;
            temp/=10;

        }
         first = rev%10;
            rev/=10;
        sum = first + last ;
        System.out.println(sum);
        }
    }
    
}
