package hexa;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;

class WriteInBytesPoll
{
	String baseDir = ".\\src\\hexa";
	String pollReq = "pollReq.bin";
	String pollRes = "pollRes.bin";

	//pass the first argument as the directory name and the second one as the file name
	public static void main(String str[])
	{
		System.out.println("Begin");
		WriteInBytesPoll rif = new WriteInBytesPoll();
		File folder=new File(rif.baseDir);
	
		if(folder.exists())
		{
			if(folder.isDirectory())
			{
				rif.process(new File(folder, rif.pollReq), '\u0005');
				rif.process(new File(folder, rif.pollRes), '\u0006');
			}
		} else {
			System.out.println("The folder is not Found");
		}
		System.out.println("End");
	}

	void process(File dirFile, char tdpuId) {
		FileOutputStream fos = null;
		StringBuffer envelope = new StringBuffer();

		envelope.append('\u0000').append('\u0007');
		envelope.append(tdpuId);
		envelope.append('\u0000').append('\u0000');
		envelope.append('\u0000').append('\u0000');

		try {
			fos = new FileOutputStream(dirFile);
			fos.write(envelope.toString().getBytes());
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