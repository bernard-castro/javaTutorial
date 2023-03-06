package codeString;


public class CodeStringTest {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		String en = "10.10.START_DATE.Start Date";
		System.out.println("\nen: TEST STRING: \"" + en + "\"");
		CodeString cs = CodeString.decode(en);
		System.out.println("en: cs: " + cs.getCodeAsString());
		System.out.println("en: cs: " + cs.getMeaning());
		String ru = "10.10.START_DATE." + '\u041d' + '\u0430' + '\u0447' + '\u0430' + '\u043b' + '\u044c' + '\u043d' + '\u0430' + '\u044f' + ' ' + '\u0434' + '\u0430' + '\u0442' + '\u0430';
		System.out.println("\nru: TEST STRING: \"" + ru + "\"");
		cs = CodeString.decode(ru);
		System.out.println("ru: cs: " + cs.getCodeAsString());
		System.out.println("ru: cs: " + cs.getMeaning());

		String code = "START_DATE";
		String meaning = "" + '\u041d' + '\u0430' + '\u0447' + '\u0430' + '\u043b' + '\u044c' + '\u043d' + '\u0430' + '\u044f' + ' ' + '\u0434' + '\u0430' + '\u0442' + '\u0430';
		String scStr = CodeString.encode(code, meaning);
		System.out.println("\nscStr: \"" + scStr + "\"");

	}
}
