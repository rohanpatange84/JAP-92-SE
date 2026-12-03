package p2;

import java.util.Arrays;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Predicate;

public class App {
	public static void main(String[] args) {
		List<String> friends = Arrays.asList("Rahul", "Amit", "Priya", "Sneha", "Rohit", "Neha", "Vikas", "Pooja",
				"Karan", "Anjali");
		
		
		Predicate<String> predicate = new Predicate<String>() {

			@Override
			public boolean test(String t) {
				System.out.println("Predicate called");
				return t.startsWith("R");
			}
			
		};
		
		friends.stream().filter(predicate);
		
		Consumer<String> consumer = new Consumer<String>() {

			@Override
			public void accept(String t) {
				System.out.println("******"+t+"******");
				
			}
			
		};
		
		friends.stream().filter(predicate).forEach(consumer);
		
	}

}
