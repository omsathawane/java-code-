public class power {
    public static void main(String[] args) {
        int base=10;
        int raise=4;
        int pow=1;
        for (int i=0; i<raise; i++)
        {
            pow=pow*base;
        }
        System.out.println(pow);
    }
}
