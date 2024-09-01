package lawrence;

public class Test {

	public static void main(String args[])
	{
		AID a =new AID("LAWRENCE");
		AID b;
		b=a;
		System.out.println("a: " + a);
		System.out.println("b: " + b);
		a=null;
		System.out.println("a: " + a);
		System.out.println("b: " + b);
		System.out.println((b == null)?null:b.name);
	}
}
