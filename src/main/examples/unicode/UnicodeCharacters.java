package unicode;

public class UnicodeCharacters {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Japanese");
		System.out.println("\\u0444: " + '\u0444');
		System.out.println("Korean");
		System.out.println("\\uAE6D: " + '\uAE6D');
		System.out.println("Chinese");
		System.out.println("\\u4FB4: " + '\u4FB4');
//		System.out.println("Single quote");
//		System.out.println("\\u0027: " + '\u0027');
		System.out.println("French");
		System.out.println("\\u00E9: " + '\u00E9');

		System.out.println("\nRussian");
		System.out.println("\\u042D: " + '\u042D');
		System.out.println("\\u042B: " + '\u042B');
		System.out.println("\\u042E: " + '\u042E');
		System.out.println("\\u0419: " + '\u0419');
		System.out.println("\\u042F: " + '\u042F');
		for(int i = 0; i < 1000; i++)
		{
//			System.out.println(i + ": " + (char)i);
		}

		System.out.println("Russian: " + "\u0412\u044b\u043f\u043e\u043b\u043d\u044f\u0435\u0442\u0441\u044f \u0437\u0430\u0433\u0440\u0443\u0437\u043a\u0430...");
	}

}
