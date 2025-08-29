public class switchh {
    public static void main(String[] args) {
        int signallevel=2;
        switch(signallevel){
            case 1:
            System.out.println("poor signal strength");
            break;
            case 2:
            System.out.println("fair signal");
            break;
            case 3:
            System.out.println("good signal");
            break;
            default:
            System.out.println("unknown");

        }
    }
}
