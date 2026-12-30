package com.controlflowstatements.loopingstatements;

import java.math.BigDecimal;
import java.math.BigInteger;

public class AllDataTypesForLoop {
    public static void main(String[] args) {

        // 1. byte
        for (byte b = 1; b <= 2; b++) {
            System.out.println("byte: " + b);
        }

        // 2. short
        for (short s = 10; s <= 20; s += 10) {
            System.out.println("short: " + s);
        }

        // 3. int (with multiple parameters/variables in one loop)
        for (int i = 1, j = 10; i <= 2; i++, j--) {
            System.out.println("int (multi): i=" + i + ", j=" + j);
        }

        // 4. long
        for (long l = 100L; l <= 200L; l += 100L) {
            System.out.println("long: " + l);
        }

        // 5. float
        for (float f = 1.5f; f <= 2.5f; f += 1.0f) {
            System.out.println("float: " + f);
        }

        // 6. double
        for (double d = 0.25; d <= 0.50; d += 0.25) {
            System.out.println("double: " + d);
        }

        // 7. char
        for (char ch = 'A'; ch <= 'B'; ch++) {
            System.out.println("char: " + ch);
        }

        // 8. boolean
        for (boolean flag = true; flag; flag = false) {
            System.out.println("boolean: " + flag);
        }

        // 9. String (Non-primitive)
        for (String str = "Hi"; str.length() <= 3; str += "!") {
            System.out.println("String: " + str);
        }
        
        
        // 10. BigInteger
        BigInteger start = BigInteger.ONE;
        BigInteger end = new BigInteger("5");
        BigInteger step1 = new BigInteger("1");

        // Loop from 1 to 5 (inclusive)
        for (BigInteger i = start; i.compareTo(end) <= 0; i = i.add(BigInteger.ONE)) {
            System.out.println(i);
        }
        
        BigDecimal s = BigDecimal.ONE;
        BigDecimal e = new BigDecimal("5.0");
        BigDecimal step = new BigDecimal("0.5");

        // Loop from 1 to 5.0, increasing by 0.5 each time
        for (BigDecimal i = s; i.compareTo(e) <= 0; i = i.add(step)) {
            System.out.println(i);
        }
    }
}
