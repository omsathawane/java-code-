public class DecimaltoBinary {
    public static void main(String[] args) {
        int num=5;
        String res = "";
        while(num>0){
            int rem = num%2;
            res=rem+res;
            num/=2;
        }
        System.out.println("res");
    }
    
}
/*
 int num;
 String res= Integer.toBinaryString(num);
 System.out.println("res")
 */

 /*
  int num=3;
  int bin=0;
  int i=1;
  while(num>0)
  {
  int rem=num%2;
  bin=rem*1+bin;
  num/=2;
  i=i*10;
  }
  System.out.println(bin+i)

  */