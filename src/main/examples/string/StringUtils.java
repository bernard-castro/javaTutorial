package string;

import java.awt.*;
import java.io.File;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.util.*;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import javax.swing.*;

public class StringUtils {
    // constants used by align()
    public static final int ALIGN_LEFT = 0;
    public static final int ALIGN_CENTER = 1;
    public static final int ALIGN_RIGHT = 2;

    // class attributes
    public static final String DELIMITERS = " :;()[]*+-=@#$%^&*\\/<>\n";
    public static final String EMPTY_STRING = "";

    public static final String FILE_SEPARATOR = System.getProperty("file.separator");
    public static final int secInHour = 60 * 60;
    public static final int secInDay = secInHour * 24;
    /**
     * Pattern used to find unicode escape sequences
     */
    private static final Pattern unicodePattern = Pattern.compile("\\\\u([a-zA-Z0-9]){4}");
    private static final int CTR_ALL = 0;
    private static final int CTR_IF = 0;
    private static final int CTR_IF_IF = 0;
    private static final int CTR_IF_ELSEIF = 0;
    private static final int CTR_IF_ELSE = 0;
    private static final int CTR_ELSE = 0;
    private static final int CTR_ELSE_IF = 0;
    private static final int CTR_ELSE_ELSE = 0;
    private static final int CTR_ELSE_ELSE_IF = 0;
    private static final int CTR_ELSE_ELSE_ELSE = 0;

    /**
     * Format a path to use the current system dependent file separator.
     * <p>
     * Unix     File.seperatorChar = '/'
     * Windows  File.seperatorChar = '\'
     * <p>
     * This function is used to store files on the application server.
     */
    public static String formatPath(String path) {

        if (java.io.File.separatorChar == '/') {
            // convert back-slash to forward-slash
            return path.trim().replace('\\', '/');
        } else {
            // convert forward-slash to back-slash
            return path.trim().replace('/', '\\');
        }
    }

    /**
     * Format a path for Unix.
     * Convert all back slashes to forward slahses.
     */
    public static String formatPathForUNIX(String path) {
        return path.replace('\\', '/');
    }

    /**
     * Format a path for Windows.
     * Convert all forward slashes to back slashes.
     */
    public static String formatPathForWindows(String path) {
        return path.replace('/', '\\');
    }

    /**
     * Note: Assumes that "formatPath" has been previously called
     * to convert the file separators.
     */
    public static String addEndingFileSeparator(String dir) {
        if (dir.endsWith(File.separator)) {
            return dir;
        }
        return dir + File.separator;
    }

    public static String addEndingURLSeparator(String dir) {
        if (dir.endsWith("/")) {
            return dir;
        }
        return dir + "/";
    }

    /**
     * Replace every occurrence of oldChar with newChar in given String.
     *
     * @deprecated Use java.lang.String.replace(char, char) instead.
     */
    public static String replaceChar(String s, char oldChar, char newChar) {
        StringBuffer sb = new StringBuffer(s);

        if (oldChar == newChar) {
            return s;
        }

        int i = s.indexOf(oldChar);
        while (i != -1) {
            sb.setCharAt(i, newChar);
            if (++i >= s.length())
                break;
            i = s.indexOf(oldChar, i);
        }

        return sb.toString();
    }

    /**
     * Remove every occurrence of unwantedString from the sourceString.
     *
     * @param sourceString   the original string
     * @param unwantedString the string to remove
     */
    public static String removeString(String sourceString, String unwantedString) {
        return replaceString(sourceString, unwantedString, "");
    }

    /**
     * Replace every occurrence of oldString with newString in given String.
     *
     * @return the original String object if it is unchanged after replace,
     * otherwise, return the replaced string
     */
    public static String replaceString(String s, String oldString, String newString) {
        return replaceString(s, oldString, newString, false);
    }

    /**
     * Replace the first occurrence or every occurrence of oldString with newString in given String.
     *
     * @param onlyFirst if true, only the first occurrence is replaced, otherwise, all occurences
     *                  are replaced.
     * @return the original String object if it is unchanged after replace,
     * otherwise, return the replaced string
     */
    public static String replaceString(String s, String oldString, String newString, boolean onlyFirst) {

        if (oldString == null || oldString.equals("")) {
            return s;
        }
        if (oldString.equals(newString)) {
            return s;
        }

        if (newString == null) {
            newString = "";
        }

        int start = 0;
        int i = s.indexOf(oldString, start);

        StringBuffer sb = null;

        int oldStringSize = oldString.length();

        while (i != -1) {

            if (sb == null) {
                // delay creation of StringBuffer for performance
                int sizeDelta = newString.length() - oldStringSize;
                sb = new StringBuffer(s.length() + ((sizeDelta > 0) ? sizeDelta : 0));
            }

            sb.append(s, start, i);     // append leading string
            sb.append(newString);                 // append new string
            start = i + oldStringSize;            // skip over old string
            if (onlyFirst) {
                break;
            }
            i = s.indexOf(oldString, start);
        }

        if (sb == null) {
            return s;
        }

        if (start < s.length()) {
            sb.append(s.substring(start));  // append trailing string
        }
        return sb.toString();
    }

    /**
     * Merges adjacent characters in the String.
     *
     * @param s the source string
     * @param c the char to merge
     * @return the formatted String
     */
    public static String mergeChar(String s, char c) {
        if (s == null) {
            return null;
        }

        int size = s.length();
        StringBuffer sb = new StringBuffer(size);
        boolean foundChar = false;

        for (int i = 0; i < size; i++) {
            char t = s.charAt(i);
            if (t == c) {
                if (!foundChar) {
                    sb.append(t);
                }
                foundChar = true;
            } else {
                foundChar = false;
                sb.append(t);
            }
        }
        return sb.toString();
    }

    /**
     * Parses a string and inserts a single quote for every single
     * quote it finds.  Called before sending SQL statements with
     * strings in them...
     *
     * @param in String to parse.
     * @return String
     */
    public static String parseQuotes(String in) {
        int indx = in.indexOf("'");
        int offset = 0;
        if (indx != -1) {
            StringBuffer outBuff = new StringBuffer(in);
            boolean cont = true;
            while (cont) {
                outBuff.insert(indx + offset++, "'");
                indx = in.indexOf("'", indx + 1);
                if (indx == -1) cont = false;
            }
            return (new String(outBuff));
        }
        return in;
    }

