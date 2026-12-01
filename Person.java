public class Person {
    // 成员变量（属性）
    private String name;
    private int age;

    // 构造函数：没有返回值，名字和类名相同，用于创建对象时初始化
    public Person(String name, int age) {
        this.name = name;   // this 指"当前对象"，用来区分同名的参数和成员变量
        this.age = age;
    }

    // 构造函数重载：参数不同的多个构造函数
    public Person(String name) {
        this(name, 0);      // this(...) 调用本类的另一个构造函数
    }

    // 成员方法（行为）
    public void sayHello() {
        System.out.println("我是" + name + "，今年" + age + "岁");
    }
}