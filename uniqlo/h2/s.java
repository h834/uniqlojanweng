package h2;

import android.content.Context;
import android.os.Looper;
import androidx.media3.exoplayer.source.i;
import x2.g;

/* compiled from: ExoPlayer.java */
/* loaded from: classes.dex */
public final class s {

    /* renamed from: a, reason: collision with root package name */
    public final Context f15403a;

    /* renamed from: b, reason: collision with root package name */
    public final d2.s f15404b;

    /* renamed from: c, reason: collision with root package name */
    public wd.r<h1> f15405c;

    /* renamed from: d, reason: collision with root package name */
    public final wd.r<i.a> f15406d;

    /* renamed from: e, reason: collision with root package name */
    public wd.r<w2.n> f15407e;

    /* renamed from: f, reason: collision with root package name */
    public wd.r<l0> f15408f;

    /* renamed from: g, reason: collision with root package name */
    public final wd.r<x2.d> f15409g;
    public final wd.f<d2.b, i2.a> h;

    /* renamed from: i, reason: collision with root package name */
    public final Looper f15410i;

    /* renamed from: j, reason: collision with root package name */
    public final androidx.media3.common.b f15411j;

    /* renamed from: k, reason: collision with root package name */
    public final int f15412k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f15413l;

    /* renamed from: m, reason: collision with root package name */
    public final i1 f15414m;

    /* renamed from: n, reason: collision with root package name */
    public final long f15415n;

    /* renamed from: o, reason: collision with root package name */
    public final long f15416o;

    /* renamed from: p, reason: collision with root package name */
    public final h f15417p;

    /* renamed from: q, reason: collision with root package name */
    public final long f15418q;

    /* renamed from: r, reason: collision with root package name */
    public final long f15419r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f15420s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f15421t;

    public s(final Context context) {
        final int i10 = 0;
        n nVar = new n(context, 0);
        wd.r<i.a> rVar = new wd.r() { // from class: h2.o
            @Override // wd.r
            public final Object get() {
                x2.g gVar;
                switch (i10) {
                    case 0:
                        return new androidx.media3.exoplayer.source.d(context, new b3.j());
                    default:
                        Context context2 = context;
                        xd.n0 n0Var = x2.g.f35082n;
                        synchronized (x2.g.class) {
                            if (x2.g.f35088t == null) {
                                g.a aVar = new g.a(context2);
                                x2.g.f35088t = new x2.g(aVar.f35101a, aVar.f35102b, aVar.f35103c, aVar.f35104d, aVar.f35105e);
                            }
                            gVar = x2.g.f35088t;
                        }
                        return gVar;
                }
            }
        };
        final int i11 = 1;
        m mVar = new m(context, 1);
        r rVar2 = new r(0);
        wd.r<x2.d> rVar3 = new wd.r() { // from class: h2.o
            @Override // wd.r
            public final Object get() {
                x2.g gVar;
                switch (i11) {
                    case 0:
                        return new androidx.media3.exoplayer.source.d(context, new b3.j());
                    default:
                        Context context2 = context;
                        xd.n0 n0Var = x2.g.f35082n;
                        synchronized (x2.g.class) {
                            if (x2.g.f35088t == null) {
                                g.a aVar = new g.a(context2);
                                x2.g.f35088t = new x2.g(aVar.f35101a, aVar.f35102b, aVar.f35103c, aVar.f35104d, aVar.f35105e);
                            }
                            gVar = x2.g.f35088t;
                        }
                        return gVar;
                }
            }
        };
        a2.p pVar = new a2.p();
        context.getClass();
        this.f15403a = context;
        this.f15405c = nVar;
        this.f15406d = rVar;
        this.f15407e = mVar;
        this.f15408f = rVar2;
        this.f15409g = rVar3;
        this.h = pVar;
        int i12 = d2.y.f11361a;
        Looper myLooper = Looper.myLooper();
        this.f15410i = myLooper == null ? Looper.getMainLooper() : myLooper;
        this.f15411j = androidx.media3.common.b.f3906i;
        this.f15412k = 1;
        this.f15413l = true;
        this.f15414m = i1.f15326c;
        this.f15415n = 5000L;
        this.f15416o = 15000L;
        this.f15417p = new h(d2.y.K(20L), d2.y.K(500L), 0.999f);
        this.f15404b = d2.b.f11299a;
        this.f15418q = 500L;
        this.f15419r = 2000L;
        this.f15420s = true;
    }
}
