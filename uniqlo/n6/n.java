package n6;

import androidx.annotation.NonNull;
import com.bumptech.glide.load.engine.GlideException;
import i7.a;
import i7.d;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.Executor;
import java.util.concurrent.atomic.AtomicInteger;
import n6.j;
import n6.q;

/* compiled from: EngineJob.java */
/* loaded from: classes.dex */
public final class n<R> implements j.b<R>, a.d {
    public static final c G = new c();
    public boolean A;
    public GlideException B;
    public boolean C;
    public q<?> D;
    public j<R> E;
    public volatile boolean F;

    /* renamed from: a, reason: collision with root package name */
    public final e f24209a;

    /* renamed from: b, reason: collision with root package name */
    public final d.a f24210b;

    /* renamed from: c, reason: collision with root package name */
    public final q.a f24211c;

    /* renamed from: d, reason: collision with root package name */
    public final u0.d<n<?>> f24212d;

    /* renamed from: e, reason: collision with root package name */
    public final c f24213e;

    /* renamed from: f, reason: collision with root package name */
    public final o f24214f;

    /* renamed from: i, reason: collision with root package name */
    public final q6.a f24215i;

    /* renamed from: p, reason: collision with root package name */
    public final q6.a f24216p;

    /* renamed from: q, reason: collision with root package name */
    public final q6.a f24217q;

    /* renamed from: r, reason: collision with root package name */
    public final q6.a f24218r;

    /* renamed from: s, reason: collision with root package name */
    public final AtomicInteger f24219s;

    /* renamed from: t, reason: collision with root package name */
    public k6.e f24220t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f24221v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f24222w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f24223x;

    /* renamed from: y, reason: collision with root package name */
    public v<?> f24224y;

    /* renamed from: z, reason: collision with root package name */
    public k6.a f24225z;

    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final d7.f f24226a;

