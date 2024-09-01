package hexa;

import java.util.HashMap;
import java.util.Map;

public class FSDSeparators {

    public static char FS = (char)0x1C; //'\034';
    public static char US = (char)0x1F; //'\037';
    public static char RS = (char)0x1E; //'\036';
    public static char GS = (char)0x1D; //'\035';

    private Map<String, Character> separators;

	public FSDSeparators() {
		separators = new HashMap<String, Character>();
		
        setSeparator("FS", FS);
        setSeparator("US", US);
        setSeparator("GS", GS);
        setSeparator("RS", RS);
	}

    public void setSeparator(String separatorName, char separator) {
        separators.put(separatorName, new Character(separator));
        
    }

	public Map<String, Character> getSeparators() {
		
		Map<String, Character> separatorList = new HashMap<String, Character>();
		separatorList.putAll(separators);
		
		return separatorList;
	}

	public void setSeparators(Map<String, Character> separators) {
		this.separators = separators;
	}
}
