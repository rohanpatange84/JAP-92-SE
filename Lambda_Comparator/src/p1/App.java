package p1;

import java.util.Comparator;
import java.util.TreeSet;

public class App {

	public static void main(String[] args) {

		Student s1 = new Student(41, "Rahul", 85.5);
		Student s2 = new Student(21, "Priya", 90.0);
		Student s3 = new Student(30, "Amit", 78.5);
		Student s4 = new Student(14, "Sneha", 92.5);
		Student s5 = new Student(55, "Rohit", 88.0);

		TreeSet<Student> set = new TreeSet<Student>();
		set.add(s1);
		set.add(s2);
		set.add(s3);
		set.add(s4);
		set.add(s5);

		for (Student student : set)
			System.out.println(student);

		System.out.println("====================================");
		TreeSet<Student> set1 = new TreeSet<Student>(new StudentNameComparator());
		set1.add(s1);
		set1.add(s2);
		set1.add(s3);
		set1.add(s4);
		set1.add(s5);

		for (Student student : set1)
			System.out.println(student);

		System.out.println("-----------------------------");

		Comparator<Student> studentByMarks = new Comparator<Student>() {

			@Override
			public int compare(Student o1, Student o2) {
				Double d1 = Double.valueOf(o1.getMarks());
				Double d2 = Double.valueOf(o2.getMarks());
				return d1.compareTo(d2);

				// d2.compareTo(d1)
				// -d1.compareTo(d2);
			}
		};
		
		TreeSet<Student> set2 = new TreeSet<Student>(studentByMarks);
		set2.add(s1);
		set2.add(s2);
		set2.add(s3);
		set2.add(s4);
		set2.add(s5);

		for (Student student : set2)
			System.out.println(student);

		
		System.out.println("-------------------------------");
		
		Comparator<Student> byName=(s11,s22) -> s1.getName().compareTo(s2.getName());
		
		TreeSet< Student> ts=new TreeSet<Student>(byName);
		
		ts.add(s1);
		ts.add(s2);
		ts.add(s3);
		ts.add(s4);
		ts.add(s5);

		ts.forEach((stud) -> System.out.println(stud)) ;
		
		
		ts.forEach(System.out::println);
		


	}

}