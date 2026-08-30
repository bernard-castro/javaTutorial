package codeString;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.StringTokenizer;

/**
 * The CodeString is pair of strings, one is the meaning
 * displayed to the user and one is the code associated with the meaning.
 * <p>
 * We use the CodeString everywhere. It is used to represent any code backed value.
 * <p>
 * IMPORTANT NOTES:
 * 1) This class is used by the custom ant task called kgenbeans. If you use any objects
 * in this class for which you have to add import statements, then you will need those
 * objects to be compiled and present on the class path used by the kgenbeans ant task
 * so that it can do its job and generate the data and biz bean class files.
 */
public class CodeString implements Serializable, Cloneable {


    /**
     * Visible meaning
     */
    protected String meaning = null;

    /**
     * Can be used to obtain a Locale-Sensitive
     * translation of the meaning. It needs to
     * be kept in sync with the visible meaning.
     */
    protected transient Object resourceObject = null;

    /**
     * Hidden code
     */
    protected Object code = null;

    /**
     * This value will be displayed for a field in Drive's Project / Task Dialogs
     * when editing multiple projects / tasks at a time and where they have different
     * values for that field
     *
     * @see #isMultiValueCS()
     * @see #isMultiValueCS(Object)
     */
    public static final String MULTI_VALUE_SYM = "...";

    /**
     * Construct a CodeString with a null code and null meaning
     **/
    public CodeString() {
    }

    /**
     * Construct a CodeString with the given meaning and a null code
     *
     * @param meaning the visible value of the CodeString
     */
    public CodeString(String meaning) {
        this(meaning, null);
    }

    /**
     * Construct a CodeString. Pay special attention to the order
     * of the meaning and code in this constructor. In most places
     * we refer to a CodeString as a code/meaning pair. Sadly this
     * order was not used for this constructor. So don't miss the
     * fact that the meaning is the first String or you might be
     * surprised by the CodeString that you get. I would love to
     * change it but, as you might expect, I would need to change
     * about 1 million files.
     * [smj 2002.01.7]
     *
     * @param meaning the visible value of the CodeString
     * @param code    the hidden code
     */
    public CodeString(String meaning, Object code) {
        this(meaning, code, null);
    }

    public CodeString(String meaning, Object code, Object resourceObject) {
        this.meaning = meaning;
        this.code = code;
        this.resourceObject = resourceObject;
        if (resourceObject != null) {
            this.meaning = resourceObject.toString();
        }
    }

    /**
     * Returns the meaning of this codeString as if it was a simple String object.
     * Used in setting GUI values from a capsule of information.
     * (This method exists because a capsule will loop through its array of field values
     * and call 'toString' on each value to figure out what to display in a CLTable.)
     *
     * @return The String meaning, or null if no meaning has been specified.
     */
    public String toString() {
        return getMeaning();
    }

    /**
     * Get the visible meaning. <b>This method will not return null
     * if the meaning is null, so you can't compare to null to check for the existance
     * of a meaning.</b> Sadly, early on (1000's of years ago) we made the mistake
     * of returning empty string as the meaning if it is null. It is in too many
     * places now to change.
     *
     * @return the visible meaning, empty String if the meaning is null
     */
    public String getMeaning() {
        if (resourceObject != null) {
            meaning = resourceObject.toString();
        }
        if (meaning == null || meaning.equals("")) {
            return "";
        }
        return meaning;
    }

    /**
     * Get all of the elements of the visible meaning.  This will
     * return a zero length array instead of null in the case of no
     * meaning.
     *
     * @param withBlankStrings whether or not empty strings should be in the array
     * @return the visible meaning, empty String if the meaning is null
     */
    public String[] getMeanings(boolean withBlankStrings) {
        if (resourceObject != null) {
            meaning = resourceObject.toString();
        }
        if (meaning == null) {
            return new String[0];
        } else if (withBlankStrings) {
            return MultiUtils.parseWithNull(meaning);
        } else {
            return MultiUtils.parse(meaning);
        }
    }


    /**
     * here is an example of a proper encodedCodeString: "5.6.30011.andrev"
     *
     * @param encodedCodeString
     * @return String - meaning extracted from the passed in parameter encodedCodeString
     */
    public static String getMeaning(String encodedCodeString) {
        return decode(encodedCodeString).getMeaning();
    }

