package enumex;

public class ExampleCardBrandStatus {

	public static void main(String[] args) {
		Object obj = CardBrandStatus.ACTIVATED;
		if (obj instanceof String) {
			System.out.println("How come?");
		} else {
			System.out.println("Okay");
		}
	}

}
