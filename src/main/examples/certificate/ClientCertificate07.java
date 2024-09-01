package certificate;
public class ClientCertificate07 {

    public byte[] decode(String base32) {
        String string = base32.replaceAll("\\s", "");  // remove all white space
        int length = string.length();
        byte[] bytes;

        try {
            bytes = new byte[numberOfBytesNeeded(length)];
            for (int i = 0; i < length - 1; i++) {
                char character = string.charAt(i);
                byte chunk = lookup(character);
                decodeCharacter(chunk, i, bytes, 0);
            }
            if (length > 0) {
                char character = string.charAt(length - 1);
                byte chunk = lookup(character);
                decodeLastCharacter(chunk, length - 1, bytes, 0);
            }
        } catch (IllegalArgumentException e) {
            throw new NumberFormatException("The string is not a valid base 32 encoded string: \n" + base32);
        }

        return bytes;
    }
    int numberOfBytesNeeded(int numberOfCharacters) {
        return 0;
    }
    byte lookup(char character) {
        byte chunk = (byte) lookupTable.indexOf((int) character);
        return chunk;
    }
    void decodeCharacter(byte chunk, int characterIndex, byte[] bytes, int index) {}
    void decodeLastCharacter(byte chunk, int characterIndex, byte[] bytes, int index) {}
    final String lookupTable = "0123456789ABCDFGHJKLMNPQRSTVWXYZ";

}
