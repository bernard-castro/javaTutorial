package recursion;

import java.io.File;
class ListDir
{
	//pass the first argument as the directory name and the second one as the file name
	public static void main(String str[])
	{
		if(str.length==1)
		{	
			String dirname=str[0]; 
			File folder=new File(dirname);
		
			if(folder.exists())
			{
				System.out.println("A file with the name "+dirname+" is found");
				System.out.println("The Absolute Path is "+folder.getAbsolutePath());
			
				if(folder.isDirectory())
				{
					System.out.println("The Directory of "+dirname + " is :");
					String name[]=folder.list();
					for(int i=0;i<name.length;i++)
						System.out.println(name[i]);
				}
				else
					System.out.println("The name mentioned is not a Directory");
			}
			else
				System.out.println("The folder is not Found");
		}
		else
		{
			System.out.println("The usage is java ListDir <directory name/path>");
		}
	}

}