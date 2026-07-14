package customannotations;

import java.lang.reflect.Field;
import java.lang.reflect.Method;

class Student1 {

	int id;
	String name;

	public void show() {

	}
}

public class ReflectionCReation {
	
	public static void main(String[] args) {

		Class<Student1> c = Student1.class;

		System.out.println(c.getName());

		Method[] methods = c.getMethods();

		for (Method m : methods) {

			System.out.println(m.getName());
		}

		Field[] fields = c.getDeclaredFields();

		for (Field f : fields) {

			System.out.println(f.getName());
		}
	}
}
