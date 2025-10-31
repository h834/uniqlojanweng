package qf;

import com.google.protobuf.a1;
import com.google.protobuf.o0;
import com.google.protobuf.u;
import com.google.protobuf.v0;

/* compiled from: MessagesProto.java */
/* loaded from: classes2.dex */
public final class y extends com.google.protobuf.u<y, a> implements o0 {
    public static final int ACTION_BUTTON_FIELD_NUMBER = 4;
    public static final int ACTION_FIELD_NUMBER = 5;
    public static final int BACKGROUND_HEX_COLOR_FIELD_NUMBER = 6;
    public static final int BODY_FIELD_NUMBER = 2;
    private static final y DEFAULT_INSTANCE;
    public static final int IMAGE_URL_FIELD_NUMBER = 3;
    private static volatile v0<y> PARSER = null;
    public static final int TITLE_FIELD_NUMBER = 1;
    private u actionButton_;
    private s action_;
    private int bitField0_;
    private z body_;
    private z title_;
    private String imageUrl_ = "";
    private String backgroundHexColor_ = "";

    /* compiled from: MessagesProto.java */
    /* loaded from: classes2.dex */
    public static final class a extends u.a<y, a> implements o0 {
        public a() {
            super(y.DEFAULT_INSTANCE);
        }
    }

    static {
        y yVar = new y();
        DEFAULT_INSTANCE = yVar;
        com.google.protobuf.u.E(y.class, yVar);
    }

    public static y K() {
        return DEFAULT_INSTANCE;
    }

    public final s G() {
        s sVar = this.action_;
        if (sVar == null) {
            return s.H();
        }
        return sVar;
    }

    public final u H() {
        u uVar = this.actionButton_;
        if (uVar == null) {
            return u.H();
        }
        return uVar;
    }

    public final String I() {
        return this.backgroundHexColor_;
    }

    public final z J() {
        z zVar = this.body_;
        if (zVar == null) {
            return z.G();
        }
        return zVar;
    }

    public final String L() {
        return this.imageUrl_;
    }

    public final z M() {
        z zVar = this.title_;
        if (zVar == null) {
            return z.G();
        }
        return zVar;
    }

    public final boolean N() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean O() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean P() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (r.f28480a[fVar.ordinal()]) {
            case 1:
                return new y();
            case 2:
                return new a();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0000\u0006\u0000\u0001\u0001\u0006\u0006\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003Ȉ\u0004ဉ\u0002\u0005ဉ\u0003\u0006Ȉ", new Object[]{"bitField0_", "title_", "body_", "imageUrl_", "actionButton_", "action_", "backgroundHexColor_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                v0<y> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (y.class) {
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
