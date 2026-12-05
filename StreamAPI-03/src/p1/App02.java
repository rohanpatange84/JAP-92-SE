package p1;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class App02 {
	public static void main(String[] args) {

		List<String> name = Arrays.asList("Ram", "Sham", "Pawan", "Kunal");
		
		List<String> newName = new ArrayList<>();
		
		newName = name.stream().map((str) -> "Mr. ".concat(str)).collect(Collectors.toList());

		System.out.println(newName);
	}

}
