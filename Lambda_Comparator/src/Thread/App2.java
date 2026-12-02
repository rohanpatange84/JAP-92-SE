package Thread;

import java.util.ArrayList;
import java.util.List;

public class App2 {

	public static void main(String[] args) {

		Runnable task1 = () -> {
			for (int i = 1; i <= 5; i++)
				System.out.println(i * 5);
		};

		Runnable task2 = () -> {
			for (int i = 1; i <= 5; i++)
				System.out.println(i * 7);
		};

		Runnable task3 = () -> {
			for (int i = 1; i <= 5; i++)
				System.out.println(i * 9);
		};

		Runnable task4 = () -> {
			for (int i = 1; i <= 5; i++)
				System.out.println(i * 11);
		};

		List<Runnable> list = new ArrayList<>();

		list.add(task1);
		list.add(task2);
		list.add(task3);
		list.add(task4);

		for (Runnable rn : list) {
			Thread t1 = new Thread(rn);
			t1.start();
		}

		// not valid
		// list.forEach((li)->System.out.println("-->"+li));

	}

}
