public abstract class Shape {
    public abstract double area(); // 抽象方法 子类必须实现

    public void print() {
        System.out.println("面积：" + area());
    }
}