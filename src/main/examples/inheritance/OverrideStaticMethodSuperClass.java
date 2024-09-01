package inheritance;

public class OverrideStaticMethodSuperClass {

	public static Long getStaticLongId(){
		return 1L;
	}

	public static String getStaticStringId(){
		return getStaticLongId().toString();
	}

	public Long getInstanceLongId(){
		return 10L;
	}

	public String getInstanceStringId(){
		return getInstanceLongId().toString();
	}
}