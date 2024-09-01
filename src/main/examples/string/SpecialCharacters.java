package string;

public class SpecialCharacters {

    public static void main(String[] args) {
        char[] charArr = new char[9];
        charArr[0] = '®';
        charArr[1] = '™';
        charArr[2] = '«';
        charArr[3] = '’';
        charArr[4] = '“';
        charArr[5] = '”';
        charArr[6] = '—';
        charArr[7] = '…';
        charArr[8] = '•';
        for (char c : charArr) {
            System.out.println("" + c + ": " + (int) c);
        }

        for (int i = 8000; i < 9000; i++) {
            System.out.println("" + (char) i + ": " + i);
        }
        //…: 8230
        //•: 8226
        //“: 8220
        //”: 8221
        //‘: 8216
        //’: 8217
        //—: 8212

    }
}