    /**
     * Get the hidden code. <b>This method will not return null
     * if the code is null, so you can't compare to null to check for the existance
     * of a code.</b> Sadly, early on (1000's of years ago) we made the mistake
     * of returning empty string as the code if it is null. It is in too many
     * places now to change. If you want to use the code as null use getRawCode().
     *
     * @return the hidden code, empty String if the code is null
     * @see #getRawCode()
     *
     */
    public Object getCode() {
        if (code == null || (code.toString()).equals("")) {
            return "";
        } else {
            return code;
        }
    }

    /**
     * here is an example of a proper encodedCodeString: "5.6.30011.andrev"
     *
     * @param encodedCodeString
     * @return String - code extracted from the passed in parameter encodedCodeString
     */
    public static String getCode(String encodedCodeString) {
        return decode(encodedCodeString).getCodeAsString();
    }

    /**
     * Get the hidden code.  This is to compensate for the ridiculous getCode() method above
     * that checks for null and returns empty String if the code is null. This method
     * returns null if the code is null.
     *
     * @return the hidden code, null if the code is null
     * @see #getCode()
     */
    public Object getRawCode() {
        return code;
    }

    /**
     * return the code as an integer (null if null)
     */
    public Integer getCodeAsInteger() {
        if (code instanceof Integer) {
            return (Integer) code;
        } else {
            String c = getCodeAsString();
            return (c == null || c.equals("")) ? null : Integer.valueOf(c);
        }
    }

    /**
     * return the code as a Long (null if null)
     */
    public Long getCodeAsLong() {
        if (code instanceof Long) {
            return (Long) code;
        } else {
            String c = getCodeAsString();
            return (c == null || c.equals("")) ? null : Long.valueOf(c);
        }
    }

    /**
     * This will return an array of all of the code values as integers (0 length array if null)
     */
    public Integer[] getCodesAsIntegers() {
        if (code instanceof Integer) {
            return new Integer[]{(Integer) code};
        } else {
            String[] codes = getCodesAsStrings(false);
            Integer[] integers = new Integer[(codes != null) ? codes.length : 0];

            for (int i = 0; i < integers.length; i++) {
                integers[i] = Integer.valueOf(codes[i]);
            }

            return integers;
        }
    }

    /**
     * This will return an array of all of the code values as longs (0 length array if null)
     */
    public Long[] getCodesAsLongs() {
        if (code instanceof Long) {
            return new Long[]{(Long) code};
        } else {
            String[] codes = getCodesAsStrings(false);
            Long[] longs = new Long[(codes != null) ? codes.length : 0];

            for (int i = 0; i < longs.length; i++) {
                longs[i] = Long.valueOf(codes[i]);
            }

            return longs;
        }
    }


    /**
     * Get the hidden code as a String
     *
     * @return the hidden code as a String (performs toString on the code)
     */
    public String getCodeAsString() {
        if (code == null || (code.toString()).equals("")) {
            return "";
        } else {
            return code.toString();
        }
    }

    /**
     * Get all of the hidden codes as an array of Strings
     *
     * @param withBlankStrings whether or not empty strings should be in the array
     * @return the hidden codes as Strings (performs toString on the code and splits it up)
     */
    public String[] getCodesAsStrings(boolean withBlankStrings) {
        if (code == null || (code.toString()).equals("")) {
            return new String[0];
        } else if (withBlankStrings) {
            return MultiUtils.parseWithNull(code.toString());
        } else {
            return MultiUtils.parse(code.toString());
        }
    }

