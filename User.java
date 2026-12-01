import java.util.Objects;

public class User {
    private String name;
    private int age;

    @Override 
    public boolean equals(Object o) {
        if(this == o) return true;
        if(!(o instanceof User)) return false;
        User u = (User)o;
        return age == u.age && Objects.equals(name, u.name);
    }

    @Override 
    public int hashCode() {
        return Objects.hash(name, age);
    }
}
