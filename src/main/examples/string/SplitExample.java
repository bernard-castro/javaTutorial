package string;

public class SplitExample {
	public static void main(String[] args) {
		String str = "a,b,,c";
		String[] strArr = str.split(",");
		for(int i=0;i<strArr.length;i++) {
			System.out.println(strArr[i].trim());
		}

	}
}