    /**
     * Compares the argument (CodeString) to this CodeString instance.
     * <p>
     * PLEASE BE VERY CAREFUL IF YOU NEED TO MODIFY THIS CODE!  It is old and fragile, and a
     * lot of functionality is built on top of it.  Please note the following strange case:<br>
     * <p>
     * If <code>this</code> CodeString has a blank code (empty String), but the argument does not,
     * and the two CodeStrings have equal meanings (including empty Strings), then this will return
     * true.  But the reverse case will return false (the argument has a blank code, but <code>this</code>
     * does not, and both have equal meanings).  So it matters which object you use as <code>this</code>
     * and which as the argument!!<br>
     * <p>
     * It does seem unclear what the behavior *should* be - if the meanings are equal, and one of the
     * codes is empty, should the CodeStrings be equal or not?  We tried cleaning this up a while back,
     * and it broke some defaulting logic in drop-down lists.  Seems there is [was?] at least one case
     * that depended on this functionality; tough to tell if there are more...
     *
     * @param o Object to be compared to <code>this</code>.  If not a CodeString, then
     *          it will always compare to false.
     * @return boolean true if the CodeStrings are equal.  Seems like the way this works now is:
     * <ol><li>If <code>this</code> CodeString and the argument reference the same object,
     *         then obviously they are equal, so return true.</li>
     *     <li>If either <code>this</code> or the argument have "multi-value"
     *         meanings ("..."), then always return false.  (Not sure why - isn't it possible
     *         that two multi-value CodeStrings have the same values/codes?  In-line comment suggests
     *         that this logic is specific to drop-down lists, since list options should always
     *         be single values.  Seems dangerous, but there it is...)</li>
     *     <li>If both the code and meaning for <b>both</b> CodeStrings are empty,
     *         then return true.</li>
     *     <li>Else, if the argument's code is not empty and the two codes have equal
     *         <code>toString()</code> values, then return true.  (Why do we not check to
     *         see if <code>this</code> code is empty?)</li>
     *     <li>Else, if the meanings are equal, then return true.  (Based on the previous case, it
     *         is possible that if the codes are unequal, but the argument's code is empty, then
     *         we still return true if the meanings are equal.)</li>
     *     <li>Otherwise return false (e.g. if the argument is not a CodeString, etc...).</li></ol>
     */
    public boolean equals(Object o) {
        if (this == o) {
            return true;
        }
        if (o instanceof CodeString) {
            // getCode() never returns NULL - see getCode() method.
            Object thisCode = this.getCode();
            Object newCode = ((CodeString) o).getCode();
            // getMeaning() never returns NULL - see getMeaning() method.
            String thisMeaning = this.getMeaning();
            String newMeaning = ((CodeString) o).getMeaning();

            if (thisMeaning == MULTI_VALUE_SYM || newMeaning == MULTI_VALUE_SYM) {
                return false; // multi_value objects are never the same, because only one can exist for a field(dropdown)
            }

            // if both of the CodeStrings are blank (codes and meanings), then they are equal
            if ("".equals(newCode.toString()) && "".equals(newMeaning) &&
                    "".equals(thisCode.toString()) && "".equals(thisMeaning)) {
                return true;
                // Reverted a previous change that had removed 'newCode.equals("")'
                // check - this caused DPComboBox defaulting not to work correctly!
                // -Issue # 43965, AMZ 9/12/1999
            } else if (!newCode.equals("")) {
                return (newCode.toString()).equals(thisCode.toString());
            } else return newMeaning.equals(thisMeaning);
        }
        return false;
    }

    /**
     * Returns a clone of the CodeString object.
     * This method assumes that the code object is immutable.  For String and Integer objects, this
     * is correct.  For Timestamp objects, this is incorrect but workable as long as we do not use
     * the timestamp.setNanos method.
     */
    public Object clone() {
        return new CodeString(this.meaning, this.code, this.resourceObject);
    }

    /**
     * @return true if this CodeString represents a Drvie multi-valued field
     */
    public boolean isMultiValueCS() {
        return getMeaning() == CodeString.MULTI_VALUE_SYM;
    }

    /**
     * @return true if the object is a CodeString that represents a Drive multi-valued field
     */
    public static boolean isMultiValueCS(Object o) {
        return o instanceof CodeString && ((CodeString) o).isMultiValueCS();
    }


    public static CodeString decode(String encodedCodeString) {
        return decode(encodedCodeString, true);
    }

