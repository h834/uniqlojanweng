package yg;

import com.google.protobuf.a1;
import com.google.protobuf.u;
import com.google.protobuf.v0;

/* compiled from: PerfMetric.java */
/* loaded from: classes2.dex */
public final class i extends u<i, b> implements j {
    public static final int APPLICATION_INFO_FIELD_NUMBER = 1;
    private static final i DEFAULT_INSTANCE;
    public static final int GAUGE_METRIC_FIELD_NUMBER = 4;
    public static final int NETWORK_REQUEST_METRIC_FIELD_NUMBER = 3;
    private static volatile v0<i> PARSER = null;
    public static final int TRACE_METRIC_FIELD_NUMBER = 2;
    public static final int TRANSPORT_INFO_FIELD_NUMBER = 5;
    private c applicationInfo_;
    private int bitField0_;
    private g gaugeMetric_;
    private h networkRequestMetric_;
    private m traceMetric_;
    private n transportInfo_;

    /* compiled from: PerfMetric.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37532a;

        static {
            int[] iArr = new int[u.f.values().length];
            f37532a = iArr;
            try {
                iArr[u.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37532a[u.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37532a[u.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37532a[u.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37532a[u.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37532a[u.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37532a[u.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: PerfMetric.java */
    /* loaded from: classes2.dex */
    public static final class b extends u.a<i, b> implements j {
        public b() {
            super(i.DEFAULT_INSTANCE);
        }

        @Override // yg.j
        public final boolean i() {
            return ((i) this.f10483b).i();
        }

        @Override // yg.j
        public final boolean k() {
            return ((i) this.f10483b).k();
        }

        @Override // yg.j
        public final m l() {
            return ((i) this.f10483b).l();
        }

        @Override // yg.j
        public final boolean m() {
            return ((i) this.f10483b).m();
        }

        @Override // yg.j
        public final h n() {
            return ((i) this.f10483b).n();
        }

        @Override // yg.j
        public final g o() {
            return ((i) this.f10483b).o();
        }
    }

    static {
        i iVar = new i();
        DEFAULT_INSTANCE = iVar;
        u.E(i.class, iVar);
    }

    public static void G(i iVar, c cVar) {
        iVar.getClass();
        iVar.applicationInfo_ = cVar;
        iVar.bitField0_ |= 1;
    }

    public static void H(i iVar, g gVar) {
        iVar.getClass();
        gVar.getClass();
        iVar.gaugeMetric_ = gVar;
        iVar.bitField0_ |= 8;
    }

    public static void I(i iVar, m mVar) {
        iVar.getClass();
        mVar.getClass();
        iVar.traceMetric_ = mVar;
        iVar.bitField0_ |= 2;
    }

    public static void J(i iVar, h hVar) {
        iVar.getClass();
        hVar.getClass();
        iVar.networkRequestMetric_ = hVar;
        iVar.bitField0_ |= 4;
    }

    public static b M() {
        return DEFAULT_INSTANCE.v();
    }

    public final c K() {
        c cVar = this.applicationInfo_;
        if (cVar == null) {
            return c.M();
        }
        return cVar;
    }

    public final boolean L() {
        if ((this.bitField0_ & 1) != 0) {
            return true;
        }
        return false;
    }

    @Override // yg.j
    public final boolean i() {
        if ((this.bitField0_ & 8) != 0) {
            return true;
        }
        return false;
    }

    @Override // yg.j
    public final boolean k() {
        if ((this.bitField0_ & 2) != 0) {
            return true;
        }
        return false;
    }

    @Override // yg.j
    public final m l() {
        m mVar = this.traceMetric_;
        if (mVar == null) {
            return m.T();
        }
        return mVar;
    }

    @Override // yg.j
    public final boolean m() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    @Override // yg.j
    public final h n() {
        h hVar = this.networkRequestMetric_;
        if (hVar == null) {
            return h.U();
        }
        return hVar;
    }

    @Override // yg.j
    public final g o() {
        g gVar = this.gaugeMetric_;
        if (gVar == null) {
            return g.M();
        }
        return gVar;
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (a.f37532a[fVar.ordinal()]) {
            case 1:
                return new i();
            case 2:
                return new b();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0001\u0005\u0000\u0001\u0001\u0005\u0005\u0000\u0000\u0000\u0001ဉ\u0000\u0002ဉ\u0001\u0003ဉ\u0002\u0004ဉ\u0003\u0005ဉ\u0004", new Object[]{"bitField0_", "applicationInfo_", "traceMetric_", "networkRequestMetric_", "gaugeMetric_", "transportInfo_"});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                v0<i> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (i.class) {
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
