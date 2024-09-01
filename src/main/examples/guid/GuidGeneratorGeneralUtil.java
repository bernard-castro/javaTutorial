package guid;

import com.bhn.general.util.Guid;

/**
 * V1 Framework
 * 
 */
public class GuidGeneratorGeneralUtil {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		for (int i=0; i < 10; i++) {
			Guid guid = new Guid();
			System.out.println(guid.toString());
		}

	}

}