    /**
     * Decode a String representation of a CodeString. For use in HTML forms and other
     * non-object based systems.
     * <p>
     * The CodeString is represented with period seperated lengths
     * encoded in the format: lc.lm.c.m
     * <ul>
     *  <li>lc = length of code string
     *  <li>lm = length of meaning string
     *  <li>c = code string
     *  <li>m = meaning string
     * </ul>
     * <p>
     * For example: 4.7.Code.Meaning
     * <p>
     * This method also supports multi-value CodeStrings. This means we could handle an
     * encoded String like: 25.34.Code 1#@#Code 2#@# Code 3.Meaning 1#@#Meaning 2#@# Meaning 3.
     * In this case you will get back a CodeString with both code and meaning as a single
     * String. This means you will need to parse the delimiters it before using it. Longer
     * term, it might be a good idea for us to consider storing the multivalues as internal
     * variables in the CodeString so we don't have to do a parse each time we use them.
     * [smj 2002.12.20]
     *
     * <b>This method also deEscapes the encoded CodeString from HTML characters</b> So
     * You don't need to do it.
     *
     * @param encodedCodeString String representation of a CodeString
     * @param checkTotalLen     boolean check string length with the sum of encoded length
     * @return the CodeString object represented by the encodedCodeString
     * @see #encode()
     * @see MultiUtils#DELIMITER
     */
    public static CodeString decode(String encodedCodeString, boolean checkTotalLen) {
        if (encodedCodeString == null || encodedCodeString.equals("")) {
            return new CodeString("", "");
        }

        String[] values = MultiUtils.parse(encodedCodeString);

        if (values.length == 1) {
            // Not a multi-value, just decode the String
            return decode(values[0], '.', checkTotalLen);
        }

        StringBuffer code = new StringBuffer(encodedCodeString.length());
        StringBuffer meaning = new StringBuffer(encodedCodeString.length());

        // Multi-value, construct a delimited code and meaning
        for (int i = 0; i < values.length; i++) {
            CodeString cs = decode(values[i], '.', checkTotalLen);

            // force a multivalue to be String codes
            code.append(cs.getCodeAsString());
            meaning.append(cs.getMeaning());

            if (i + 1 != values.length) {
                code.append(MultiUtils.DELIMITER);
                meaning.append(MultiUtils.DELIMITER);
            }
        }

        return new CodeString(meaning.toString(), code.toString());
    }


    /**
     * Internal method for decoding the CodeString. Accepts a delimiter but
     * we all know that the delimiter is going to be a period.
     * <p>
     * The CodeString is represented with period seperated lengths
     * encoded in the format: lc.lm.c.m
     * <ul>
     *  <li>lc = length of code string
     *  <li>lm = length of meaning string
     *  <li>c = code string
     *  <li>m = meaning string
     *  <li>. = delimiter (any delimiter can be used but we always use .)
     * </ul>
     * <p>
     * For example: 4.7.Code.Meaning
     * <p>
     * Note that the encode method uses '.' so we can't really ever use
     * another delimiter unless we change that structure. But I ask Who really gives
     * a damn if we can change the delimiter easily? Not that important. [smj 2002.12.20]
     *
     * @param encodedCodeString String representation of a CodeString
     * @param delimiter         the delimiter that delimits the structure of the CodeString
     * @return the CodeString object represented by the encodedCodeString
     * @see #decode(String)
     */
    private static CodeString decode(String encodedCodeString, char delimiter, boolean checkTotalLen) {
        if (encodedCodeString == null || encodedCodeString.equals("")) {
            return new CodeString("", "");
        }

        int codeLen = -1;
        int meaningLen = -1;

        String codeLenLit = "";
        String meaningLenLit = "";
        int totalLength = 0;

        // We escape after encoding so we need to deEscape before
        // decoding to ensure the CodeString string lengths are correct
        String decoded = encodedCodeString;
        if (!isValidEncodedStringNoDeEscape(encodedCodeString, '.')) {
            decoded = StringUtils.deEscapeFromHTML(encodedCodeString);
        }
        try {
            StringTokenizer st = new StringTokenizer(decoded, String.valueOf(delimiter));
            if (st.countTokens() > 1) {
                codeLenLit = st.nextToken();
                meaningLenLit = st.nextToken();
            } else {
                return new CodeString(encodedCodeString, encodedCodeString);
            }
            codeLen = Integer.parseInt(codeLenLit);
            meaningLen = Integer.parseInt(meaningLenLit);
            totalLength = codeLenLit.length() +
                    meaningLenLit.length() +
                    codeLen +
                    meaningLen +
                    3;

            // parity check - if length is correct
            // parity check - if location of the third delimiter is correct

            // Request #149221 -- Added check: 0 < thirdDelimiter < encodedCodeString.length()
            // Before was crashing on numbers like -10.8 and -31.29
            int thirdDelimiter = codeLenLit.length() + meaningLenLit.length() + 2 + codeLen;

            if ((totalLength != decoded.length() && checkTotalLen) ||
                    thirdDelimiter < 0 || thirdDelimiter >= decoded.length() ||
                    decoded.charAt(thirdDelimiter) != delimiter) {
                if (encodedCodeString.indexOf("\r\n") == -1) {
                    // not a properly formatted CodeString (incorrect parity), return a CodeString with the
                    // code and meaning as the String passed to the method
                    return new CodeString(encodedCodeString, encodedCodeString);
                } else {
                    // try decoding again but stip carriage returns first
                    //
                    // We try this again because of an unfortunate side effect of DOS carriage returns (\r)
                    // (not to be confused with the standard new line, \n). When we display a read-only text
                    // areas we escape and format the text for display. We then put the CodeString textarea value
                    // in a hidden input parameter to be used on save. (You might ask, "Why do we use a codestring
                    // for representing a text area?" That would be another long story I don't have time to tell here.
                    // But we do right now and you are just going to have to accept it.)
                    //
                    // When the codestring textarea value has a new line (\n) // in it it appears like this:
                    //
                    // <input type="hidden" value="6.6.line1     <--- note the new line here
                    // line2.line1                               <--- note the new line here
                    // line2">
                    //
                    // When IE submits this value (as a HTTP post parameter) it changes the value
                    // 6.6.line1\nline2\n.line1\nline2\n to 6.6.line1\r\nline2\r\n.line1\r\nline2\r\n
                    // (note the additional \r's).
                    // Now, as you might imagine, this really screws up our CodeString encoding/decodeing and
                    // makes us think the string isn't a CodeString when it is actually a CodeString. Thus we
                    // save 6.6.line1\r\nline2\r\n.line1\r\nline2\r\n as the code and the meaning and
                    // everything goes to hell in a handbasket.
                    //
                    // All this is just a way of saying "we need to strip carriage returns and try again when a
                    // String we are trying to decode doesn't appear to be a CodeString and has "\r\n". Once we
                    // stop using the !$!@# CodeString encoding for textareas, we can stop doing this."
                    //
                    // If you are interested in the topic of display-only text areas you can read about them
                    // in the DriveableTextFieldTag (which for some reason produces the read-only text area).
                    // [smj 2002.12.20]
                    //
                    // try decoding again but stip carriage returns first
                    return CodeString.decode(StringUtils.replaceString(encodedCodeString, "\r\n", "\n"), '.', checkTotalLen);
                }
            }
        } catch (NumberFormatException n) {
            // not a properly formatted CodeString, return a CodeString with the
            // code and meaning as the String passed to the method
            return new CodeString(encodedCodeString, encodedCodeString);
        }

        int posOfData = codeLenLit.length() + meaningLenLit.length() + 2;

        if (checkTotalLen) {
            return new CodeString(
                    decoded.substring(posOfData + codeLen + 1, posOfData + codeLen + 1 + meaningLen),
                    decoded.substring(posOfData, posOfData + codeLen));
        } else {
            return new CodeString(
                    decoded.trim().substring(posOfData + codeLen + 1),
                    decoded.substring(posOfData, posOfData + codeLen));
        }
    }

