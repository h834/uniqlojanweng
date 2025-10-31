package qf;

import com.google.protobuf.w;

/* compiled from: CommonTypesProto.java */
/* loaded from: classes2.dex */
public enum f implements w.a {
    UNKNOWN_TRIGGER(0),
    APP_LAUNCH(1),
    ON_FOREGROUND(2),
    UNRECOGNIZED(-1);

    public static final int APP_LAUNCH_VALUE = 1;
    public static final int ON_FOREGROUND_VALUE = 2;
    public static final int UNKNOWN_TRIGGER_VALUE = 0;
    private static final w.b<f> internalValueMap = new w.b<f>() { // from class: qf.f.a
    };
    private final int value;

    /* compiled from: CommonTypesProto.java */
    /* loaded from: classes2.dex */
    public static final class b implements w.c {

        /* renamed from: a, reason: collision with root package name */
        public static final b f28463a = new b();

        @Override // com.google.protobuf.w.c
        public final boolean a(int i10) {
            if (f.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    f(int i10) {
        this.value = i10;
    }

    public static f forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return null;
                }
                return ON_FOREGROUND;
            }
            return APP_LAUNCH;
        }
        return UNKNOWN_TRIGGER;
    }

    public static w.b<f> internalGetValueMap() {
        return internalValueMap;
    }

    public static w.c internalGetVerifier() {
        return b.f28463a;
    }

    @Override // com.google.protobuf.w.a
    public final int getNumber() {
        if (this != UNRECOGNIZED) {
            return this.value;
        }
        throw new IllegalArgumentException("Can't get the number of an unknown enum value.");
    }

    @Deprecated
    public static f valueOf(int i10) {
        return forNumber(i10);
    }
}
