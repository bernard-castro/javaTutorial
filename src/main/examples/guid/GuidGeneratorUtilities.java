package guid;

import com.bhn.utilities.Guid;

/**
 * V2 Framework
 * 
 */
public class GuidGeneratorUtilities {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		for (int i=0; i < 1; i++) {
			Guid guid = new Guid();
			System.out.println(guid.toString());
		}

	}
}
