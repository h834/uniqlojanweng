package yg;

import com.google.protobuf.a1;
import com.google.protobuf.g0;
import com.google.protobuf.h0;
import com.google.protobuf.o0;
import com.google.protobuf.o1;
import com.google.protobuf.u;
import com.google.protobuf.v0;
import com.google.protobuf.w;
import com.google.protobuf.z0;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;

/* compiled from: TraceMetric.java */
/* loaded from: classes2.dex */
public final class m extends u<m, b> implements o0 {
    public static final int CLIENT_START_TIME_US_FIELD_NUMBER = 4;
    public static final int COUNTERS_FIELD_NUMBER = 6;
    public static final int CUSTOM_ATTRIBUTES_FIELD_NUMBER = 8;
    private static final m DEFAULT_INSTANCE;
    public static final int DURATION_US_FIELD_NUMBER = 5;
    public static final int IS_AUTO_FIELD_NUMBER = 2;
    public static final int NAME_FIELD_NUMBER = 1;
    private static volatile v0<m> PARSER = null;
    public static final int PERF_SESSIONS_FIELD_NUMBER = 9;
    public static final int SUBTRACES_FIELD_NUMBER = 7;
    private int bitField0_;
    private long clientStartTimeUs_;
    private h0<String, Long> counters_;
    private h0<String, String> customAttributes_;
    private long durationUs_;
    private boolean isAuto_;
    private String name_;
    private w.e<k> perfSessions_;
    private w.e<m> subtraces_;

    /* compiled from: TraceMetric.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37535a;

        static {
            int[] iArr = new int[u.f.values().length];
            f37535a = iArr;
            try {
                iArr[u.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37535a[u.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37535a[u.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37535a[u.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37535a[u.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37535a[u.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37535a[u.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: TraceMetric.java */
    /* loaded from: classes2.dex */
    public static final class b extends u.a<m, b> implements o0 {
        public b() {
            super(m.DEFAULT_INSTANCE);
        }

        public final void v(m mVar) {
            s();
            m.I((m) this.f10483b, mVar);
        }

        public final void w(long j10, String str) {
            str.getClass();
            s();
            m.H((m) this.f10483b).put(str, Long.valueOf(j10));
        }

        public final void x(long j10) {
            s();
            m.N((m) this.f10483b, j10);
        }

        public final void y(long j10) {
            s();
            m.O((m) this.f10483b, j10);
        }

        public final void z(String str) {
            s();
            m.G((m) this.f10483b, str);
        }
    }

    /* compiled from: TraceMetric.java */
    /* loaded from: classes2.dex */
    public static final class c {

        /* renamed from: a, reason: collision with root package name */
        public static final g0<String, Long> f37536a = new g0<>(o1.STRING, o1.INT64, 0L);
    }

    /* compiled from: TraceMetric.java */
    /* loaded from: classes2.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public static final g0<String, String> f37537a;

        static {
            o1 o1Var = o1.STRING;
            f37537a = new g0<>(o1Var, o1Var, "");
        }
    }

    static {
        m mVar = new m();
        DEFAULT_INSTANCE = mVar;
        u.E(m.class, mVar);
    }

    public m() {
        h0 h0Var = h0.f10409b;
        this.counters_ = h0Var;
        this.customAttributes_ = h0Var;
        this.name_ = "";
        z0<Object> z0Var = z0.f10497d;
        this.subtraces_ = z0Var;
        this.perfSessions_ = z0Var;
    }

    public static void G(m mVar, String str) {
        mVar.getClass();
        str.getClass();
        mVar.bitField0_ |= 1;
        mVar.name_ = str;
    }

    public static h0 H(m mVar) {
        h0<String, Long> h0Var = mVar.counters_;
        if (!h0Var.f10410a) {
            mVar.counters_ = h0Var.f();
        }
        return mVar.counters_;
    }

    public static void I(m mVar, m mVar2) {
        mVar.getClass();
        mVar2.getClass();
        w.e<m> eVar = mVar.subtraces_;
        if (!eVar.g()) {
            mVar.subtraces_ = u.D(eVar);
        }
        mVar.subtraces_.add(mVar2);
    }

    public static void J(m mVar, ArrayList arrayList) {
        w.e<m> eVar = mVar.subtraces_;
        if (!eVar.g()) {
            mVar.subtraces_ = u.D(eVar);
        }
        com.google.protobuf.a.a(arrayList, mVar.subtraces_);
    }

    public static h0 K(m mVar) {
        h0<String, String> h0Var = mVar.customAttributes_;
        if (!h0Var.f10410a) {
            mVar.customAttributes_ = h0Var.f();
        }
        return mVar.customAttributes_;
    }

    public static void L(m mVar, k kVar) {
        mVar.getClass();
        w.e<k> eVar = mVar.perfSessions_;
        if (!eVar.g()) {
            mVar.perfSessions_ = u.D(eVar);
        }
        mVar.perfSessions_.add(kVar);
    }

    public static void M(m mVar, List list) {
        w.e<k> eVar = mVar.perfSessions_;
        if (!eVar.g()) {
            mVar.perfSessions_ = u.D(eVar);
        }
        com.google.protobuf.a.a(list, mVar.perfSessions_);
    }

    public static void N(m mVar, long j10) {
        mVar.bitField0_ |= 4;
        mVar.clientStartTimeUs_ = j10;
    }

    public static void O(m mVar, long j10) {
        mVar.bitField0_ |= 8;
        mVar.durationUs_ = j10;
    }

    public static m T() {
        return DEFAULT_INSTANCE;
    }

    public static b Z() {
        return DEFAULT_INSTANCE.v();
    }

    public final boolean P() {
        return this.customAttributes_.containsKey("Hosting_activity");
    }

    public final int Q() {
        return this.counters_.size();
    }

    public final Map<String, Long> R() {
        return Collections.unmodifiableMap(this.counters_);
    }

    public final Map<String, String> S() {
        return Collections.unmodifiableMap(this.customAttributes_);
    }

    public final long U() {
        return this.durationUs_;
    }

    public final String V() {
        return this.name_;
    }

    public final w.e W() {
        return this.perfSessions_;
    }

    public final w.e X() {
        return this.subtraces_;
    }

    public final boolean Y() {
        if ((this.bitField0_ & 4) != 0) {
            return true;
        }
        return false;
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (a.f37535a[fVar.ordinal()]) {
            case 1:
                return new m();
            case 2:
                return new b();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0001\b\u0000\u0001\u0001\t\b\u0002\u0002\u0000\u0001ဈ\u0000\u0002ဇ\u0001\u0004ဂ\u0002\u0005ဂ\u0003\u00062\u0007\u001b\b2\t\u001b", new Object[]{"bitField0_", "name_", "isAuto_", "clientStartTimeUs_", "durationUs_", "counters_", c.f37536a, "subtraces_", m.class, "customAttributes_", d.f37537a, "perfSessions_", k.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                v0<m> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (m.class) {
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
