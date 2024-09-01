package gowallet.productline;

import com.bhn.general.util.Guid;

public class TestGuid {

	public static void main(String[] args) {
		try {
			Guid guid = new Guid("ZZ07CC6A5C6ZMQ1DX2T0P2H7VC");
			System.out.println("\"" + guid.toString() + "\"");
		} catch (Exception e) {
			e.printStackTrace();
		}
	}

}
