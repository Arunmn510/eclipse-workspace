package deletedprograms;

import java.util.HashSet;
import java.util.Set;

class Employee {
	int id;
	String name;

	public Employee(int id, String name) {
		this.id = id;
		this.name = name;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null || getClass() != obj.getClass())
			return false;
		Employee other = (Employee) obj;
		return id == other.id && name.equals(other.name);
	}

	@Override
	public int hashCode() {
		return 31 * id + name.hashCode();
	}

	@Override
	public String toString() {
		return "Employee [id=" + id + ", name=" + name + "]";
	}
}

public class HashsetStoringEqualsHashcode {

	public static void main(String[] args) {
		Set<Employee> employees = new HashSet<>();

		employees.add(new Employee(1, "Arun"));
		employees.add(new Employee(2, "Bala"));
		employees.add(new Employee(1, "Arun"));

		System.out.println("HashSet size: " + employees.size());
		System.out.println("Employees: " + employees);
	}
}
