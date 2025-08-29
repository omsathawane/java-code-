public class icrmta {
    public static void main(String[] args) {
        int p = 50;
        int q = -30;
        int r = 10;
        int s = --q * r++ + ++p;
        p = p ++ + --r + q++;
        q = -(--q) + --s + ++p;
        r = r++;
        System.out.println(p);
        System.out.println(q);
        System.out.println(r);
        System.out.println(s);
    }
}
