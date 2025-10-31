package qf;

import com.google.protobuf.a1;
import com.google.protobuf.o0;
import com.google.protobuf.u;
import com.google.protobuf.v0;

/* compiled from: CommonTypesProto.java */
/* loaded from: classes2.dex */
public final class h extends com.google.protobuf.u<h, a> implements o0 {
    private static final h DEFAULT_INSTANCE;
    public static final int EVENT_FIELD_NUMBER = 2;
    public static final int FIAM_TRIGGER_FIELD_NUMBER = 1;
    private static volatile v0<h> PARSER;
    private int conditionCase_ = 0;
    private Object condition_;

    /* compiled from: CommonTypesProto.java */
    /* loaded from: classes2.dex */
    public static final class a extends u.a<h, a> implements o0 {
        public a() {
            super(h.DEFAULT_INSTANCE);
        }
    }

    static {
        h hVar = new h();
        DEFAULT_INSTANCE = hVar;
        com.google.protobuf.u.E(h.class, hVar);
    }

    public final d G() {
        if (this.conditionCase_ == 2) {
            return (d) this.condition_;
        }
        return d.G();
    }

    public final f H() {
        if (this.conditionCase_ == 1) {
            f forNumber = f.forNumber(((Integer) this.condition_).intValue());
            if (forNumber == null) {
                return f.UNRECOGNIZED;
            }
            return forNumber;
        }
        return f.UNKNOWN_TRIGGER;
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (c.f28462a[fVar.ordinal()]) {
            case 1:
                return new h();
            case 2:
                return new a();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0000\u0002\u0001\u0000\u0001\u0002\u0002\u0000\u0000\u0000\u0001?\u0000\u0002<\u0000", new Object[]{"condition_", "conditionCase_", d.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                v0<h> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (h.class) {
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
