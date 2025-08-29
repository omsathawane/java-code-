public class DuckNumber {
    public static void main(String[] args) {
        int num = 123;
        int find = 0;
        int last;
        while (num > 0) {
            last = num % 10;
            if (last == find) {
                System.out.println("duck number");
                break;  
            }
            num /= 10;
            if (num == 0) {
            System.out.println("its not a duck number");
        }
        
    }
}

}