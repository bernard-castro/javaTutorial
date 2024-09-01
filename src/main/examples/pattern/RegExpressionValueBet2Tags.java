package pattern;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class RegExpressionValueBet2Tags {
	public static void main(String[] args) {
		RegExpressionValueBet2Tags.test1();
		RegExpressionValueBet2Tags.test2();
		RegExpressionValueBet2Tags.test3();
	}

	static void test1() {
		System.out.println("--test1");
		String s = "<B>Test</B>";
		String reg = "<.*?>(.*)<\\/.*?>";
		Pattern p = Pattern.compile(reg);
		Matcher m = p.matcher(s);
		while (m.find()) {
			String s1 = m.group();
			System.out.println(s1);
		}
	}

	static void test2() {
		System.out.println("--test2");
		String s = "<B Att=\"text\">Test</B><C>Test1</C>"; // <-- Fix 1
		String reg = "<.*?>(.*?)</.*?>";
		Pattern p = Pattern.compile(reg);
		Matcher m = p.matcher(s);
		while (m.find()) {
			String s1 = m.group(1);
			System.out.println(s1);
		}
	}

	static void test3() {
		System.out.println("--test3");
		String s = "and(gt(summay.name,somename)),or(lt(summay.name,somename)),and(eq(details.notes,somenotes))";
		System.out.println("--and");
		String reg1 = "(and\\()(.*?)(\\)),(or\\()(.*?)(\\))";
		Pattern p1 = Pattern.compile(reg1);
		Matcher m1 = p1.matcher(s);
		while (m1.find()) {
			String s1 = m1.group(2);
			System.out.println(s1);
		}
		String reg2 = "(or\\()(.*?)(\\))";
		System.out.println("--or");
		Pattern p2 = Pattern.compile(reg2);
		Matcher m2 = p2.matcher(s);
		while (m2.find()) {
			String s2 = m2.group(2);
			System.out.println(s2);
		}
	}
}
