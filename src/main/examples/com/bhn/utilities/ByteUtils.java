package com.bhn.utilities;

import java.math.*;
import java.util.Arrays;


/**
 * This utility class contains static methods that allow byte arrays to converted to, and from,
 * java numeric types.
 *
 * This utility class was contributed by and with the permission of Crater Dog Technologies, LLC.  No
 * warranty, expressed or implied, is made with this software.  This software may be used and modified
 * without restriction.
 *
 */
public final class ByteUtils {

    // Boolean Conversions

    /**
     * This utility method encodes a boolean into a byte array (of one byte).
     *
     * @param b The boolean to be encoded.
     * @return A byte array containing the encoded boolean.
     */
    static public byte[] booleanToBytes(boolean b) {
        byte[] buffer = new byte[1];
        if (b) {
            buffer[0] = -1;
        } else {
            buffer[0] = 0;
        }
        return buffer;
    }


    /**
     * This utility method extracts an encoded boolean from a byte array.
     *
     * @param buffer The byte array containing the encoded boolean.
     * @return The extracted boolean value.
     */
    static public boolean bytesToBoolean(byte[] buffer) {
        if (buffer == null || buffer.length != 1) {
            throw new IllegalArgumentException("The buffer space is too small.");
        }
        return buffer[0] != 0;
    }


    // Short Conversions

    /**
     * This utility method encodes a short integer into a byte array (of two bytes).
     *
     * @param integer The short integer to be encoded.
     * @return A byte array containing the encoded integer.
     */
    static public byte[] shortToBytes(short integer) {
        byte[] buffer = new byte[2];
        shortToBytes(integer, buffer, 0);
        return buffer;
    }


    /**
     * This utility method encodes a short integer into an existing byte array.
     *
     * @param integer The short integer to be encoded.
     * @param buffer The existing byte array.
     * @return A byte array containing the encoded integer.
     */
    static public int shortToBytes(short integer, byte[] buffer) {
        return shortToBytes(integer, buffer, 0);
    }


    /**
     * This utility method encodes a short integer into an existing byte array at the specified index.
     *
     * @param integer The short integer to be encoded.
     * @param buffer The existing byte array.
     * @param index The index in the array where the first byte should go.
     * @return A byte array containing the encoded integer.
     */
    static public int shortToBytes(short integer, byte[] buffer, int index) {
        int length = 2;
        if (buffer == null || buffer.length - index < length) {
            throw new IllegalArgumentException("The buffer space is too small.");
        }
        for (int i = 0; i < length; i++) {
            buffer[index + length - i - 1] = (byte) (integer >> (i * 8));
        }
        return length;
    }


    /**
     * This utility method extracts an encoded short integer from a byte array.
     *
     * @param buffer The byte array containing the encoded short integer.
     * @return The extracted short integer value.
     */
    static public short bytesToShort(byte[] buffer) {
        return bytesToShort(buffer, 0);
    }


    /**
     * This utility method extracts an encoded short integer from a byte array starting at the specified index.
     *
     * @param buffer The byte array containing the encoded short integer.
     * @param index The index in the array from which the first byte should be extracted.
     * @return The extracted short integer value.
     */
    static public short bytesToShort(byte[] buffer, int index) {
        int length = 2;
        if (buffer == null || buffer.length - index < length) {
            throw new IllegalArgumentException("The buffer space is too small.");
        }
        short integer = 0;
        for (int i = 0; i < length; i++) {
            integer |= ((buffer[index + length - i - 1] & 0xff) << (i * 8));
        }
        return integer;
    }


    // Integer Conversions

    /**
     * This utility method encodes an integer into a byte array (of four bytes).
     *
     * @param integer The integer to be encoded.
     * @return A byte array containing the encoded integer.
     */
    static public byte[] intToBytes(int integer) {
        byte[] buffer = new byte[4];
        intToBytes(integer, buffer, 0);
        return buffer;
    }


    /**
     * This utility method encodes an integer into an existing byte array.
     *
     * @param integer The integer to be encoded.
     * @param buffer The existing byte array.
     * @return A byte array containing the encoded integer.
     */
    static public int intToBytes(int integer, byte[] buffer) {
        return intToBytes(integer, buffer, 0);
    }


