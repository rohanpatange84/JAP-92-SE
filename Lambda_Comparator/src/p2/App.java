package p2;

class Table extends Thread{

	@Override
	public void run() {
		for(int i=1;i<=10;i++) {
			System.out.println(i*1);
		}
		
	}
	
	
}


public class App {
	
	public static void main(String[] args) {
		
		Table t1 = new Table();
		t1.start();
		
		
		
	}

}
