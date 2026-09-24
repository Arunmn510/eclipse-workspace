import java.util.HashMap;
import java.util.Objects;

public class Test {
    public static void main(String[] args) {

        String s = "arun";
        String s1 = "arun";

        HashMap<Employee,String> map = new HashMap<>();

        map.put(new Employee(s,10),s);

        map.put(new Employee(s,10),s);

        System.out.println(map);

    }


}


class Employee{
    String name;
    int age;
    Employee(String name, int age){
        this.name = name;
        this.age = age;
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Employee employee = (Employee) o;
        return age == employee.age && Objects.equals(name, employee.name);
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, age);
    }
}