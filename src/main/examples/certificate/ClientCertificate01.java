package certificate;

import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.FileOutputStream;
import java.io.IOException;
import java.security.KeyStore;
import java.security.SecureRandom;

import com.bhn.general.util.Base32Utils;

public class ClientCertificate01 {

    public static void main(String[] args) throws IOException {
        byte[] bytes = generateRandomBytes(5);  // corresponds to 8 characters
        for (int i =0 ; i < bytes.length; i++) {
            System.out.print(", " + bytes[i]);
        }
        String password = encode(bytes);
System.out.println("password: " + password);
//        File pwFile = new File(".", "client.pw");
//        new FileWriter(pwFile).append(password).close();
//        System.out.println("Certificate Password: " + password + " stored in " + pwFile);

        String certificateDetailsPrivateKey = "6210Z3H2041L10HG9030KAM6923GF3810W0T10HG742843SN6210YC9HH82PW1H95A34J1QQ1M0HF0D0\n"
                + "H82NY1420NDL10H5AWR841AL0R5KN1K8HVVHT08C180H58420LX310H4YRR2H1HA5A34J1QQ1M0HR083\n"
                + "60D0850ZSPC52SZ3XBR3DQR3GMSABL6VP2AS3RH2082001420L4357L13PLA6AY883BVMYRS14DV5974\n"
                + "B89F9G69AAKQ6VCATPAYX4ZJ2TZARW7RA9HGGH5A2P9KFW675268BSWB7QFPWVRPDLAMAHB5ZK82071F\n"
                + "ZWZHB4267KVBYQNH3RVP51G61KLMSW4XGTZXNLVYMQ3LS3YJ8FTLJRDATMA82KA729V72QMN2VP23V6S\n"
                + "6VF9ANPT45B7C37DV0M9B5FDBCB8JXKP1JVR9YQ1JXJCKWM6SN0PC7K5WWP17R90HTBN5M6A2LA2KNLB\n"
                + "QN7G9B74985X0PSH910Q07RR23RXRDTBVZBNS9XWH6XGXZP562BN8C68KCGGQGC3ZRMMHB2XB8DG6Q92\n"
                + "QS3D531KMY172YKMCSJNVA9AKSBJRJ7LLDZ5VC4SSXT43TAT18GQ2725KVLABDMCH4Z7TSY7PGJ1BSRY\n"
                + "J1XMP2PV5DJ6X1AM12K5SLR2Y1H2RVCXS5W9DLR1VN0RTT3722ML38JK00WJXJGM2YDXX4D7F6HHV1NQ\n"
                + "J525RBKF79KLKDH3WHN23ND1TD7FHJ8RASRL7AHRXGW47PQTZTC9S27JHP3D1T7NT986N851KQX2FA52\n"
                + "HWXY4ZZ4GBY9FSJDG4A0908S70WPFAJPLVTGG0JFBKTANC5C2HG83768AKXXYR15H9ZJ6JGW73BVKPDT\n"
                + "VS7WS4H6SSMLQ370MPKFZ4GR41FNGCLV6X63NPH0B3SP6ADJ87LD0K0SDHX5M9TJ1MVMGWJFZ9FQX2TA\n"
                + "YGQ0BW95MTA927D72Z9JXJXDT4W9XYBXPLV226MGVXP6FLKSQ8T5Y2NP8YR4KN5H3PYZN3GHN388QABG\n"
                + "Q7A2C0F97PJW1LZLWALF7P1NA95NZKG2J6X93L0KPS53F736MXQJMJAGXKL1360XDQCH096R3PG8V32M\n"
                + "K6KV933GCA0QW9MRQ7TPBZYGSNHZVD2SZ0XG82B8D8J1Y1HBFMTDWBFT6TF7VCN2RQNKQQL6C45HQ920\n"
                + "KGXV0PWW2HHSYT5C7WCFP9RC31WF6N9T6SDDYGGG03XYXKVHP3JN9JBP1VVA0Q423JVGSKH1AAVYK1CV\n"
                + "BRR4Z9Q661P97SZ9STXQ8JFD4YQCBSC6GW86CH4SZ4DXPZ6876CH0B260JVC066YGY931P9SHXV7LZ3B\n"
                + "RMF7WYDWYWX0TZJF80TT3T7GY8YKSC4FXSJG4L4HRHPZYJJ4ZM71NKNNBJPZHFJ7W2AJMW8RLGXJBLVL\n"
                + "JF5BJWYY5L6934JVH49JQS3PJ8NM7BPD24RQ7KTQS984D737DBLJJPCW6AHPH9HVZY12RF0MMAR5CWAW\n"
                + "PGZLTY0TY5A9GMN6XJDN0KZ8NL1XFC694F9R7XZMYFF9L6WAKHMWKLY0B3DGP9QZ9Q242QPR0KGABA5P\n"
                + "CWTSMFYX1KNN0RWR394XTY872D6WN78ZZRH3TM73XAG24CWDWAATMRC1VF3X2BDRWGTV2R0KRK6495SM\n"
                + "6S68FVNSGM203VV230BASFA72W2PGA72XCWN1NF5W7G9V6WBGHMK3L16CJG0WMY46R8YBAP1SCFLT0ZY\n"
                + "8283CGLNC2FD3D5N8T40M6VTYVS9GVT1NNW0DAW1808T93LF4LQAZPTNZM2D704390T061CY06THPAHP\n"
                + "Z5Q484PV025LWCX14JGADF3H189FBP1HZ7F2K6LMNHYTT04Z27C58Z3RSMC99AM4Y4336WWT15TMR7Q5\n"
                + "GRPT2JNB4V7KNXD7RWYXCZ7HG2B63WSPLXN5MKTJLTA5W52H91BAAB13CLLYVW6K98TVJRAMHYXXFTW4\n"
                + "ZS7MAKPHQJQM5PLPWXJ47M3G2SYVQAHJGS6R4KWFPL4N4PAMFDGG6MYF69NHHF7QFTARTYSDR3NH5D84\n"
                + "NND3D4BCR6200ZPHM5VPP7Z65ZAN9H574X7BN4DVHWS41QCG2QHR06AWKA80X6JGRHK3FBSS7Q2TS8S1\n"
                + "GB0X4AAKC0RMCC110R4KN1K8HVVHT0892HRJ87HK01J00T00DR06603C01MH0S80DR078C110R4KN1K8\n"
                + "HVVHT0892MRJ810KAJMPTS9064SLFCSM70R30CSK68VL6C4216XHC29AHS48DXRD043HD84216P310H9\n"
                + "N010201HH84T21H95A34J1QQ1M0HF09H5030MAM6923GF3811H0HCC0T0HA03C4MZ9QCG6K511JHF757\n"
                + "XCN5TB4BSQKH40H4020842B8GMDB7FTZAHTNVASXM0G7S29LL2Y899C882ZVYPK23S87SJR51K12R8DD\n"
                + "YCAXP8S2625RJ8D52R9GWADAWJ409RY2GXB02NBCYRHC6B0WMYAV2LMBM5DL1VL431MYRJN5HRVL72Q6\n"
                + "XKJFSJS0AF5C7S27RZKR6YXZWH7X762YCNAY44Y40YXNBT8Y462T9FM5Y7PLRRFHM6QB50YQ055DTZZJ\n"
                + "Z4RJJTV3HXQMF5NWR7AL131367CLJ54CM0FP08LHGCTTM7S3BDTWRTKJ4DLJDY5TF04SCVPC6WK1JFA8\n"
                + "4TW33Y8KG6C0RV47HKK2B78PVF3YXBZNQ6LNR8LXXNCTLH5CTVY5DA13MK3D2T6BQ1NQX5NGV3Y9ZP72\n"
                + "BFBNHN3XCHKFY1D5GHVXSZ4WQ19LBYPMGM79KT6AW6SKB9M7ZG56XW23P0C67ZJVDQPVB4C4W2WFQB40\n"
                + "7TL4JQ01039MX0A6V680X4ZK4P3N1WQD1RB36K8T2L8NRJDYMS9HNY0TQTWVXZGS02ZCRKPS40288M1Y\n"
                + "5WNMSN7H9TNZJK7B519KYTPMDLK407G2V58R3G5L6D0KDAL6FDA1W7RA149HP5DJ5DZPBY5D7N99W7GP\n"
                + "Y8VN74TV74K2R93BLZKPTRP0BPXAT0QPWKC9QY7M1L265Z2LM2HDANZ0FZNP0GSK6NBDBXNR90TWJ9YT\n"
                + "AMGPNC33R16L1T14NJ6D8ZHLXCMGK3B702JF2P8Q6VYWX6L5JAPNB3V4L98TBNG6NCS795N13HJK7Y39\n"
                + "MJKCR0MVV06315LHJ0WLZM360YB5PT8HHDKQ855SQDZGPLGT7PLV9D7BNY02FC5L44D8MTTMADP91G80\n"
                + "SXXZ1G5ZMMF9QB52GM9LJXWC7GYD4M2R43R9YFCM8D02Q8P5K9B1DJ4LNYNM1H41A5F556NQW5N7AJMS\n"
                + "Y5Q53SDS28HW9PZ3RZ8WGR28K9LSQG25MRBDJD86RWV58Z3PM90W6YR99TY7QRZNK09ND6BZ1BGZNH3Q\n"
                + "M42V7VTZPZ8PJ51FNH2WRDKG9BR40KF2YT3Y2Z5CQKYSSMGWKB2QCY0HGC4FM3C1NWL467NWLMGGYG72\n"
                + "LPQT38JVN1L2SSPWVMPHGK7LCDDCGXXBK8FK0ZVMN9FRMGZ2J907AQGXWAAXKNCBQ98JM5SNS3H8WY9B\n"
                + "M61KNGTKKFYY18FP5W49KZH7NDRDSDQSY6D6WDYJF4MKK8HSV2LS03CY9SN8SJ9QAJZ3BZK2BPCTKX4Z\n"
                + "RV68KGGSAZ2R0TM39SF86F8KWBYSZ3FLW5CKVF8Q0G44FT7R9WSX4W24ZXPA5H4V0DXAKAKYNNK6P6BC\n"
                + "YG331Y4P9J4JH6WPN58TKQPC36JLRZ08BM90GPR2VTWVYRDT0RB8G6A4V4D89YFJSZHK3VPJBTN0Q36X\n"
                + "NLL1Q4G8MLPKMS02123S55V8FG2WT532FM291BL3ZQ5LY6WFHPJH6HM8TBWFWXXVDJVTWK0DG60TZP9B\n"
                + "GHR3559QY6RPNL1Q0B2C9VVYWRHNWN7ZVZ95SZVJGP0804GPRJWZJRBW4TPZHVXJRPZV1A89KL157CK1\n"
                + "5NBWXX2454CHQT0065ZFZL154QHBQYA7M0TDPJGR6G61F90N6FLH9HMG70Q1PL41VMZHM6Y6W7BQBYNW\n"
                + "J1CKKAMDBVYQRNQB5HYFYS0JQ1K75SA8Q26AJ8XY2CAL3F867G4NY95A39J1C6HHJRQ07YYY77YTG9V6\n"
                + "N5CJ8NRFWHDBKX28HZ7MKFKS96YKPLLF4DBLKAZQNK5CXSZTV4AKZM3H7LCP737AKNMWG1VLL8SGG84X\n"
                + "3VSVAC3GK0V5T8W6L0PKSDYGWASLW4W3K8NN29YTZLT33W0H06AWMS6B3498TSSA8VM0XS7C4GX81SPD\n"
                + "RLWS72MMS6MJ318N2F1F5MWPKBZV9PV64DRP9BGW3T43M9DMKAWZCCT79RBMXLKRH1AF6LRYG902AFAJ\n"
                + "31X14B00DYV1B27B03GNMW654N3FP8T1PZBV0X3AHJ8STX5N7JR9BJNXLV2W97W6CPC93YF2AP3MSX24\n"
                + "MH9BXAWTS4D1R9VN2NJHRDV45S4D0310WQVSSV61Y13LAXD8J6ARMYP3PAPVD5WA3WV8P7BR2LMQB4KP\n"
                + "7FR0WS9L7QDNB991XSV8AZHW0MZ1BJDCCYPJ8QXYSWGPT44J4LG8V0MS19Y6X8BPVAH6W7RFH5DNG6KT\n"
                + "GMC993296HLWZMB4RJJ46BCRFGHGQZ9PS1HGR0RPPAC1MNGSN452PK24NHH9RWN7Y9KV3QP5G2D8NJP9\n"
                + "CDYK2SPR4X1D5AAGHSNQXC87MLJ9BQPGQJW4CV60P862FLJXF9G1WPPRJFFG281K18325MAMZS3NTA3D\n"
                + "RK2LXJVKBWFYXHFDLRRV5BPLDH7WAXHZMCA762G370S2ASW89GRF4VT3NASW01MLCGRQ1RLQ7A38VG1A\n"
                + "677WYF03SL5SZKB7ZS2WXCXCD1JMKNHQ0LGP2XBC4JP18S3L68DJLWM7SP8CMZ5WZGSJ146J4C7V6M4F\n"
                + "2QV61VH2Q5F2B869KLHR0YYL3Q8K70Q3FTTQNWK9B9N15B43K5X3X9XKMWD1JST6BYCCNCRCWNNL927H\n"
                + "JYX6JWGQY9SPGY05G5KW7TG6RANMD12Y8WGWLGY64RQ4XBSMM1TQPWVG9840VQANM0305JFDHXGGQHW5\n"
                + "4LY7HPJ0ZW2YTGGM8DK4RKDYCX3YR5CQP9JZGQKYVM4VRVPAXX5PW616C180ZJCHYAV9220LQLJADGL4\n"
                + "W0WAXZJL83BC6BBNDV9R1417HQJRYJP7H2837C0ZXAX0DGXGQBAWLQMFYDVQJZLG3H9F25SS09KL2103\n"
                + "QVFWM57NHWMNMRSM6T408SNVSYXFB1ZKXCC5X5GB5CGARFVC384H3P71L3SWK79YSTP9S5DZGWAD9AQS\n"
                + "8CQKXXF7X8RCWYRTAKBSJ3Y0LJMSF0F9PCNXMCWNMWGWQ4BCJXWDNNN8PLZC94G1MT2RD33WL12ZKHVF\n"
                + "8DMQJS87Z2R354JH2MK0NVXJQT87CLRRMXXVL9YDT4VXAWRXCT74T564KDYW2X9N4YB4CSL10R59HBYJ\n"
                + "1Q9BCYVM47W9ZMFARN02JTH188RXG3CLFWLWQ6JA7YWJ577TVABH8XXM4H3HKFZZ3XW7CDY6LJJAHTWL\n"
                + "32264TPAX2KKKXB68GH6F71N870391DXPCSDLHK8ABWCV16F04LABA9S2NTVWMX19VM18N748FR7BDA5\n"
                + "JJGDXQVXH9SRY0Q92NGYLY1ALNC546DHBZRN51JBYY49MVBBZFPTXZ07ZCB4DNM1CXXQ08S3F250JAS5\n"
                + "W4DQQ9F862GQDJTWVCYD821FWA1PJ28W22PV8A4BH4FSD8GQT6DBMGS99YJVTY53WDZY7C95G0ADN8XP\n"
                + "4LFRR5DT0MV56WMYS192CK7XQQF2Z52HGB1WDM6MDK0NWCPWGFMZGBCC7JVL49ZKQCWTJJCGRCYQ9X9C\n"
                + "WY9ARWBACSM7WFQ0T9HYD353HT9WJLW763P493NC8N2QMK8ZV3ZLQH1ARA0ZDXSZG7SP0LNQHRMY563F\n"
                + "RWVJ1FH1DWFJQSKTMCBDGC9KW1NY68B59L0K9ZVKNQMTL05RNPDMVSZC47KM83TDMYFALJXB7SDT39ZL\n"
                + "PHVYMRYN3CV41V9XCRDC1LC7JAJX9DN5N21F1LP7GSB6X7D60PF95YXNV7L23B4X6WF7MYP5T4LHXNRM\n"
                + "VG1N640Y2JV93ADKHT6P5MV1W7JJMS18KVPRLRG2H11ZP23G91KZSKS75T71AP8QMNW3Y3Q7R9PN2NB0\n"
                + "MP77TNBT5QNKJDT583N1P67PP9127Y37TS16AC1X60HL02860MNHW0R2382H010M1AP1QDZSZGBSD48Z\n"
                + "JBA8QQNPCHFPCXP80HA7F1A4DXK2FSW9J6YFGJF7009BQ10HCLKH40H400";
        KeyStore keyStore = decodeKeyStore(certificateDetailsPrivateKey, password.toCharArray());
        File keyStoreFile = new File(".", "client.p12");
        saveKeyStore(keyStoreFile, keyStore, password.toCharArray());
    }

