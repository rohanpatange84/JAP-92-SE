package p3;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

public class App {

	public static void main(String[] args) {
		List<String> friends = Arrays.asList("Rahul", "Amit", "Priya", "Sneha", "Rohit", "Neha", "Vikas", "Pooja",
				"Karan", "Anjali");

		Predicate<String> letterP = (String n) -> n.startsWith("P");
		Predicate<String> letterA = (String n) -> n.startsWith("A");
		Predicate<String> letterS = (String n) -> n.startsWith("S");

		List<String> listWithR = friends.stream().map(String::toUpperCase).filter(letterP).collect(Collectors.toList());

		List<String> listWithA = friends.stream().map(String::toUpperCase).filter(letterA).collect(Collectors.toList());

		System.out.println("-------------------------------");

		List<String> actors = Arrays.asList("Shah Rukh Khan", "Salman Khan", "Aamir Khan", "Akshay Kumar",
				"Hrithik Roshan", "Ranbir Kapoor", "Ranveer Singh", "Ajay Devgn", "Amitabh Bachchan", "Varun Dhawan");

		List<String> actresses = Arrays.asList("Deepika Padukone", "Alia Bhatt", "Katrina Kaif", "Priyanka Chopra",
				"Kareena Kapoor", "Anushka Sharma", "Kriti Sanon", "Shraddha Kapoor", "Kiara Advani", "Madhuri Dixit");

		List<String> movies = Arrays.asList("3 Idiots", "Dangal", "Sholay", "Dilwale Dulhania Le Jayenge",
				"Zindagi Na Milegi Dobara", "Chennai Express", "Bajrangi Bhaijaan", "PK", "Pathaan", "Jawan");

		
		long actorsCnt=actors.stream()
			  .filter(letterA)
			  .count();
		
		long actressCnt=actresses.stream()
		         	   .filter(letterS)
                       .count();
		         	   

		long movieCnt=movies.stream()
		         	   .filter(letterP)
                       .count();
		
		System.out.println(actorsCnt);
		System.out.println(actressCnt);
		System.out.println(movieCnt);
		
	}

}