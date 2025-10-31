package qf;

import com.google.protobuf.a1;
import com.google.protobuf.o0;
import com.google.protobuf.u;
import com.google.protobuf.v0;

/* compiled from: MessagesProto.java */
/* loaded from: classes2.dex */
public final class w extends com.google.protobuf.u<w, a> implements o0 {
    public static final int BANNER_FIELD_NUMBER = 1;
    public static final int CARD_FIELD_NUMBER = 4;
    private static final w DEFAULT_INSTANCE;
    public static final int IMAGE_ONLY_FIELD_NUMBER = 3;
    public static final int MODAL_FIELD_NUMBER = 2;
    private static volatile v0<w> PARSER;
    private int messageDetailsCase_ = 0;
    private Object messageDetails_;

    /* compiled from: MessagesProto.java */
    /* loaded from: classes2.dex */
    public static final class a extends u.a<w, a> implements o0 {
        public a() {
            super(w.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: MessagesProto.java */
    /* loaded from: classes2.dex */
    public enum b {
        BANNER(1),
        MODAL(2),
        IMAGE_ONLY(3),
        CARD(4),
        MESSAGEDETAILS_NOT_SET(0);

        private final int value;

        b(int i10) {
            this.value = i10;
        }

        public static b forNumber(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        if (i10 != 3) {
                            if (i10 != 4) {
                                return null;
                            }
                            return CARD;
                        }
                        return IMAGE_ONLY;
                    }
                    return MODAL;
                }
                return BANNER;
            }
            return MESSAGEDETAILS_NOT_SET;
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static b valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        w wVar = new w();
        DEFAULT_INSTANCE = wVar;
        com.google.protobuf.u.E(w.class, wVar);
    }

    public static w I() {
        return DEFAULT_INSTANCE;
    }

    public final t G() {
        if (this.messageDetailsCase_ == 1) {
            return (t) this.messageDetails_;
        }
        return t.J();
    }

    public final v H() {
        if (this.messageDetailsCase_ == 4) {
            return (v) this.messageDetails_;
        }
        return v.I();
    }

    public final x J() {
        if (this.messageDetailsCase_ == 3) {
            return (x) this.messageDetails_;
        }
        return x.H();
    }

    public final b K() {
        return b.forNumber(this.messageDetailsCase_);
    }

    public final y L() {
        if (this.messageDetailsCase_ == 2) {
            return (y) this.messageDetails_;
        }
        return y.K();
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (r.f28480a[fVar.ordinal()]) {
            case 1:
                return new w();
            case 2:
                return new a();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0000\u0004\u0001\u0000\u0001\u0004\u0004\u0000\u0000\u0000\u0001<\u0000\u0002<\u0000\u0003<\u0000\u0004<\u0000", new Object[]{"messageDetails_", "messageDetailsCase_", t.class, y.class, x.class, v.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                v0<w> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (w.class) {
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
