package io;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;

public class TestURL {
	public TestURL() throws IOException {
		String resourceURL = "http://ammvitgl001.americas.hpqcorp.net:44000/itg/html/client/mlu.conf";
		InputStream in = this.getClass().getClassLoader().getResourceAsStream(resourceURL);
		System.out.println("In:" + in);
		in = null;
		URL o = new URL("http://ammvitgl001.americas.hpqcorp.net:44000/itg/html/client/mlu.conf");
		in = o.openStream();
		in.close();
		System.out.println("In:" + in);
	}
	public static void main(String[] args) throws IOException {
		new TestURL();
	}
}
