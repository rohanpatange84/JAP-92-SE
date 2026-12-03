package Extra;

class Count {
	volatile int cnt;

	public  void increment() {
		cnt++;
	}
}

class Ram extends Thread {
	private Count count;

	public Ram(Count count) {

		this.count = count;
	}

	@Override
	public void run() {

		for (int i = 0; i < 10000; i++) {

			count.increment();
			
			
		}

	}

}

class Sham extends Thread {

	private Count count;

	public Sham(Count count) {
		this.count = count;
	}

	@Override
	public void run() {
		for (int i = 0; i < 10000; i++) {

			count.increment();
			
			
		}

	}

}

public class App {

	public static void main(String[] args) throws InterruptedException {

		Count c1 = new Count();

		Ram r1 = new Ram(c1);
		Sham s1 = new Sham(c1);

		r1.start();

		s1.start();

		r1.join();
		s1.join();
		

		System.out.println(c1.cnt);
		
		s1.start();

	}

}
