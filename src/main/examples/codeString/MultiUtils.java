package codeString;

import java.util.*;

public class MultiUtils {
    public final static String DELIMITER = "#@#";
    public final static String COMMA = ",";
    public final static String COMMA_QUOTES = "\",\"";
    public final static String QUOTE = "\"";  // this must always be a single character
    public final static String QUOTE_AND_COMMA = "\",";
    public final static String SINGLEQUOTE = "'";
    public final static String COMMA_SINGLEQUOTES = "','";
    public final static String SEMICOLON = ";";
    public final static String SEMICOLON_SPACE = "; ";

    public static String createDelimitedString(Collection data) {
        StringBuffer sb = new StringBuffer();
        int dataLength = data.size();
        Iterator iterator = data.iterator();
        if (dataLength > 0) {
            sb.append(iterator.next().toString());
        }
        while (iterator.hasNext()) {
            sb.append(DELIMITER);
            sb.append(iterator.next().toString());
        }

        return sb.toString();
    }

    public static String createEncodedMultiString(CodeString[] data) {
        StringBuffer sb = new StringBuffer();
        int dataLength = data.length;
        if (dataLength > 0) {
            sb.append(data[0].encode());
        }
        for (int i = 1; i < dataLength; i++) {
            sb.append(DELIMITER);
            sb.append(data[i].encode());
        }

        return sb.toString();
    }

    public static String createCodeDelimitedString(CodeString[] data) {
        StringBuffer sb = new StringBuffer();
        int dataLength = data.length;
        if (dataLength > 0) {
            sb.append(data[0].getCodeAsString());
        }
        for (int i = 1; i < dataLength; i++) {
            sb.append(DELIMITER);
            sb.append(data[i].getCodeAsString());
        }

        return sb.toString();
    }

    public static String createDelimitedString(String[] data) {
        StringBuffer sb = new StringBuffer();
        int dataLength = data.length;
        if (dataLength > 0) {
            sb.append(data[0]);
        }
        for (int i = 1; i < dataLength; i++) {
            sb.append(DELIMITER);
            sb.append(data[i]);
        }

        return sb.toString();
    }

    public static String createCommaDelimitedString(List data) {
        StringBuffer sb = new StringBuffer();
        int dataLength = data.size();
        if (dataLength > 0) {
            sb.append(data.get(0).toString());
        }
        for (int i = 1; i < dataLength; i++) {
            sb.append(COMMA);
            sb.append(data.get(i).toString());
        }

        return sb.toString();
    }

    public static String createCommaDelimitedString(String[] data) {
        return createCommaDelimitedString(Arrays.asList(data));
    }

    public static String createCommaSpaceDelimitedString(String[] data) {
        StringBuffer sb = new StringBuffer();
        int dataLength = data.length;
        if (dataLength > 0) {
            sb.append(data[0]);
        }
        for (int i = 1; i < dataLength; i++) {
            sb.append(COMMA + " ");
            sb.append(data[i]);
        }

        return sb.toString();
    }

    /**
     * This function takes an array of String, and generate a comma delimited
     * string and each substring is single-quoted. Example: '1','2','3'
     *
     * @param data array of string
     * @return comma delimited string
     */
    public static String createCommaDelimitedSingleQuotedString(String[] data) {
        if (data == null || data.length == 0) {
            return "";
        }
        StringBuffer sb = new StringBuffer(5000);
        for (int i = 0; i < data.length; i++) {
            if (i > 0) {
                sb.append(COMMA);
            }
            sb.append(SINGLEQUOTE);
            sb.append(data[i]);
            sb.append(SINGLEQUOTE);
        }
        return sb.toString();
    }

    /**
     * This function takes an array of String, and generate a comma delimited
     * string and each substring is double-quoted. Example: "1","2","3"
     *
     * @param data array of string
     * @return comma delimited string
     */
    public static String createCommaDelimitedQuotedString(String[] data) {
        if (data == null || data.length == 0) {
            return "";
        }
        StringBuffer sb = new StringBuffer(5000);
        for (int i = 0; i < data.length; i++) {
            if (i > 0) {
                sb.append(COMMA);
            }
            sb.append(QUOTE);
            sb.append(data[i]);
            sb.append(QUOTE);
        }
        return sb.toString();
    }

    /**
     * A wrapper around the generic parse method. It is passing in #@# as the
     * delimiter.
     */
    public static String[] parse(String data) {
        return parse(data, DELIMITER);
    }

