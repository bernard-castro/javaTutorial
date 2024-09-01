package string;
import codeString.CodeString;


public class StringFxns {

	public static void main(String[] args) {
		String code = "N@#@PROJECT_NAME#@#N@#@MASTER_PROJECT_NAME#@#N@#@SCHEDULED_DURATION#@#Y@#@SCHEDULED_FINISH_DATE#@#Y@#@SCHEDULED_START_DATE#@#N@#@EFFORT";
		String meaning = "PORTLET_TOOLTIP_NAME.TXT#@#PORTLET_TOOLTIP_PROJECT_NAME.TXT#@#PORTLET_TOOLTIP_SCHEDULED_DURATION.TXT#@#PORTLET_TOOLTIP_SCHEDULED_FINISH_DATE.TXT#@#PORTLET_TOOLTIP_SCHEDULED_START_DATE.TXT#@#PORTLET_TOOLTIP_EFFORT.TXT";
		CodeString codeString = new CodeString(meaning, code);
		System.out.println("codeString.getCodeAsString(): " + codeString.getCodeAsString());
		System.out.println("codeString.getMeaning(): " + codeString.getMeaning());

		String[] tooltipKeys = {"PORTLET_TOOLTIP_NAME.TXT","PORTLET_TOOLTIP_PROJECT_NAME.TXT","PORTLET_TOOLTIP_SCHEDULED_DURATION.TXT","PORTLET_TOOLTIP_SCHEDULED_FINISH_DATE.TXT","PORTLET_TOOLTIP_SCHEDULED_START_DATE.TXT","PORTLET_TOOLTIP_EFFORT.TXT"};
		String str = codeString.getMeaning();
		if (str != null)
		{
			String tooltipKey = null;
			for(int i = 0; i < tooltipKeys.length; i++)
			{
				tooltipKey = tooltipKeys[i];
				if (str.indexOf(tooltipKey) >= 0)
				{
					str = str.replaceFirst(tooltipKey, "iiiii" + i);
				}
			}
			codeString = new CodeString(str, codeString.getCode());
			System.out.println("codeString.getCodeAsString(): " + codeString.getCodeAsString());
			System.out.println("codeString.getMeaning(): " + codeString.getMeaning());
		}
	}
}
