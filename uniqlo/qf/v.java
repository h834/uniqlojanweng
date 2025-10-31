package qf;

import com.google.protobuf.a1;
import com.google.protobuf.o0;
import com.google.protobuf.u;
import com.google.protobuf.v0;

/* compiled from: MessagesProto.java */
/* loaded from: classes2.dex */
public final class v extends com.google.protobuf.u<v, a> implements o0 {
    public static final int BACKGROUND_HEX_COLOR_FIELD_NUMBER = 5;
    public static final int BODY_FIELD_NUMBER = 2;
    private static final v DEFAULT_INSTANCE;
    public static final int LANDSCAPE_IMAGE_URL_FIELD_NUMBER = 4;
    private static volatile v0<v> PARSER = null;
    public static final int PORTRAIT_IMAGE_URL_FIELD_NUMBER = 3;
    public static final int PRIMARY_ACTION_BUTTON_FIELD_NUMBER = 6;
    public static final int PRIMARY_ACTION_FIELD_NUMBER = 7;
    public static final int SECONDARY_ACTION_BUTTON_FIELD_NUMBER = 8;
    public static final int SECONDARY_ACTION_FIELD_NUMBER = 9;
    public static final int TITLE_FIELD_NUMBER = 1;
    private int bitField0_;
    private z body_;
    private u primaryActionButton_;
    private s primaryAction_;
    private u secondaryActionButton_;
    private s secondaryAction_;
    private z title_;
    private String portraitImageUrl_ = "";
    private String landscapeImageUrl_ = "";
    private String backgroundHexColor_ = "";

    /* compiled from: MessagesProto.java */
    /* loaded from: classes2.dex */
    public static final class a extends u.a<v, a> implements o0 {
        public a() {
            super(v.DEFAULT_INSTANCE);
        }
    }

    static {
        v vVar = new v();
        DEFAULT_INSTANCE = vVar;
        com.google.protobuf.u.E(v.class, vVar);
    }

    public static v I() {
        return DEFAULT_INSTANCE;
    }

    public final String G() {
        return this.backgroundHexColor_;
    }

    public final z H() {
        z zVar = this.body_;
        if (zVar == null) {
            return z.G();
        }
        return zVar;
    }

    public final String J() {
        return this.landscapeImageUrl_;
    }

    public final String K() {
        return this.portraitImageUrl_;
    }

    public final s L() {
        s sVar = this.primaryAction_;
        if (sVar == null) {
            return s.H();
        }
        return sVar;
    }

    public final u M() {
        u uVar = this.primaryActionButton_;
        if (uVar == null) {
            return u.H();
        }
        return uVar;
    }

    public final s N() {
        s sVar = this.secondaryAction_;
        if (sVar == null) {
            return s.H();
        }
        return sVar;
    }

    public final u O() {
        u uVar = this.secondaryActionButton_;
        if (uVar == null) {
            return u.H();
        }
        return uVar;
    }

    public final z P() {
        z zVar = this.title_;
        if (zVar == null) {
            return z.G();
        }
        return zVar;
    }

    public final boolean Q() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    public final boolean R() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    public final boolean S() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    public final boolean T() {
        if ((this.bitField0_ & 32) != 0) {
            return true;
        }
        return false;
    }

    public final boolean U() {
        if ((this.bitField0_ & 16) != 0) {
            return true;
        }
        return false;
    }

    public final boolean V() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (r.f28480a[fVar.ordinal()]) {
            case 1:
                return new v();
            case 2:
                return new a();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0000\t\u0000\u0001\u0001\t\t\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003Ȉ\u0004Ȉ\u0005Ȉ\u0006ဉ\u0002\u0007ဉ\u0003\bဉ\u0004\tဉ\u0005", new Object[]{"bitField0_", "title_", "body_", "portraitImageUrl_", "landscapeImageUrl_", "backgroundHexColor_", "primaryActionButton_", "primaryAction_", "secondaryActionButton_", "secondaryAction_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                v0<v> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (v.class) {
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