    /**
     * Encode a this CodeString into single encoded String representation. For use
     * in HTML forms and other non-object based systems.
     * <p>
     * The CodeString is represented with period seperated lengths
     * encoded in the format: lc.lm.c.m
     * <ul>
     *  <li>lc = length of code string
     *  <li>lm = length of meaning string
     *  <li>c = code string
     *  <li>m = meaning string
     * </ul>
     * <p>
     * For example: 4.7.Code.Meaning
     * <p>
     * This method also supports multi-value CodeStrings. In this case this method will
     * produce a method like: 25.34.Code 1#@#Code 2#@# Code 3.Meaning 1#@#Meaning 2#@# Meaning 3.
     *
     * <b>Note that this method Escapes the returned String for HTML after encoding it. This is
     * helpful for HTML (where encoding is used) but it means you cannot count on the encoding
     * length values being correct unless you deEscapeFromHTML or use the decode method (which
     * deEscapes this for you).</b> You might be thinking, &quot;Why do we escape and then encode so the
     * encoding is correct?&quot; This is a fantastic question without a great answer. Basically
     * this is one of those situations where there are two ways to do something; both ways have their
     * own inherent complexities. Our JavaScript methods (see the decode in compValidation.js) take
     * this encoding/escaping scheme into account and deEscape any encoded CodeStrings before using them.
     * [smj 2002.12.20]
     *
     * @return The encoded String.
     * @see com.kintana.core.util.StringUtils#escapeForHTML(String, StringBuffer)
     * @see #decode(String)
     */
    public String encode() {

        String stringCode; // string representation of the code
        if (code == null) {
            stringCode = "";
        } else {
            stringCode = code.toString();
        }
        if (resourceObject != null) {
            meaning = resourceObject.toString();
        }
        return CodeString.encode(stringCode, meaning);
    }

