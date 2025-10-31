package qf;

import com.google.protobuf.a1;
import com.google.protobuf.o0;
import com.google.protobuf.u;
import com.google.protobuf.v0;

/* compiled from: MessagesProto.java */
/* loaded from: classes2.dex */
public final class u extends com.google.protobuf.u<u, a> implements o0 {
    public static final int BUTTON_HEX_COLOR_FIELD_NUMBER = 2;
    private static final u DEFAULT_INSTANCE;
    private static volatile v0<u> PARSER = null;
    public static final int TEXT_FIELD_NUMBER = 1;
    private int bitField0_;
    private String buttonHexColor_ = "";
    private z text_;

    /* compiled from: MessagesProto.java */
    /* loaded from: classes2.dex */
    public static final class a extends u.a<u, a> implements o0 {
        public a() {
            super(u.DEFAULT_INSTANCE);
        }
    }

    static {
        u uVar = new u();
        DEFAULT_INSTANCE = uVar;
        com.google.protobuf.u.E(u.class, uVar);
    }

    public static u H() {
        return DEFAULT_INSTANCE;
    }

    public final String G() {
        return this.buttonHexColor_;
    }

    public final z I() {
        z zVar = this.text_;
        if (zVar == null) {
            return z.G();
        }
        return zVar;
    }

    public final boolean J() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (r.f28480a[fVar.ordinal()]) {
            case 1:
                return new u();
            case 2:
                return new a();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0000\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0000\u0000\u0001ဉ\u0000\u0002Ȉ", new Object[]{"bitField0_", "text_", "buttonHexColor_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                v0<u> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (u.class) {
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