    static private SecureRandom generator = new SecureRandom();

    /**
     * This utility method returns a byte array of the specified size containing randomly generated bytes.
     *
     * @param numberOfBytes The number of bytes in the desired byte array.
     * @return The byte array containing random bytes.
     */
    static public byte[] generateRandomBytes(int numberOfBytes) {
        byte[] result = new byte[numberOfBytes];
        generator.nextBytes(result);
        return result;
    }

    /**
     * This utility method takes a byte array and returns the corresponding base32 encoding of the bytes.
     * If the resulting string is longer than 80 characters it is split into multiple lines of no more
     * than 80 characters each.
     *
     * @param bytes The byte array to be encoded.
     * @return The base 32 encoding of the specified byte array.
     */
    static public String encode(byte[] bytes) {
        return encode(bytes, "");
    }


    /**
     * This utility method takes a byte array and returns the corresponding base32 encoding of the bytes
     * padded at the beginning of each line by the specified amount of padding.
     *
     * @param bytes The byte array to be encoded.
     * @param pad The amount of padding to be prepended to each line of output.
     * @return The base 32 encoding of the specified byte array.
     */
    static public String encode(byte[] bytes, String pad) {
        StringBuffer result = new StringBuffer();
        int length = bytes.length;
        if (length == 0) return "";  // empty byte array
        encodeBytes(bytes[0], bytes[0], 0, result);
        for (int i = 1; i < length; i++) {
            if (i % 50 == 0) {  // format to padded 80 character blocks
                result.append("\n");
                result.append(pad);
            }
            encodeBytes(bytes[i - 1], bytes[i], i, result);
        }
        encodeLastByte(bytes[length - 1], length - 1, result);
        return result.toString();
    }

