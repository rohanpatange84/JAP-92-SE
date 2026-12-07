package Anominus_class;

import java.util.ArrayList;
import java.util.List;

public class App {

	public static void main(String[] args) {

		Runnable task1 = new Runnable() {

			@Override
			public void run() {
				for (int i = 1; i <= 5; i++) {
					System.out.println(i * 5);
				}

			}

		};

		Runnable task2 = new Runnable() {

			@Override
			public void run() {
				for (int i = 1; i <= 5; i++) {
					System.out.println(i * 7);
				}

			}

		};

		Runnable task3 = new Runnable() {

			@Override
			public void run() {
				for (int i = 1; i <= 5; i++) {
					System.out.println(i * 9);
				}

			}

		};

		Runnable task4 = new Runnable() {

			@Override
			public void run() {
				for (int i = 1; i <= 5; i++) {
					System.out.println(i * 11);
				}

			}

		};

		List<Runnable> list = new ArrayList<Runnable>();

		list.add(task1);
		list.add(task2);
		list.add(task3);
		list.add(task4);

		for (Runnable rn : list) {
			Thread th = new Thread(rn);
			th.start();
		}

	}

}
