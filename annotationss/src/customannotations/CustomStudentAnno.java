package customannotations;

import java.lang.annotation.ElementType;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;
import java.lang.annotation.Target;

@Retention(RetentionPolicy.RUNTIME)
@Target(ElementType.TYPE)
@interface studentInfo {
	int rollno();

	String course();
}

@studentInfo(rollno = 2026, course = "bca")
class student {

}

public class CustomStudentAnno {

	public static void main(String[] args) {

		Class<student> s = student.class;

		studentInfo i = s.getAnnotation(studentInfo.class);

		System.out.println(i.rollno());
		System.out.println(i.course());

	}
}