    // offset:    0        1        2        3        4        0
    // byte:  00000111|11222223|33334444|45555566|66677777|...
    // mask:   F8  07  C0 3E  01 F0  0F 80  7C 03  E0  1F   F8  07
    static private void encodeBytes(byte previous, byte current, int byteIndex, StringBuffer output) {
        int chunk;
        int offset = byteIndex % 5;
        switch (offset) {
            case 0:
                chunk = ((current & 0xF8) >>> 3);
                output.append(lookupTable.charAt(chunk));
                break;
            case 1:
                chunk = (((previous & 0x07) << 2) | ((current & 0xC0) >>> 6));
                output.append(lookupTable.charAt(chunk));
                chunk = ((current & 0x3E) >>> 1);
                output.append(lookupTable.charAt(chunk));
                break;
            case 2:
                chunk = (((previous & 0x01) << 4) | ((current & 0xF0) >>> 4));
                output.append(lookupTable.charAt(chunk));
                break;
            case 3:
                chunk = (((previous & 0x0F) << 1) | ((current & 0x80) >>> 7));
                output.append(lookupTable.charAt(chunk));
                chunk = ((current & 0x7C) >>> 2);
                output.append(lookupTable.charAt(chunk));
                break;
            case 4:
                chunk = (((previous & 0x03) << 3) | ((current & 0xE0) >>> 5));
                output.append(lookupTable.charAt(chunk));
                chunk = (current & 0x1F);
                output.append(lookupTable.charAt(chunk));
                break;
        }
    }


