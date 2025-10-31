package androidx.datastore.preferences.protobuf;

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
/* loaded from: classes.dex */
public class p1 {
    private static final /* synthetic */ p1[] $VALUES;
    public static final p1 BOOL;
    public static final p1 BYTES;
    public static final p1 DOUBLE;
    public static final p1 ENUM;
    public static final p1 FIXED32;
    public static final p1 FIXED64;
    public static final p1 FLOAT;
    public static final p1 GROUP;
    public static final p1 INT32;
    public static final p1 INT64;
    public static final p1 MESSAGE;
    public static final p1 SFIXED32;
    public static final p1 SFIXED64;
    public static final p1 SINT32;
    public static final p1 SINT64;
    public static final p1 STRING;
    public static final p1 UINT32;
    public static final p1 UINT64;
    private final q1 javaType;
    private final int wireType;

    static {
        p1 p1Var = new p1("DOUBLE", 0, q1.DOUBLE, 1);
        DOUBLE = p1Var;
        p1 p1Var2 = new p1("FLOAT", 1, q1.FLOAT, 5);
        FLOAT = p1Var2;
        q1 q1Var = q1.LONG;
        p1 p1Var3 = new p1("INT64", 2, q1Var, 0);
        INT64 = p1Var3;
        p1 p1Var4 = new p1("UINT64", 3, q1Var, 0);
        UINT64 = p1Var4;
        q1 q1Var2 = q1.INT;
        p1 p1Var5 = new p1("INT32", 4, q1Var2, 0);
        INT32 = p1Var5;
        p1 p1Var6 = new p1("FIXED64", 5, q1Var, 1);
        FIXED64 = p1Var6;
        p1 p1Var7 = new p1("FIXED32", 6, q1Var2, 5);
        FIXED32 = p1Var7;
        p1 p1Var8 = new p1("BOOL", 7, q1.BOOLEAN, 0);
        BOOL = p1Var8;
        p1 p1Var9 = new p1("STRING", 8, q1.STRING, 2) { // from class: androidx.datastore.preferences.protobuf.p1.a
            @Override // androidx.datastore.preferences.protobuf.p1
            public boolean isPackable() {
                return false;
            }
        };
        STRING = p1Var9;
        q1 q1Var3 = q1.MESSAGE;
        p1 p1Var10 = new p1("GROUP", 9, q1Var3, 3) { // from class: androidx.datastore.preferences.protobuf.p1.b
            @Override // androidx.datastore.preferences.protobuf.p1
            public boolean isPackable() {
                return false;
            }
        };
        GROUP = p1Var10;
        int i10 = 2;
        p1 p1Var11 = new p1("MESSAGE", 10, q1Var3, i10) { // from class: androidx.datastore.preferences.protobuf.p1.c
            @Override // androidx.datastore.preferences.protobuf.p1
            public boolean isPackable() {
                return false;
            }
        };
        MESSAGE = p1Var11;
        p1 p1Var12 = new p1("BYTES", 11, q1.BYTE_STRING, i10) { // from class: androidx.datastore.preferences.protobuf.p1.d
            @Override // androidx.datastore.preferences.protobuf.p1
            public boolean isPackable() {
                return false;
            }
        };
        BYTES = p1Var12;
        p1 p1Var13 = new p1("UINT32", 12, q1Var2, 0);
        UINT32 = p1Var13;
        p1 p1Var14 = new p1("ENUM", 13, q1.ENUM, 0);
        ENUM = p1Var14;
        p1 p1Var15 = new p1("SFIXED32", 14, q1Var2, 5);
        SFIXED32 = p1Var15;
        p1 p1Var16 = new p1("SFIXED64", 15, q1Var, 1);
        SFIXED64 = p1Var16;
        p1 p1Var17 = new p1("SINT32", 16, q1Var2, 0);
        SINT32 = p1Var17;
        p1 p1Var18 = new p1("SINT64", 17, q1Var, 0);
        SINT64 = p1Var18;
        $VALUES = new p1[]{p1Var, p1Var2, p1Var3, p1Var4, p1Var5, p1Var6, p1Var7, p1Var8, p1Var9, p1Var10, p1Var11, p1Var12, p1Var13, p1Var14, p1Var15, p1Var16, p1Var17, p1Var18};
    }

    public static p1 valueOf(String str) {
        return (p1) Enum.valueOf(p1.class, str);
    }

    public static p1[] values() {
        return (p1[]) $VALUES.clone();
    }

    public q1 getJavaType() {
        return this.javaType;
    }

    public int getWireType() {
        return this.wireType;
    }

    public boolean isPackable() {
        return true;
    }

    private p1(String str, int i10, q1 q1Var, int i11) {
        this.javaType = q1Var;
        this.wireType = i11;
    }
}
