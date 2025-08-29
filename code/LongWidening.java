class LongWidening {
    public static void main(String[] args) 
    {
    long b = 10000000000l;
    float f = b;
    double d = b;

    System.out.println(f);
    System.out.println(d);
    }
    
}