    /**
     * This is a generic parse routine for multi list capable components.<BREAK>
     * It takes in a string (what we woudl normally store in the db and returns
     * a String array of the elements stored in the data string. It should be used by
     * anyone trying to parse a multi value component data string.
     */
    public static String[] parse(String data, String delimiter) {
        // We check the delimiter first so we can early out if
        // it's not truly a multiple-value string.
        int j = data.indexOf(delimiter);
        if (j < 0) {
            return new String[]{data};
        }

        List v = new ArrayList();
        int i = 0;
        while (i < data.length()) {
            if (j >= 0) {
                // found it.
                if (j != i) {
                    // only add non-zero-length strings
                    v.add(data.substring(i, j));
                }
                i = j + delimiter.length();
                j = data.indexOf(delimiter, i);
            } else {
                // didn't find it
                v.add(data.substring(i));
                break;
            }
        }

        String[] a = new String[v.size()];
        return (String[]) v.toArray(a);
    }

    /**
     *
     */
    public static String[] parseWithNull(String data) {
        return parseWithNull(data, DELIMITER);
    }

    /**
     * parseWithNull works the same as parse(), which takes in a string and
     * returns a String array of the elements stored in the data string.  The
     * only difference is that this function returns zero-length strings also,
     * while parse() does not.  This function is useful by anyone trying to parse
     * a multi value component data string and want to keep the number of the parsed
     * strings consistant with the number of delimiters.  (ie. # of DELIMITER+1 =
     * # of parsed strings.)
     */
    public static String[] parseWithNull(String data, String delimiter) {
        if (data == null) {
            return new String[]{""};
        }

        List v = new ArrayList();
        int i = 0;

        while (i < data.length()) {
            int j = data.indexOf(delimiter, i);
            if (j >= 0) {
                // found it
                v.add(data.substring(i, j));
                i = j + delimiter.length();
            } else {
                // didn't find it
                v.add(data.substring(i));
                break;
            }
        }

        // if i = data.length(), it means that the last character is the
        // delimiter.  Thus, we need to add one more empty string to the vector
        if (i == data.length()) {
            v.add("");
        }

        String[] a = new String[v.size()];
        return (String[]) v.toArray(a);
    }


    /**
     * Converts a string containing comma-delimited double-quoted
     * values into a "#@#"-delimited string.  The double quotes are
     * removed.  Zero-length items are discarded.
     *
     * @see com.kintana.core.gui.beans.CLFileChooserBox
     **/
    public static String parseFromCommaSepQuotes(String data) {
        StringTokenizer st = new StringTokenizer(data, QUOTE, false);
        StringBuffer sb = new StringBuffer();
        int total = st.countTokens();
        String next;
        for (int i = 0; i < total; i++) {
            next = st.nextToken();
            if (!next.equals(COMMA)) {
                sb.append(next);
                if (i != total - 1) {
                    sb.append(DELIMITER);
                }
            }
        }
        return sb.toString();
    }

    public static String parseToCommaSepQuotes(String data) {
        /**
         * We do not want to use the standard tokenizer if the delimiter
         * is a string of length more than 1, e.g "#!#".
         * When there are partial patterns of delimiters appear in the string,
         * the StringTokenizer does not parse the string correctly. A string
         * of Hi#1#@#Hi#2 with delimiter of "#@#" will cause the StringTokenizer
         * to return Hi, 1, Hi and 2 when you really want to return Hi#1 and Hi#2
         * since it will treat #@# as 3 delimiters to check for. (Request#118028)
         */
        // Actually, StringTokenizer does work correctly; the JDK
        // JavaDoc states that EACH of the characters in the "delim"
        // string become delimiters; it never claims to handle
        // multi-character delimiters.
        StringUtils.KintanaStringTokenizer st = StringUtils.getKintanaStringTokenizer(data, DELIMITER);
        StringBuffer sb = new StringBuffer();
        int total = st.countTokens();
        sb.append(QUOTE);
        for (int i = 0; i < total; i++) {
            sb.append(st.nextToken());
            if (i != total - 1) {
                sb.append(COMMA_QUOTES);
            }
        }
        sb.append(QUOTE);
        return sb.toString();
    }