    /**
     * Parses a string and inserts and escape character for any
     * so-called "bad" chars.
     * strings in them...
     *
     * @param in         String to parse.
     * @param badChars   chars to escape
     * @param escapeChar char to use to escape
     * @return String
     */
    public static String escapeChars(String in, String badChars, char escapeChar) {
        StringTokenizer tokens = new StringTokenizer(in, badChars, true);
        StringBuffer sb = new StringBuffer();

        while (tokens.hasMoreTokens()) {
            String token = tokens.nextToken();
            if (badChars.indexOf(token) != -1) {
                // encountered a bad char
                sb.append(escapeChar);
            }
            sb.append(token);
        }

        return sb.toString();
    }

    /**
     * Replaces occurences of the paramToken string with the parameters given.
     *
     * @param s          String to parse
     * @param params     Parameters to fill into the string
     * @param paramToken Token to act as place marker for parameters.
     *                   This token must be a single character!
     * @return new string with paramToken strings replaced with params
     */
    public static String fillParams(String s, String[] params, String paramToken) {
        int current = 0;

        // replace each paramToken with the parameter
        StringTokenizer tokens = new StringTokenizer(s, paramToken, true);
        StringBuffer buf = new StringBuffer();

        while (tokens.hasMoreTokens()) {
            String token = tokens.nextToken();
            if (token.equals(paramToken)) {
                if (current < params.length) {
                    buf.append(params[current++]);
                } else {
                    System.out.println("You should reevaluate the following string: " + s);
                }
            } else {
                buf.append(token);
            }
        }

        return buf.toString();
    }

    /**
     * Replaces occurences of '?' in the string with the parameters given.
     *
     * @param s      String to parse
     * @param params Parameters to fill into the string
     * @return new string with '?'s replaced with params
     */
    public static String fillParams(String s, String[] params) {
        return fillParams(s, params, "?");
    }

    /**
     * Create a valid filename using only alpha-numeric characters and underscores.
     */
    public static String createValidFilename(String s) {
        int len = s.length();
        StringBuffer sb = new StringBuffer(len);
        char c;

        for (int i = 0; i < len; i++) {
            c = s.charAt(i);
            if (Character.isLetterOrDigit(c) || c == '_') {
                sb.append(c);
            }
        }
        return sb.toString();
    }

    /**
     * Create an integer zero padded to the tens place.
     * <p>
     * Make more general...
     */
    public static String zeroPad(int i) {
        if (i < 10) {
            return "0" + i;
        }
        return "" + i;
    }

    /**
     * Trim a string from another string.
     *
     * @param s the source string
     * @param t the string to trim off the start and end
     * @return the trimmed string
     */
    public static String trimString(String s, String t) {
        int begin, end;

        if (s == null) {
            return null;
        }

        if (s.startsWith(t))
            begin = t.length();
        else
            begin = 0;

        if (s.endsWith(t))
            end = s.length() - t.length();
        else
            end = s.length();

        // begin is inclusive, end is exclusive
        return s.substring(begin, end);
    }

    /**
     * Remove blank lines from a StringBuffer.  A blank line is more than one
     * newline character in a row, possibly separated by whitespace.
     *
     * @param sb The StringBuffer to process.
     * @return StringBuffer
     */
    public static StringBuffer removeBlankLines(StringBuffer sb) {
        for (int i = (sb.length() - 1); i >= 0; i--) {
            char c = sb.charAt(i);
            if (c == '\n') {
                i--;
                while ((i >= 0) && ((sb.charAt(i) == '\n') ||
                        Character.isWhitespace(sb.charAt(i)))) {
                    sb.deleteCharAt(i--);
                }
            }
        }
        return sb;
    }

    /**
     * Strip the enclosing double quotes from a string.
     *
     * @param s the source string
     * @return the trimmed, stripped string, if it is enclosed in quotes; otherwise, the original string
     */
    public static String stripDoubleQuotes(String s) {
        String trimS = s.trim();

        if (trimS.startsWith("\"") &&
                trimS.endsWith("\"")) {
            return trimS.substring(1, trimS.length() - 1);
        }
        return s;
    }

    /**
     * Strip enclosing quotes (single or double) from a string.
     *
     * @param s the source string
     * @return the trimmed, stripped string, if it is enclosed in [single or double] quotes; otherwise, the original string
     */
    public static String stripQuotes(String s) {
        String trimS = s.trim();

        if (trimS.startsWith("\"") &&
                trimS.endsWith("\"")) {
            return trimS.substring(1, trimS.length() - 1);
        }
        if (trimS.startsWith("'") &&
                trimS.endsWith("'")) {
            return trimS.substring(1, trimS.length() - 1);
        }
        return s;
    }

    /**
     * Remove the ISO control characters from a string.
     *
     * @param s
     * @return
     */
    public static String removeISOControlChars(String s) {
        if (s == null) {
            return null;
        }
        StringBuffer sb = new StringBuffer();
        char ch;
        for (int i = 0; i < s.length(); i++) {
            ch = s.charAt(i);
            if (!Character.isISOControl(ch)) {
                sb.append(ch);
            }
        }
        return sb.toString();
    }

    /**
     * Right pad a string with spaces
     *
     * @param s      String to pad
     * @param length Length of the padded string
     */
    public static String rightPad(String s, int length) {
        return rightPad(s, length, ' ');
    }

    /**
     * Right pad a string with a given character
     *
     * @param s      String to pad
     * @param length Length of the padded string
     * @param c      Character to pad the string
     */
    public static String rightPad(String s, int length, char c) {
        if (length <= s.length()) {
            return s;
        }
        StringBuffer sb = new StringBuffer(length);
        sb.append(s);
        for (int i = s.length(); i < length; i++) {
            sb.append(c);
        }
        return sb.toString();
    }

    /**
     * Left pad a string with spaces
     *
     * @param s      String to pad
     * @param length Length of the padded string
     */
    public static String leftPad(String s, int length) {
        return leftPad(s, length, ' ');
    }

    /**
     * Left pad a string with a given character
     *
     * @param s      String to pad
     * @param length Length of the padded string
     * @param c      Character to pad the string
     */
    public static String leftPad(String s, int length, char c) {
        if (length <= s.length()) {
            return s;
        }
        StringBuffer sb = new StringBuffer(length);
        for (int i = s.length(); i < length; i++) {
            sb.append(c);
        }
        sb.append(s);
        return sb.toString();
    }

    /**
     * adds spaces before and/or after the string to get a result string
     * of specified length.
     */
    public static String align(String str, int length, int alignment) {
        String str2 = str;
        int ind = str.indexOf('\n');
        if (ind != -1) {    // str contains new line
            str2 = str.substring(0, ind);
        }
        int origLen = str2.length();
        int lenDiff = length - origLen;

        // overflow
        if (lenDiff < 0) {
            return str2.substring(0, length);
        }

        switch (alignment) {
            case ALIGN_LEFT:
                return rightPad(str2, length);
            case ALIGN_RIGHT:
                return leftPad(str2, length);
            case ALIGN_CENTER:
                return rightPad(leftPad(str2, length / 2 + str2.length() / 2),
                        length);
            default:
                return str2;
        }
    }

