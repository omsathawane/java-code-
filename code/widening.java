class widening {
    public static void main(String[] args) {
        byte b = 100;
        short s = b;
        int i = b;
        char c = (char) b;
        long l = b;
        float f = b;
        double d = b;

        System.out.println(s);
        System.out.println(i);
        System.out.println(c);
        System.out.println(l);
        System.out.println(f);
        System.out.println(d);
    }
}


