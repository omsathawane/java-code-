public class narrowing {
    public static void main(String[] args) {
        int a = 200;
        byte b = ((byte)a);
        short s =((short)a);
        long l = ((long) a);
        double d = ((double)a);
        float f = ((float)a);
        
        System.out.println(b);
        System.out.println(s);
        System.out.println(l);
        System.out.println(d);
        System.out.println(f);
    }
}
