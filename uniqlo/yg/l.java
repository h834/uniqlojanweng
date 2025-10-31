package yg;

import com.google.protobuf.w;

/* compiled from: SessionVerbosity.java */
/* loaded from: classes2.dex */
public enum l implements w.a {
    SESSION_VERBOSITY_NONE(0),
    GAUGES_AND_SYSTEM_EVENTS(1);

    public static final int GAUGES_AND_SYSTEM_EVENTS_VALUE = 1;
    public static final int SESSION_VERBOSITY_NONE_VALUE = 0;
    private static final w.b<l> internalValueMap = new w.b<l>() { // from class: yg.l.a
    };
    private final int value;

    /* compiled from: SessionVerbosity.java */
    /* loaded from: classes2.dex */
    public static final class b implements w.c {

        /* renamed from: a, reason: collision with root package name */
        public static final b f37534a = new b();

        @Override // com.google.protobuf.w.c
        public final boolean a(int i10) {
            if (l.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    l(int i10) {
        this.value = i10;
    }

    public static l forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                return null;
            }
            return GAUGES_AND_SYSTEM_EVENTS;
        }
        return SESSION_VERBOSITY_NONE;
    }

    public static w.b<l> internalGetValueMap() {
        return internalValueMap;
    }

    public static w.c internalGetVerifier() {
        return b.f37534a;
    }

    @Override // com.google.protobuf.w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static l valueOf(int i10) {
        return forNumber(i10);
    }
}
