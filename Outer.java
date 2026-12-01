public class Outer {
    private int x = 10;

    class Inner {
        void show() {
            System.out.println(x);
        }
    }

    static class StaticInner {}

    // 枚举类型
    public enum Status {
        PENDING("待处理"), DONE("已完成");
        private final String label;
        Status(String label) {
            this.label = label;
        }
        public String getLabel() {
            return label;
        }
    }

    public static void main(String[] args) {
        // Outer outer = new Outer();
        // Outer.Inner inner = outer.new Inner();
        // inner.show();

        // Outer.StaticInner staticInner = new Outer.StaticInner();
        // System.out.println(staticInner.getClass().getSimpleName());

        // Status s = Status.DONE;
        // System.out.println(s.getLabel());
        // System.out.println(Status.valueOf("PENDING"));
        // for (Status st: Status.values()) {
        //     System.out.println(st.getLabel());
        // }

        record Point(int x, int y) {}
        Point p = new Point(1, 2);
        System.out.println(p.x());
        System.out.println(p);
    }
}