    // same as normal, but pad with 0's in "next" byte
    // case:      0        1        2        3        4
    // byte:  xxxxx111|00xxxxx3|00004444|0xxxxx66|00077777|...
    // mask:   F8  07  C0 3E  01 F0  0F 80  7C 03  E0  1F
    static private void encodeLastByte(byte last, int byteIndex, StringBuffer output) {
        int chunk;
        int offset = byteIndex % 5;
        switch (offset) {
            case 0:
                chunk = ((last & 0x07) << 2);
                output.append(lookupTable.charAt(chunk));
                break;
            case 1:
                chunk = ((last & 0x01) << 4);
                output.append(lookupTable.charAt(chunk));
                break;
            case 2:
                chunk = ((last & 0x0F) << 1);
                output.append(lookupTable.charAt(chunk));
                break;
            case 3:
                chunk = ((last & 0x03) << 3);
                output.append(lookupTable.charAt(chunk));
                break;
            case 4:
                break;
        }
    }

    // eliminate 4 vowels ("E", "I", "O", "U") to reduce confusion with
    // 0 and O, 1 and I; and reduce the likelihood of *actual*
    // (potentially offensive) words from being generated
    static final String lookupTable = "0123456789ABCDFGHJKLMNPQRSTVWXYZ";

    static public KeyStore decodeKeyStore(String string, char[] password) {
        try {
            byte[] bytes = decode(string);
System.out.println(bytes);
System.out.println(new String(bytes));
            ByteArrayInputStream in = new ByteArrayInputStream(bytes);
            KeyStore keyStore = KeyStore.getInstance("PKCS12");
            keyStore.load(in, password);
            in.close();
            return keyStore;
        } catch (Exception e) {
            throw new RuntimeException("Unable to decode the PKCS12 keystore.", e);
        }
    }

