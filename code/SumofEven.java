public class SumofEven {
public static void main(String[] args) {
    int sum = 0;
    int product = 1;
    for(int i = 0; i<=10; i++)
    {
        if (i%2==0)
        {
           sum += i;
        }
        else{
            product*=i;
        }
    }
        System.out.println(sum);
      System.out.println(product);
}
    
}
