package inheritance;

public class OverrideStaticMethodSubClass extends OverrideStaticMethodSuperClass{


	public static Long getStaticLongId(){
		return 2L;
	}

	public Long getInstanceLongId(){
		return 20L;
	}

	public static final void main(String args[]){
		OverrideStaticMethodSubClass subClassInstance = new OverrideStaticMethodSubClass();
		System.out.println("Static overloading:\t" +
				OverrideStaticMethodSubClass.getStaticLongId() + "\t" +
				OverrideStaticMethodSubClass.getStaticStringId());
		System.out.println("Instance overloading:\t"+
				subClassInstance.getInstanceLongId() + "\t" +
				subClassInstance.getInstanceStringId());
	}
}