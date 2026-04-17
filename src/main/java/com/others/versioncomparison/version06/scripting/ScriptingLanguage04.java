package com.others.versioncomparison.version06.scripting;

import java.util.List;
import javax.script.ScriptEngine;
import javax.script.ScriptEngineFactory;
import javax.script.ScriptEngineManager;

public class ScriptingLanguage04 {

    public static void main(String[] args) {

        ScriptEngineManager mgr = new ScriptEngineManager();
        ScriptEngine engine = mgr.getEngineByName("ECMAScript");

        List<ScriptEngineFactory> scriptFactories = mgr.getEngineFactories();

        for (ScriptEngineFactory factory : scriptFactories) {
            String langName = factory.getLanguageName();
            String langVersion = factory.getLanguageVersion();
            if (langName.equals("ECMAScript") && langVersion.equals("1.6")) {
                engine = factory.getScriptEngine();
                break;
            }
        }
    }
}
