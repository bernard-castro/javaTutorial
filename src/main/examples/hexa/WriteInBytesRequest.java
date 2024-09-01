package hexa;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

class WriteInBytesRequest
{
	String baseDir = ".\\src\\hexa";
	String filename = "request.bin";

	//pass the first argument as the directory name and the second one as the file name
	public static void main(String str[])
	{
		System.out.println("Begin");
		WriteInBytesRequest rif = new WriteInBytesRequest();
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
		String message = new String();
		message += "100006266262600006487365723";
		message += new String(new char[]{'\u001C'});
		message += "6280390038836600";
		message += new String(new char[]{'\u001C'});
		message += "15000";
		message += new String(new char[]{'\u001C'});
		message += "0000";
		message += new String(new char[]{'\u001C'});
		message += "1";
		message += new String(new char[]{'\u001C'});
		message += "";
		message += new String(new char[]{'\u001C'});
		message += "";
		message += new String(new char[]{'\u001C'});
		message += "1010181526";
		message += new String(new char[]{'\u001C'});
		message += "00";
		message += new String(new char[]{'\u001C'});
		message += "826";
		message += new String(new char[]{'\u001C'});
		message += "826";
		message += new String(new char[]{'\u001C'});
		message += "0000";
		message += new String(new char[]{'\u001C'});
		message += "0004";
		message += new String(new char[]{'\u001C'});
		message += "";
		message += new String(new char[]{'\u001C'});

		int intPaddingLen = 40;
		StringBuffer intPadding = new StringBuffer();
		for (int i = 0 ; i < intPaddingLen; i++ ) {
			intPadding.append(new String(new char[]{'\u000F'}));
		}
		message += intPadding;

		System.out.println("messageLength: " + messageLength);
		messageLength += message.length();
		System.out.println("messageLength: " + messageLength);

		int paddingLength = 512 - messageLength;
		System.out.println("paddingLength: " + paddingLength);
		StringBuffer spaces = new StringBuffer();
		for (int i = 0 ; i < paddingLength; i++ ) {
			spaces.append('\u0020');
		}
		System.out.println("spaces: " + spaces.length());
		message += spaces;

		System.out.println("Integer.toHexString: " + Integer.toHexString( 0x10000 | messageLength).substring(1));

		byte[] bArr = ByteUtil.intToByteArray(messageLength, 2);
		for (byte b: bArr) {
			System.out.println("byte[] b: " + b);
		}
		String bStr = new String(bArr);

		char c = (char) messageLength;
		System.out.println("(int) c: " + (int) c);

		StringBuffer envelope = new StringBuffer();
//		envelope.append('\u0000');
//		envelope.append(c);
		envelope.append(bStr);
		//constants
		envelope.append('\u0061');
		envelope.append('\u0040');
		envelope.append('\u0000');
		envelope.append('\u0001');
		envelope.append('\u0001');

		System.out.println("");
		String s = envelope.toString();
		char[] chArr = s.toCharArray();
		for (char ch : chArr) {
			System.out.println("(char) ch: " + (char) ch);
			System.out.println("Integer.toHexString: " + Integer.toHexString( 0x10000 | (int)ch).substring(1));
			System.out.println("(int) ch: " + (int) ch);
		}

		String entireMessage = envelope.toString() + message;
		System.out.println("entireMessage.length(): " + entireMessage.length());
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