package androidx.datastore.preferences.protobuf;

/* compiled from: WireFormat.java */
/* loaded from: classes.dex */
public enum q1 {
    INT(0),
    LONG(0L),
    FLOAT(Float.valueOf(0.0f)),
    DOUBLE(Double.valueOf(0.0d)),
    BOOLEAN(Boolean.FALSE),
    STRING(""),
    BYTE_STRING(h.f3133b),
    ENUM(null),
    MESSAGE(null);

    private final Object defaultDefault;

    q1(Object obj) {
        this.defaultDefault = obj;
    }

    public Object getDefaultDefault() {
        return this.defaultDefault;
    }
}