        public a(d7.f fVar) {
            this.f24226a = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d7.g gVar = (d7.g) this.f24226a;
            gVar.f11768b.a();
            synchronized (gVar.f11769c) {
                synchronized (n.this) {
                    e eVar = n.this.f24209a;
                    d7.f fVar = this.f24226a;
                    eVar.getClass();
                    if (eVar.f24232a.contains(new d(fVar, h7.e.f15605b))) {
                        n nVar = n.this;
                        d7.f fVar2 = this.f24226a;
                        nVar.getClass();
                        try {
                            ((d7.g) fVar2).l(nVar.B, 5);
                        } catch (Throwable th2) {
                            throw new n6.d(th2);
                        }
                    }
                    n.this.c();
                }
            }
        }
    }

    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final d7.f f24228a;

        public b(d7.f fVar) {
            this.f24228a = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            d7.g gVar = (d7.g) this.f24228a;
            gVar.f11768b.a();
            synchronized (gVar.f11769c) {
                synchronized (n.this) {
                    e eVar = n.this.f24209a;
                    d7.f fVar = this.f24228a;
                    eVar.getClass();
                    if (eVar.f24232a.contains(new d(fVar, h7.e.f15605b))) {
                        n.this.D.a();
                        n nVar = n.this;
                        d7.f fVar2 = this.f24228a;
                        nVar.getClass();
                        try {
                            d7.g gVar2 = (d7.g) fVar2;
                            gVar2.m(nVar.f24225z, nVar.D);
                            n.this.g(this.f24228a);
                        } catch (Throwable th2) {
                            throw new n6.d(th2);
                        }
                    }
                    n.this.c();
                }
            }
        }
    }

    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public static class c {
    }

    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public static final class d {

        /* renamed from: a, reason: collision with root package name */
        public final d7.f f24230a;

        /* renamed from: b, reason: collision with root package name */
        public final Executor f24231b;

        public d(d7.f fVar, Executor executor) {
            this.f24230a = fVar;
            this.f24231b = executor;
        }

        public final boolean equals(Object obj) {
            if (obj instanceof d) {
                return this.f24230a.equals(((d) obj).f24230a);
            }
            return false;
        }

        public final int hashCode() {
            return this.f24230a.hashCode();
        }
    }

    /* compiled from: EngineJob.java */
    /* loaded from: classes.dex */
    public static final class e implements Iterable<d> {

        /* renamed from: a, reason: collision with root package name */
        public final List<d> f24232a;

        public e(ArrayList arrayList) {
            this.f24232a = arrayList;
        }

        @Override // java.lang.Iterable
        @NonNull
        public final Iterator<d> iterator() {
            return this.f24232a.iterator();
        }
    }

    public n() {
        throw null;
    }

    public n(q6.a aVar, q6.a aVar2, q6.a aVar3, q6.a aVar4, o oVar, q.a aVar5, a.c cVar) {
        c cVar2 = G;
        this.f24209a = new e(new ArrayList(2));
        this.f24210b = new d.a();
        this.f24219s = new AtomicInteger();
        this.f24215i = aVar;
        this.f24216p = aVar2;
        this.f24217q = aVar3;
        this.f24218r = aVar4;
        this.f24214f = oVar;
        this.f24211c = aVar5;
        this.f24212d = cVar;
        this.f24213e = cVar2;
    }

    public final synchronized void a(d7.f fVar, Executor executor) {
        this.f24210b.a();
        e eVar = this.f24209a;
        eVar.getClass();
        eVar.f24232a.add(new d(fVar, executor));
        boolean z10 = true;
        if (this.A) {
            d(1);
            executor.execute(new b(fVar));
        } else if (this.C) {
            d(1);
            executor.execute(new a(fVar));
        } else {
            if (this.F) {
                z10 = false;
            }
            h7.j.a("Cannot add callbacks to a cancelled EngineJob", z10);
        }
    }

    public final void b() {
        Object obj;
        if (e()) {
            return;
        }
        this.F = true;
        j<R> jVar = this.E;
        jVar.M = true;
        h hVar = jVar.K;
        if (hVar != null) {
            hVar.cancel();
        }
        o oVar = this.f24214f;
        k6.e eVar = this.f24220t;
        m mVar = (m) oVar;
        synchronized (mVar) {
            s sVar = mVar.f24185a;
            sVar.getClass();
            if (this.f24223x) {
                obj = sVar.f24249b;
            } else {
                obj = sVar.f24248a;
            }
            Map map = (Map) obj;
            if (equals(map.get(eVar))) {
                map.remove(eVar);
            }
        }
    }

    public final void c() {
        boolean z10;
        q<?> qVar;
        synchronized (this) {
            this.f24210b.a();
            h7.j.a("Not yet complete!", e());
            int decrementAndGet = this.f24219s.decrementAndGet();
            if (decrementAndGet >= 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            h7.j.a("Can't decrement below 0", z10);
            if (decrementAndGet == 0) {
                qVar = this.D;
                f();
            } else {
                qVar = null;
            }
        }
        if (qVar != null) {
            qVar.e();
        }
    }

    public final synchronized void d(int i10) {
        q<?> qVar;
        h7.j.a("Not yet complete!", e());
        if (this.f24219s.getAndAdd(i10) == 0 && (qVar = this.D) != null) {
            qVar.a();
        }
    }

    public final boolean e() {
        if (!this.C && !this.A && !this.F) {
            return false;
        }
        return true;
    }

    public final synchronized void f() {
        boolean a10;
        if (this.f24220t != null) {
            this.f24209a.f24232a.clear();
            this.f24220t = null;
            this.D = null;
            this.f24224y = null;
            this.C = false;
            this.F = false;
            this.A = false;
            j<R> jVar = this.E;
            j.f fVar = jVar.f24154i;
            synchronized (fVar) {
                fVar.f24173a = true;
                a10 = fVar.a();
            }
            if (a10) {
                jVar.r();
            }
            this.E = null;
            this.B = null;
            this.f24225z = null;
            this.f24212d.a(this);
        } else {
            throw new IllegalArgumentException();
        }
    }

    public final synchronized void g(d7.f fVar) {
        boolean z10;
        this.f24210b.a();
        e eVar = this.f24209a;
        eVar.getClass();
        eVar.f24232a.remove(new d(fVar, h7.e.f15605b));
        if (this.f24209a.f24232a.isEmpty()) {
            b();
            if (!this.A && !this.C) {
                z10 = false;
                if (z10 && this.f24219s.get() == 0) {
                    f();
                }
            }
            z10 = true;
            if (z10) {
                f();
            }
        }
    }

    @Override // i7.a.d
    @NonNull
    public final d.a i() {
        return this.f24210b;
    }
}
