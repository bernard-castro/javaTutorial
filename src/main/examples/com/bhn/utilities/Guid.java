package com.bhn.utilities;

import java.io.Serializable;
import java.math.BigInteger;
import java.util.UUID;


/**
 * This class provides a globally unique identifier that can be used to reference anything without requiring
 * a centralized generator.  The GUID is "self hashing" making it very efficient as a key.
 *
 * This class was contributed by and with the permission of Crater Dog Technologies, LLC.  No
 * warranty, expressed or implied, is made with this software.  This software may be used and modified
 * without restriction.
 *
 */
public final class Guid implements Comparable<Guid>, Serializable {


    static private final long serialVersionUID = 1L;

    /**
     * The number of bytes in the byte array representation of a GUID.
     */
    static public final int GUID_SIZE = 16;

    /**
     * The number of characters in the base 32 string representation of a GUID.
     */
    static public final int GUID_STRING_SIZE = Base32Utils.numberOfCharactersNeeded(GUID_SIZE);

    private final int hash;
    private final String string;


    /**
     * This default constructor creates an instance of a GUID with a new random value.
     */
    public Guid() {
        byte[] bytes = RandomUtils.generateRandomBytes(GUID_SIZE);
        hash = ByteUtils.bytesToInt(bytes);
        string = Base32Utils.encode(bytes);
    }


    /**
     * This constructor creates an instance of a GUID with the specified value.
     *
     * @param bytes The initial value of the GUID as a byte array.
     */
    public Guid(byte[] bytes) {
        if (bytes.length != GUID_SIZE) {
            throw new IllegalArgumentException("A Guid is " + GUID_SIZE + " bytes");
        }
        hash = ByteUtils.bytesToInt(bytes);
        string = Base32Utils.encode(bytes);
    }


    /**
     * This constructor creates an instance of a GUID with the specified value.
     *
     * @param value The initial value of the GUID as a base 32 string.
     */
    public Guid(String value) {
        if (value.length() != GUID_STRING_SIZE) {
            throw new IllegalArgumentException(value);
        }
        string = value;
        try {
            byte[] bytes = Base32Utils.decode(value);
            hash = ByteUtils.bytesToInt(bytes);
        } catch (NumberFormatException ex) {
            throw new IllegalArgumentException(value, ex);
        }
    }


    /**
     * This constructor creates an instance of a GUID with the specified UUID value.
     *
     * @param uuid The initial value of the GUID as a UUID.
     */
    public Guid(UUID uuid) {
        long low = uuid.getLeastSignificantBits();
        long high = uuid.getMostSignificantBits();
        byte[] bytes = new byte[16];
        ByteUtils.longToBytes(low, bytes, 0);
        ByteUtils.longToBytes(high, bytes, 8);
        hash = ByteUtils.bytesToInt(bytes);
        string = Base32Utils.encode(bytes);
    }


    /**
     * This constructor creates an instance of a GUID with the specified BigInteger value.
     *
     * @param integer The initial value of the GUID as a BigInteger.
     */
    public Guid(BigInteger integer) {
        byte[] buffer = integer.toByteArray();
        if (buffer == null || buffer.length != GUID_SIZE + 1) {
            throw new IllegalArgumentException(integer.toString());
        }
        byte[] bytes = new byte[GUID_SIZE];
        System.arraycopy(buffer, 1, bytes, 0, GUID_SIZE);  // remove the leading sign padding byte
        hash = ByteUtils.bytesToInt(bytes);
        string = Base32Utils.encode(bytes);
    }


    /**
     * Construct a new Guid by applying exclusive or on this Guid and
     * the given Guid.
     * @param other
     * @return this XOR other
     */
    public Guid xor(Guid other) {
        byte[] bytes = Base32Utils.decode(string);
        byte[] otherbytes = Base32Utils.decode(other.string);
        byte[] newbytes = new byte[GUID_SIZE];
        for (int i = 0; i < GUID_SIZE; i+=8) {
            long lbytes = ByteUtils.bytesToLong(bytes, i);
            long lotherbytes = ByteUtils.bytesToLong(otherbytes, i);
            ByteUtils.longToBytes(lbytes ^ lotherbytes, newbytes, i);
        }
        return new Guid(newbytes);
    }


    /**
     * Returns this GUID in UUID format.
     * @return The UUID representation of this GUID.
     */
    public UUID toUUID() {
        byte[] bytes = Base32Utils.decode(string);
        long low = ByteUtils.bytesToLong(bytes, 0);
        long high = ByteUtils.bytesToLong(bytes, 8);
        UUID result = new UUID(high, low);
        return result;
    }


    /**
     * Returns a human readable version of this GUID.
     * @return A string containing a modified base 32 encoding of the bytes that make up this GUID.
     */
    @Override
    public String toString() {
        return string;
    }


    /**
     * Returns the byte array representation of this GUID.
     * @return The byte array of this GUID.
     */
    public byte[] toBytes() {
        return Base32Utils.decode(string);
    }


    /**
     * Returns a BigInteger representation of this GUID.
     * @return The BigInteger representation of this GUID.
     */
    public BigInteger toBigInteger() {
        byte[] bytes = new byte[GUID_SIZE + 1];
        bytes[0] = 1;  // force the value to be positive and then remove when converting back the other way
        System.arraycopy(this.toBytes(), 0, bytes, 1, GUID_SIZE);
        return ByteUtils.bytesToBigInteger(bytes);
    }


    /**
     * Returns an integer hash value of the bytes that make up this GUID.  Since the bytes are a
     * generated crypto-random sequence, the first four bytes make a perfect hash value.  No
     * additional processing is necessary.
     *
     * @return The integer hash value for the GUID.
     */
    @Override
    public int hashCode() {
        return hash;
    }


    /**
     * Returns true if this GUID is equal to the specified GUID and false otherwise.
     * Two GUIDs are equal if they have exactly the same bytes.
     *
     * @param object The GUID to be compared.
     * @return true if the GUIDs are equal and false otherwise.
     */
    @Override
    public boolean equals(Object object) {
        if (!(object instanceof Guid)) return false;
        Guid that = (Guid) object;
        if (this.hash != that.hash) return false;
        return this.string.equals(that.string);
    }


    /**
     * Returns an integer (signum) that tells whether this GUID is greater than (1), less
     * than (-1), or equal to (0) the specified GUID.
     *
     * @param GUID The GUID with which to be compared.
     * @return The resulting signum value.
     */
    public int compareTo(Guid GUID) {
        return Integer.signum(this.string.compareTo(GUID.string));
    }

}
