package com.google.protobuf;

/* compiled from: WireFormat.java */
/* loaded from: classes2.dex */
public enum p1 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(g.f10379b),
    ENUM(null),
    MESSAGE(null);

    private final Object defaultDefault;

    p1(Object obj) {
        this.defaultDefault = obj;
    }

    public Object getDefaultDefault() {
        return this.defaultDefault;
    }
}
