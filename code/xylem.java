public class xylem {
    public static void main(String[] args) {
        int num = 1234;
        String res = num + "";
        int count = res.length();

        int temp = num;  
        int outerdigit = 0;
        int innerdigit = 0;

        if(count > 2)
        {
            int i = 0;
            while(temp > 0){
                int last = temp % 10;

                if(i == 0 || i == count - 1){  
                    outerdigit += last;
                }
                else{
                    innerdigit += last;
                }

                temp /= 10;
                i++;
            }

            System.out.println("Outer digit sum: " + outerdigit);
            System.out.println("Inner digit sum: " + innerdigit);

            if(outerdigit == innerdigit){
                System.out.println("Xylem");
            }
            else{
                System.out.println("Phloem");
            }
        }
    }
}
