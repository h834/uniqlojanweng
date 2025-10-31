package qf;

import com.google.protobuf.w;

/* compiled from: FetchErrorReason.java */
/* loaded from: classes2.dex */
public enum n implements w.a {
    UNSPECIFIED_FETCH_ERROR(0),
    SERVER_ERROR(1),
    CLIENT_ERROR(2),
    NETWORK_ERROR(3);

    public static final int CLIENT_ERROR_VALUE = 2;
    public static final int NETWORK_ERROR_VALUE = 3;
    public static final int SERVER_ERROR_VALUE = 1;
    public static final int UNSPECIFIED_FETCH_ERROR_VALUE = 0;
    private static final w.b<n> internalValueMap = new w.b<n>() { // from class: qf.n.a
    };
    private final int value;

    /* compiled from: FetchErrorReason.java */
    /* loaded from: classes2.dex */
    public static final class b implements w.c {

        /* renamed from: a, reason: collision with root package name */
        public static final b f28467a = new b();

        @Override // com.google.protobuf.w.c
        public final boolean a(int i10) {
            if (n.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    n(int i10) {
        this.value = i10;
    }

    public static n forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return NETWORK_ERROR;
                }
                return CLIENT_ERROR;
            }
            return SERVER_ERROR;
        }
        return UNSPECIFIED_FETCH_ERROR;
    }

    public static w.b<n> internalGetValueMap() {
        return internalValueMap;
    }

    public static w.c internalGetVerifier() {
        return b.f28467a;
    }

    @Override // com.google.protobuf.w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static n valueOf(int i10) {
        return forNumber(i10);
    }
}
