package p2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class App03 {
		public static void main(String[] args) {
			
			List<Integer> list = Arrays.asList(10,20,30,40,50,60,70,80,90,100);
			
			List<Integer>list2 = list.stream().filter((num)->num%5==0?true:false).map((num)->num*2).collect(Collectors.toList());
			
			System.out.println(list2);
			
			
			

		}
}