package com.bhn.security;

public class JavaEncryptorDecryptor {
    static EncryptedPropertyConfigurer configurer = new EncryptedPropertyConfigurer();
    
    public static void main(String[] args) {

        /*
         * DECRYPT
         */

        // Primary DB
        //QA
        //String encryptedString = "{AES-128}tZmUQXJ+fnaj6xhzTgbFin8QnsCnJn5SH4C7jDrGaGirqsv/DBwyPJh7dJkrbpLXtVBZkLajnxwTxqa4AGvVz/M3omb3wYTlsW75q6mBywz4B8cj9jldTNtbsIbiaewKUN0aMAPlzWiFgyf3C17S1SB8MA1ZsJOyMhnrboP/kZk0xH6pN4YYfpQ9ef6APjs5wC8t1hJ9aTj9zr31UArUHzChHHb36ga2hyd8Xw86nfo70aLoZ8rU25qFslFzJSAtFHW9w8Ejf1FeTgNhjrGfDivmBdx4Cns9yXC3gWtA++q2Hl61skJdqaKgvxSLZpoh";
        //mongodb://scl-OC-QA-Mongo-s:j#NuVV3W@bhnmongo-C0BDBB64.bhn.local:27000,bhnmongo-896EFF64.bhn.local:27000,bhnmongo-7E4A82B8.bhn.local:27000/?w=1&autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&w=majority
        //PP
        //String encryptedString = "{AES-128}tZmUQXJ+fnaj6xhzTgbFivQuKivxxS452o2EKnyOjM1ijlaGuwW7MuWIHcYRmd2FbGmWL4YrFGoCzclTGQYwfDPA6lONkLFdP+TwaH9u8koj3uiee06fMipi0paYt0TW1F+Vi27yornWjQCcX6KVFEa3WFv5/i6iN3TfknN4Nm8m4Vcnun0uWw3jbCRerhNAeLOKw0cSpPZg+HM2Nh4eA0z7IjdboSS1raL6DrCDUNnP1XS+FAF3ak1pKxb9w/0qflxUvzL6mpVhP7UizVaVhTTAUMt4EQc9/i2IaV78H5YsryVsuTF7GFLQZ43VbCQa";
        //mongodb://scl-OC-PP-Mongo-s:j#NuVV3W@bhnmongo-afbf5dd9.bhn.local:27000,bhnmongo-5584966b.bhn.local:27000,bhnmongo-6bac2223.bhn.local:27000/?w=1&autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&w=majority
        //Perf
        //String encryptedString = "{AES-128}zhE8wPQRvMmiBVMAbOYWXeL9A3K9O9u9aRQXS7M7ctUkJJtLNnpu6CW1SMSBFrqYqE/yMQidehlzZzsYuLNRzBV1hhoF0MyUDD/xKrvwrbm+9pg++baaa1BUygFZka2+gZT6puMjPKis/LOFZjVXr3YyYXVFdIrK6mEtWusrNQmq0euOIHlrVtF51KnS+5duM2xkl1ehCCKMHCs1XZbkSr21BpAN+AjWbJKWrFmSzdHaTGrH09jHlUQBDTboJAlllro4KmmmsCMG6s3YsD/SrZTRWVjUAQX/SqTbJL56uwA88kP3n+w7W0TsBFg8K81x";
        //mongodb://scl-ocpfmngo-s:BwR8vghTkzGzcrsEtDVh@ordercentralperf1.local:27000,ordercentralperf2.local:27000,ordercentralperf3.local:27000/?w=1&autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&w=majority
        //PROD
        //String encryptedString = "{AES-128}zhE8wPQRvMmiBVMAbOYWXav62C8PXU92RBDmfyEIR99fnQu0M7HogZq/HO/OsEqFwE7OHaYfDT1Xyt9fwtN5zJKdMhPLCSp3E6IZGICYpVYq0OWa+0Z6M9bK50HFsX1IKGTREun66Sn9+ODT8anSYrQHSrO5Wl8LZ8ZjHNYB8mXVn7bLgcsEkhA6k1OwSNp0qmYh6e7sPdjf0qWSKUpqeMEoqxdoTkEoAHdQpGXAQsDS1wK7PvxWD45YvhCNvW3qRMxMWrE08CtHTUk9CFv7hU25XcTHMnPshr8tnDAZPU0rsidXq/vvDju3NO86djJy";
        //mongodb://scl-ocmongo-s:RNgQy3fG@OrdercentralProd01l.local:27000,OrdercentralProd02l.local:27000,OrdercentralProd03l.local:27000/?w=1&autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&w=majority

        //PGP Prod
        //String encryptedString = "{AES-128}L9pOd8B/bI2qN+cEBoqEtg==";

        //System.out.println(decryptMe(encryptedString));

        // Secondary DB
        //QA
        //String encryptedString = "{AES-128}tZmUQXJ+fnaj6xhzTgbFin8QnsCnJn5SH4C7jDrGaGirqsv/DBwyPJh7dJkrbpLXtVBZkLajnxwTxqa4AGvVz/M3omb3wYTlsW75q6mBywz4B8cj9jldTNtbsIbiaewKUN0aMAPlzWiFgyf3C17S1SB8MA1ZsJOyMhnrboP/kZnT59kwoaPutAMP+0AxtscQNOTkPudJyvB8o4C9w7Piv6zGfkAWxBr5Lz2cWE7sWREIY2ld2jkPbvvwzj5+Csu2H4vRYvlsX8Er+cbdLUvv8y6138iXTV89xguVkGj/ZUC+OwDRYIe+lUOTc2eZyhlcR2RiNay7sJwRH+5SRf1xxHJHfB1JfHPtfsWKiBb5OmQ=";
        //mongodb://scl-OC-QA-Mongo-s:j#NuVV3W@bhnmongo-C0BDBB64.bhn.local:27000,bhnmongo-896EFF64.bhn.local:27000,bhnmongo-7E4A82B8.bhn.local:27000/?autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&readPreference=secondary&slaveOk=true
        //PP
        //String encryptedString = "{AES-128}tZmUQXJ+fnaj6xhzTgbFivQuKivxxS452o2EKnyOjM1ijlaGuwW7MuWIHcYRmd2FbGmWL4YrFGoCzclTGQYwfDPA6lONkLFdP+TwaH9u8koj3uiee06fMipi0paYt0TW1F+Vi27yornWjQCcX6KVFEa3WFv5/i6iN3TfknN4Nm8F8ySOCnXD3Td86cVZl8ATn9Q/RrSGa2w19O9QefYoFNqd0Ise2V0Jpk1FDoPFjH0DvuyOiCjvkJTK9f2NzOW2Hr0otqYckF+4XFRUuZpN7Q1DQ9yggQhXanYmMxGKgYYj2ZjO/RrrW9tbBtUjKAL9RFUP7rXa3I9iDfT8x40VkJpY/8WXCueytw8rUKBg7ok=";
        //mongodb://scl-OC-PP-Mongo-s:j#NuVV3W@bhnmongo-afbf5dd9.bhn.local:27000,bhnmongo-5584966b.bhn.local:27000,bhnmongo-6bac2223.bhn.local:27000/?autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&readPreference=secondary&slaveOk=true
        //PERF
        //String encryptedString = "{AES-128}zhE8wPQRvMmiBVMAbOYWXeL9A3K9O9u9aRQXS7M7ctUkJJtLNnpu6CW1SMSBFrqYqE/yMQidehlzZzsYuLNRzBV1hhoF0MyUDD/xKrvwrbm+9pg++baaa1BUygFZka2+gZT6puMjPKis/LOFZjVXr3YyYXVFdIrK6mEtWusrNQmaSaQ+MtzO5i28CXV8TFTpowzwrq8gnfMPRJW19KDZ59XThEi6ZS+62DapPLhtzZQV+IgvYVfiqVMZgdmO93Ol1AiYFaGBLCxggNJF2S3tOIl37tqoiDIVL/8W8PL7DUVVtep+cf5n+LcBNChYK9h7HUlRIr8Jw/j/4LFegKw4RTw/kQ2ayNNA3Uvo/N0Pe1M=";
        //mongodb://scl-ocpfmngo-s:BwR8vghTkzGzcrsEtDVh@ordercentralperf1.local:27000,ordercentralperf2.local:27000,ordercentralperf3.local:27000/?autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&readPreference=secondary&slaveOk=true
        //PROD
        //String encryptedString = "{AES-128}zhE8wPQRvMmiBVMAbOYWXav62C8PXU92RBDmfyEIR99fnQu0M7HogZq/HO/OsEqFwE7OHaYfDT1Xyt9fwtN5zJKdMhPLCSp3E6IZGICYpVYq0OWa+0Z6M9bK50HFsX1IKGTREun66Sn9+ODT8anSYrQHSrO5Wl8LZ8ZjHNYB8mU4o4kLV5PMGy3Hsxg3GnFsdi0RARJq7tvgKVEc/dEftj7BlrQLMEE2hYcTcI7Sc7lZqL1A9P6HMQQzkT1WmuAbisXXQ3G+r99de5KJa9YzovKqWcFs2fQQPBO6R85iHnLAftNDN0LSBkTigp3DTAk8a4KsBxoka3cvMtl0GecmeQ==";
        //mongodb://scl-ocmongo-s:RNgQy3fG@OrdercentralProd01l.local:27000,OrdercentralProd02l.local:27000,OrdercentralProd03l.local:27000/?autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&readPreference=secondary&slaveOk=true

        // Ingrian
        //String encryptedString = "{AES-128}Xwl84FE7KEHoLsgGMJCLhrRhmEYzzLu45/oFF92WRHA=";

        //System.out.println(decryptMe(encryptedString));

        /*
         * ENCRYPT
         */

        // Primary DB
        //QA
        //String clearString = "mongodb://scl-OC-QA-Mongo-s:j#NuVV3W@bhnmongo-C0BDBB64.bhn.local:27000,bhnmongo-896EFF64.bhn.local:27000,bhnmongo-7E4A82B8.bhn.local:27000/?w=1&autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&w=majority";
        //{AES-128}tZmUQXJ+fnaj6xhzTgbFin8QnsCnJn5SH4C7jDrGaGirqsv/DBwyPJh7dJkrbpLXtVBZkLajnxwTxqa4AGvVz/M3omb3wYTlsW75q6mBywz4B8cj9jldTNtbsIbiaewKUN0aMAPlzWiFgyf3C17S1SB8MA1ZsJOyMhnrboP/kZk0xH6pN4YYfpQ9ef6APjs5wC8t1hJ9aTj9zr31UArUHzChHHb36ga2hyd8Xw86nfo70aLoZ8rU25qFslFzJSAtFHW9w8Ejf1FeTgNhjrGfDivmBdx4Cns9yXC3gWtA++q2Hl61skJdqaKgvxSLZpoh
        //PP
        //String clearString = "mongodb://scl-OC-PP-Mongo-s:j#NuVV3W@bhnmongo-afbf5dd9.bhn.local:27000,bhnmongo-5584966b.bhn.local:27000,bhnmongo-6bac2223.bhn.local:27000/?w=1&autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&w=majority";
        //{AES-128}tZmUQXJ+fnaj6xhzTgbFivQuKivxxS452o2EKnyOjM1ijlaGuwW7MuWIHcYRmd2FbGmWL4YrFGoCzclTGQYwfDPA6lONkLFdP+TwaH9u8koj3uiee06fMipi0paYt0TW1F+Vi27yornWjQCcX6KVFEa3WFv5/i6iN3TfknN4Nm8m4Vcnun0uWw3jbCRerhNAeLOKw0cSpPZg+HM2Nh4eA0z7IjdboSS1raL6DrCDUNnP1XS+FAF3ak1pKxb9w/0qflxUvzL6mpVhP7UizVaVhTTAUMt4EQc9/i2IaV78H5YsryVsuTF7GFLQZ43VbCQa
        //PERF
        //String clearString = "mongodb://scl-ocpfmngo-s:BwR8vghTkzGzcrsEtDVh@ordercentralperf1.local:27000,ordercentralperf2.local:27000,ordercentralperf3.local:27000/?w=1&autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&w=majority";
        //{AES-128}zhE8wPQRvMmiBVMAbOYWXeL9A3K9O9u9aRQXS7M7ctUkJJtLNnpu6CW1SMSBFrqYqE/yMQidehlzZzsYuLNRzBV1hhoF0MyUDD/xKrvwrbm+9pg++baaa1BUygFZka2+gZT6puMjPKis/LOFZjVXr3YyYXVFdIrK6mEtWusrNQmq0euOIHlrVtF51KnS+5duM2xkl1ehCCKMHCs1XZbkSr21BpAN+AjWbJKWrFmSzdHaTGrH09jHlUQBDTboJAlllro4KmmmsCMG6s3YsD/SrZTRWVjUAQX/SqTbJL56uwA88kP3n+w7W0TsBFg8K81x
        //PROD
        //String clearString = "mongodb://scl-ocmongo-s:RNgQy3fG@OrdercentralProd01l.local:27000,OrdercentralProd02l.local:27000,OrdercentralProd03l.local:27000/?w=1&autoConnectRetry=true&socketTimeoutMS=15000&authSource=$external&authMechanism=PLAIN&w=majority";
        //{AES-128}zhE8wPQRvMmiBVMAbOYWXav62C8PXU92RBDmfyEIR99fnQu0M7HogZq/HO/OsEqFwE7OHaYfDT1Xyt9fwtN5zJKdMhPLCSp3E6IZGICYpVYq0OWa+0Z6M9bK50HFsX1IKGTREun66Sn9+ODT8anSYrQHSrO5Wl8LZ8ZjHNYB8mXVn7bLgcsEkhA6k1OwSNp0qmYh6e7sPdjf0qWSKUpqeMEoqxdoTkEoAHdQpGXAQsDS1wK7PvxWD45YvhCNvW3qRMxMWrE08CtHTUk9CFv7hU25XcTHMnPshr8tnDAZPU0rsidXq/vvDju3NO86djJy

        //PGP Prod
        //String clearString = "ofs100";
        //

        // Ingrian
        //String clearString = "f2qbj-VY#7qv$Pbyxj$?K";

        //System.out.println(encryptMisc(clearString));

        
    }
    
    private static String decryptMe(String encryptedString) {
        return configurer.convertPropertyValue(encryptedString);
    }
    
    private static String encryptMisc(String clearString) {
        
        return configurer.encryptPropertyValue(clearString);
        
    }

}
