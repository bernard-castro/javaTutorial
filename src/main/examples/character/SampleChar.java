package character;

public class SampleChar {

	public static void main(String[] args) {
		char c = 'Â';
		System.out.println("\"" + c + "\" : " + (int) c + " : \"\u00C2\"");
		c = ' ';
		System.out.println("\"" + c + "\" : " + (int) c + " : \"\u0020\"");
		c = 'É';
		System.out.println("\"" + c + "\" : " + (int) c + " : \"\u00C9\"");
		c = 'é';
		System.out.println("\"" + c + "\" : " + (int) c + " : \"\u00E9\"");
		c = 'â';
		System.out.println("\"" + c + "\" : " + (int) c + " : \"\u00E2\"");
		c = '€';
		System.out.println("\"" + c + "\" : " + (int) c + " : \"\u20AC\"");
		//8364
		//4096 - 2 = 8192
		//256
		//16 = 172 = 10
		c = '“';
		System.out.println("\"" + c + "\" : " + (int) c + " : \"\u201C\"");
		//8220
		//4096 - 2 = 
		//256
		//16 = 28 = 1
		c = '©';
		System.out.println("\"" + c + "\" : " + (int) c + " : \"\u2014\"");
	}
}
