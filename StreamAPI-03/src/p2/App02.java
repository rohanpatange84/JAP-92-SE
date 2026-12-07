package p2;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class App02 {
	public static void main(String[] args) {

		List<Integer> list = Arrays.asList(11, 22, 33, 44,55,66,77,88,99,110,120);

		List<Integer> list2 = list.stream().map(num -> num * 10).collect(Collectors.toList());

		System.out.println(list2);
		
		System.out.println("-----------------------");

		List<Integer> list3 = list.stream().map(num -> num + 10).collect(Collectors.toList());

		System.out.println(list3);
		
		System.out.println("------------------------");
		
		List<Integer> list4 = list.stream().map(num -> num - 2).collect(Collectors.toList());
		
		System.out.println("-----------------------");

		System.out.println(list4);
		System.out.println("-----------------------");
		
		List<Integer> list5 = list.stream().filter((num)->num>50?true:false).collect(Collectors.toList());

		System.out.println(list5);
		
		
		System.out.println("------------------------");
		List<Integer> list6 = list.stream().filter((num)->num<100?true:false).collect(Collectors.toList());

		System.out.println(list6);
		
		
		List<Integer> negnum = Arrays.asList(0,11,-2,0,-77,8,-9);
		
		List<Integer> list7 = negnum.stream().filter((num)->num>=0?true:false).collect(Collectors.toList());
		System.out.println(list7);
		
		System.out.println("------------------------");
		
		List<Integer> list8 = negnum.stream().filter((num)->num!=0?true:false).collect(Collectors.toList());
		System.out.println(list8);
		
		
		
		
	}
}
