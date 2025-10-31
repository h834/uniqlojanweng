package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT64' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: WireFormat.java */
/* loaded from: classes2.dex */
public class o1 {
    private static final /* synthetic */ o1[] $VALUES;
    public static final o1 BOOL;
    public static final o1 BYTES;
    public static final o1 DOUBLE;
    public static final o1 ENUM;
    public static final o1 FIXED32;
    public static final o1 FIXED64;
    public static final o1 FLOAT;
    public static final o1 GROUP;
    public static final o1 INT32;
    public static final o1 INT64;
    public static final o1 MESSAGE;
    public static final o1 SFIXED32;
    public static final o1 SFIXED64;
    public static final o1 SINT32;
    public static final o1 SINT64;
    public static final o1 STRING;
    public static final o1 UINT32;
    public static final o1 UINT64;
    private final p1 javaType;
    private final int wireType;

    static {
        o1 o1Var = new o1("DOUBLE", 0, p1.DOUBLE, 1);
        DOUBLE = o1Var;
        o1 o1Var2 = new o1("FLOAT", 1, p1.FLOAT, 5);
        FLOAT = o1Var2;
        p1 p1Var = p1.LONG;
        o1 o1Var3 = new o1("INT64", 2, p1Var, 0);
        INT64 = o1Var3;
        o1 o1Var4 = new o1("UINT64", 3, p1Var, 0);
        UINT64 = o1Var4;
        p1 p1Var2 = p1.INT;
        o1 o1Var5 = new o1("INT32", 4, p1Var2, 0);
        INT32 = o1Var5;
        o1 o1Var6 = new o1("FIXED64", 5, p1Var, 1);
        FIXED64 = o1Var6;
        o1 o1Var7 = new o1("FIXED32", 6, p1Var2, 5);
        FIXED32 = o1Var7;
        o1 o1Var8 = new o1("BOOL", 7, p1.BOOLEAN, 0);
        BOOL = o1Var8;
        o1 o1Var9 = new o1("STRING", 8, p1.STRING, 2) { // from class: com.google.protobuf.o1.a
            @Override // com.google.protobuf.o1
            public boolean isPackable() {
                return false;
            }
        };
        STRING = o1Var9;
        p1 p1Var3 = p1.MESSAGE;
        o1 o1Var10 = new o1("GROUP", 9, p1Var3, 3) { // from class: com.google.protobuf.o1.b
            @Override // com.google.protobuf.o1
            public boolean isPackable() {
                return false;
            }
        };
        GROUP = o1Var10;
        int i10 = 2;
        o1 o1Var11 = new o1("MESSAGE", 10, p1Var3, i10) { // from class: com.google.protobuf.o1.c
            @Override // com.google.protobuf.o1
            public boolean isPackable() {
                return false;
            }
        };
        MESSAGE = o1Var11;
        o1 o1Var12 = new o1("BYTES", 11, p1.BYTE_STRING, i10) { // from class: com.google.protobuf.o1.d
            @Override // com.google.protobuf.o1
            public boolean isPackable() {
                return false;
            }
        };
        BYTES = o1Var12;
        o1 o1Var13 = new o1("UINT32", 12, p1Var2, 0);
        UINT32 = o1Var13;
        o1 o1Var14 = new o1("ENUM", 13, p1.ENUM, 0);
        ENUM = o1Var14;
        o1 o1Var15 = new o1("SFIXED32", 14, p1Var2, 5);
        SFIXED32 = o1Var15;
        o1 o1Var16 = new o1("SFIXED64", 15, p1Var, 1);
        SFIXED64 = o1Var16;
        o1 o1Var17 = new o1("SINT32", 16, p1Var2, 0);
        SINT32 = o1Var17;
        o1 o1Var18 = new o1("SINT64", 17, p1Var, 0);
        SINT64 = o1Var18;
        $VALUES = new o1[]{o1Var, o1Var2, o1Var3, o1Var4, o1Var5, o1Var6, o1Var7, o1Var8, o1Var9, o1Var10, o1Var11, o1Var12, o1Var13, o1Var14, o1Var15, o1Var16, o1Var17, o1Var18};
    }

    public static o1 valueOf(String str) {
        return (o1) Enum.valueOf(o1.class, str);
    }

    public static o1[] values() {
        return (o1[]) $VALUES.clone();
    }

    public p1 getJavaType() {
        return this.javaType;
    }

    public int getWireType() {
        return this.wireType;
    }

    public boolean isPackable() {
        return true;
    }

    private o1(String str, int i10, p1 p1Var, int i11) {
        this.javaType = p1Var;
        this.wireType = i11;
    }
}
