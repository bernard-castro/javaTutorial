package hexa;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

class ReadInBytesRequest
{
	String baseDir = ".\\src\\hexa";
	String filename = "request.bin";

	//pass the first argument as the directory name and the second one as the file name
	public static void main(String str[])
	{
		System.out.println("Begin");
		ReadInBytesRequest rif = new ReadInBytesRequest();
		File folder=new File(rif.baseDir);
	
		if(folder.exists())
		{
			if(folder.isDirectory())
			{
				rif.process(new File(folder, rif.filename));
			}
		} else {
			System.out.println("The folder is not Found");
		}
		System.out.println("End");
	}

	void process(File dirFile) {
		FileInputStream fos = null;
		try {
			fos = new FileInputStream(dirFile);
			byte[] bArr = new byte[512];
			fos.read(bArr);
			for (byte b : bArr) {
				char ch = (char) b;
				System.out.println("(char) ch: " + (char) ch);
				System.out.println("Integer.toHexString: " + Integer.toHexString( 0x10000 | (int)ch).substring(1));
				System.out.println("(int) ch: " + (int) ch);
			}
			fos.close();
		} catch (FileNotFoundException e) {
			e.printStackTrace();
		} catch (IOException e) {
			e.printStackTrace();
		} finally {
			try {
				if (fos != null)
					fos.close();
			} catch (IOException e) {
				System.err.println("Error in closing streams.");
			}
		}
	}

}