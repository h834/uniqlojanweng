package com.google.protobuf;

/* JADX WARN: Enum visitor error
jadx.core.utils.exceptions.JadxRuntimeException: Init of enum field 'INT' uses external variables
	at jadx.core.dex.visitors.EnumVisitor.createEnumFieldByConstructor(EnumVisitor.java:451)
	at jadx.core.dex.visitors.EnumVisitor.processEnumFieldByRegister(EnumVisitor.java:395)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromFilledArray(EnumVisitor.java:324)
	at jadx.core.dex.visitors.EnumVisitor.extractEnumFieldsFromInsn(EnumVisitor.java:262)
	at jadx.core.dex.visitors.EnumVisitor.convertToEnum(EnumVisitor.java:151)
	at jadx.core.dex.visitors.EnumVisitor.visit(EnumVisitor.java:100)
 */
/* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
/* compiled from: JavaType.java */
/* loaded from: classes2.dex */
public final class y {
    private static final /* synthetic */ y[] $VALUES;
    public static final y BOOLEAN;
    public static final y BYTE_STRING;
    public static final y DOUBLE;
    public static final y ENUM;
    public static final y FLOAT;
    public static final y INT;
    public static final y LONG;
    public static final y MESSAGE;
    public static final y STRING;
    public static final y VOID;
    private final Class<?> boxedType;
    private final Object defaultDefault;
    private final Class<?> type;

    static {
        y yVar = new y("VOID", 0, Void.class, Void.class, null);
        VOID = yVar;
        Class cls = Integer.TYPE;
        y yVar2 = new y("INT", 1, cls, Integer.class, 0);
        INT = yVar2;
        y yVar3 = new y("LONG", 2, Long.TYPE, Long.class, 0L);
        LONG = yVar3;
        y yVar4 = new y("FLOAT", 3, Float.TYPE, Float.class, Float.valueOf(0.0f));
        FLOAT = yVar4;
        y yVar5 = new y("DOUBLE", 4, Double.TYPE, Double.class, Double.valueOf(0.0d));
        DOUBLE = yVar5;
        y yVar6 = new y("BOOLEAN", 5, Boolean.TYPE, Boolean.class, Boolean.FALSE);
        BOOLEAN = yVar6;
        y yVar7 = new y("STRING", 6, String.class, String.class, "");
        STRING = yVar7;
        y yVar8 = new y("BYTE_STRING", 7, g.class, g.class, g.f10379b);
        BYTE_STRING = yVar8;
        y yVar9 = new y("ENUM", 8, cls, Integer.class, null);
        ENUM = yVar9;
        y yVar10 = new y("MESSAGE", 9, Object.class, Object.class, null);
        MESSAGE = yVar10;
        $VALUES = new y[]{yVar, yVar2, yVar3, yVar4, yVar5, yVar6, yVar7, yVar8, yVar9, yVar10};
    }

    private y(String str, int i10, Class cls, Class cls2, Object obj) {
        this.type = cls;
        this.boxedType = cls2;
        this.defaultDefault = obj;
    }

    public static y valueOf(String str) {
        return (y) Enum.valueOf(y.class, str);
    }

    public static y[] values() {
        return (y[]) $VALUES.clone();
    }

    public Class<?> getBoxedType() {
        return this.boxedType;
    }

    public Object getDefaultDefault() {
        return this.defaultDefault;
    }

    public Class<?> getType() {
        return this.type;
    }

    public boolean isValidType(Class<?> cls) {
        return this.type.isAssignableFrom(cls);
    }
}
