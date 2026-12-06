package HashSet;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

class Student {
	int id;
	String name;
	double marks;

	public Student(int id, String name, double marks) {
		super();
		this.id = id;
		this.name = name;
		this.marks = marks;
	}

	@Override
	public String toString() {
		return "Student [id=" + id + ", name=" + name + ", marks=" + marks + "]";
	}

	@Override
	public int hashCode() {
		return Objects.hash(id, marks, name);
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		Student other = (Student) obj;
		return id == other.id && Double.doubleToLongBits(marks) == Double.doubleToLongBits(other.marks)
				&& Objects.equals(name, other.name);
	}
	
	
	
	
	
	
	

}

public class App {
	public static void main(String[] args) {
		
		Student s1 = new Student(1,"Rohan",89);
		Student s2 = new Student(1,"Rohan",89);
		
		Student s3 = new Student(2,"Suraj",78);
		Student s4 = new Student(3,"Dinesh",88);
		
		Set<Student> list = new HashSet<>();
		
		System.out.println(s1.hashCode());
		System.out.println(s2.hashCode());
		
		System.out.println(s1.equals(s2));
		
		
		list.add(s1);
		list.add(s2);
		list.add(s3);
		list.add(s4);
		
		System.out.println(list);

		

	}

}
