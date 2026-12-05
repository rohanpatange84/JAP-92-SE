package p1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class App04 {

	public static void main(String[] args) {
		
		
		
		List<String> name = Arrays.asList("Ram", "Sham", "Pawan", "Kunal");
		
		List<String> newName = name.stream().filter((str)->str.startsWith("R")).map((str)->str.toUpperCase()).collect(Collectors.toList());
		
		System.out.println(newName);
		
		
		
	}
}