    /**
     * This utility method takes a base 32 string and returns its corresponding byte array.  The
     * specified string may have spaces and newline characters which are ignored.
     *
     * @param base32 The base 32 string representing the encoded bytes.
     * @return The decoded byte array.
     */
    static public byte[] decode(String base32) {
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

    /**
     * This utility method takes a number of characters and returns the number
     * of bytes needed to decode the characters.
     * 
     * Only certain numbers of characters can represent a base32 encoding
     * because of "carry" bits resulting from using 5 bits (out of 8) to represent
     * a character. This implies that 1, 3, 6, etc are invalid arguments.

     * @param numberOfCharacters the number of characters to be decoded
     * @return the number of bytes needed to decode the given numberOfCharacters
     * @throws IllegalArgumentException if numberOfCharacters is not valid
     * @see Base32Utils#numberOfCharactersNeeded(int bytes)
     */
    static int numberOfBytesNeeded(int numberOfCharacters) {
        int _numberOfBytesNeeded = numberOfCharacters * 5 / 8;
        if (numberOfCharactersNeeded(_numberOfBytesNeeded) != numberOfCharacters) {
            throw new IllegalArgumentException(numberOfCharacters + " is not a valid length for a base 32 encoded string");
        }
        return _numberOfBytesNeeded;
    }

    /**
     * This utility method takes a number of bytes and returns the number
     * of characters needed to encode the bytes.
     * 
     * Only certain numbers of characters can represent a base32 encoding
     * because of "carry" bits resulting from using 5 bits (out of 8) to represent
     * a character.

     * @param numberOfBytes the number of characters to be encoded 
     * @return the number of characters needed to encode the given numberOfBytes
     * @see Base32Utils#numberOfBytesNeeded(int numberOfCharacters)
     */
    static int numberOfCharactersNeeded(int numberOfBytes) {
        int bits = numberOfBytes * 8;
        return (bits / 5) + (bits % 5 == 0 ? 0 : 1);
    }

    /**
     * This utility method takes a character and returns the byte value for 
     * the chunk of bits that the character is representing.
     * 
     * @param character
     * @return the index of the character in the lookup table
     * @throws IllegalArgumentException if the characters does not have a valid representation
     */
    static byte lookup(char character) {
        byte chunk = (byte) lookupTable.indexOf((int) character);
        if (chunk == -1) {
            throw new IllegalArgumentException(character + " is not a valid base 32 character");
        }
        return chunk;
    }

    // offset:    0        1        2        3        4        0
    // byte:  00000111|11222223|33334444|45555566|66677777|...
    // mask:   F8  07  C0 3E  01 F0  0F 80  7C 03  E0  1F   F8  07
    static private void decodeCharacter(byte chunk, int characterIndex, byte[] bytes, int index) {
        int byteIndex = index + (characterIndex * 5) / 8;
        int offset = characterIndex % 8;
        switch (offset) {
            case 0:
                bytes[byteIndex] |= chunk << 3;
                break;
            case 1:
                bytes[byteIndex] |= chunk >>> 2;
                bytes[byteIndex + 1] |= chunk << 6;
                break;
            case 2:
                bytes[byteIndex] |= chunk << 1;
                break;
            case 3:
                bytes[byteIndex] |= chunk >>> 4;
                bytes[byteIndex + 1] |= chunk << 4;
                break;
            case 4:
                bytes[byteIndex] |= chunk >>> 1;
                bytes[byteIndex + 1] |= chunk << 7;
                break;
            case 5:
                bytes[byteIndex] |= chunk << 2;
                break;
            case 6:
                bytes[byteIndex] |= chunk >>> 3;
                bytes[byteIndex + 1] |= chunk << 5;
                break;
            case 7:
                bytes[byteIndex] |= chunk;
                break;
        }
    }

    // same as normal, but pad with 0's in "next" byte
    // case:      0        1        2        3        4
    // byte:  xxxxx111|00xxxxx3|00004444|0xxxxx66|00077777|...
    // mask:   F8  07  C0 3E  01 F0  0F 80  7C 03  E0  1F
    static private void decodeLastCharacter(byte chunk, int characterIndex, byte[] bytes, int index) {
        int byteIndex = index + (characterIndex * 5) / 8;
        int offset = characterIndex % 8;
        switch (offset) {
            case 1:
                bytes[byteIndex] |= chunk >>> 2;
                break;
            case 3:
                bytes[byteIndex] |= chunk >>> 4;
                break;
            case 4:
                bytes[byteIndex] |= chunk >>> 1;
                break;
            case 6:
                bytes[byteIndex] |= chunk >>> 3;
                break;
            case 7:
                bytes[byteIndex] |= chunk;
                break;
        }
    }

    static public void saveKeyStore(File pkcs12File, KeyStore keyStore, char[] password) {
        try {
            keyStore.store(new FileOutputStream(pkcs12File), password);
        } catch (Exception e) {
            throw new RuntimeException("Unable to save the keystore: " + e.getMessage());
        }
    }

}
