package p1;

import java.util.List;
import java.util.function.Consumer;
import java.util.Arrays;
import java.util.Iterator;

public class App {

	public static void main(String[] args) {
		List<String> actresses = Arrays.asList("Deepika Padukone", "Alia Bhatt", "Katrina Kaif", "Kareena Kapoor",
				"Priyanka Chopra", "Kiara Advani", "Shraddha Kapoor", "Kriti Sanon", "Anushka Sharma", "Madhuri Dixit");

		for (int i = 0; i < actresses.size(); i++) {
			System.out.println(actresses.get(i));
		}

		System.out.println("---------------------");

		for (String name : actresses)
			System.out.println(name);

		System.out.println("+++++++++++++++++++++");

		Iterator<String> itr = actresses.iterator();
		while (itr.hasNext()) {
			System.out.println(itr.next());
		}

		System.out.println("+++++++++++++++++++++");

		Consumer<String> c1 = (str) -> System.out.println("--> " + str);

		actresses.forEach(c1);

		System.out.println("-------------------------");

		actresses.forEach((str) -> System.out.println("==> " + str));
		System.out.println("-----------------------");
		actresses.forEach(str -> System.out.println("++> " + str));
		
		actresses.forEach(System.out::println);

	}

}
