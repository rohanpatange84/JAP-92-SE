package p4;

import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;

public class App {

	public static Predicate<String> checkIfStartsWith(String letter) {
		Predicate<String> check = (n) -> n.startsWith(letter);
		return check;
	}

	public static void main(String[] args) {

		String input = "T";

		Predicate<String> letterP = (String n) -> n.startsWith("T");

		Predicate<String> letterA = (String n) -> n.startsWith("A");
		Predicate<String> letterS = (String n) -> n.startsWith("S");

		List<String> actors = Arrays.asList("Shah Rukh Khan", "Salman Khan", "Aamir Khan", "Akshay Kumar",
				"Hrithik Roshan", "Ranbir Kapoor", "Ranveer Singh", "Ajay Devgn", "Amitabh Bachchan", "Varun Dhawan");

		List<String> actresses = Arrays.asList("Deepika Padukone", "Alia Bhatt", "Katrina Kaif", "Priyanka Chopra",
				"Kareena Kapoor", "Anushka Sharma", "Kriti Sanon", "Shraddha Kapoor", "Kiara Advani", "Madhuri Dixit");

		List<String> movies = Arrays.asList("3 Idiots", "Dangal", "Sholay", "Dilwale Dulhania Le Jayenge",
				"Zindagi Na Milegi Dobara", "Chennai Express", "Bajrangi Bhaijaan", "PK", "Pathaan", "Jawan");

		long actorsCnt = actors.stream()
							   .filter(checkIfStartsWith("A"))
							   .count();

		
		
		long actressCnt = actresses.stream()
				                   .filter(checkIfStartsWith("K"))
				                   .count();

		long movieCnt = movies.stream()
							.filter(checkIfStartsWith("J"))
			                .count();
		System.out.println(movieCnt);
		
		
	}

}