    /**
     * This utility method encodes an integer into an existing byte array at the specified index.
     *
     * @param integer The integer to be encoded.
     * @param buffer The existing byte array.
     * @param index The index in the array where the first byte should go.
     * @return A byte array containing the encoded integer.
     */
    static public int intToBytes(int integer, byte[] buffer, int index) {
        int length = 4;
        if (buffer == null || buffer.length - index < length) {
            throw new IllegalArgumentException("The buffer space is too small.");
        }
        for (int i = 0; i < length; i++) {
            buffer[index + length - i - 1] = (byte) (integer >> (i * 8));
        }
        return length;
    }


    /**
     * This utility method extracts an encoded integer from a byte array.
     *
     * @param buffer The byte array containing the encoded integer.
     * @return The extracted integer value.
     */
    static public int bytesToInt(byte[] buffer) {
        return bytesToInt(buffer, 0);
    }


    /**
     * This utility method extracts an encoded integer from a byte array starting at the specified index.
     *
     * @param buffer The byte array containing the encoded integer.
     * @param index The index in the array from which the first byte should be extracted.
     * @return The extracted integer value.
     */
    static public int bytesToInt(byte[] buffer, int index) {
        int length = 4;
        if (buffer == null || buffer.length - index < length) {
            throw new IllegalArgumentException("The buffer space is too small.");
        }
        int integer = 0;
        for (int i = 0; i < length; i++) {
            integer |= ((buffer[index + length - i - 1] & 0xff) << (i * 8));
        }
        return integer;
    }


    // Long Integer Conversions

    /**
     * This utility method encodes a long integer into a byte array (of 8 bytes).
     *
     * @param integer The long integer to be encoded.
     * @return A byte array containing the encoded integer.
     */
    static public byte[] longToBytes(long integer) {
        byte[] buffer = new byte[8];
        longToBytes(integer, buffer, 0);
        return buffer;
    }


    /**
     * This utility method encodes a long integer into an existing byte array.
     *
     * @param integer The long integer to be encoded.
     * @param buffer The existing byte array.
     * @return A byte array containing the encoded integer.
     */
    static public int longToBytes(long integer, byte[] buffer) {
        return longToBytes(integer, buffer, 0);
    }


    /**
     * This utility method encodes a long integer into an existing byte array at the specified index.
     *
     * @param integer The long integer to be encoded.
     * @param buffer The existing byte array.
     * @param index The index in the array where the first byte should go.
     * @return A byte array containing the encoded integer.
     */
    static public int longToBytes(long integer, byte[] buffer, int index) {
        int length = 8;
        if (buffer == null || buffer.length - index < length) {
            throw new IllegalArgumentException("The buffer space is too small.");
        }
        for (int i = 0; i < length; i++) {
            buffer[index + length - i - 1] = (byte) (integer >> (i * 8));
        }
        return length;
    }


    /**
     * This utility method extracts an encoded long integer from a byte array.
     *
     * @param buffer The byte array containing the encoded long integer.
     * @return The extracted long integer value.
     */
    static public long bytesToLong(byte[] buffer) {
        return bytesToLong(buffer, 0);
    }


    /**
     * This utility method extracts an encoded long integer from a byte array starting at the specified index.
     *
     * @param buffer The byte array containing the encoded long integer.
     * @param index The index in the array from which the first byte should be extracted.
     * @return The extracted long integer value.
     */
    static public long bytesToLong(byte[] buffer, int index) {
        int length = 8;
        if (buffer == null || buffer.length - index < length) {
            throw new IllegalArgumentException("The buffer space is too small.");
        }
        long integer = 0;
        for (int i = 0; i < length; i++) {
            integer |= ((buffer[index + length - i - 1] & 0xffL) << (i * 8));
        }
        return integer;
    }


    // Big Integer Conversions

    /**
     * This utility method encodes a big integer into a byte array.
     *
     * @param integer The big integer to be encoded.
     * @return A byte array containing the encoded integer.
     */
    static public byte[] bigIntegerToBytes(BigInteger integer) {
        return integer.toByteArray();
    }