    //Used by the advanced queries to pass the list of context values to sql
    public static String parseToCommaSepSingleQuotes(String data) {
        /**
         * We do not want to use the standard tokenizer if the delimiter
         * is a string of length more than 1, e.g "#!#".
         * When there are partial patterns of delimiters appear in the string,
         * the StringTokenizer does not parse the string correctly. A string
         * of Hi#1#@#Hi#2 with delimiter of "#@#" will cause the StringTokenizer
         * to return Hi, 1, Hi and 2 when you really want to return Hi#1 and Hi#2
         * since it will treat #@# as 3 delimiters to check for. (Request#118028)
         */
        // Actually, StringTokenizer does work correctly; the JDK
        // JavaDoc states that EACH of the characters in the "delim"
        // string become delimiters; it never claims to handle
        // multi-character delimiters.
        StringUtils.KintanaStringTokenizer st = StringUtils.getKintanaStringTokenizer(data, DELIMITER);
        StringBuffer sb = new StringBuffer();
        int total = st.countTokens();
        sb.append(SINGLEQUOTE);
        for (int i = 0; i < total; i++) {
            sb.append(st.nextToken());
            if (i != total - 1) {
                sb.append(COMMA_SINGLEQUOTES);
            }
        }
        sb.append(SINGLEQUOTE);
        return sb.toString();
    }


    public static String parseToCommaSpaceSep(String data) {
        return swapTokens(data, DELIMITER, COMMA + " ");
    }

    public static String parseToCommaSep(String data) {
        return swapTokens(data, DELIMITER, COMMA);
    }

    public static String parseFromCommaSep(String data) {
        return swapTokens(data, COMMA, DELIMITER);
    }

    public static String parseFromSemiColonSep(String data) {
        return swapTokens(data, SEMICOLON, DELIMITER);
    }

    public static String parseToSemiColonSep(String data) {
        return swapTokens(data, DELIMITER, SEMICOLON);
    }

    public static String parseToSemiColonSpaceSep(String data) {
        return swapTokens(data, DELIMITER, SEMICOLON_SPACE);
    }

    /**
     * This method takes a multi codestring value in the form of
     * len.len.code1.meaning1#@#len.len.code2.meaning2 and returns an array of
     * codes
     *
     * @param str
     * @return String[]
     */
    public static String[] getMultiCodes(String str) {
        if (str == null || str.equals("")) {
            return null;
        }

        String[] multiValues = null;

        // this will return an array of string of the format len.len.code.meaning
        multiValues = MultiUtils.parse(str);
        String[] codes = new String[multiValues.length];
        CodeString cs = null;

        for (int i = 0; i < multiValues.length; i++) {
            cs = CodeString.decode(multiValues[i]);
            codes[i] = cs.getCodeAsString();
        }
        return codes;
    }

    /**
     * This method takes a multi codestring value in the form of
     * len.len.code1.meaning1#@#len.len.code2.meaning2 and returns an array of
     * meanings
     *
     * @param str
     * @return String[]
     */
    public static String[] getMultiMeanings(String str) {
        if (str == null || str.equals("")) {
            return null;
        }

        String[] multiValues = null;

        // this will return an array of string of the format len.len.code.meaning
        multiValues = MultiUtils.parse(str);
        String[] codes = new String[multiValues.length];
        CodeString cs = null;

        for (int i = 0; i < multiValues.length; i++) {
            cs = CodeString.decode(multiValues[i]);
            codes[i] = cs.getMeaning();
        }
        return codes;
    }

    /**
     * Replaced the old method swapTokens() because the tokenizer did not consider the
     * case for multi-select delimiter where the symbol contains "#@#", the tokenizer
     * replaces any string which contains a "@" or "#" with a ";" even if the string
     * is not a multi-value. Request# 71139
     * <p>
     * Now use a substring function instead to do the trick. The functionality should
     * stay the same. 09/08/01 Ernest Yip
     */
    public static String swapTokens(String data, String fromToken, String toToken) {
        int len = fromToken.length();
        if (data.endsWith(fromToken)) {
            data = data.substring(0, data.length() - len);
        }

        int startIndex = 0;
        int endIndex = data.indexOf(fromToken);
        StringBuffer sb = new StringBuffer();

        while (endIndex != -1) {
            String temp = data.substring(startIndex, endIndex);
            sb.append(temp);
            sb.append(toToken);
            startIndex = endIndex + len;
            endIndex = data.indexOf(fromToken, startIndex);
        }
        sb.append(data, startIndex, data.length());
        return sb.toString();
    }

