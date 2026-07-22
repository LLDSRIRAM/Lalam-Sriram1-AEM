package com.karthik.newsportal.core.models;

import java.nio.charset.StandardCharsets;
import java.util.Random;
// public class IDGenerator {

//import com.adobe.internal.util.UUID;

//     /**
//     * @return Unique id
//     */
//     public static String generateUniqueID(int n) {
//         // Length is bounded by 256 Character
//         byte[] array = new byte[256];
//         new Random().nextBytes(array);

//         String randomString = new String(array, StandardCharsets.UTF_8);
//         // Create a StringBuffer to store the result
//         StringBuilder r = new StringBuilder();

//         // Append first 20 alphanumeric characters
//         // from the generated random String into the result
//         for (int k = 0; k < randomString.length(); k++) {
//             char ch = randomString.charAt(k);
//             if (((ch >= 'a' && ch <= 'z') || (ch >= 'A' && ch <= 'Z') || (ch >= '0' && ch <= '9')) && (n > 0)) {
//                 r.append(ch);
//                 n--;
//             }
//         }
//         // return the resultant string
//         return r.toString();
//     }
// }

import java.util.UUID;

public class IDGenerator {

    /**
     * Generates a random 8-character unique ID.
     *
     * @return unique ID
     */
    public static String generateUniqueID() {
        return UUID.randomUUID()
                .toString()
                .replace("-", "")
                .substring(0, 8);
    }
}