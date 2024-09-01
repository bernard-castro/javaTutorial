package io;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

import java.util.ArrayList;
import java.util.List;

public class TextInLineReplacer {

	private static String source = "C:\\Java\\workspace8x\\Temp\\src\\io\\KNTA_SERVER_PARAMETER_DEFAULTS.sql";
	private static String output = "C:\\Java\\workspace8x\\Temp\\src\\io\\results.sql";

    private List<String> stringList = null;

	public static void main(String[] args) throws Exception {
		TextInLineReplacer tilr = new TextInLineReplacer();
		tilr.storeStringFileInMemory(source);
		tilr.update();
		tilr.writeStringFile(output);
		System.out.println("done.");
	}

	public void storeStringFileInMemory(String filepath) throws Exception {
		List<String> locServerConfList = new ArrayList<String>();
		try {
			FileReader fr = new FileReader(filepath);
			BufferedReader in = new BufferedReader(fr);
			String line = null;

			while ((line = in.readLine()) != null) {
				String bom = "" + (char) 239 + (char) 187 + (char) 191;
				if (line.trim().indexOf(bom) == 0) {
					line = line.substring(3);
				}
				locServerConfList.add(line);
			}
			in.close();
			fr.close();
		} catch(IOException ioe) {
			throw new Exception(ioe);
		}
		this.setStringList(locServerConfList);
	}

	public void writeStringFile(String filepath) throws Exception {
		try {
			FileWriter fr = new FileWriter(filepath);
			PrintWriter out = new PrintWriter(fr);

			List<String> localStringList = getStringList();
			for (String o : localStringList) {
				out.println(o.toString());
			}
			out.close();
			fr.close();
		} catch(IOException ioe) {
			throw new Exception(ioe);
		}
	}

	public void update() {
		List<String> localStringList = new ArrayList<String>();
		int i = 0;
		int j = 0;
		for ( ; i < this.getStringList().size(); i++) {
			if ( this.getStringList().get(i).trim().equals(";") ) {
				for ( ; j <= i; j++) {
					if ( j == (i-6) ) {
						localStringList.add("  , 'N'");
					} else {
						localStringList.add(this.getStringList().get(j));
					}
				}
			}
		}
		for ( ; j < this.getStringList().size(); j++) {
			localStringList.add(this.getStringList().get(j));
		}
		this.setStringList(localStringList);

	}

	/**
	 * @return the stringList
	 */
	public List<String> getStringList() {
		return stringList;
	}

	/**
	 * @param stringList the stringList to set
	 */
	public void setStringList(List<String> stringList) {
		this.stringList = stringList;
	}
	
}