    // this is a staic main method simply for testing this utility
    // it can be removed if it offends anyone... -jr
    static void main(String[] argv) {
        String[] values = null;
        String test;
        String output;
        if (argv.length > 0) {
            test = argv[0];
        } else {
            System.out.println("No args given, using test string: a#@#b#@#c");
            test = "a#@#b#@#c";
        }
        System.out.println("Test 1: parse");
        values = MultiUtils.parse(test);
        for (int i = 0; i < values.length; i++) {
            System.out.println("Got Value " + i + ": " + values[i]);
        }
        System.out.println("Test 2: parseToCommaSepQuotes");
        output = MultiUtils.parseToCommaSepQuotes(test);
        System.out.println(output);
        System.out.println("Test 3: parseFromCommaSepQuotes");
        System.out.println(MultiUtils.parseFromCommaSepQuotes(output));

        System.out.println("Test 4: parseToCommaSep");
        output = MultiUtils.parseToCommaSep(test);
        System.out.println(output);
        System.out.println("Test 5: parseFromCommaSep");
        System.out.println(MultiUtils.parseFromCommaSep(output));


        System.out.println("Test 6: parse");
        values = MultiUtils.parse("a#@##@#b#@#c");
        for (int i = 0; i < values.length; i++) {
            System.out.println("Got Value " + i + ": " + values[i]);
        }

        System.out.println("Test 7: parseWithNull, str = a#@##@#b#@#c");
        values = MultiUtils.parseWithNull("a#@##@#b#@#c");
        for (int i = 0; i < values.length; i++) {
            System.out.println("Got Value " + i + ": " + values[i]);
        }

        System.out.println("Test 8: parseWithNull, str = #@##@#");
        values = MultiUtils.parseWithNull("#@##@#");
        for (int i = 0; i < values.length; i++) {
            System.out.println("Got Value " + i + ": " + values[i]);
        }

        System.out.println("Test 9: parseWithNull, str = null");
        String str = null;
        values = MultiUtils.parseWithNull(str);
        for (int i = 0; i < values.length; i++) {
            System.out.println("Got Value " + i + ": " + values[i]);
        }

        System.out.println("Test 10: parseWithNull, str = \"\"");
        values = MultiUtils.parseWithNull("");
        for (int i = 0; i < values.length; i++) {
            System.out.println("Got Value " + i + ": " + values[i]);
        }
    }

    /**
     * Gets source string "data" splits it using DELIMITER into List of strings of maxLength size
     *
     * @param data      - String that you want to split
     * @param maxLength - max size of the string in list
     * @return List of strings with max length of maxLength
     */
    public static List parseToCommaSpaceSepLimitedBySize(String data, int maxLength) {
        return parseToStringsLimitedBySize(data, maxLength, DELIMITER, COMMA + " ");
    }

    /**
     * Gets source string "data" splits it using delimiter into List of strings of maxLength size
     *
     * @param data      - String that you want to split
     * @param maxLength - max size of the string in list
     * @param delimiter - delimiter by which data string is separated
     * @param separator - separator will be added between 2 strings
     * @return List of strings with max length of maxLength
     */
    public static List parseToStringsLimitedBySize(String data, int maxLength, String delimiter, String separator) {
        String[] arrStr = parse(data, delimiter);
        return createDelimitedStringLimitedBySize(arrStr, maxLength, separator);
    }

    public static List createCommaSpaceDelimitedStringLimitedBySize(String[] data, int maxLength) {
        return createDelimitedStringLimitedBySize(data, maxLength, COMMA + " ");
    }

    /**
     * Gets string array. Builds List of the strings from this array with maximum length of maxLength
     *
     * @param data      - Array of strings
     * @param maxLength - Max size of the string in the List element
     * @return
     */
    public static List createDelimitedStringLimitedBySize(String[] data, int maxLength, String separator) {
        List stringList = new ArrayList();
        StringBuffer sb = new StringBuffer();
        if (data == null) {
            return stringList;
        }
        int dataLength = data.length;
        for (int i = 0; i < dataLength - 1; i++) {
            if (sb.length() + separator.length() + data[i].length() > maxLength) {
                stringList.add(sb.toString());
                sb = new StringBuffer();
            }
            sb.append(data[i]);
            sb.append(separator);
        }
        if (dataLength > 0) {
            sb.append(data[dataLength - 1]);
        }
        stringList.add(sb.toString());
        return stringList;
    }
}