    /**
     * Encode a this CodeString into single encoded String representation. For use
     * in HTML forms and other non-object based systems. <b>If you have a CodeString
     * object you can use the encode (non-static) class method</b>
     * <p>
     * The CodeString is represented with period seperated lengths
     * encoded in the format: lc.lm.c.m
     * <ul>
     *  <li>lc = length of code string
     *  <li>lm = length of meaning string
     *  <li>c = code string
     *  <li>m = meaning string
     * </ul>
     * <p>
     * For example: 4.7.Code.Meaning
     * <p>
     * This method also supports multi-value CodeStrings. In this case this method will
     * produce a method like: 25.34.Code 1#@#Code 2#@# Code 3.Meaning 1#@#Meaning 2#@# Meaning 3.
     *
     * <b>Note that this method Escapes the returned String for HTML after encoding it. This is
     * helpful for HTML (where encoding is used) but it means you cannot count on the encoding
     * length values being correct unless you deEscapeFromHTML or use the decode method (which
     * deEscapes this for you).</b> You might be thinking, &quot;Why do we escape and then encode so the
     * encoding is correct?&quot; This is a fantastic question without a great answer. Basically
     * this is one of those situations where there are two ways to do something; both ways have their
     * own inherent complexities. Our JavaScript methods (see the decode in compValidation.js) take
     * this encoding/escaping scheme into account and deEscape any encoded CodeStrings before using them.
     * [smj 2002.12.20]
     *
     * @param code    The code portion of a CodeString.
     * @param meaning The meaning portion of a CodeString.
     * @return The encoded String.
     * @see com.kintana.core.util.StringUtils#escapeForHTML(String, StringBuffer)
     * @see #decode(String)
     * @see #encode()
     */
    public static String encode(String code, String meaning) {
        return CodeString.encode(code, meaning, false);
    }

    /**
     * @param parseWithNull parse multi code string with nulls -- needed when,
     *                      for example, the first element is null
     */
    public static String encode(String code, String meaning, boolean parseWithNull) {

        if (code == null) {
            code = "";
        }
        if (meaning == null) {
            meaning = "";
        }
        //System.out.println("encoding '" + code + "' :: '" + meaning + "'");

        int estimate = (int) ((code.length() + meaning.length()) * 1.6) + 5;

        StringBuffer encode = new StringBuffer(estimate);

        // when code = "", we should create an array of size 1 so that
        // it still works in the case when meaning is not empty.
        String[] codes;
        if (code.equals("")) {
            codes = new String[1];
            codes[0] = "";
        } else {
            if (parseWithNull) {
                codes = MultiUtils.parseWithNull(code);
            } else {
                codes = MultiUtils.parse(code);
            }
        }
        // similar for meaning
        String[] meanings;
        if (meaning.equals("")) {
            meanings = new String[1];
            meanings[0] = "";
        } else {
            if (parseWithNull) {
                meanings = MultiUtils.parseWithNull(meaning);
            } else {
                meanings = MultiUtils.parse(meaning);
            }
        }

        for (int i = 0; i < codes.length; i++) {
            encode.append(codes[i].length());
            encode.append('.');
            encode.append(meanings[i].length());
            encode.append('.');
            // we could escapeForHTML at the very end but
            // it is better if we use the StringBuffer, so we do it here
            StringUtils.escapeForHTML(codes[i], encode);
            encode.append('.');
            StringUtils.escapeForHTML(meanings[i], encode);

            if (i + 1 != codes.length) {
                encode.append(MultiUtils.DELIMITER);
            }
        }

        return encode.toString();
    }


