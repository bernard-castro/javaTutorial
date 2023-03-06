package hexa;

public class HexaInHtml {

	/**
	 * @param args
	 */
	public static void main(String[] args)
	{
		//new HexaInHtml().weekdays();
		//new HexaInHtml().characterizeString();
		//new HexaInHtml().displaySettings();
		//new HexaInHtml().displaySettings1();
		new HexaInHtml().displaySettings2();
	}

	void weekdays()
	{
		char[] sundayRu = {'\u0412', '\u043e', '\u0441', '\u043a', '\u0440', '\u0435', '\u0441', '\u0435', '\u043d', '\u044c', '\u0435'};
		char[] mondayRu = {'\u041f', '\u043e', '\u043d', '\u0435', '\u0434', '\u0435', '\u043b', '\u044c', '\u043d', '\u0438', '\u043a'};
		char[] tuesdayRu = {'\u0412', '\u0442', '\u043e', '\u0440', '\u043d', '\u0438', '\u043a'};
		char[] wednesdayRu = {'\u0421', '\u0440', '\u0435', '\u0434', '\u0430'};
		char[] thursdayRu = {'\u0427', '\u0435', '\u0442', '\u0432', '\u0435', '\u0440', '\u0433'};
		char[] fridayRu = {'\u041f', '\u044f', '\u0442', '\u043d', '\u0438', '\u0446', '\u0430'};
		char[] saturdayRu = {'\u0421', '\u0443', '\u0431', '\u0431', '\u043e', '\u0442', '\u0430'};

		char temp[] = sundayRu;
		for(int i=0; i < temp.length; i++)
		{
			System.out.print("&#" + (int)temp[i]);
		}
		System.out.print(", ");
		temp = mondayRu;
		for(int i=0; i < temp.length; i++)
		{
			System.out.print("&#" + (int)temp[i]);
		}
		System.out.print(", ");
		temp = tuesdayRu;
		for(int i=0; i < temp.length; i++)
		{
			System.out.print("&#" + (int)temp[i]);
		}
		System.out.print(", ");
		temp = wednesdayRu;
		for(int i=0; i < temp.length; i++)
		{
			System.out.print("&#" + (int)temp[i]);
		}
		System.out.print(", ");
		temp = thursdayRu;
		for(int i=0; i < temp.length; i++)
		{
			System.out.print("&#" + (int)temp[i]);
		}
		System.out.print(", ");
		temp = fridayRu;
		for(int i=0; i < temp.length; i++)
		{
			System.out.print("&#" + (int)temp[i]);
		}
		System.out.print(", ");
		temp = saturdayRu;
		for(int i=0; i < temp.length; i++)
		{
			System.out.print("&#" + (int)temp[i]);
		}
		System.out.print(", ");
		temp = sundayRu;
		for(int i=0; i < temp.length; i++)
		{
			System.out.print("&#" + (int)temp[i]);
		}
		System.out.print(", ");
	}

	void characterizeString()
	{
		String sn = "abcde";
		StringBuffer sb = new StringBuffer();
		System.out.println("");
		for(int index=0; index < sn.length(); index++)
		{
			char c = sn.charAt(index);
			sb.append("&#" + (int)c);
		}
		System.out.print("sb: " + sb.toString());
		System.out.println("");
		
	}

	void displaySettings()
	{
		char[] displaySetting = {'\u041d', '\u0430', '\u0441', '\u0442', '\u0440', '\u043e', '\u0439', '\u043a', '\u0438', ' ', '\u043e', '\u0442', '\u043e', '\u0431', '\u0440', '\u0430', '\u0436', '\u0435', '\u043d', '\u0438', '\u044f', '.', '.', '.'};
		for(int i=0; i < displaySetting.length; i++)
		{
			System.out.print("&#" + (int)displaySetting[i]);
		}
	}

	void displaySettings1()
	{
		char[] displaySetting = {'\u041d', '\u0435', ' ', '\u043e', '\u043f', '\u0440', '\u0435', '\u0434', '\u0435', '\u043b', '\u0435', '\u043d', '\u043e'};
		for(int i=0; i < displaySetting.length; i++)
		{
			System.out.print("&#" + (int)displaySetting[i]);
		}
	}

	void displaySettings2()
	{
		System.out.println("");
		char[] displaySetting = {'\u0422','\u0435','\u0445','\u043d','\u0438','\u0447','\u0435','\u0441','\u043a','\u0438','\u0439',' ','\u0440','\u0438','\u0441','\u043a'};
		for(int i=0; i < displaySetting.length; i++)
		{
			System.out.print("&#" + (int)displaySetting[i]);
		}
	}
	
}
