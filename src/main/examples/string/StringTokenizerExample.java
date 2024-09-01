package string;

import java.util.StringTokenizer;

public class StringTokenizerExample {

	public static void main(String[] args) {
		StringTokenizer st = new StringTokenizer("1,2, 3", ", ");
		while(st.hasMoreElements()) {
			System.out.println(st.nextElement());
		}
	}

}
