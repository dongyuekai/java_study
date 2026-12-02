public interface Flyable {
    void fly();

    default void land() {
        System.out.println("着陆");
    }

    static void info() {
        System.out.println("飞行接口");
    }
}

public interface Swimmable {
    void swim();
}

public class Duck implements Flyable, Swimmable {
    @Override
    public void fly() {
        System.out.println("鸭子飞");
    }

    @Override
    public void swim() {
        System.out.println("鸭子游");
    }
}