    /**
     * This method decodes a string of CodeStrings that concatenated
     * together by ".".  The format is:
     * 5.8.code1.meaning1.5.8.code2.meaning2.0.0..5.8.code4.meaning4
     * <p>
     * This format is currently used the table entries to pass column
     * values of each row to server for save. This method will parse
     * the string and return an ArrayList of CodeStrings.
     *
     * @param encodedEscapedString this is the string of CodeStrings to be parsed.
     * @return an ArrayList of CodeStrings
     */
    public static ArrayList decodeCodeStrings(String encodedEscapedString) {
        if (encodedEscapedString == null ||
                encodedEscapedString.equals("")) {
            return null;
        }

        // We escape after encoding so we need to deEscape before
        // decoding to ensure the CodeString string lengths are correct
        String encodedString = StringUtils.deEscapeFromHTML(encodedEscapedString);

        ArrayList codeStrings = new ArrayList();
        int index = 0;
        int startIndex = 0;
        int delimiterLen = MultiUtils.DELIMITER.length();

        try {
            while (startIndex >= 0 && startIndex < encodedString.length()) {
                StringBuffer code = new StringBuffer();
                StringBuffer meaning = new StringBuffer();

                startIndex = parseOneCS(startIndex, code, meaning, encodedString, false);
                if (startIndex == -1) {
                    break;
                }
                //REQUEST#125580 Check whether this is multi-select autocomplete
                //with multiple values.
                //startIndex-1 is needed because parseOneCS assumed that the delimiter
                //is a . not a #@#, and moved to the first char past the . to get the next
                //codelen. To get the #@#, indexOf needs to back up one char.
                index = encodedString.indexOf(MultiUtils.DELIMITER, startIndex - 1);
                //Only if it finds a delimiter right here.
                while (index != -1 && (index + 1 == startIndex)) {
                    //Move startIndex to the first char past the correct delimiter.
                    startIndex = index + delimiterLen;
                    //Once a code and meaning pair has been pulled from the delimited list
                    //(and appended to the stringbuffers), move startIndex to the first char
                    //of the next codestring (or maybe #@# delimiter).
                    startIndex = parseOneCS(startIndex, code, meaning, encodedString, true);
                    if (startIndex == -1) {
                        break;
                    }
                    //Find the next delimiter, if there is one.
                    index = encodedString.indexOf(MultiUtils.DELIMITER, startIndex - 1);
                }
                //Creates a single codestring, even for the multi-value autocomplete
                codeStrings.add(new CodeString(meaning.toString(), code.toString()));
            }
        } catch (NumberFormatException nef) {
            // the string is not properly formatted, just return
            // what we have so far.
        }
        return codeStrings;
    }

    /**
     * REQUEST#125580 Parses the code and meaning for a single
     * CodeString from a concatinated group of CodeStrings.
     *
     * @param startIndex    Index of where in the source String
     *                      to start parsing
     * @param code          Delimited list of code values for a single
     *                      (but potentially multi-select) CodeString.
     * @param meaning       Delimited list of meaning values.for a
     *                      single (but potentially multi-select) CodeString.
     * @param encodedString Concatinated group of CodeStrings,
     *                      delimited by a "." between each encoded CodeString
     * @param addDelimiter  True if the code and meaning buffers
     *                      should be creating a delimited list of values (for
     *                      multi-select).
     * @return int The position in the source String which has
     * yet to be parsed.
     */
    protected static int parseOneCS(int startIndex,
                                    StringBuffer code,
                                    StringBuffer meaning,
                                    String encodedString,
                                    boolean addDelimiter) {
        String lenStr = "";
        int codeLen = 0;
        int meaningLen = 0;

        int index = encodedString.indexOf('.', startIndex);
        if (index < 0) {
            // string is not formated correctly
            return -1;
        }
        // first integer is the length of code
        lenStr = encodedString.substring(startIndex, index);
        codeLen = Integer.parseInt(lenStr);
        //move past the dot to the length of the meaning
        startIndex = index + 1;

        // second integer is the length of meaning
        index = encodedString.indexOf('.', startIndex);
        if (index < 0) {
            return -1;
        }
        // second integer is the length of meaning
        lenStr = encodedString.substring(startIndex, index);
        meaningLen = Integer.parseInt(lenStr);
        //move past the dot to the code
        startIndex = index + 1;

        //If this is another value in a multi-select, add a delimiter
        if (addDelimiter) {
            code.append(MultiUtils.DELIMITER);
            meaning.append(MultiUtils.DELIMITER);
        }

        // now look for code
        code.append(encodedString, startIndex, startIndex + codeLen);
        startIndex += codeLen + 1; // skip the next "."

        // now look for meaning
        meaning.append(encodedString, startIndex, startIndex + meaningLen);
        startIndex += meaningLen + 1; //skip the next "."

        return startIndex;
    }


    /**
     * this is a utility mehod that tries to set the code type into Integer.
     * it's usefull when the CodeString is created by calling
     * CodeString.decode("5.3.30001.abc")
     * bacause the code of the resulting CodeString will actually be a String,
     * and it should really be Integer.
     *
     * @param cs
     * @return CodeString
     */
    public static CodeString makeIntegerCodeString(CodeString cs) {
        try {
            Integer i = cs.getCodeAsInteger();
            return new CodeString(cs.getMeaning(), i);
        } catch (NumberFormatException e) {
            // the Code can not be converted into Integer
            // so we leave it alone
        }

        return cs;
    }

