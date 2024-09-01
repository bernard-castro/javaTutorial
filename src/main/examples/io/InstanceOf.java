package io;

import java.io.IOException;

public class InstanceOf {

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		Exception e = new IOException();
		if ( e.getCause() instanceof IOException ) {
			System.out.println("IOException");
		}
	}

}
