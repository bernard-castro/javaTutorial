package enumex;

enum Week {
	Monday, Tuesday, Wednesday, Thursday, Friday, Saturaday, Sunday
}

enum Blah {
	TEXT1("text1", "message 1"), TEXT2("text2", "message 2"), TEXT3("text3", "message 3"), TEXT4("text4", "message 4");
	private String text;
	private String message;
	Blah(String text, String message) {
		this.text = text;
		this.message = message;
	}
	public String getText() {
		return this.text;
	}
	public String getMessage() {
		return this.message;
	}
	public static String getMessage(String text) {
		if (text != null) {
			for (Blah b : Blah.values()) {
				if (b.getText().equals(text)) {
					return b.getMessage();
				}
			}
			return null;
		}
		return null;
	}

}
public class ValueOf {
	public static void main(String args[]) {
		Week day;
		//
		day = Week.valueOf("Monday");
		System.out.println("day contains " + day);

		System.out.println(Blah.getMessage(Blah.TEXT2.getText()));
	}
}