    /**
     * returns a string that contains the stack trace of an
     * exception
     */
    public static String getStackTrace(Throwable ex) {
        StringWriter sw = new StringWriter();
        PrintWriter pw = new PrintWriter(sw);
        ex.printStackTrace(pw);
        String s = sw.toString();
        try {
            sw.close();
        } catch (Exception ignore) {
        }

        pw.close();
        return s;
    }

    /**
     * @return the index of the last digit starting at offset, -1
     * if not digits are found.
     */
    public static int lastIndexOfDigit(String s, int offset) {

        if (offset > s.length() - 1) {
            return -1;
        }

        int lastIndex = -1;

        for (int i = offset; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                lastIndex = i;
            }
        }
        return lastIndex;
    }

    /**
     * @return the index of the last digit starting at offset, -1
     * if not digits are found.
     */
    public static int firstIndexOfDigit(String s, int offset) {

        if (offset > s.length() - 1) {
            return -1;
        }

        int firstIndex = -1;

        for (int i = offset; i < s.length(); i++) {
            if (Character.isDigit(s.charAt(i))) {
                firstIndex = i;
                break;
            }
        }
        return firstIndex;
    }

    /**
     * performs a non-greedy search for all tokens between a startDelim and endDelim
     * returns a string array of the results. Returns the entire text between two
     * delimiters (regardless of one token continaning another).
     *
     * @param the beginning delimiter, cannot be the same as the delimiter
     * @param the end delimiter, cannot be the same as the start delimiter
     * @param the string to parse
     */
    public static String[] tokenizeBetween(char startDelim, char endDelim, String str) {
        Stack stack = new Stack();
        List tokenList = new ArrayList();
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) == startDelim) {
                // we found an open delim, push it on the stack
                stack.push(Integer.valueOf(i));
            } else if (str.charAt(i) == endDelim) {
                // ignore the end delim if no start delim
                if (stack.size() != 0) {
                    // we found a token
                    int lastStartDelimIndex = ((Integer) stack.pop()).intValue();
                    tokenList.add(str.substring(lastStartDelimIndex + 1, i));
                }
            }
        }
        String[] tokens = new String[tokenList.size()];
        return (String[]) tokenList.toArray(tokens);
    }

    /**
     * Wraps the given text.
     * Leading spaces on a new line are stripped. Trailing spaces are not stripped.
     *
     * @param str           - the String to be wrapped
     * @param wrapLength    - the maximum length of the row
     * @param wrapDelimiter - the string to insert for a new line
     * @param wrapLongWords - if true wraps long words (such as URLs)
     * @return the wrapped text
     */
    public static String wrap(String str, int wrapLength, String wrapDelimiter, boolean wrapLongWords) {
        if (str == null) {
            return null;
        }
        if (wrapDelimiter == null) {//if null uses the system property line separator
            wrapDelimiter = FILE_SEPARATOR;
        }
        if (wrapLength < 1) {
            wrapLength = 1;
        }
        int inputLineLength = str.length();
        int offset = 0;
        StringBuffer wrappedLine = new StringBuffer(inputLineLength + 32);
        while (inputLineLength - offset > wrapLength)
            if (str.charAt(offset) == ' ') {
                offset++;
            } else {
                int spaceToWrapAt = str.lastIndexOf(' ', wrapLength + offset);
                if (spaceToWrapAt >= offset) {
                    wrappedLine.append(str, offset, spaceToWrapAt);
                    wrappedLine.append(wrapDelimiter);
                    offset = spaceToWrapAt + 1;
                } else if (wrapLongWords) {
                    wrappedLine.append(str, offset, wrapLength + offset);
                    wrappedLine.append(wrapDelimiter);
                    offset += wrapLength;
                } else {
                    spaceToWrapAt = str.indexOf(' ', wrapLength + offset);
                    if (spaceToWrapAt >= 0) {
                        wrappedLine.append(str, offset, spaceToWrapAt);
                        wrappedLine.append(wrapDelimiter);
                        offset = spaceToWrapAt + 1;
                    } else {
                        wrappedLine.append(str.substring(offset));
                        offset = inputLineLength;
                    }
                }
            }
        wrappedLine.append(str.substring(offset));
        return wrappedLine.toString();
    }

    /**
     * blindly inserts '\n' on regular intervals of "chars" length
     *
     * @param String text
     * @param int    chars
     * @return String
     */
    public static String wrapContinuousText(String text, int chars) {
        if (text == null || chars < 1) return text;

        int len = text.length();
        int offset = chars;
        StringBuffer out = new StringBuffer(text);

        while (offset < len) {
            out.insert(offset, '\n');
            offset = offset + chars + 1;
            len++;
        }

        return out.toString();
    }

    public static String wrapText(String text, int chars) {
        StringTokenizer tokens = new StringTokenizer(text, " \n", true);
        StringBuffer out = new StringBuffer();
        StringBuffer line = new StringBuffer();

        while (tokens.hasMoreTokens()) {
            String token = tokens.nextToken();
            if (token.equals(" ") && line.length() > chars) {
                out.append(line);
                out.append("\n");
                line = new StringBuffer();
            } else if (token.equals("\n")) {
                out.append(line);
                out.append("\n");
                line = new StringBuffer();
            } else {
                line.append(wrapContinuousText(token, chars));
            }
        }
        out.append(line);
        return out.toString();
    }

    public static String wrapText(String text, FontMetrics fm, int len) {
        StringTokenizer parser = new StringTokenizer(text, DELIMITERS, true);
        /*
         * Defect # 205075
         * Changed type of variable line to String because
         * the logic of this method corrupts or repeats
         * Japanese and Chinese characters when StringBuffer
         * is used
         */
        String line = "";
        StringBuffer lines = new StringBuffer();
        int maxWidth = fm.stringWidth("x") * len;
        while (parser.hasMoreTokens()) {
            String token = parser.nextToken();
            if (isDelimiter(token)) {
                if (token.equals("\n")) {
                    lines.append(line).append("\n");
                    line = "";
                } else if (enoughSpace(token, new StringBuffer(line), fm, maxWidth)) {
                    line += token;
                } else {
                    lines.append(line).append("\n");
                    line = "";
                    if (!token.equals(" "))
                        line += token;
                }
            } else { /* not a delimiter */
                if (enoughSpace(token, new StringBuffer(line), fm, maxWidth))
                    line += token;
                else {
                    lines.append(line).append("\n");
                    line = "";
                    if (enoughSpace(token, new StringBuffer(line), fm, maxWidth))
                        line += token;
                    else {
                        // token is wider than maxWidth, need to take care of that
                        // by splitting it up into smaller chuncks
                        for (int c = 0; c < token.length(); c++) {
                            if (!enoughSpace(token.charAt(c), new StringBuffer(line), fm, maxWidth)) {
                                lines.append(line).append("\n");
                                line = "";
                            }
                            line += token.charAt(c);
                        }
                    }
                }
            }
        }

        lines.append(line);
        return lines.toString();
    }

    /* wrapProperText is similar in function with wrapText except that wrapProperText
       is much more suitable to "line wrap" proper text (ie. normal text, in which
       () <> [] * ; : etc are NOT delimiters.. they are part of or counted as words (tokens).
       this addition is a fix for bug request #60743.
     */
    public static String wrapProperText(String text, FontMetrics fm, int len) {
        String specialDelim = " \n";
        StringTokenizer parser = new StringTokenizer(text, specialDelim, true);
        /*
         * Defect # 205075
         * Changed type of variable line to String because
         * the logic of this method corrupts or repeats
         * Japanese and Chinese characters when StringBuffer
         * is used
         */
        String line = "";
        StringBuffer lines = new StringBuffer();
        int maxWidth = fm.stringWidth("x") * len;
        while (parser.hasMoreTokens()) {
            String token = parser.nextToken();
            if (isDelimiter(token)) {
                if (token.equals("\n")) {
                    lines.append(line).append("\n");
                    line = "";
                } else if (enoughSpace(token, new StringBuffer(line), fm, maxWidth)) {
                    line += token;
                } else {
                    lines.append(line).append("\n");
                    line = "";
                    if (!token.equals(" "))
                        line += token;
                }
            } else { /* not a delimiter */
                if (enoughSpace(token, new StringBuffer(line), fm, maxWidth))
                    line += token;
                else {
                    lines.append(line).append("\n");
                    line = "";
                    if (enoughSpace(token, new StringBuffer(line), fm, maxWidth))
                        line += token;
                    else {
                        // token is wider than maxWidth, need to take care of that
                        // by splitting it up into smaller chuncks
                        for (int c = 0; c < token.length(); c++) {
                            if (!enoughSpace(token.charAt(c), new StringBuffer(line), fm, maxWidth)) {
                                lines.append(line).append("\n");
                                line = "";
                            }
                            line += token.charAt(c);
                        }
                    }
                }
            }
        }

        lines.append(line);
        return lines.toString();
    }

    private static boolean enoughSpace(String token, StringBuffer line, FontMetrics fm, int maxWidth) {
        return fm.stringWidth(line.toString() + token) <= maxWidth;
    }

    private static boolean enoughSpace(char token, StringBuffer line, FontMetrics fm, int maxWidth) {
        StringBuffer sb = new StringBuffer();
        sb = line;
        sb.append(token);
        return enoughSpace(sb.toString(), line, fm, maxWidth);
    }

    private static boolean isDelimiter(String s) {
        if (s.length() != 1)
            return false;
        else
            return DELIMITERS.indexOf(s.charAt(0)) != -1;
    }

    /**
     * format a time difference in the format "HOURS:MIN:Sec sec"
     *
     * @param timeDifference the time in ms
     */
    public static String formatTimeDifference(int timeDifference) {

        int s = timeDifference / 1000;
        int hours = s / secInHour;
        int rem = s - hours * secInHour;
        int min = rem / 60;
        int sec = rem - min * 60;
        return makeTwoDigits(hours) + ":" +
                makeTwoDigits(min) + ":" +
                makeTwoDigits(sec) + " sec";
    }

    /**
     * insure the string rep of a int always has two or more digits
     *
     * @param number the number to convert
     * @return a string rep of the int that is two digits or more
     */
    public static String makeTwoDigits(int number) {
        if (number < 10) {
            return "0" + number;
        } else {
            return Integer.toString(number);
        }
    }

    /**
     * Return the sum of the length of the strings in the array
     * Useful for calculating how much space to allocate for a StringBuffer
     * made up of many strings (@see com.kintana.core.util.AgentUtils)
     *
     * @param strArray an array of strings
     * @return the sum of the length of strings
     */
    public static int sumStringLengths(String[] strArray) {
        int sum = 0;
        for (int i = 0; i < strArray.length; i++) {
            sum += strArray[i].length();
        }
        return sum;
    }

    /**
     * Return whether this string contains all numbers
     *
     * @param str String the string to test
     * @return boolean whether this string contains all numbers
     */
    public static boolean isAllDigits(String str) {
        boolean isAllDigits = true;
        int len = str.length();
        for (int i = 0; i < len; i++) {
            if (!Character.isDigit(str.charAt(i))) {
                isAllDigits = false;
                break;
            }
        }
        return isAllDigits;
    }


    /**
     * Returns true if the str is a decimal number with the number of decimal
     * digits less then or equal to decimalPlaces; else returns false.
     *
     * @param str           The String to test
     * @param decimalPlaces an integer value of the maximum number of
     *                      decimal places  that the string can have.
     * @return boolean value indicating if the string is a valid decimal number
     */
    public static boolean isValidDecimalNumber(String str, int decimalPlaces) {
        int decimalIndex = str.indexOf('.');

        if (decimalIndex == -1) {
            // the str has no decimal point
            return isAllDigits(str);
        } else if (decimalIndex == 0) {
            // the first character is a decimal point
            String decimalPart = str.substring(decimalIndex + 1);

            if (decimalPart.length() <= decimalPlaces) {
                // the number of decimal places is valid
                return isAllDigits(decimalPart);
            } else {
                // the number of decimal places is invalid
                return false;
            }
        } else if (decimalIndex == (str.length() - 1)) {
            // the decimal point is at the end of the string
            return isAllDigits(str.substring(0, decimalIndex));
        } else {
            // the string has an integer part and a decimal part
            String integerPart = str.substring(0, decimalIndex);
            String decimalPart = str.substring(decimalIndex + 1);

            if (!isAllDigits(integerPart)) {
                return false;
            } else if (decimalPart.length() <= decimalPlaces) {
                // the number of decimal places is valid
                return isAllDigits(decimalPart);
            } else {
                // the number of decimal places is invalid
                return false;
            }

        }

    }


    /**
     * Method to get the filename by striping all of the path
     *
     * @param longName - absolute path file name i.e. D:\development\test
     */

    public static String getShortName(String longName) {
        String shortName = replaceChar(longName, ' ', '_');
        int index = shortName.lastIndexOf('/');
        if (index != -1) {
            shortName = shortName.substring(index + 1);
        } else {
            index = shortName.lastIndexOf('\\');
            if (index != -1) {
                shortName = shortName.substring(index + 1);
            }
        }
        return shortName;
    }


    /**
     * Limit the length of a String.
     *
     * @returns the original String if not longer than length,
     * otherwise the String truncated to length.
     *
     *
     */
    public static String limitLength(String s, int length) {
        if (s != null && s.length() > length) {
            return s.substring(0, length);
        }
        return s;
    }

    /**
     * Get an array of strings from a single string by delimiters.
     */
    public static String[] getArrayFromString(String s, String delimiter) {
        int count = 0;
        KintanaStringTokenizer st = new KintanaStringTokenizer(s, delimiter);
        String[] list = new String[st.countTokens()];

        while (st.hasMoreTokens()) {
            list[count++] = st.nextToken();
        }
        return list;
    }

    /**
     * Get a vector of strings from a single string by delimiters.
     */
    public static List getVectorFromString(String s, String delimiter) {
        KintanaStringTokenizer st = new KintanaStringTokenizer(s, delimiter);
        List list = new ArrayList(st.countTokens());

        while (st.hasMoreTokens()) {
            list.add(st.nextToken());
        }
        return list;
    }

    /**
     * Get an ArrayList of strings from a single string by delimiters.
     */
    public static ArrayList getArrayListFromString(String s, String delimiter) {
        KintanaStringTokenizer st = new KintanaStringTokenizer(s, delimiter);
        ArrayList list = new ArrayList(st.countTokens());

        while (st.hasMoreTokens()) {
            list.add(st.nextToken());
        }
        return list;
    }

    public static String getStringFromArrayList(ArrayList v, String delimiter) {
        return getStringFromAbstractList(v, delimiter);
    }

    public static String getStringFromList(List v, String delimiter) {
        return getStringFromAbstractList((AbstractList) v, delimiter);
    }

    public static String getStringFromVector(List v, String delimiter) {
        return getStringFromAbstractList((AbstractList) v, delimiter);
    }

    /**
     * Creates a delimited String from the elements in the Collection
     */
    public static String getStringFromCollection(Collection c, String delimiter) {
        if (c.size() == 0) {
            return "";
        }
        Iterator i = c.iterator();
        StringBuffer sb = new StringBuffer(c.size() * 10);
        if (i.hasNext()) {
            sb.append(i.next().toString());
        }
        while (i.hasNext()) {
            sb.append(delimiter);
            sb.append(i.next().toString());
        }
        return sb.toString();
    }

    /**
     * Creates a delimited String from the elements in the List
     */
    private static String getStringFromAbstractList(AbstractList v, String delimiter) {

        int vectorSize = v.size();

        if (vectorSize == 0) {
            return "";
        }

        StringBuffer sb = new StringBuffer(vectorSize * 10);
        Object o = null;
        if (vectorSize > 0) {
            o = v.get(0);
            if (o != null) {
                sb.append(o);
            }
            for (int i = 1; i < vectorSize; i++) {
                sb.append(delimiter);
                o = v.get(i);
                if (o != null) {
                    sb.append(o);
                }
            }
        }

        return sb.toString();
    }

    /**
     * Helper function for other classes to use the KintanaStringTokenizer.
     *
     * @param s         String to be tokenized.
     * @param delimtier token separator.
     */
    public static KintanaStringTokenizer getKintanaStringTokenizer(String s, String delimiter) {
        return new KintanaStringTokenizer(s, delimiter);
    }


    /**
     * Method to count number of lines in a string including not field
     * by the text.
     */
    public static int countNumberOfLines(String strCurrentString) {
        int nLines = 0;

        if ((strCurrentString == null) || (strCurrentString == EMPTY_STRING)) {
            return nLines;
        }

        int nStartPosition = 0;
        int nNextPosition = 0;

        nLines = 1;

        while ((nNextPosition = strCurrentString.indexOf("\n", nStartPosition)) != -1) {
            nLines++;
            nStartPosition = nNextPosition + 1;
        }

        return nLines;
    }

    public static int countNumberOfChars(String sourceString, char ch) {
        int count = 0;
        for (int i = 0; i < sourceString.length(); i++) {
            if (sourceString.charAt(i) == ch) {
                count++;
            }
        }
        return count;
    }

    /**
     * Count the number of occurrence of a substring.
     *
     * @param sourceString String to search
     * @param findStr      String to find and count
     */
    public static int countNumberOfStrings(String sourceString, String findString) {

        if (sourceString == null || findString == null || "".equals(findString)) {
            return 0;
        }

        int count = 0;
        int searchFromIndex = 0;

        do {
            searchFromIndex = sourceString.indexOf(findString, searchFromIndex);
            if (searchFromIndex != -1) {
                count++;
                searchFromIndex += findString.length();
            }

        } while (searchFromIndex != -1);

        return count;
    }

    /**
     * update the string to be db_compatible
     */
    public static String formatStringForDB(String textField) {
        char checkChar;
        String returnStr = StringUtils.EMPTY_STRING;
        int length = textField.length();

        for (int il = 0; il < length; il++) {
            checkChar = textField.charAt(il);

            if (checkChar >= 'A' && checkChar <= 'Z') {
                returnStr += checkChar;
            } else if (checkChar >= '0' && checkChar <= '9') {
                returnStr += checkChar;
            } else if (checkChar >= 'a' && checkChar <= 'z') {
                returnStr += checkChar;
            } else if (checkChar == '_') {
                returnStr += "_";
            } else if (checkChar == ' ' || checkChar == '-') {
                returnStr += "_";
            }
        }

        return returnStr.toUpperCase();
    }

    public static String trimRight(String str) {
        char[] val = str.toCharArray();
        int end = val.length;
        while ((end > 0) && (val[end - 1] <= ' ')) {
            end--;
        }
        return str.substring(0, end);
    }

    /**
     * This method removes punctuation characters from the end of
     * the String.  Useful for converting prompts into things like
     * column headers.
     */
    public static String stripEndPunctuation(String str) {
        return stripEndPunctuation(str, null);
    }

    public static String stripEndPunctuation(String str, StringBuffer stripped) {
        if ((str == null) || (str.trim().length() == 0)) {
            return "";
        }
        String newStr = str;
        boolean done = false;
        while (!done) {
            done = true;
            if (newStr.endsWith(":")) {
                newStr = newStr.substring(0, newStr.length() - 1);
                done = false;
                if (stripped != null) {
                    stripped.append(":");
                }
            }
            if (newStr.endsWith(";")) {
                newStr = newStr.substring(0, newStr.length() - 1);
                done = false;
                if (stripped != null) {
                    stripped.append(";");
                }
            }
            if (newStr.endsWith(".")) {
                newStr = newStr.substring(0, newStr.length() - 1);
                done = false;
                if (stripped != null) {
                    stripped.append(".");
                }
            }
            if (newStr.endsWith("?")) {
                newStr = newStr.substring(0, newStr.length() - 1);
                done = false;
                if (stripped != null) {
                    stripped.append("?");
                }
            }
            if (newStr.endsWith("!")) {
                newStr = newStr.substring(0, newStr.length() - 1);
                done = false;
                if (stripped != null) {
                    stripped.append("!");
                }
            }
            if (newStr.endsWith(",")) {
                newStr = newStr.substring(0, newStr.length() - 1);
                done = false;
                if (stripped != null) {
                    stripped.append(",");
                }
            }
        }
        return newStr;
    }

    /**
     * Escape reserved HTML characters with their safe equivalents.  There are four
     * defined reserved characters in HTML (less than, greater than, ampersand,
     * and quote).  The single quote character is not technically a reserved character
     * but it is if using it to mark the start and end of a parameter as we do (like
     * href='test.html').  <b>This method is only for escaping html</b>.  This
     * method should not turn spaces to non-breaking spaces, new lines to
     * breaks, other text formatting operations, javascript escaping, etc.  If
     * you need to perform such operations you can wrap this method.
     *
     * @param unescapedString     Text that requires HTML escaping.
     * @param escapedStringBuffer StringBuffer with HTML safe escaped text from unescapedString
     * @return The returned string is an HTML safe representation of the string
     * that is passed in.
     */
    public final static void escapeForHTML(String unescapedString, StringBuffer escapedStringBuffer) {
        int length = unescapedString.length();
        char[] chars = new char[length];
        unescapedString.getChars(0, length, chars, 0);
        for (int i = 0; i < length; i++) {
            // DO NOT INSERT ANY ADDITIONAL ESCAPE CHARACTERS!(Unless you know of HTML spec changes. :)
            switch (chars[i]) {
                case '<':   // less than
                    escapedStringBuffer.append("&lt;");
                    break;
                case '>':   // greater than
                    escapedStringBuffer.append("&gt;");
                    break;
                case '&':   // ampersand
                    escapedStringBuffer.append("&amp;");
                    break;
                case '"':   // quote
                    escapedStringBuffer.append("&quot;");
                    break;
                case '\'':  // apostrophe
                    escapedStringBuffer.append("&#39;");
                    break;
                default:
                    if (Character.getNumericValue(chars[i]) > 127 && Character.getNumericValue(chars[i]) < 256) {
                        escapedStringBuffer.append("&#");
                        escapedStringBuffer.append(Character.getNumericValue(chars[i]));
                        escapedStringBuffer.append(";");
                    } else {
                        escapedStringBuffer.append(chars[i]);
                    }
            }
        }
    }


    /**
     * Converts an HTML-safe string back into a normal string. Restores less
     * than, greater than, and double quote.
     * <p>
     * There are four defined reserved characters in HTML (less than, greater
     * than, ampersand, and quote).  The single quote character is not
     * technically a reserved character but it is if using it to mark the start
     * and end of a parameter as we do (like href='test. html').
     *
     * @param value An HTML-safe string
     * @return A string with the original non-HTML-escape characters
     */
    public final static String deEscapeFromHTML(String escapedString) {
        if (escapedString == null) {
            return "";
        }

        // DO NOT INSERT ANY ADDITIONAL DE-ESCAPE CHARACTERS!(Unless you know of HTML spec changes. :)

        // less than
        String originalString = replaceString(escapedString, "&lt;", "<");
        // greater than
        originalString = replaceString(originalString, "&gt;", ">");
        // quote
        originalString = replaceString(originalString, "&quot;", "\"");
        originalString = replaceString(originalString, "&#34;", "\"");
        originalString = replaceString(originalString, "&#034;", "\"");
        // apostrophe
        originalString = replaceString(originalString, "&#39;", "'");
        originalString = replaceString(originalString, "&#039;", "'");


        //ampersand:  Request #179494 - we need to put the ampersand substitution last so that strings that 
        //originally had HTML special characters in them (&amp; , &quot; , etc.) get converted back correctly.
        originalString = replaceString(originalString, "&amp;", "&");

        return originalString;
    }

    /**
     * Returns true if the given string (testMe) matches the given
     * pattern, which is just an ordinary string except that '*'
     * characters are treated as wildcards, much like UNIX shell-style
     * wildcard matching.  '?' is not supported.
     * <p>
     * You can call precompileMatchPattern() to get a small speed
     * improvement.
     **/
    public static boolean matchesPattern(String testMe, String pattern) {
        String[] pp = precompileMatchPattern(pattern);
        return matchesPattern(testMe, pp);
    }

    /**
     * Parses the given pattern string into parts, where each part is
     * separated by stars in the pattern.  If there are no stars in
     * the pattern, a one-element array is returned that has pattern
     * in it.
     **/
    public static String[] precompileMatchPattern(String pattern) {
        int begin = 0;
        int star = pattern.indexOf('*');
        if (star == -1) {
            return new String[]{pattern};
        }

        List rv = new ArrayList(5);
        while (star != -1) {
            rv.add(pattern.substring(begin, star));
            begin = star + 1;
            star = pattern.indexOf('*', begin);
        }
        rv.add(pattern.substring(begin));
        String[] arv = new String[rv.size()];
        rv.toArray(arv);

        return arv;
    }

    /**
     * Returns true if the given string (testMe) matches the given
     * pre-compiled pattern, which is just an ordinary string except
     * that '*' characters are treated as wildcards, much like UNIX
     * shell-style wildcard matching.  '?' is not supported.
     **/
    public static boolean matchesPattern(String file, String[] pattern) {
        if (pattern.length == 0) {
            return file.equals("");

        } else if (pattern.length == 1) {
            // no wildcards
            return file.equals(pattern[0]);

        } else if (pattern.length == 2) {
            // one wildcard
            return
                    file.startsWith(pattern[0]) &&
                            file.endsWith(pattern[1]);

        } else {
            // full recursive scan
            return matchesPattern(file, pattern, 0, pattern.length);
        }
    }

    private static boolean matchesPattern(String file, String[] pattern,
                                          int patpos, int patrem) {
        if (patrem == 0) {
            return true;

        } else {
            // full recursive pattern scan
            String p1 = pattern[patpos];
            int plen = p1.length();
            int len = file.length() - plen + 1;
            for (int i = 0; i < len; ++i) {
                if (file.substring(i, i + plen).equals(p1)) {
                    // This much of the pattern matched, so let's
                    // continue recursively.
                    if (matchesPattern(file.substring(i + plen), pattern, patpos + 1, patrem - 1)) {
                        return true;
                    }
                }
            }

            // no solutions.
            return false;
        }
    }

    /**
     * Takes a string that contains unicode string literals, and converts it into a string without
     * the unicode string literals but with the unicode values.
     * <p>
     * For example,
     * <p>
     * "/u20ACWilliam"  -->  "$William"   (unicode encoding for 20AC = '$')
     * <p>
     * When exceptions are thrown during conversion, the original value is returned
     *
     * @param in - input string to convert
     * @return output string after conversion
     */
    public static String decodeUnicodeStringLiterals(String in) {
        try {
            Matcher unicodeMatch = unicodePattern.matcher(in);
            StringBuffer returnValue = new StringBuffer(in.length());
            String unicodeValue;
            int previousEnd = 0;

            // cycle through all unicode string literals
            for (int i = 0; unicodeMatch.find(); i++) {
                // append the characters preceeding the unicode string literal
                returnValue.append(in, previousEnd, unicodeMatch.start(i));
                // get the string literal representation of the unicode character
                unicodeValue = unicodeMatch.group(i);
                // append the unicode character
                returnValue.append((char) Integer.parseInt(unicodeValue.substring(2), 16));
                // update the previous ending mark
                previousEnd = unicodeMatch.end(i);
            }

            // get the characters after the last unicode string literal
            returnValue.append(in, previousEnd, in.length());

            return returnValue.toString();

        } catch (Exception e) {
            return in;
        }
    }

    /**
     * This takes in a String with a .0 on the end and attempts to remove
     * it.  This is designed to simply return the original string if no .0
     * is found.
     *
     * @param timestamp a date string with a .0 on the end
     * @return a date string without a .0
     */
    public static String stripNanoseconds(String timestamp) {
        if (timestamp != null && timestamp.indexOf(".0") > 0) {
            return timestamp.substring(0, timestamp.indexOf(".0"));
        } else {
            return timestamp;
        }
    }

    /**
     * This takes in a String and the expected length. If the string is null and the expected length is 0,
     * it returns true.
     *
     * @param parameter      The string to be measured
     * @param expectedLength The expected length of the string
     * @return true if the length of the string is equal to the expected length. See notes above for null string
     */
    public static boolean isEqual(String parameter, int expectedLength) {
        if (parameter == null) {
            return expectedLength == 0;
        }
        return parameter.length() == expectedLength;
    }

    /**
     * This takes in a String and the expected string. If the string is null, it returns false.
     * It uses the standard java String.equals() to compare the strings.
     *
     * @param parameter      The string to be measured
     * @param expectedString The string to be matched with
     * @return true if the strings are equal as compared by the java String.equals() method
     */
    public static boolean isEqual(String parameter, String expectedString) {
        if (parameter == null) {
            return false;
        }
        return parameter.equals(expectedString);
    }

    /*
     * Returns true is the passed-in String is NULL, empty or blank.
     */
    public static boolean isNullOrEmptyOrBlank(String s) {
        return (s == null || s.trim().length() == 0);
    }

    public static String nullToEmpty(String string) {
        return (string == null) ? "" : string;
    }

    static void main(String[] args) {
        char[] CHG_DEFN_INFO = {'\u3053', '\u306e', ' ', '\u306f', '\u5b9a', '\u7fa9', '\u3092', '\u7de8', '\u96c6', '\u3067', '\u304d', '\u307e', '\u305b', '\u3093', '\u3002', ' ', '\u3067', '\u5b9a', '\u7fa9', '\u3055', '\u308c', '\u3066', '\u3044', '\u307e', '\u3059', '\u304c', '\u3001', ' ', '\u30bb', '\u30c3', '\u30b7', '\u30e7', '\u30f3', '\u306b', '\u3044', '\u308b', '\u305f', '\u3081', '\u3067', '\u3059', '\u3002', '\u3069', '\u3046', '\u3057', '\u307e', '\u3059', '\u304b', '?'};
        char[] CHG_DEFN_PARA1 = {'\u3053', '\u306e', '\u30a8', '\u30f3', '\u30c6', '\u30a3', '\u30c6', '\u30a3', '\u306e', '\u30d3', '\u30b8', '\u30cd', '\u30b9', '\u5b9a', '\u7fa9', '\u3092', '\u5909', '\u66f4', '\u3059', '\u308b', '\u306b', '\u306f', '\u3001', '\u30ed', '\u30b0', ' ', '\u30a2', '\u30a6', '\u30c8', '\u3057', '\u3066', '\u3001', ' ', '\u3092', '\u4f7f', '\u7528', '\u3057', '\u3066', '\u30b5', '\u30a4', '\u30f3', ' ', '\u30a4', '\u30f3', '\u3057', '\u3066', '\u304f', '\u3060', '\u3055', '\u3044', '\u3002'};
        char[] CHG_DEFN_PARA2 = {'\u3053', '\u306e', '\u30a8', '\u30f3', '\u30c6', '\u30a3', '\u30c6', '\u30a3', '\u306e', '\u7ffb', '\u8a33', '\u3092', '\u8ffd', '\u52a0', '\u3001', '\u307e', '\u305f', '\u306f', '\u5909', '\u66f4', '\u3059', '\u308b', '\u306b', '\u306f', '\u3001', '\u7ba1', '\u7406', '\u8005', '\u306b', '\u554f', '\u3044', '\u5408', '\u308f', '\u305b', '\u3066', '\u304f', '\u3060', '\u3055', '\u3044', '\u3002'};
        char[] CHG_DEFN_PARA3 = {'\u5b9a', '\u7fa9', '\u8a00', '\u8a9e', '\u3092', ' ', '\u306b', '\u5909', '\u66f4', '\u3059', '\u308b', '\u5834', '\u5408', '\u3001', '\u4ee5', '\u4e0b', '\u306e', ' ', '[', '\u5b9a', '\u7fa9', '\u306e', '\u5909', '\u66f4', ']', ' ', '\u30dc', '\u30bf', '\u30f3', '\u3092', '\u30af', '\u30ea', '\u30c3', '\u30af', '\u3057', '\u3066', '\u304f', '\u3060', '\u3055', '\u3044', '\u3002', '\u6ce8', '\u8a18', ':', '\u5b9a', '\u7fa9', '\u8a00', '\u8a9e', '\u3092', ' ', '\u306b', '\u5909', '\u66f4', '\u3059', '\u308b', '\u3068', '\u3001', '\u4eca', '\u5f8c', '\u306e', '\u69cb', '\u6210', '\u306e', '\u5909', '\u66f4', '\u306f', ' ', '\u3067', '\u884c', '\u3044', '\u3001', '\u4eca', '\u5f8c', '\u306e', '\u7ffb', '\u8a33', '\u306f', ' ', '\u5c5e', '\u6027', '\u304b', '\u3089', '\u884c', '\u3046', '\u5fc5', '\u8981', '\u304c', '\u3042', '\u308a', '\u307e', '\u3059', '\u3002'};
        String str1 = new String(CHG_DEFN_INFO);
        String str2 = new String(CHG_DEFN_PARA1);
        String str3 = new String(CHG_DEFN_PARA2);
        String str4 = new String(CHG_DEFN_PARA3);

//    	String CHG_DEFN_INFO = new String("You cannot edit the definition of this {0} because it was defined in {1} and your session is in {2}. What would you like to do?");
//    	String CHG_DEFN_PARA1 = new String("To modify the business definition of this entity, please log out and log back in using {0}.");
//    	String CHG_DEFN_PARA2 = new String("If you need to add or modify translations of this entity, please contact your administrator.");
//    	String CHG_DEFN_PARA3 = new String("If you need to change the definition language to {0}, please click the Change Definition button below. Note: Changing the definition language to {1} means that the future configuration changes must be made in {2}, and future translations should be based off the {3} attributes. ");
//    	String str1 = new String(CHG_DEFN_INFO);
//    	String str2 = new String(CHG_DEFN_PARA1);
//    	String str3 = new String(CHG_DEFN_PARA2);
//    	String str4 = new String(CHG_DEFN_PARA3);

        JTextArea jTxtArea1 = new JTextArea();
        JTextArea jTxtArea2 = new JTextArea();
        JTextArea jTxtArea3 = new JTextArea();
        JTextArea jTxtArea4 = new JTextArea();
        str1 = StringUtils.wrapText(str1, Toolkit.getDefaultToolkit().getFontMetrics(jTxtArea1.getFont()), 55);
        str2 = StringUtils.wrapText(str2, Toolkit.getDefaultToolkit().getFontMetrics(jTxtArea2.getFont()), 55);
        str3 = StringUtils.wrapText(str3, Toolkit.getDefaultToolkit().getFontMetrics(jTxtArea3.getFont()), 55);
        str4 = StringUtils.wrapText(str4, Toolkit.getDefaultToolkit().getFontMetrics(jTxtArea4.getFont()), 55);
//    	str1 = StringUtils.wrapProperText(str1, Toolkit.getDefaultToolkit().getFontMetrics(jTxtArea1.getFont()), 55);
//    	str2 = StringUtils.wrapProperText(str2, Toolkit.getDefaultToolkit().getFontMetrics(jTxtArea1.getFont()), 55);
//    	str3 = StringUtils.wrapProperText(str3, Toolkit.getDefaultToolkit().getFontMetrics(jTxtArea1.getFont()), 55);
//    	str4 = StringUtils.wrapProperText(str4, Toolkit.getDefaultToolkit().getFontMetrics(jTxtArea1.getFont()), 55);
        jTxtArea1.setText(str1);
        jTxtArea2.setText(str2);
        jTxtArea3.setText(str3);
        jTxtArea4.setText(str4);

        JPanel panel = new JPanel();
        panel.add(jTxtArea1);
        panel.add(jTxtArea2);
        panel.add(jTxtArea3);
        panel.add(jTxtArea4);
        JFrame f = new JFrame();
        f.getContentPane().add(panel);
        f.setSize(1200, 300);
        f.setVisible(true);

    }

    /**
     * This class is to fix a bug that StringTokenizer has. When there are
     * partial patterns of delimiters appear in the string, the StringTokenizer
     * does not parse the string correctly. A string of Hi#1#@#Hi#2 with delimiter
     * of "#@#" will cause the StringTokenizer to return Hi, 1, Hi and 2 when you
     * really want to return Hi#1 and Hi#2 since it will treat #@# as 3 delimiters to
     * check for.
     */
    public static class KintanaStringTokenizer implements java.util.Enumeration {
        private String string = "";
        private int currentPosition = 0;
        private int maxPosition = 0;
        private String delimiter = " ";

        /**
         * Constructor.
         *
         * @param str The string to be tokenized.
         */
        public KintanaStringTokenizer(String str) {
            maxPosition = str.length();
            string = str;
        }

        /**
         * Constructor.
         *
         * @param str       The string to be tokenized.
         * @param delimiter The string to separator the tokens from.
         */
        public KintanaStringTokenizer(String str, String delimiter) {
            maxPosition = str.length();
            this.delimiter = delimiter;
            string = str;
        }

        /**
         * Calculates the number of tokens that has not been returned
         * by calling nextToken() or nextElement().
         *
         * @return int number of tokens left.
         */
        public int countTokens() {
            if (currentPosition >= maxPosition) {
                // no more substring left
                return 0;
            }

            int count = 1;
            int curPos = currentPosition;
            int index = 0;

            while (curPos < maxPosition) {
                index = string.indexOf(delimiter, curPos);

                if (index < 0) {
                    break;
                }

                count++;
                curPos = index + delimiter.length();
            }

            return count;
        }

        /**
         * Returns whether or not there are more tokens. The
         * same as hasMoreTokens().
         *
         * @return boolean.
         */
        public boolean hasMoreElements() {
            return hasMoreTokens();
        }

        /**
         * Returns whether or not there are more tokens. The
         * same as hasMoreElements().
         *
         * @return boolean.
         */
        public boolean hasMoreTokens() {
            return currentPosition < maxPosition;
        }

        /**
         * Returns the next element in line. This is the same
         * as nextToken().
         *
         * @return Object the next element.
         */
        public Object nextElement() {
            return nextToken();
        }

        /**
         * Returns the next token in line. This is the same
         * as nextElement().
         *
         * @return Object the next element.
         */
        public String nextToken() {
            int index = string.indexOf(delimiter, currentPosition);
            String str = "";

            if (index < 0) {
                str = string.substring(currentPosition);
                currentPosition = maxPosition;
            } else {
                str = string.substring(currentPosition, index);
                currentPosition = index + delimiter.length();
            }

            return str;
        }
    }
}
