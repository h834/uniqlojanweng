package qf;

import com.google.protobuf.w;

/* compiled from: RenderErrorReason.java */
/* loaded from: classes2.dex */
public enum a0 implements w.a {
    UNSPECIFIED_RENDER_ERROR(0),
    IMAGE_FETCH_ERROR(1),
    IMAGE_DISPLAY_ERROR(2),
    IMAGE_UNSUPPORTED_FORMAT(3);

    public static final int IMAGE_DISPLAY_ERROR_VALUE = 2;
    public static final int IMAGE_FETCH_ERROR_VALUE = 1;
    public static final int IMAGE_UNSUPPORTED_FORMAT_VALUE = 3;
    public static final int UNSPECIFIED_RENDER_ERROR_VALUE = 0;
    private static final w.b<a0> internalValueMap = new w.b<a0>() { // from class: qf.a0.a
    };
    private final int value;

    /* compiled from: RenderErrorReason.java */
    /* loaded from: classes2.dex */
    public static final class b implements w.c {

        /* renamed from: a, reason: collision with root package name */
        public static final b f28460a = new b();

        @Override // com.google.protobuf.w.c
        public final boolean a(int i10) {
            if (a0.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    a0(int i10) {
        this.value = i10;
    }

    public static a0 forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return null;
                    }
                    return IMAGE_UNSUPPORTED_FORMAT;
                }
                return IMAGE_DISPLAY_ERROR;
            }
            return IMAGE_FETCH_ERROR;
        }
        return UNSPECIFIED_RENDER_ERROR;
    }

    public static w.b<a0> internalGetValueMap() {
        return internalValueMap;
    }

    public static w.c internalGetVerifier() {
        return b.f28460a;
    }

    @Override // com.google.protobuf.w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static a0 valueOf(int i10) {
        return forNumber(i10);
    }
}
