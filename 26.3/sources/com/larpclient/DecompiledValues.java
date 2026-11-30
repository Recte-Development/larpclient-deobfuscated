package com.larpclient;

/** Explicit conversions for boolean values stored in numeric decompiler temporaries. */
public final class DecompiledValues {
    private DecompiledValues() {}
    public static boolean bool(boolean value) { return value; }
    public static int integer(int value) { return value; }
    public static byte byteValue(int value) { return (byte) value; }
    public static boolean bool(int value) { return value != 0; }
    public static int integer(boolean value) { return value ? 1 : 0; }
    public static byte byteValue(boolean value) { return (byte) (value ? 1 : 0); }
}
