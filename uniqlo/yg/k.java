package yg;

import com.google.protobuf.a1;
import com.google.protobuf.o0;
import com.google.protobuf.u;
import com.google.protobuf.v;
import com.google.protobuf.v0;
import com.google.protobuf.w;
import com.google.protobuf.x;
import java.util.Arrays;

/* compiled from: PerfSession.java */
/* loaded from: classes2.dex */
public final class k extends u<k, c> implements o0 {
    private static final k DEFAULT_INSTANCE;
    private static volatile v0<k> PARSER = null;
    public static final int SESSION_ID_FIELD_NUMBER = 1;
    public static final int SESSION_VERBOSITY_FIELD_NUMBER = 2;
    private static final x<Integer, l> sessionVerbosity_converter_ = new a();
    private int bitField0_;
    private String sessionId_ = "";
    private w.d sessionVerbosity_ = v.f10487d;

    /* compiled from: PerfSession.java */
    /* loaded from: classes2.dex */
    public class a implements x<Integer, l> {
    }

    /* compiled from: PerfSession.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f37533a;

        static {
            int[] iArr = new int[u.f.values().length];
            f37533a = iArr;
            try {
                iArr[u.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f37533a[u.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f37533a[u.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f37533a[u.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f37533a[u.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f37533a[u.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f37533a[u.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: PerfSession.java */
    /* loaded from: classes2.dex */
    public static final class c extends u.a<k, c> implements o0 {
        public c() {
            super(k.DEFAULT_INSTANCE);
        }
    }

    static {
        k kVar = new k();
        DEFAULT_INSTANCE = kVar;
        u.E(k.class, kVar);
    }

    public static void G(k kVar, String str) {
        kVar.getClass();
        str.getClass();
        kVar.bitField0_ |= 1;
        kVar.sessionId_ = str;
    }

    public static void H(k kVar, l lVar) {
        int i10;
        kVar.getClass();
        lVar.getClass();
        w.e eVar = kVar.sessionVerbosity_;
        if (!((com.google.protobuf.c) eVar).f10337a) {
            int size = eVar.size();
            if (size == 0) {
                i10 = 10;
            } else {
                i10 = size * 2;
            }
            v vVar = (v) eVar;
            if (i10 >= vVar.f10489c) {
                kVar.sessionVerbosity_ = new v(Arrays.copyOf(vVar.f10488b, i10), vVar.f10489c, true);
            } else {
                throw new IllegalArgumentException();
            }
        }
        ((v) kVar.sessionVerbosity_).h(lVar.getNumber());
    }

    public static c K() {
        return DEFAULT_INSTANCE.v();
    }

    public final l I() {
        l forNumber = l.forNumber(((v) this.sessionVerbosity_).j(0));
        if (forNumber == null) {
            return l.SESSION_VERBOSITY_NONE;
        }
        return forNumber;
    }

    public final int J() {
        return this.sessionVerbosity_.size();
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (b.f37533a[fVar.ordinal()]) {
            case 1:
                return new k();
            case 2:
                return new c();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0001\u0002\u0000\u0001\u0001\u0002\u0002\u0000\u0001\u0000\u0001ဈ\u0000\u0002ࠞ", new Object[]{"bitField0_", "sessionId_", "sessionVerbosity_", l.internalGetVerifier()});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                v0<k> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (k.class) {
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
