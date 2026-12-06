package Stack;


import java.util.Stack;
public class App {
		public static void main(String[] args) {
			
			Stack<Integer> st = new Stack();
			
			System.out.println(st.empty());
			
			
			st.push(11);
			st.push(22);
			st.push(33);
			st.push(44);
			
			System.out.println(st);
			
			
			
			System.out.println(st.empty());
			
			int num = st.peek();
			System.out.println(num);
			
			
			System.out.println(st);
			
			int num1=st.pop();
			System.out.println(st);
			
			System.out.println(num1);
			
			st.push(44);
			st.push(44);
			
			
			
			System.out.println(st);
			
			System.out.println(st.search(44));
		}
}
