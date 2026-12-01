public class Outer {
    private int x = 10;

    class Inner {
        void show() {
            System.out.println(x);
        }
    }

    static class StaticInner {}

    public static void main(String[] args) {
        Outer outer = new Outer();
        Outer.Inner inner = outer.new Inner();
        inner.show();

        Outer.StaticInner staticInner = new Outer.StaticInner();
        System.out.println(staticInner.getClass().getSimpleName());
    }
}
