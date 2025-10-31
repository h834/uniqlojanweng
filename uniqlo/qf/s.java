package qf;

import com.google.protobuf.a1;
import com.google.protobuf.o0;
import com.google.protobuf.u;
import com.google.protobuf.v0;

/* compiled from: MessagesProto.java */
/* loaded from: classes2.dex */
public final class s extends com.google.protobuf.u<s, a> implements o0 {
    public static final int ACTION_URL_FIELD_NUMBER = 1;
    private static final s DEFAULT_INSTANCE;
    private static volatile v0<s> PARSER;
    private String actionUrl_ = "";

    /* compiled from: MessagesProto.java */
    /* loaded from: classes2.dex */
    public static final class a extends u.a<s, a> implements o0 {
        public a() {
            super(s.DEFAULT_INSTANCE);
        }
    }

    static {
        s sVar = new s();
        DEFAULT_INSTANCE = sVar;
        com.google.protobuf.u.E(s.class, sVar);
    }

    public static s H() {
        return DEFAULT_INSTANCE;
    }

    public final String G() {
        return this.actionUrl_;
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (r.f28480a[fVar.ordinal()]) {
            case 1:
                return new s();
            case 2:
                return new a();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0000\u0000\u0001Ȉ", new Object[]{"actionUrl_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                v0<s> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (s.class) {
                        try {
                            v0Var = PARSER;
                            if (v0Var == null) {
                                v0Var = new u.b<>(DEFAULT_INSTANCE);
                                PARSER = v0Var;
                            }
                        } finally {
                        }
                    }
                }
                return v0Var;
            case 6:
                return (byte) 1;
            case 7:
                return null;
            default:
                throw new UnsupportedOperationException();
        }
    }
}