    /**
     * This utility method encodes a big integer into an existing byte array.
     *
     * @param integer The big integer to be encoded.
     * @param buffer The existing byte array.
     * @return A byte array containing the encoded integer.
     */
    static public int bigIntegerToBytes(BigInteger integer, byte[] buffer) {
        return bigIntegerToBytes(integer, buffer, 0);
    }


    /**
     * This utility method encodes a big integer into an existing byte array at the specified index.
     *
     * @param integer The big integer to be encoded.
     * @param buffer The existing byte array.
     * @param index The index in the array where the first byte should go.
     * @return A byte array containing the encoded integer.
     */
    static public int bigIntegerToBytes(BigInteger integer, byte[] buffer, int index) {
        byte[] bytes = integer.toByteArray();
        int length = bytes.length;
        if (buffer == null || buffer.length - index < length) {
            throw new IllegalArgumentException("The buffer space is too small.");
        }
        System.arraycopy(bytes, 0, buffer, index, length);
        return length;
    }


    /**
     * This utility method extracts an encoded big integer from a byte array.
     *
     * @param buffer The byte array containing the encoded big integer.
     * @return The extracted big integer value.
     */
    static public BigInteger bytesToBigInteger(byte[] buffer) {
        return new BigInteger(buffer);
    }


    /**
     * This utility method extracts an encoded big integer from a byte array starting at the specified index.
     *
     * @param buffer The byte array containing the encoded big integer.
     * @param index The index in the array from which the first byte should be extracted.
     * @param length The number of bytes used to encode the big integer.
     * @return The extracted big integer value.
     */
    static public BigInteger bytesToBigInteger(byte[] buffer, int index, int length) {
        if (buffer == null || buffer.length - index < length) {
            throw new IllegalArgumentException("The buffer space is too small.");
        }
        byte[] bytes = new byte[length];
        System.arraycopy(buffer, index, bytes, 0, length);
        return new BigInteger(bytes);
    }


    // Double Precision Floating Point Conversions

    /**
     * This utility method encodes a double into a byte array.
     *
     * @param real The double to be encoded.
     * @return A byte array containing the encoded double.
     */
    static public byte[] doubleToBytes(double real) {
        byte[] buffer = new byte[8];
        doubleToBytes(real, buffer, 0);
        return buffer;
    }


    /**
     * This utility method encodes a double into an existing byte array.
     *
     * @param real The double to be encoded.
     * @param buffer The existing byte array.
     * @return A byte array containing the encoded double.
     */
    static public int doubleToBytes(double real, byte[] buffer) {
        return doubleToBytes(real, buffer, 0);
    }


    /**
     * This utility method encodes a double into an existing byte array at the specified index.
     *
     * @param real The double to be encoded.
     * @param buffer The existing byte array.
     * @param index The index in the array where the first byte should go.
     * @return A byte array containing the encoded double.
     */
    static public int doubleToBytes(double real, byte[] buffer, int index) {
        long bits = Double.doubleToRawLongBits(real);
        int length = longToBytes(bits, buffer, index);
        return length;
    }


    /**
     * This utility method extracts an encoded double from a byte array.
     *
     * @param buffer The byte array containing the encoded double.
     * @return The extracted double value.
     */
    static public double bytesToDouble(byte[] buffer) {
        return bytesToDouble(buffer, 0);
    }


    /**
     * This utility method extracts an encoded double from a byte array starting at the specified index.
     *
     * @param buffer The byte array containing the encoded double.
     * @param index The index in the array from which the first byte should be extracted.
     * @return The extracted double value.
     */
    static public double bytesToDouble(byte[] buffer, int index) {
        double real;
        long bits = bytesToLong(buffer, index);
        real = Double.longBitsToDouble(bits);
        return real;
    }


    // Big Decimal Conversions

    /**
     * This utility method encodes a big decimal into a byte array.
     *
     * @param real The big decimal to be encoded.
     * @return A byte array containing the encoded decimal.
     */
    static public byte[] bigDecimalToBytes(BigDecimal real) {
        String string = real.toString();
        return stringToBytes(string);
    }


    /**
     * This utility method encodes a big decimal into an existing byte array.
     *
     * @param real The big decimal to be encoded.
     * @param buffer The existing byte array.
     * @return A byte array containing the encoded decimal.
     */
    static public int bigDecimalToBytes(BigDecimal real, byte[] buffer) {
        return bigDecimalToBytes(real, buffer, 0);
    }


