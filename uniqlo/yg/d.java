package yg;

import com.google.protobuf.w;

/* compiled from: ApplicationProcessState.java */
/* loaded from: classes2.dex */
public enum d implements w.a {
    APPLICATION_PROCESS_STATE_UNKNOWN(0),
    FOREGROUND(1),
    BACKGROUND(2),
    FOREGROUND_BACKGROUND(3);

    public static final int APPLICATION_PROCESS_STATE_UNKNOWN_VALUE = 0;
    public static final int BACKGROUND_VALUE = 2;
    public static final int FOREGROUND_BACKGROUND_VALUE = 3;
    public static final int FOREGROUND_VALUE = 1;
    private static final w.b<d> internalValueMap = new w.b<d>() { // from class: yg.d.a
    };
    private final int value;

    /* compiled from: ApplicationProcessState.java */
    /* loaded from: classes2.dex */
    public static final class b implements w.c {

        /* renamed from: a, reason: collision with root package name */
        public static final b f37524a = new b();

        @Override // com.google.protobuf.w.c
        public final boolean a(int i10) {
            if (d.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    d(int i10) {
        this.value = i10;
    }

    public static d forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return FOREGROUND_BACKGROUND;
                }
                return BACKGROUND;
            }
            return FOREGROUND;
        }
        return APPLICATION_PROCESS_STATE_UNKNOWN;
    }

    public static w.b<d> internalGetValueMap() {
        return internalValueMap;
    }

    public static w.c internalGetVerifier() {
        return b.f37524a;
    }

    @Override // com.google.protobuf.w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static d valueOf(int i10) {
        return forNumber(i10);
    }
}
