package i2;

import android.media.metrics.LogSessionId;

/* compiled from: PlayerId.java */
/* loaded from: classes.dex */
public final class i0 {

    /* renamed from: a, reason: collision with root package name */
    public final a f16847a;

    /* compiled from: PlayerId.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int f16848b = 0;

        /* renamed from: a, reason: collision with root package name */
        public final LogSessionId f16849a;

        static {
            LogSessionId unused;
            unused = LogSessionId.LOG_SESSION_ID_NONE;
        }

        public a(LogSessionId logSessionId) {
            this.f16849a = logSessionId;
        }
    }

    static {
        if (d2.y.f11361a < 31) {
            new i0();
        } else {
            int i10 = a.f16848b;
        }
    }

    public i0() {
        this((a) null);
        ac.g.i(d2.y.f11361a < 31);
    }

    public i0(LogSessionId logSessionId) {
        this(new a(logSessionId));
    }

    public i0(a aVar) {
        this.f16847a = aVar;
    }
}
