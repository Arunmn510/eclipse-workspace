package customannotations;

import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

// Creating Custom Annotation
@Retention(RetentionPolicy.RUNTIME)
@interface MyInfo {

	String name();

	int age();
}

// Using Custom Annotation
@MyInfo(name = "Arun", age = 22)
class Student {

	void display() {
		System.out.println("Student class");
	}
}

public class Creation {

	public static void main(String[] args) {

		Student s = new Student();
		s.display();

		// Reading Annotation Data
		MyInfo obj = Student.class.getAnnotation(MyInfo.class);

		System.out.println(obj.name());
		System.out.println(obj.age());
	}
}
