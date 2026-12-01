
public class Dog extends Animal{
    public Dog(String name) {
        super(name);
    }
    @Override 
    public void eat() {
        super.eat();
        System.out.println(name + "吃的是骨头");
    }
    public void bark() {
        System.out.println("汪汪汪");
    }
}
