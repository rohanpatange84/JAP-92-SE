package p2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class App01 {
	public static void main(String[] args) {
		
		List<String> list = Arrays.asList("Ram", "Sham", "Pawan", "Kunal");
		
		List<String> list2 =list.stream().map((str) -> str.concat("@gmail.com")).collect(Collectors.toList());
		
		System.out.println(list2);
		
		System.out.println("--------------------");
	}

}
