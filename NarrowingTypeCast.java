public class NarrowingTypeCast {
    public static void main(String[] args) {
        double d = 25.75;
        int num = (int) d;     

        System.out.println("Double value: " + d);
        System.out.println("Integer value after narrowing: " + num);
    }
}
