package customannotations;
import java.lang.annotation.Retention;
import java.lang.annotation.RetentionPolicy;

//import jdk.internal.org.jline.terminal.TerminalBuilder.SystemOutput;

@Retention(RetentionPolicy.RUNTIME)
//@Retention(RetentionPolicy.)

@interface myannotation{
	int id();
	
	String name();
	
}

@myannotation(id=101,name="IBM")
class Studentsss{
	
}

public class Mycustom {

	public static void main(String[] args) {
	
		Class<Studentsss> c = Studentsss.class;
		
		myannotation annotation = c.getAnnotation(myannotation.class);
		
		System.out.println(annotation.id()+" "+annotation.name());

	}

}
