package com.java.basics.dataTypes;

public class DownCastingTests {

    public static void main(String[] args) {
        //Because byte in Java is exactly 8 bits, and 8 bits can only represent 256 unique values.
        // output -126 here the main thing 1 bit = 2 values and 2^8 = 256 in the bellow
        // it works as 256-130 = -126 thats the output -128 to 127  (total 256 values)
        //That’s the essence of downcasting — you are losing information when the target type cannot hold the original value.
        byte b = (byte)130;
        System.out.println(b);
    }
}
