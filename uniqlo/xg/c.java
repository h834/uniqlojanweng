package xg;

import ac.g;
import android.content.Context;
import androidx.annotation.NonNull;
import com.google.firebase.perf.util.f;
import com.google.firebase.perf.util.h;
import com.google.firebase.perf.util.k;
import com.google.firebase.perf.util.l;
import com.google.protobuf.w;
import java.util.Random;
import java.util.concurrent.TimeUnit;
import pg.s;
import pg.t;

/* compiled from: RateLimiter.java */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final pg.a f35693a;

    /* renamed from: b, reason: collision with root package name */
    public final double f35694b;

    /* renamed from: c, reason: collision with root package name */
    public final double f35695c;

    /* renamed from: d, reason: collision with root package name */
    public final a f35696d;

    /* renamed from: e, reason: collision with root package name */
    public final a f35697e;

    /* compiled from: RateLimiter.java */
    /* loaded from: classes2.dex */
    public static class a {

        /* renamed from: k, reason: collision with root package name */
        public static final rg.a f35698k = rg.a.d();

        /* renamed from: l, reason: collision with root package name */
        public static final long f35699l = TimeUnit.SECONDS.toMicros(1);

        /* renamed from: a, reason: collision with root package name */
        public final g f35700a;

        /* renamed from: b, reason: collision with root package name */
        public final boolean f35701b;

        /* renamed from: d, reason: collision with root package name */
        public h f35703d;

        /* renamed from: g, reason: collision with root package name */
        public h f35706g;
        public h h;

        /* renamed from: i, reason: collision with root package name */
        public long f35707i;

        /* renamed from: j, reason: collision with root package name */
        public long f35708j;

        /* renamed from: e, reason: collision with root package name */
        public long f35704e = 500;

        /* renamed from: f, reason: collision with root package name */
        public double f35705f = 500;

        /* renamed from: c, reason: collision with root package name */
        public k f35702c = new k();

        public a(h hVar, g gVar, pg.a aVar, String str) {
            long k10;
            pg.h hVar2;
            long longValue;
            long k11;
            pg.g gVar2;
            long longValue2;
            s sVar;
            t tVar;
            this.f35700a = gVar;
            this.f35703d = hVar;
            if (str == "Trace") {
                k10 = aVar.k();
            } else {
                k10 = aVar.k();
            }
            long j10 = k10;
            if (str == "Trace") {
                synchronized (t.class) {
                    if (t.f27487b == null) {
                        t.f27487b = new t();
                    }
                    tVar = t.f27487b;
                }
                f<Long> l10 = aVar.l(tVar);
                if (l10.b() && pg.a.m(l10.a().longValue())) {
                    aVar.f27467c.c(l10.a().longValue(), "com.google.firebase.perf.TraceEventCountForeground");
                    longValue = l10.a().longValue();
                } else {
                    f<Long> c10 = aVar.c(tVar);
                    if (c10.b() && pg.a.m(c10.a().longValue())) {
                        longValue = c10.a().longValue();
                    } else {
                        Long l11 = 300L;
                        longValue = l11.longValue();
                    }
                }
            } else {
                synchronized (pg.h.class) {
                    if (pg.h.f27475b == null) {
                        pg.h.f27475b = new pg.h();
                    }
                    hVar2 = pg.h.f27475b;
                }
                f<Long> l12 = aVar.l(hVar2);
                if (l12.b() && pg.a.m(l12.a().longValue())) {
                    aVar.f27467c.c(l12.a().longValue(), "com.google.firebase.perf.NetworkEventCountForeground");
                    longValue = l12.a().longValue();
                } else {
                    f<Long> c11 = aVar.c(hVar2);
                    if (c11.b() && pg.a.m(c11.a().longValue())) {
                        longValue = c11.a().longValue();
                    } else {
                        Long l13 = 700L;
                        longValue = l13.longValue();
                    }
                }
            }
            TimeUnit timeUnit = TimeUnit.SECONDS;
            this.f35706g = new h(longValue, j10, timeUnit);
            this.f35707i = longValue;
            if (str == "Trace") {
                k11 = aVar.k();
            } else {
                k11 = aVar.k();
            }
            long j11 = k11;
            if (str == "Trace") {
                synchronized (s.class) {
                    if (s.f27486b == null) {
                        s.f27486b = new s();
                    }
                    sVar = s.f27486b;
                }
                f<Long> l14 = aVar.l(sVar);
                if (l14.b() && pg.a.m(l14.a().longValue())) {
                    aVar.f27467c.c(l14.a().longValue(), "com.google.firebase.perf.TraceEventCountBackground");
                    longValue2 = l14.a().longValue();
                } else {
                    f<Long> c12 = aVar.c(sVar);
                    if (c12.b() && pg.a.m(c12.a().longValue())) {
                        longValue2 = c12.a().longValue();
                    } else {
                        Long l15 = 30L;
                        longValue2 = l15.longValue();
                    }
                }
            } else {
                synchronized (pg.g.class) {
                    if (pg.g.f27474b == null) {
                        pg.g.f27474b = new pg.g();
                    }
                    gVar2 = pg.g.f27474b;
                }
                f<Long> l16 = aVar.l(gVar2);
                if (l16.b() && pg.a.m(l16.a().longValue())) {
                    aVar.f27467c.c(l16.a().longValue(), "com.google.firebase.perf.NetworkEventCountBackground");
                    longValue2 = l16.a().longValue();
                } else {
                    f<Long> c13 = aVar.c(gVar2);
                    if (c13.b() && pg.a.m(c13.a().longValue())) {
                        longValue2 = c13.a().longValue();
                    } else {
                        Long l17 = 70L;
                        longValue2 = l17.longValue();
                    }
                }
            }
            this.h = new h(longValue2, j11, timeUnit);
            this.f35708j = longValue2;
            this.f35701b = false;
        }

        /* JADX WARN: Removed duplicated region for block: B:12:0x0067 A[Catch: all -> 0x0090, TryCatch #0 {, blocks: (B:3:0x0001, B:9:0x0034, B:10:0x005c, B:12:0x0067, B:13:0x0075, B:15:0x007d, B:19:0x0082, B:21:0x0086, B:24:0x003c, B:25:0x0059, B:26:0x0046, B:27:0x0050), top: B:2:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:15:0x007d A[Catch: all -> 0x0090, TRY_LEAVE, TryCatch #0 {, blocks: (B:3:0x0001, B:9:0x0034, B:10:0x005c, B:12:0x0067, B:13:0x0075, B:15:0x007d, B:19:0x0082, B:21:0x0086, B:24:0x003c, B:25:0x0059, B:26:0x0046, B:27:0x0050), top: B:2:0x0001 }] */
        /* JADX WARN: Removed duplicated region for block: B:19:0x0082 A[Catch: all -> 0x0090, TRY_ENTER, TryCatch #0 {, blocks: (B:3:0x0001, B:9:0x0034, B:10:0x005c, B:12:0x0067, B:13:0x0075, B:15:0x007d, B:19:0x0082, B:21:0x0086, B:24:0x003c, B:25:0x0059, B:26:0x0046, B:27:0x0050), top: B:2:0x0001 }] */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final synchronized boolean a() {
            double d5;
            long nanos;
            double d10;
            double d11;
            double d12;
            this.f35700a.getClass();
            k kVar = new k();
            k kVar2 = this.f35702c;
            kVar2.getClass();
            double d13 = kVar.f10120b - kVar2.f10120b;
            h hVar = this.f35703d;
            hVar.getClass();
            int i10 = h.a.f10117a[hVar.f10116c.ordinal()];
            long j10 = hVar.f10115b;
            long j11 = hVar.f10114a;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        d10 = j11 / r5.toSeconds(j10);
                        d11 = (d13 * d10) / f35699l;
                        if (d11 > 0.0d) {
                            this.f35705f = Math.min(this.f35705f + d11, this.f35704e);
                            this.f35702c = kVar;
                        }
                        d12 = this.f35705f;
                        if (d12 < 1.0d) {
                            this.f35705f = d12 - 1.0d;
                            return true;
                        }
                        if (this.f35701b) {
                            f35698k.f("Exceeded log rate limit, dropping the log.");
                        }
                        return false;
                    }
                    d5 = j11 / j10;
                    nanos = TimeUnit.SECONDS.toMillis(1L);
                } else {
                    d5 = j11 / j10;
                    nanos = TimeUnit.SECONDS.toMicros(1L);
                }
            } else {
                d5 = j11 / j10;
                nanos = TimeUnit.SECONDS.toNanos(1L);
            }
            d10 = d5 * nanos;
            d11 = (d13 * d10) / f35699l;
            if (d11 > 0.0d) {
            }
            d12 = this.f35705f;
            if (d12 < 1.0d) {
            }
        }
    }

    public c(@NonNull Context context, h hVar) {
        boolean z10;
        g gVar = new g();
        double nextDouble = new Random().nextDouble();
        double nextDouble2 = new Random().nextDouble();
        pg.a e10 = pg.a.e();
        this.f35696d = null;
        this.f35697e = null;
        boolean z11 = false;
        if (0.0d <= nextDouble && nextDouble < 1.0d) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (0.0d <= nextDouble2 && nextDouble2 < 1.0d) {
                z11 = true;
            }
            if (z11) {
                this.f35694b = nextDouble;
                this.f35695c = nextDouble2;
                this.f35693a = e10;
                this.f35696d = new a(hVar, gVar, e10, "Trace");
                this.f35697e = new a(hVar, gVar, e10, "Network");
                l.a(context);
                return;
            }
            throw new IllegalArgumentException("Fragment sampling bucket ID should be in range [0.0, 1.0).");
        }
        throw new IllegalArgumentException("Sampling bucket ID should be in range [0.0, 1.0).");
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static boolean a(w.e eVar) {
        if (eVar.size() <= 0 || ((yg.k) eVar.get(0)).J() <= 0 || ((yg.k) eVar.get(0)).I() != yg.l.GAUGES_AND_SYSTEM_EVENTS) {
            return false;
        }
        return true;
    }
}
