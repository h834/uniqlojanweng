package qf;

import com.google.protobuf.w;

/* compiled from: EventType.java */
/* loaded from: classes2.dex */
public enum j implements w.a {
    UNKNOWN_EVENT_TYPE(0),
    IMPRESSION_EVENT_TYPE(1),
    CLICK_EVENT_TYPE(2);

    public static final int CLICK_EVENT_TYPE_VALUE = 2;
    public static final int IMPRESSION_EVENT_TYPE_VALUE = 1;
    public static final int UNKNOWN_EVENT_TYPE_VALUE = 0;
    private static final w.b<j> internalValueMap = new w.b<j>() { // from class: qf.j.a
    };
    private final int value;

    /* compiled from: EventType.java */
    /* loaded from: classes2.dex */
    public static final class b implements w.c {

        /* renamed from: a, reason: collision with root package name */
        public static final b f28465a = new b();

        @Override // com.google.protobuf.w.c
        public final boolean a(int i10) {
            if (j.forNumber(i10) != null) {
                return true;
            }
            return false;
        }
    }

    j(int i10) {
        this.value = i10;
    }

    public static j forNumber(int i10) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return null;
                }
                return CLICK_EVENT_TYPE;
            }
            return IMPRESSION_EVENT_TYPE;
        }
        return UNKNOWN_EVENT_TYPE;
    }

    public static w.b<j> internalGetValueMap() {
        return internalValueMap;
    }

    public static w.c internalGetVerifier() {
        return b.f28465a;
    }

    @Override // com.google.protobuf.w.a
    public final int getNumber() {
        return this.value;
    }

    @Deprecated
    public static j valueOf(int i10) {
        return forNumber(i10);
    }
}