    /**
     * This utility method encodes a big decimal into an existing byte array at the specified index.
     *
     * @param real The big decimal to be encoded.
     * @param buffer The existing byte array.
     * @param index The index in the array where the first byte should go.
     * @return A byte array containing the encoded decimal.
     */
    static public int bigDecimalToBytes(BigDecimal real, byte[] buffer, int index) {
        String string = real.toString();
        int length = stringToBytes(string, buffer, index);
        return length;
    }


    /**
     * This utility method extracts an encoded big decimal from a byte array.
     *
     * @param buffer The byte array containing the encoded big decimal.
     * @return The extracted big decimal value.
     */
    static public BigDecimal bytesToBigDecimal(byte[] buffer) {
        String string = bytesToString(buffer);
        return new BigDecimal(string);
    }


    /**
     * This utility method extracts an encoded big decimal from a byte array starting at the specified index.
     *
     * @param buffer The byte array containing the encoded big decimal.
     * @param index The index in the array from which the first byte should be extracted.
     * @param length The number of bytes used to encode the decimal.
     * @return The extracted big decimal value.
     */
    static public BigDecimal bytesToBigDecimal(byte[] buffer, int index, int length) {
        if (buffer == null || buffer.length - index < length) {
            throw new IllegalArgumentException("The buffer space is too small.");
        }
        String string = bytesToString(buffer, index, length);
        return new BigDecimal(string);
    }


    // String Conversions

    /**
     * This utility method encodes a string into a byte array.
     *
     * @param string The string to be encoded.
     * @return A byte array containing the encoded string.
     */
    static public byte[] stringToBytes(String string) {
        return string.getBytes();
    }


    /**
     * This utility method encodes a string into an existing byte array.
     *
     * @param string The string to be encoded.
     * @param buffer The existing byte array.
     * @return A byte array containing the encoded string.
     */
    static public int stringToBytes(String string, byte[] buffer) {
        return stringToBytes(string, buffer, 0);
    }


    /**
     * This utility method encodes a string into an existing byte array at the specified index.
     *
     * @param string The string to be encoded.
     * @param buffer The existing byte array.
     * @param index The index in the array where the first byte should go.
     * @return A byte array containing the encoded string.
     */
    static public int stringToBytes(String string, byte[] buffer, int index) {
        byte[] bytes = string.getBytes();
        int length = bytes.length;
        if (buffer == null || buffer.length - index < length) {
            throw new IllegalArgumentException("The buffer space is too small.");
        }
        System.arraycopy(bytes, 0, buffer, index, length);
        return length;
    }


    /**
     * This utility method extracts an encoded string from a byte array.
     *
     * @param buffer The byte array containing the encoded string.
     * @return The extracted string value.
     */
    static public String bytesToString(byte[] buffer) {
        return bytesToString(buffer, 0, buffer.length);
    }


    /**
     * This utility method extracts an encoded string from a byte array starting at the specified index.
     *
     * @param buffer The byte array containing the encoded string.
     * @param index The index in the array from which the first byte should be extracted.
     * @param length The number of bytes used to encode the string.
     * @return The extracted string value.
     */
    static public String bytesToString(byte[] buffer, int index, int length) {
        return new String(buffer, index, length);
    }


    // Miscellaneous

    /**
     * This utility method converts a byte value to an unsigned integer value.  This removes any
     * sign extension that would occur in a cast.
     *
     * @param b The byte to be converted.
     * @return The unsigned version of the byte as an integer.
     */
    static public int byteToUnsigned(byte b) {
        int unsigned = b & 0xff;
        return unsigned;
    }


    /**
     * This utility method calculates the hash value of a byte array.
     *
     * @param buffer The byte array to be hashed.
     * @return The integer hash value of the byte array.
     */
    static public int bytesToHash(byte[] buffer) {
        int hash = Arrays.hashCode(buffer);
        return hash;
    }


    private ByteUtils() {
        throw new RuntimeException("The ByteUtils class contains only static methods, the default constructor should never be called.");
    }

}