    /**
     * this is a utility mehod that tries to set the code type into Integer.
     * it's usefull when the CodeString is created by calling
     * CodeString.decode("5.3.30001.abc")
     * bacause the code of the resulting CodeString will actually be a String,
     * and it should really be Integer.
     *
     * @return CodeString
     */
    public CodeString makeIntegerCodeString() {
        return makeIntegerCodeString(this);
    }

    /**
     * This is a utility method that checks if a string is encoded string or not
     *
     * @param encodedCodeString
     * @return true - If the string is encoded or false otherwise
     */
    public static boolean isValidEncodedString(String encodedCodeString) {
        String[] values = MultiUtils.parse(encodedCodeString);
        for (int i = 0; i < values.length; i++) {
            if (!isValidEncodedString(values[i], '.')) {
                return false;
            }
        }

        return true;
    }

    /**
     * This is a utility method that checks if a string is encoded string or not
     * TODO: We should probably refactor the decode method above to use this method instead.
     * Not doing it now to avoid regression testing that might be needed.
     *
     * @param encodedCodeString
     * @param delimiter
     * @return true - If the string is encoded or false otherwise
     * @see #decode
     */
    public static boolean isValidEncodedString(String encodedCodeString, char delimiter) {
        boolean valid = isValidEncodedStringNoDeEscape(encodedCodeString, delimiter);

        if (!valid) {
            //This is possible by the value are enscaped.
            //We escape after encoding so we need to deEscape before
            // decoding to ensure the CodeString string lengths are correct
            String decoded = StringUtils.deEscapeFromHTML(encodedCodeString);
            valid = isValidEncodedStringNoDeEscape(decoded, delimiter);
        }
        return valid;
    }


    /**
     * This is a utility method that checks if a string is encoded string or not
     * TODO: We should probably refactor the decode method above to use this method instead.
     * Not doing it now to avoid regression testing that might be needed.
     *
     * @param encodedCodeString
     * @param delimiter
     * @return true - If the string is encoded or false otherwise
     * @see #decode
     */
    public static boolean isValidEncodedStringNoDeEscape(String encodedCodeString, char delimiter) {
        int codeLen = -1;
        int meaningLen = -1;
        String codeLenLit = "";
        String meaningLenLit = "";
        int totalLength = 0;

        try {
            StringTokenizer st = new StringTokenizer(encodedCodeString, String.valueOf(delimiter));
            if (st.countTokens() > 1) {
                codeLenLit = st.nextToken();
                meaningLenLit = st.nextToken();
            } else {
                return false;
            }
            codeLen = Integer.parseInt(codeLenLit);
            meaningLen = Integer.parseInt(meaningLenLit);
            totalLength = codeLenLit.length() +
                    meaningLenLit.length() +
                    codeLen +
                    meaningLen +
                    3;

            // parity check - if length is correct
            // parity check - if location of the third delimiter is correct

            // Request #149221 -- Added check: 0 < thirdDelimiter < encodedCodeString.length()
            // Before was crashing on numbers like -10.8 and -31.29
            int thirdDelimiter = codeLenLit.length() + meaningLenLit.length() + 2 + codeLen;

            if (totalLength != encodedCodeString.length() ||
                    thirdDelimiter < 0 || thirdDelimiter >= encodedCodeString.length() ||
                    encodedCodeString.charAt(thirdDelimiter) != delimiter) {
                if (encodedCodeString.indexOf("\r\n") == -1) {
                    return false;
                } else {
                    return CodeString.isValidEncodedString(StringUtils.replaceString(encodedCodeString, "\r\n", "\n"), '.');
                }
            }
        } catch (NumberFormatException ne) {
            // Not a valid encoded code string.
            return false;
        }
        return true;
    }


    /**
     * Splits a multi-value code-string into an array of single-value ones
     */
    public CodeString[] split() {
        String[] meanings = getMeanings(false);
        String[] codes = getCodesAsStrings(false);

        // Need to use codes.length since in the case of an empty CodeString,
        // codes.length is 0 and meanings.length is 1 (it has one empty string value).
        CodeString[] codeStrings = new CodeString[codes.length];
        for (int i = 0; i < codeStrings.length; i++) {
            codeStrings[i] = new CodeString(meanings[i], codes[i]);
        }

        return codeStrings;
    }

    /**
     * Return true if the code string holds empty string or null for code
     *
     * @return
     */
    public boolean isEmpty() {
        return code == null || (code.toString()).equals("");
    }
}

