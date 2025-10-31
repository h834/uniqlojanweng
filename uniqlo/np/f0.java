package np;

import io.grpc.h;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.concurrent.Executor;
import np.p1;
import np.t;
import np.y1;

/* compiled from: DelayedClientTransport.java */
/* loaded from: classes2.dex */
public final class f0 implements y1 {

    /* renamed from: c, reason: collision with root package name */
    public final Executor f24806c;

    /* renamed from: d, reason: collision with root package name */
    public final mp.o0 f24807d;

    /* renamed from: e, reason: collision with root package name */
    public a f24808e;

    /* renamed from: f, reason: collision with root package name */
    public b f24809f;

    /* renamed from: g, reason: collision with root package name */
    public Runnable f24810g;
    public y1.a h;

    /* renamed from: j, reason: collision with root package name */
    public mp.l0 f24812j;

    /* renamed from: k, reason: collision with root package name */
    public h.j f24813k;

    /* renamed from: l, reason: collision with root package name */
    public long f24814l;

    /* renamed from: a, reason: collision with root package name */
    public final mp.y f24804a = mp.y.a(f0.class, null);

    /* renamed from: b, reason: collision with root package name */
    public final Object f24805b = new Object();

    /* renamed from: i, reason: collision with root package name */
    public Collection<e> f24811i = new LinkedHashSet();

    /* compiled from: DelayedClientTransport.java */
    /* loaded from: classes2.dex */
    public class a implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y1.a f24815a;

