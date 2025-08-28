package WrapperClass;

public class UnBoxing {
    public static void main(String[] args) {
        // Autoboxing: Converting primitive int to Integer
        Integer int1 = 10;  // Autoboxing
        // Unboxing: Converting Integer to primitive int
        int num = int1;  // Unboxing happens here
        System.out.println("Wrapper Integer: " + int1);
        System.out.println("Primitive int: " + num);
    }
}
//autoboxing the opposite concept called unboxing, which is the automatic conversion from a wrapper class object to its corresponding primitive type.