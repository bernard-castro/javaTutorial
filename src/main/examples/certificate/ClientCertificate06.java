package certificate;
public class ClientCertificate06 {
    static final String lookupTable = "0123456789ABCDFGHJKLMNPQRSTVWXYZ";
    static int numberOfBytesNeeded(int numberOfCharacters) {
        int _numberOfBytesNeeded = numberOfCharacters * 5 / 8;
        if (numberOfCharactersNeeded(_numberOfBytesNeeded) != numberOfCharacters) {
            throw new IllegalArgumentException(numberOfCharacters + " is not a valid length for a base 32 encoded string");
        }
        return _numberOfBytesNeeded;
    }
    static int numberOfCharactersNeeded(int numberOfBytes) {
        int bits = numberOfBytes * 8;
        return (bits / 5) + (bits % 5 == 0 ? 0 : 1);
    }
    static byte lookup(char character) {
        byte chunk = (byte) lookupTable.indexOf((int) character);
        if (chunk == -1) {
            throw new IllegalArgumentException(character + " is not a valid base 32 character");
        }
        return chunk;
    }
}
