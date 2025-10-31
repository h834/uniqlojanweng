package ag;

import com.google.protobuf.a1;
import com.google.protobuf.u;

/* compiled from: RateLimitProto.java */
/* loaded from: classes2.dex */
public final class n0 extends com.google.protobuf.u<n0, a> implements com.google.protobuf.o0 {
    private static final n0 DEFAULT_INSTANCE;
    private static volatile com.google.protobuf.v0<n0> PARSER = null;
    public static final int START_TIME_EPOCH_FIELD_NUMBER = 2;
    public static final int VALUE_FIELD_NUMBER = 1;
    private long startTimeEpoch_;
    private long value_;

    /* compiled from: RateLimitProto.java */
    /* loaded from: classes2.dex */
    public static final class a extends u.a<n0, a> implements com.google.protobuf.o0 {
        public a() {
            super(n0.DEFAULT_INSTANCE);
        }
    }

    static {
        n0 n0Var = new n0();
        DEFAULT_INSTANCE = n0Var;
        com.google.protobuf.u.E(n0.class, n0Var);
    }

    public static void G(n0 n0Var, long j10) {
        n0Var.value_ = j10;
    }

    public static void H(n0 n0Var) {
        n0Var.value_ = 0L;
    }

    public static void I(n0 n0Var, long j10) {
        n0Var.startTimeEpoch_ = j10;
    }

    public static n0 J() {
        return DEFAULT_INSTANCE;
    }

    public static a M() {
        return DEFAULT_INSTANCE.v();
    }

    public static a N(n0 n0Var) {
        a v4 = DEFAULT_INSTANCE.v();
        v4.t(n0Var);
        return v4;
    }

    public final long K() {
        return this.startTimeEpoch_;
    }

    public final long L() {
        return this.value_;
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (m0.f930a[fVar.ordinal()]) {
            case 1:
                return new n0();
            case 2:
                return new a();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001\u0002\u0002\u0002", new Object[]{"value_", "startTimeEpoch_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                com.google.protobuf.v0<n0> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (n0.class) {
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
