package p1;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class App03 {
	public static void main(String[] args) {
		
		// convert num to string
		
		List<Integer> list = Arrays.asList(1,2,3,4);
		List<String> list1 =list.stream().map((num)->String.valueOf(num)).collect(Collectors.toList());
		
		System.out.println(list1);
		
		
		
		
	}

}
