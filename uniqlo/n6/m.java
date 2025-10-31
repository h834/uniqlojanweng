package n6;

import android.os.SystemClock;
import android.util.Log;
import i7.a;
import java.io.File;
import java.util.Map;
import java.util.concurrent.Executor;
import n6.c;
import n6.j;
import n6.q;
import p6.a;
import p6.h;

/* compiled from: Engine.java */
/* loaded from: classes.dex */
public final class m implements o, h.a, q.a {
    public static final boolean h = Log.isLoggable("Engine", 2);

    /* renamed from: a, reason: collision with root package name */
    public final s f24185a;

    /* renamed from: b, reason: collision with root package name */
    public final rg.b f24186b;

    /* renamed from: c, reason: collision with root package name */
    public final p6.h f24187c;

    /* renamed from: d, reason: collision with root package name */
    public final b f24188d;

    /* renamed from: e, reason: collision with root package name */
    public final y f24189e;

    /* renamed from: f, reason: collision with root package name */
    public final a f24190f;

    /* renamed from: g, reason: collision with root package name */
    public final n6.c f24191g;

    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    public static class a {

        /* renamed from: a, reason: collision with root package name */
        public final j.e f24192a;

        /* renamed from: b, reason: collision with root package name */
        public final a.c f24193b = i7.a.a(150, new C0324a());

        /* renamed from: c, reason: collision with root package name */
        public int f24194c;

        /* compiled from: Engine.java */
        /* renamed from: n6.m$a$a, reason: collision with other inner class name */
        /* loaded from: classes.dex */
        public class C0324a implements a.b<j<?>> {
            public C0324a() {
            }

            @Override // i7.a.b
            public final j<?> create() {
                a aVar = a.this;
                return new j<>(aVar.f24192a, aVar.f24193b);
            }
        }

        public a(c cVar) {
            this.f24192a = cVar;
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    public static class b {

        /* renamed from: a, reason: collision with root package name */
        public final q6.a f24196a;

        /* renamed from: b, reason: collision with root package name */
        public final q6.a f24197b;

        /* renamed from: c, reason: collision with root package name */
        public final q6.a f24198c;

        /* renamed from: d, reason: collision with root package name */
        public final q6.a f24199d;

        /* renamed from: e, reason: collision with root package name */
        public final o f24200e;

        /* renamed from: f, reason: collision with root package name */
        public final q.a f24201f;

        /* renamed from: g, reason: collision with root package name */
        public final a.c f24202g = i7.a.a(150, new a());

        /* compiled from: Engine.java */
        /* loaded from: classes.dex */
        public class a implements a.b<n<?>> {
            public a() {
            }

            @Override // i7.a.b
            public final n<?> create() {
                b bVar = b.this;
                return new n<>(bVar.f24196a, bVar.f24197b, bVar.f24198c, bVar.f24199d, bVar.f24200e, bVar.f24201f, bVar.f24202g);
            }
        }

        public b(q6.a aVar, q6.a aVar2, q6.a aVar3, q6.a aVar4, o oVar, q.a aVar5) {
            this.f24196a = aVar;
            this.f24197b = aVar2;
            this.f24198c = aVar3;
            this.f24199d = aVar4;
            this.f24200e = oVar;
            this.f24201f = aVar5;
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    public static class c implements j.e {

        /* renamed from: a, reason: collision with root package name */
        public final a.InterfaceC0360a f24204a;

        /* renamed from: b, reason: collision with root package name */
        public volatile p6.a f24205b;

        public c(a.InterfaceC0360a interfaceC0360a) {
            this.f24204a = interfaceC0360a;
        }

        public final p6.a a() {
            if (this.f24205b == null) {
                synchronized (this) {
                    if (this.f24205b == null) {
                        p6.c cVar = (p6.c) this.f24204a;
                        p6.e eVar = (p6.e) cVar.f27119b;
                        File cacheDir = eVar.f27125a.getCacheDir();
                        p6.d dVar = null;
                        if (cacheDir == null) {
                            cacheDir = null;
                        } else {
                            String str = eVar.f27126b;
                            if (str != null) {
                                cacheDir = new File(cacheDir, str);
                            }
                        }
                        if (cacheDir != null && (cacheDir.mkdirs() || (cacheDir.exists() && cacheDir.isDirectory()))) {
                            dVar = new p6.d(cacheDir, cVar.f27118a);
                        }
                        this.f24205b = dVar;
                    }
                    if (this.f24205b == null) {
                        this.f24205b = new fe.b();
                    }
                }
            }
            return this.f24205b;
        }
    }

    /* compiled from: Engine.java */
    /* loaded from: classes.dex */
    public class d {

        /* renamed from: a, reason: collision with root package name */
        public final n<?> f24206a;

        /* renamed from: b, reason: collision with root package name */
        public final d7.f f24207b;

        public d(d7.f fVar, n<?> nVar) {
            this.f24207b = fVar;
            this.f24206a = nVar;
        }
    }

    public m(p6.h hVar, a.InterfaceC0360a interfaceC0360a, q6.a aVar, q6.a aVar2, q6.a aVar3, q6.a aVar4) {
        this.f24187c = hVar;
        c cVar = new c(interfaceC0360a);
        n6.c cVar2 = new n6.c();
        this.f24191g = cVar2;
        synchronized (this) {
            synchronized (cVar2) {
                cVar2.f24113d = this;
            }
        }
        this.f24186b = new rg.b();
        this.f24185a = new s(0);
        this.f24188d = new b(aVar, aVar2, aVar3, aVar4, this, this);
        this.f24190f = new a(cVar);
        this.f24189e = new y();
        ((p6.g) hVar).f27127d = this;
    }

    public static void d(String str, long j10, k6.e eVar) {
        StringBuilder m4 = a2.p.m(str, " in ");
        m4.append(h7.f.a(j10));
        m4.append("ms, key: ");
        m4.append(eVar);
        Log.v("Engine", m4.toString());
    }

    public static void e(v vVar) {
        if (vVar instanceof q) {
            ((q) vVar).e();
            return;
        }
        throw new IllegalArgumentException("Cannot release anything but an EngineResource");
    }

    @Override // n6.q.a
    public final void a(k6.e eVar, q<?> qVar) {
        n6.c cVar = this.f24191g;
        synchronized (cVar) {
            c.a aVar = (c.a) cVar.f24111b.remove(eVar);
            if (aVar != null) {
                aVar.f24116c = null;
                aVar.clear();
            }
        }
        if (qVar.f24241a) {
            ((p6.g) this.f24187c).c(eVar, qVar);
        } else {
            this.f24189e.a(qVar, false);
        }
    }

    public final d b(com.bumptech.glide.f fVar, Object obj, k6.e eVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.h hVar, l lVar, h7.b bVar, boolean z10, boolean z11, k6.g gVar, boolean z12, boolean z13, boolean z14, boolean z15, d7.f fVar2, Executor executor) {
        long j10;
        if (h) {
            int i12 = h7.f.f15608b;
            j10 = SystemClock.elapsedRealtimeNanos();
        } else {
            j10 = 0;
        }
        long j11 = j10;
        this.f24186b.getClass();
        p pVar = new p(obj, eVar, i10, i11, bVar, cls, cls2, gVar);
        synchronized (this) {
            try {
                q<?> c10 = c(pVar, z12, j11);
                if (c10 == null) {
                    return f(fVar, obj, eVar, i10, i11, cls, cls2, hVar, lVar, bVar, z10, z11, gVar, z12, z13, z14, z15, fVar2, executor, pVar, j11);
                }
                ((d7.g) fVar2).m(k6.a.MEMORY_CACHE, c10);
                return null;
            } catch (Throwable th2) {
                throw th2;
            }
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    public final q<?> c(p pVar, boolean z10, long j10) {
        q<?> qVar;
        Object remove;
        q<?> qVar2;
        if (!z10) {
            return null;
        }
        n6.c cVar = this.f24191g;
        synchronized (cVar) {
            c.a aVar = (c.a) cVar.f24111b.get(pVar);
            if (aVar == null) {
                qVar = null;
            } else {
                qVar = aVar.get();
                if (qVar == null) {
                    cVar.b(aVar);
                }
            }
        }
        if (qVar != null) {
            qVar.a();
        }
        if (qVar != null) {
            if (h) {
                d("Loaded resource from active resources", j10, pVar);
            }
            return qVar;
        }
        p6.g gVar = (p6.g) this.f24187c;
        synchronized (gVar) {
            remove = gVar.f15609a.remove(pVar);
            if (remove != null) {
                gVar.f15611c -= gVar.a(remove);
            }
        }
        v vVar = (v) remove;
        if (vVar == null) {
            qVar2 = null;
        } else if (vVar instanceof q) {
            qVar2 = (q) vVar;
        } else {
            qVar2 = new q<>(vVar, true, true, pVar, this);
        }
        if (qVar2 != null) {
            qVar2.a();
            this.f24191g.a(pVar, qVar2);
        }
        if (qVar2 == null) {
            return null;
        }
        if (h) {
            d("Loaded resource from cache", j10, pVar);
        }
        return qVar2;
    }

    /* JADX WARN: Removed duplicated region for block: B:30:0x00ea A[Catch: all -> 0x0112, TryCatch #0 {, blocks: (B:23:0x00d4, B:25:0x00e0, B:30:0x00ea, B:31:0x00fd, B:39:0x00ed, B:41:0x00f1, B:42:0x00f4, B:44:0x00f8, B:45:0x00fb), top: B:22:0x00d4 }] */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00ed A[Catch: all -> 0x0112, TryCatch #0 {, blocks: (B:23:0x00d4, B:25:0x00e0, B:30:0x00ea, B:31:0x00fd, B:39:0x00ed, B:41:0x00f1, B:42:0x00f4, B:44:0x00f8, B:45:0x00fb), top: B:22:0x00d4 }] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final d f(com.bumptech.glide.f fVar, Object obj, k6.e eVar, int i10, int i11, Class cls, Class cls2, com.bumptech.glide.h hVar, l lVar, h7.b bVar, boolean z10, boolean z11, k6.g gVar, boolean z12, boolean z13, boolean z14, boolean z15, d7.f fVar2, Executor executor, p pVar, long j10) {
        boolean z16;
        Executor executor2;
        s sVar = this.f24185a;
        n nVar = (n) ((Map) (z15 ? sVar.f24249b : sVar.f24248a)).get(pVar);
        if (nVar != null) {
            nVar.a(fVar2, executor);
            if (h) {
                d("Added to existing load", j10, pVar);
            }
            return new d(fVar2, nVar);
        }
        n nVar2 = (n) this.f24188d.f24202g.b();
        h7.j.b(nVar2);
        synchronized (nVar2) {
            nVar2.f24220t = pVar;
            nVar2.u = z12;
            nVar2.f24221v = z13;
            nVar2.f24222w = z14;
            nVar2.f24223x = z15;
        }
        a aVar = this.f24190f;
        j<R> jVar = (j) aVar.f24193b.b();
        h7.j.b(jVar);
        int i12 = aVar.f24194c;
        aVar.f24194c = i12 + 1;
        i<R> iVar = jVar.f24148a;
        iVar.f24133c = fVar;
        iVar.f24134d = obj;
        iVar.f24143n = eVar;
        iVar.f24135e = i10;
        iVar.f24136f = i11;
        iVar.f24145p = lVar;
        iVar.f24137g = cls;
        iVar.h = jVar.f24151d;
        iVar.f24140k = cls2;
        iVar.f24144o = hVar;
        iVar.f24138i = gVar;
        iVar.f24139j = bVar;
        iVar.f24146q = z10;
        iVar.f24147r = z11;
        jVar.f24155p = fVar;
        jVar.f24156q = eVar;
        jVar.f24157r = hVar;
        jVar.f24158s = pVar;
        jVar.f24159t = i10;
        jVar.u = i11;
        jVar.f24160v = lVar;
        jVar.C = z15;
        jVar.f24161w = gVar;
        jVar.f24162x = nVar2;
        jVar.f24163y = i12;
        jVar.A = j.g.INITIALIZE;
        jVar.D = obj;
        s sVar2 = this.f24185a;
        sVar2.getClass();
        ((Map) (nVar2.f24223x ? sVar2.f24249b : sVar2.f24248a)).put(pVar, nVar2);
        nVar2.a(fVar2, executor);
        synchronized (nVar2) {
            nVar2.E = jVar;
            j.h o10 = jVar.o(j.h.INITIALIZE);
            if (o10 != j.h.RESOURCE_CACHE && o10 != j.h.DATA_CACHE) {
                z16 = false;
                if (!z16) {
                    executor2 = nVar2.f24215i;
                } else if (nVar2.f24221v) {
                    executor2 = nVar2.f24217q;
                } else {
                    executor2 = nVar2.f24222w ? nVar2.f24218r : nVar2.f24216p;
                }
                executor2.execute(jVar);
            }
            z16 = true;
            if (!z16) {
            }
            executor2.execute(jVar);
        }
        if (h) {
            d("Started new load", j10, pVar);
        }
        return new d(fVar2, nVar2);
    }
}
