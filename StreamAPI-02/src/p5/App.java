package p5;

import java.util.Arrays;
import java.util.List;
import java.util.function.BiPredicate;
import java.util.function.Function;
import java.util.function.Predicate;

public class App {

	public static Predicate<String> checkIfStartsWith(String letter) {
		Predicate<String> check = (n) -> n.startsWith(letter);
		return check;
	}

	public static void main(String[] args) {

		Function<String, Predicate<String>> checkLetter = (String n) -> {

			Predicate<String> predict = (name) -> name.startsWith(n);
			return predict;
		};

		Function<String, BiPredicate<String,String>> checkLetterBi = (String n) -> {

			BiPredicate<String,String> predict = (name,n1) -> name.startsWith(n1);
			return predict;
		};

		Function<String, Predicate<String>> checkFun = new Function<String, Predicate<String>>() {

			public java.util.function.Predicate<String> apply(String t) {

				Predicate<String> predict = (name) -> name.startsWith(t);
				return predict;
			};
		};

		List<String> movies = Arrays.asList("3 Idiots", "Dangal", "Sholay", "Dilwale Dulhania Le Jayenge",
				"Zindagi Na Milegi Dobara", "Chennai Express", "Bajrangi Bhaijaan", "PK", "Sholay Pathaan", "Jawan");

		long movieCnt = movies.stream().filter(checkFun.apply("S")).count();
		System.out.println(movieCnt);
		long movieCnt1 = movies.stream().filter(checkLetter.apply("S")).count();
		System.out.println(movieCnt1);
		
		long movieCnt2 = movies.stream().filter((Predicate<? super String>) checkLetterBi.apply("S")).count();
		System.out.println(movieCnt2);

	}

}