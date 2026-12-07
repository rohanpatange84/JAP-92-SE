package p3;

import java.util.ArrayList;
import java.util.List;

class App {
	public static List<Integer> findSubstring(String s, String[] words) {

		List<Integer> num = new ArrayList<>();
		List<String> list = new ArrayList<>();

		for (int i = 0; i < words.length; i++) {
			String str = words[i];
			for (int j = 0; j < words.length; j++) {
				if (words[i].equals(words[j]))
					continue;
				str = str.concat(words[j]);

			}
			list.add(str);
		}

		System.out.println(list);

		for (int i = 0; i < list.size(); i++) {

			int n = s.indexOf(list.get(i));
			if (n == 0) {

				num.add(s.indexOf(list.get(i)));
				continue;

			}
			if (n > 0) {

				num.add(s.indexOf(list.get(i)));

			}
		}

		return num;

	}

	public static void main(String[] args) {

		String s = "barfoofoobarthefoobarman";
		String[] words = new String[]{"bar", "foo", "the"};

		System.out.println("-->" + findSubstring(s, words));

	}
}