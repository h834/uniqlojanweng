package rh;

import com.google.protobuf.a1;
import com.google.protobuf.o0;
import com.google.protobuf.u;
import com.google.protobuf.v0;
import com.google.protobuf.w;
import com.google.protobuf.z0;

/* compiled from: CampaignImpressionList.java */
/* loaded from: classes2.dex */
public final class b extends u<b, C0411b> implements o0 {
    public static final int ALREADY_SEEN_CAMPAIGNS_FIELD_NUMBER = 1;
    private static final b DEFAULT_INSTANCE;
    private static volatile v0<b> PARSER;
    private w.e<rh.a> alreadySeenCampaigns_ = z0.f10497d;

    /* compiled from: CampaignImpressionList.java */
    /* loaded from: classes2.dex */
    public static /* synthetic */ class a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f29685a;

        static {
            int[] iArr = new int[u.f.values().length];
            f29685a = iArr;
            try {
                iArr[u.f.NEW_MUTABLE_INSTANCE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                f29685a[u.f.NEW_BUILDER.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                f29685a[u.f.BUILD_MESSAGE_INFO.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                f29685a[u.f.GET_DEFAULT_INSTANCE.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                f29685a[u.f.GET_PARSER.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                f29685a[u.f.GET_MEMOIZED_IS_INITIALIZED.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                f29685a[u.f.SET_MEMOIZED_IS_INITIALIZED.ordinal()] = 7;
            } catch (NoSuchFieldError unused7) {
            }
        }
    }

    /* compiled from: CampaignImpressionList.java */
    /* renamed from: rh.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0411b extends u.a<b, C0411b> implements o0 {
        public C0411b() {
            super(b.DEFAULT_INSTANCE);
        }
    }

    static {
        b bVar = new b();
        DEFAULT_INSTANCE = bVar;
        u.E(b.class, bVar);
    }

    public static void G(rh.a aVar, b bVar) {
        bVar.getClass();
        aVar.getClass();
        w.e<rh.a> eVar = bVar.alreadySeenCampaigns_;
        if (!eVar.g()) {
            bVar.alreadySeenCampaigns_ = u.D(eVar);
        }
        bVar.alreadySeenCampaigns_.add(aVar);
    }

    public static b I() {
        return DEFAULT_INSTANCE;
    }

    public static C0411b J() {
        return DEFAULT_INSTANCE.v();
    }

    public static C0411b K(b bVar) {
        C0411b v4 = DEFAULT_INSTANCE.v();
        v4.t(bVar);
        return v4;
    }

    public static v0<b> L() {
        return DEFAULT_INSTANCE.y();
    }

    public final w.e H() {
        return this.alreadySeenCampaigns_;
    }

    @Override // com.google.protobuf.u
    public final Object w(u.f fVar) {
        switch (a.f29685a[fVar.ordinal()]) {
            case 1:
                return new b();
            case 2:
                return new C0411b();
            case 3:
                return new a1(DEFAULT_INSTANCE, "\u0000\u0001\u0000\u0000\u0001\u0001\u0001\u0000\u0001\u0000\u0001\u001b", new Object[]{"alreadySeenCampaigns_", rh.a.class});
            case 4:
                return DEFAULT_INSTANCE;
            case 5:
                v0<b> v0Var = PARSER;
                if (v0Var == null) {
                    synchronized (b.class) {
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
