package jnlp;

import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashSet;
import java.util.Properties;

public class JNLPServlet {

	public static void main(String args[]) {
    	URL url = null;
        try {
        	url = new URL("http://labmvitg27:45800/itg/html/client/mlu.conf");
            loadFromStream(url.openStream());
//            InputStream in = new JNLPServlet().getClass().getClassLoader().getResourceAsStream("http://labmvitg27:45800/itg/html/client/mlu.conf");
//            loadFromStream(in);
        } catch (IOException ex) {
        }
	}

    public static void loadFromStream(InputStream in) {
   		HashSet configuredlanguages = new HashSet();
		try {
			Properties props = new Properties();
			props.load(in);
			// Loop through all the language codes
			String languageCodes = props
					.getProperty("LanguageCode.supportedLanguages");
			if (languageCodes != null) {
				for (String languageCode : languageCodes.split(",")) {
					// Create and Add supportedLanguages
					String localeLanguage = props.getProperty(languageCode
							+ "." + "localeLanguage");
					String localeCountry = props.getProperty(languageCode + "."
							+ "localeCountry");
					if (localeCountry == null)
						localeCountry = "";
					configuredlanguages.add(new String(props
							.getProperty(languageCode + "." + "languageCode")
							+ " "
							+ props.getProperty(languageCode + "."
									+ "nlsLanguage")
							+ " "
							+ props.getProperty(languageCode + "."
									+ "displayName")
							+ " "
							+ props.getProperty(languageCode + "."
									+ "nlsTerritory")));
				}
			}
			System.out.println(configuredlanguages);
		} catch (Exception e) {
		}
    }
}
