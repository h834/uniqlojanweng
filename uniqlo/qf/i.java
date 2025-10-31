package qf;

import com.google.protobuf.w;

/* compiled from: DismissType.java */
/* loaded from: classes2.dex */
public enum i implements w.a {
    UNKNOWN_DISMISS_TYPE(0),
    AUTO(1),
    CLICK(2),
    SWIPE(3);

    public static final int AUTO_VALUE = 1;
    public static final int CLICK_VALUE = 2;
    public static final int SWIPE_VALUE = 3;
    public static final int UNKNOWN_DISMISS_TYPE_VALUE = 0;
    private static final w.b<i> internalValueMap = new w.b<i>() { // from class: qf.i.a
    };
    private final int value;

    /* compiled from: DismissType.java */
    /* loaded from: classes2.dex */
    public static final class b implements w.c {

        /* renamed from: a, reason: collision with root package name */
        public static final b f28464a = new b();

        @Override // com.google.protobuf.w.c
        public final boolean a(int i10) {
            if (i.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    i(int i10) {
        this.value = i10;
    }

    public static i forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return SWIPE;
                }
                return CLICK;
            }
            return AUTO;
        }
        return UNKNOWN_DISMISS_TYPE;
    }

    public static w.b<i> internalGetValueMap() {
        return internalValueMap;
    }

    public static w.c internalGetVerifier() {
        return b.f28464a;
    }

    @Override // com.google.protobuf.w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static i valueOf(int i10) {
        return forNumber(i10);
    }
}
