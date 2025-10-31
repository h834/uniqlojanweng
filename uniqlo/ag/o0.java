package ag;

import com.google.protobuf.a1;
import com.google.protobuf.o1;
import com.google.protobuf.u;

/* compiled from: RateLimitProto.java */
/* loaded from: classes2.dex */
public final class o0 extends com.google.protobuf.u<o0, a> implements com.google.protobuf.o0 {
    private static final o0 DEFAULT_INSTANCE;
    public static final int LIMITS_FIELD_NUMBER = 1;
    private static volatile com.google.protobuf.v0<o0> PARSER;
    private com.google.protobuf.h0<String, n0> limits_ = com.google.protobuf.h0.f10409b;

    /* compiled from: RateLimitProto.java */
    /* loaded from: classes2.dex */
    public static final class a extends u.a<o0, a> implements com.google.protobuf.o0 {
        public a() {
            super(o0.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: RateLimitProto.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final com.google.protobuf.g0<String, n0> f937a = new com.google.protobuf.g0<>(o1.STRING, o1.MESSAGE, n0.J());
    }

    static {
        o0 o0Var = new o0();
        DEFAULT_INSTANCE = o0Var;
        com.google.protobuf.u.E(o0.class, o0Var);
    }

    public static com.google.protobuf.h0 G(o0 o0Var) {
        com.google.protobuf.h0<String, n0> h0Var = o0Var.limits_;
        if (!h0Var.f10410a) {
            o0Var.limits_ = h0Var.f();
        }
        return o0Var.limits_;
    }

    public static o0 H() {
        return DEFAULT_INSTANCE;
    }

    public static a J(o0 o0Var) {
        a v4 = DEFAULT_INSTANCE.v();
        v4.t(o0Var);
        return v4;
    }

    public static com.google.protobuf.v0<o0> K() {
        return DEFAULT_INSTANCE.y();
    }

    public final n0 I(String str, n0 n0Var) {
        str.getClass();
        com.google.protobuf.h0<String, n0> h0Var = this.limits_;
        if (h0Var.containsKey(str)) {
            return h0Var.get(str);
        }
        return n0Var;
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (m0.f930a[fVar.ordinal()]) {
            case 1:
                return new o0();
            case 2:
                return new a();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0001\u0000\u0000\u00012", new Object[]{"limits_", b.f937a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.v0<o0> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (o0.class) {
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
