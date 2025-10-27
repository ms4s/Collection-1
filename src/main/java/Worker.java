import java.util.ArrayList;

public class Worker {
    public static ArrayList<String> getName;
    private String name;
    private int age;
    public Worker(String name, int age){
        this.name = name;
        this.age = age;
    }

    public String getName() {
        return name;
    }

    public Integer getAge() {
        return age;
    }
}
