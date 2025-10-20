package com.java.basics.dataTypes;

public class DatatypeRanges {

    public static void main(String[] args) {
        // when i tried to add -129 i got compile time error & when i use 128 i got error because byte range simmilarly remaing as well
        System.out.println("Byte range "+ Byte.MIN_VALUE +" to "+Byte.MAX_VALUE);
        System.out.println("Short range "+ Short.MIN_VALUE +" to "+Short.MAX_VALUE);
        System.out.println("Int range "+ Integer.MIN_VALUE +" to "+Integer.MAX_VALUE);
        System.out.println("Long range "+ Long.MIN_VALUE +" to "+Long.MAX_VALUE);
        System.out.println("Float range "+ Float.MIN_VALUE +" to "+Float.MAX_VALUE);
        System.out.println("Double range "+ Double.MIN_VALUE +" to "+Double.MAX_VALUE);
        System.out.println("Char range "+ (int)Character.MIN_VALUE +" to "+(int) Character.MAX_VALUE);
        System.out.println("Boolean: Only true or false");
    }


}