        public a(p1.f fVar) {
            this.f24815a = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f24815a.d(true);
        }
    }

    /* compiled from: DelayedClientTransport.java */
    /* loaded from: classes2.dex */
    public class b implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y1.a f24816a;

        public b(p1.f fVar) {
            this.f24816a = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f24816a.d(false);
        }
    }

    /* compiled from: DelayedClientTransport.java */
    /* loaded from: classes2.dex */
    public class c implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ y1.a f24817a;

        public c(p1.f fVar) {
            this.f24817a = fVar;
        }

        @Override // java.lang.Runnable
        public final void run() {
            this.f24817a.c();
        }
    }

    /* compiled from: DelayedClientTransport.java */
    /* loaded from: classes2.dex */
    public class d implements Runnable {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ mp.l0 f24818a;

        public d(mp.l0 l0Var) {
            this.f24818a = l0Var;
        }

        @Override // java.lang.Runnable
        public final void run() {
            f0.this.h.e(this.f24818a);
        }
    }

    /* compiled from: DelayedClientTransport.java */
    /* loaded from: classes2.dex */
    public class e extends g0 {

        /* renamed from: r, reason: collision with root package name */
        public final h.g f24820r;

        /* renamed from: s, reason: collision with root package name */
        public final mp.n f24821s = mp.n.b();

        /* renamed from: t, reason: collision with root package name */
        public final io.grpc.c[] f24822t;

        public e(h2 h2Var, io.grpc.c[] cVarArr) {
            this.f24820r = h2Var;
            this.f24822t = cVarArr;
        }

        @Override // np.g0
        public final void g(mp.l0 l0Var) {
            for (io.grpc.c cVar : this.f24822t) {
                cVar.c0(l0Var);
            }
        }

        @Override // np.g0, np.s
        public final void q(mp.l0 l0Var) {
            super.q(l0Var);
            synchronized (f0.this.f24805b) {
                f0 f0Var = f0.this;
                if (f0Var.f24810g != null) {
                    boolean remove = f0Var.f24811i.remove(this);
                    if (!f0.this.b() && remove) {
                        f0 f0Var2 = f0.this;
                        f0Var2.f24807d.b(f0Var2.f24809f);
                        f0 f0Var3 = f0.this;
                        if (f0Var3.f24812j != null) {
                            f0Var3.f24807d.b(f0Var3.f24810g);
                            f0.this.f24810g = null;
                        }
                    }
                }
            }
            f0.this.f24807d.a();
        }

        @Override // np.g0, np.s
        public final void u(yb.x1 x1Var) {
            if (Boolean.TRUE.equals(((h2) this.f24820r).f24905a.h)) {
                x1Var.f("wait_for_ready");
            }
            super.u(x1Var);
        }
    }

    public f0(Executor executor, mp.o0 o0Var) {
        this.f24806c = executor;
        this.f24807d = o0Var;
    }

    public final e a(h2 h2Var, io.grpc.c[] cVarArr) {
        int size;
        e eVar = new e(h2Var, cVarArr);
        this.f24811i.add(eVar);
        synchronized (this.f24805b) {
            size = this.f24811i.size();
        }
        if (size == 1) {
            this.f24807d.b(this.f24808e);
        }
        for (io.grpc.c cVar : cVarArr) {
            cVar.e0();
        }
        return eVar;
    }

    public final boolean b() {
        boolean z10;
        synchronized (this.f24805b) {
            if (!this.f24811i.isEmpty()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        return z10;
    }

    @Override // np.u
    public final s c(mp.g0<?, ?> g0Var, mp.f0 f0Var, io.grpc.b bVar, io.grpc.c[] cVarArr) {
        s l0Var;
        try {
            h2 h2Var = new h2(g0Var, f0Var, bVar);
            h.j jVar = null;
            long j10 = -1;
            while (true) {
                synchronized (this.f24805b) {
                    try {
                        mp.l0 l0Var2 = this.f24812j;
                        if (l0Var2 != null) {
                            l0Var = new l0(l0Var2, cVarArr);
                        } else {
                            h.j jVar2 = this.f24813k;
                            if (jVar2 == null) {
                                l0Var = a(h2Var, cVarArr);
                                break;
                            }
                            if (jVar != null && j10 == this.f24814l) {
                                l0Var = a(h2Var, cVarArr);
                                break;
                            }
                            j10 = this.f24814l;
                            u e10 = v0.e(jVar2.a(h2Var), Boolean.TRUE.equals(bVar.h));
                            if (e10 != null) {
                                l0Var = e10.c(h2Var.f24907c, h2Var.f24906b, h2Var.f24905a, cVarArr);
                                break;
                            }
                            jVar = jVar2;
                        }
                    } finally {
                    }
                }
            }
            return l0Var;
        } finally {
            this.f24807d.a();
        }
    }

    @Override // np.y1
    public final void d(mp.l0 l0Var) {
        Collection<e> collection;
        Runnable runnable;
        h(l0Var);
        synchronized (this.f24805b) {
            collection = this.f24811i;
            runnable = this.f24810g;
            this.f24810g = null;
            if (!collection.isEmpty()) {
                this.f24811i = Collections.emptyList();
            }
        }
        if (runnable != null) {
            for (e eVar : collection) {
                h0 k10 = eVar.k(new l0(l0Var, t.a.REFUSED, eVar.f24822t));
                if (k10 != null) {
                    k10.run();
                }
            }
            this.f24807d.execute(runnable);
        }
    }

    @Override // np.y1
    public final Runnable f(y1.a aVar) {
        this.h = aVar;
        p1.f fVar = (p1.f) aVar;
        this.f24808e = new a(fVar);
        this.f24809f = new b(fVar);
        this.f24810g = new c(fVar);
        return null;
    }

    @Override // mp.x
    public final mp.y g() {
        return this.f24804a;
    }

    @Override // np.y1
    public final void h(mp.l0 l0Var) {
        Runnable runnable;
        synchronized (this.f24805b) {
            if (this.f24812j != null) {
                return;
            }
            this.f24812j = l0Var;
            this.f24807d.b(new d(l0Var));
            if (!b() && (runnable = this.f24810g) != null) {
                this.f24807d.b(runnable);
                this.f24810g = null;
            }
            this.f24807d.a();
        }
    }

    public final void i(h.j jVar) {
        Runnable runnable;
        synchronized (this.f24805b) {
            this.f24813k = jVar;
            this.f24814l++;
            if (jVar != null && b()) {
                ArrayList arrayList = new ArrayList(this.f24811i);
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    e eVar = (e) it.next();
                    h.f a10 = jVar.a(eVar.f24820r);
                    io.grpc.b bVar = ((h2) eVar.f24820r).f24905a;
                    u e10 = v0.e(a10, Boolean.TRUE.equals(bVar.h));
                    if (e10 != null) {
                        Executor executor = this.f24806c;
                        Executor executor2 = bVar.f17181b;
                        if (executor2 != null) {
                            executor = executor2;
                        }
                        mp.n nVar = eVar.f24821s;
                        mp.n a11 = nVar.a();
                        try {
                            h.g gVar = eVar.f24820r;
                            s c10 = e10.c(((h2) gVar).f24907c, ((h2) gVar).f24906b, ((h2) gVar).f24905a, eVar.f24822t);
                            nVar.c(a11);
                            h0 k10 = eVar.k(c10);
                            if (k10 != null) {
                                executor.execute(k10);
                            }
                            arrayList2.add(eVar);
                        } catch (Throwable th2) {
                            nVar.c(a11);
                            throw th2;
                        }
                    }
                }
                synchronized (this.f24805b) {
                    if (!b()) {
                        return;
                    }
                    this.f24811i.removeAll(arrayList2);
                    if (this.f24811i.isEmpty()) {
                        this.f24811i = new LinkedHashSet();
                    }
                    if (!b()) {
                        this.f24807d.b(this.f24809f);
                        if (this.f24812j != null && (runnable = this.f24810g) != null) {
                            this.f24807d.b(runnable);
                            this.f24810g = null;
                        }
                    }
                    this.f24807d.a();
                }
            }
        }
    }
}
