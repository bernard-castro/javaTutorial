package hexa;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

class WriteInBytesResponse
{
	String baseDir = ".\\src\\hexa";
	String filename = "response.bin";

	//pass the first argument as the directory name and the second one as the file name
	public static void main(String str[])
	{
		System.out.println("Begin");
		WriteInBytesResponse rif = new WriteInBytesResponse();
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
		FileOutputStream fos = null;
		int messageLength = 7;
		StringBuffer message = new StringBuffer();
		message.append("100006266262612000003749396");
		message.append('\u001C');
		message.append("00000000000");
		message.append('\u001C');
		message.append("00000054500");
		message.append('\u001C');
		message.append("Expiry:16/04/2038");
		message.append('\u001C');
		message.append("000000000");
		message.append('\u001C');
		message.append("0000");
		message.append('\u001C');
		messageLength += message.length();
		System.out.println("messageLength: " + messageLength);
		System.out.println("Integer.toHexString: " + Integer.toHexString( 0x10000 | messageLength).substring(1));
		char c = (char) messageLength;
		System.out.println("(char) messageLength: " + c);
		System.out.println("(int) c: " + (int) c);

		StringBuffer envelope = new StringBuffer();
		envelope.append('\u0000');
		envelope.append(c);
		//constants
		envelope.append('\u0060');
		envelope.append('\u0040');
		envelope.append('\u0000');
		envelope.append('\u0001');
		envelope.append('\u0001');

		System.out.println("envelope.toString() + message.toString(): " + envelope.toString() + message.toString());
		String entireMessage = envelope.append(message).toString();
		System.out.println("envelope.toString() + message.toString(): " + entireMessage);
		try {
			fos = new FileOutputStream(dirFile);
			fos.write(entireMessage.getBytes());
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