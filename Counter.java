public class Counter {
    static int total = 0;
    static {
        System.out.println("Counter 类加载了");
    }
    public Counter() {
        total++;
    }
    public static int getTotal() {
        return total;
    }
}
