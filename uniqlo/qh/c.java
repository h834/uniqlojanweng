package qh;

import com.google.protobuf.a1;
import com.google.protobuf.g0;
import com.google.protobuf.h0;
import com.google.protobuf.o0;
import com.google.protobuf.o1;
import com.google.protobuf.u;
import com.google.protobuf.v0;
import com.google.protobuf.w;
import com.google.protobuf.z0;
import java.util.Collections;
import java.util.Map;
import qf.e;
import qf.h;
import qf.w;

/* compiled from: CampaignProto.java */
/* loaded from: classes2.dex */
public final class c extends u<c, a> implements o0 {
    public static final int CONTENT_FIELD_NUMBER = 3;
    public static final int DATA_BUNDLE_FIELD_NUMBER = 8;
    private static final c DEFAULT_INSTANCE;
    public static final int EXPERIMENTAL_PAYLOAD_FIELD_NUMBER = 2;
    public static final int IS_TEST_CAMPAIGN_FIELD_NUMBER = 7;
    private static volatile v0<c> PARSER = null;
    public static final int PRIORITY_FIELD_NUMBER = 4;
    public static final int TRIGGERING_CONDITIONS_FIELD_NUMBER = 5;
    public static final int VANILLA_PAYLOAD_FIELD_NUMBER = 1;
    private int bitField0_;
    private w content_;
    private boolean isTestCampaign_;
    private Object payload_;
    private e priority_;
    private int payloadCase_ = 0;
    private h0<String, String> dataBundle_ = h0.f10409b;
    private w.e<h> triggeringConditions_ = z0.f10497d;

    /* compiled from: CampaignProto.java */
    /* loaded from: classes2.dex */
    public static final class a extends u.a<c, a> implements o0 {
        public a() {
            super(c.DEFAULT_INSTANCE);
        }
    }

    /* compiled from: CampaignProto.java */
    /* loaded from: classes2.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public static final g0<String, String> f28490a;

        static {
            o1 o1Var = o1.STRING;
            f28490a = new g0<>(o1Var, o1Var, "");
        }
    }

    /* compiled from: CampaignProto.java */
    /* renamed from: qh.c$c, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public enum EnumC0386c {
        VANILLA_PAYLOAD(1),
        EXPERIMENTAL_PAYLOAD(2),
        PAYLOAD_NOT_SET(0);

        private final int value;

        EnumC0386c(int i10) {
            this.value = i10;
        }

        public static EnumC0386c forNumber(int i10) {
            if (i10 != 0) {
                if (i10 != 1) {
                    if (i10 != 2) {
                        return null;
                    }
                    return EXPERIMENTAL_PAYLOAD;
                }
                return VANILLA_PAYLOAD;
            }
            return PAYLOAD_NOT_SET;
        }

        public int getNumber() {
            return this.value;
        }

        @Deprecated
        public static EnumC0386c valueOf(int i10) {
            return forNumber(i10);
        }
    }

    static {
        c cVar = new c();
        DEFAULT_INSTANCE = cVar;
        u.E(c.class, cVar);
    }

    public final qf.w G() {
        qf.w wVar = this.content_;
        if (wVar == null) {
            return qf.w.I();
        }
        return wVar;
    }

    public final Map<String, String> H() {
        return Collections.unmodifiableMap(this.dataBundle_);
    }

    public final qh.b I() {
        if (this.payloadCase_ == 2) {
            return (qh.b) this.payload_;
        }
        return qh.b.K();
    }

    public final boolean J() {
        return this.isTestCampaign_;
    }

    public final EnumC0386c K() {
        return EnumC0386c.forNumber(this.payloadCase_);
    }

    public final e L() {
        e eVar = this.priority_;
        if (eVar == null) {
            return e.G();
        }
        return eVar;
    }

    public final w.e M() {
        return this.triggeringConditions_;
    }

    public final d N() {
        if (this.payloadCase_ == 1) {
            return (d) this.payload_;
        }
        return d.K();
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (qh.a.f28489a[fVar.ordinal()]) {
            case 1:
                return new c();
            case 2:
                return new a();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0000\u0007\u0001\u0001\u0001\b\u0007\u0001\u0001\u0000\u0001<\u0000\u0002<\u0000\u0003ဉ\u0000\u0004ဉ\u0001\u0005\u001b\u0007\u0007\b2", new Object[]{"payload_", "payloadCase_", "bitField0_", d.class, qh.b.class, "content_", "priority_", "triggeringConditions_", h.class, "isTestCampaign_", "dataBundle_", b.f28490a});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                v0<c> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (c.class) {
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
