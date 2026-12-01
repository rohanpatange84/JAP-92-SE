package p3;

import java.util.function.Function;

import p1.Student;
public class App {
	public static void main(String[] args) {
		
		Student s1 = new Student(11,"Rohan",78.20);
		
		
		Function<Integer,Integer> fun =  Math::abs;
		
		System.out.println(fun.apply(10));
		
		Function<Integer, Integer> square = Math::abs;


		
	}

}
