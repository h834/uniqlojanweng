package h2;

import android.os.Handler;
import android.os.Looper;
import android.util.Pair;
import androidx.media3.exoplayer.source.i;
import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.Iterator;
import java.util.List;
import t2.p;

/* compiled from: MediaSourceList.java */
/* loaded from: classes.dex */
public final class a1 {

    /* renamed from: a, reason: collision with root package name */
    public final i2.i0 f15114a;

    /* renamed from: e, reason: collision with root package name */
    public final d f15118e;
    public final i2.a h;

    /* renamed from: i, reason: collision with root package name */
    public final d2.g f15121i;

    /* renamed from: k, reason: collision with root package name */
    public boolean f15123k;

    /* renamed from: l, reason: collision with root package name */
    public e2.i f15124l;

    /* renamed from: j, reason: collision with root package name */
    public t2.p f15122j = new p.a();

    /* renamed from: c, reason: collision with root package name */
    public final IdentityHashMap<androidx.media3.exoplayer.source.h, c> f15116c = new IdentityHashMap<>();

    /* renamed from: d, reason: collision with root package name */
    public final HashMap f15117d = new HashMap();

    /* renamed from: b, reason: collision with root package name */
    public final ArrayList f15115b = new ArrayList();

    /* renamed from: f, reason: collision with root package name */
    public final HashMap<c, b> f15119f = new HashMap<>();

    /* renamed from: g, reason: collision with root package name */
    public final HashSet f15120g = new HashSet();

    /* compiled from: MediaSourceList.java */
    /* loaded from: classes.dex */
    public final class a implements androidx.media3.exoplayer.source.j, androidx.media3.exoplayer.drm.b {

        /* renamed from: a, reason: collision with root package name */
        public final c f15125a;

        public a(c cVar) {
            this.f15125a = cVar;
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void G(int i10, i.b bVar) {
            Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new i.q(1, this, b9));
            }
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void N(int i10, i.b bVar, t2.j jVar, t2.k kVar) {
            Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new w0(this, b9, jVar, kVar, 0));
            }
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void Q(int i10, i.b bVar, t2.k kVar) {
            Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new u0(0, this, b9, kVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void S(int i10, i.b bVar) {
            Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new s1.a(3, this, b9));
            }
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void V(int i10, i.b bVar, t2.k kVar) {
            Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new n1.d(1, this, b9, kVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void X(int i10, i.b bVar, final t2.j jVar, final t2.k kVar, final IOException iOException, final boolean z10) {
            final Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new Runnable() { // from class: h2.z0
                    @Override // java.lang.Runnable
                    public final void run() {
                        t2.j jVar2 = jVar;
                        t2.k kVar2 = kVar;
                        IOException iOException2 = iOException;
                        boolean z11 = z10;
                        i2.a aVar = a1.this.h;
                        Pair pair = b9;
                        aVar.X(((Integer) pair.first).intValue(), (i.b) pair.second, jVar2, kVar2, iOException2, z11);
                    }
                });
            }
        }

        public final Pair<Integer, i.b> b(int i10, i.b bVar) {
            i.b bVar2;
            c cVar = this.f15125a;
            i.b bVar3 = null;
            if (bVar != null) {
                int i11 = 0;
                while (true) {
                    if (i11 < cVar.f15132c.size()) {
                        if (((i.b) cVar.f15132c.get(i11)).f159d == bVar.f159d) {
                            Object obj = cVar.f15131b;
                            int i12 = h2.a.f15108e;
                            bVar2 = bVar.b(Pair.create(obj, bVar.f156a));
                            break;
                        }
                        i11++;
                    } else {
                        bVar2 = null;
                        break;
                    }
                }
                if (bVar2 == null) {
                    return null;
                }
                bVar3 = bVar2;
            }
            return Pair.create(Integer.valueOf(i10 + cVar.f15133d), bVar3);
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void f0(int i10, i.b bVar, t2.j jVar, t2.k kVar) {
            Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new y0(this, b9, jVar, kVar, 0));
            }
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void h0(int i10, i.b bVar) {
            Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new s1.b(2, this, b9));
            }
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void j0(int i10, i.b bVar, int i11) {
            Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new x0(this, i11, 0, b9));
            }
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void m0(int i10, i.b bVar, t2.j jVar, t2.k kVar) {
            Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new v0(this, b9, jVar, kVar, 0));
            }
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void n0(int i10, i.b bVar) {
            Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new l0.g(1, this, b9));
            }
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void o0(int i10, i.b bVar, Exception exc) {
            Pair<Integer, i.b> b9 = b(i10, bVar);
            if (b9 != null) {
                a1.this.f15121i.c(new t0(0, this, b9, exc));
            }
        }
    }

    /* compiled from: MediaSourceList.java */
    /* loaded from: classes.dex */
    public static final class b {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.i f15127a;

        /* renamed from: b, reason: collision with root package name */
        public final i.c f15128b;

        /* renamed from: c, reason: collision with root package name */
        public final a f15129c;

        public b(androidx.media3.exoplayer.source.g gVar, s0 s0Var, a aVar) {
            this.f15127a = gVar;
            this.f15128b = s0Var;
            this.f15129c = aVar;
        }
    }

    /* compiled from: MediaSourceList.java */
    /* loaded from: classes.dex */
    public static final class c implements r0 {

        /* renamed from: a, reason: collision with root package name */
        public final androidx.media3.exoplayer.source.g f15130a;

        /* renamed from: d, reason: collision with root package name */
        public int f15133d;

        /* renamed from: e, reason: collision with root package name */
        public boolean f15134e;

        /* renamed from: c, reason: collision with root package name */
        public final ArrayList f15132c = new ArrayList();

        /* renamed from: b, reason: collision with root package name */
        public final Object f15131b = new Object();

        public c(androidx.media3.exoplayer.source.i iVar, boolean z10) {
            this.f15130a = new androidx.media3.exoplayer.source.g(iVar, z10);
        }

        @Override // h2.r0
        public final Object a() {
            return this.f15131b;
        }

        @Override // h2.r0
        public final androidx.media3.common.t b() {
            return this.f15130a.f5050w;
        }
    }

    /* compiled from: MediaSourceList.java */
    /* loaded from: classes.dex */
    public interface d {
    }

    public a1(d dVar, i2.a aVar, d2.g gVar, i2.i0 i0Var) {
        this.f15114a = i0Var;
        this.f15118e = dVar;
        this.h = aVar;
        this.f15121i = gVar;
    }

    public final androidx.media3.common.t a(int i10, List<c> list, t2.p pVar) {
        if (!list.isEmpty()) {
            this.f15122j = pVar;
            for (int i11 = i10; i11 < list.size() + i10; i11++) {
                c cVar = list.get(i11 - i10);
                ArrayList arrayList = this.f15115b;
                if (i11 > 0) {
                    c cVar2 = (c) arrayList.get(i11 - 1);
                    cVar.f15133d = cVar2.f15130a.f5050w.o() + cVar2.f15133d;
                    cVar.f15134e = false;
                    cVar.f15132c.clear();
                } else {
                    cVar.f15133d = 0;
                    cVar.f15134e = false;
                    cVar.f15132c.clear();
                }
                int o10 = cVar.f15130a.f5050w.o();
                for (int i12 = i11; i12 < arrayList.size(); i12++) {
                    ((c) arrayList.get(i12)).f15133d += o10;
                }
                arrayList.add(i11, cVar);
                this.f15117d.put(cVar.f15131b, cVar);
                if (this.f15123k) {
                    e(cVar);
                    if (this.f15116c.isEmpty()) {
                        this.f15120g.add(cVar);
                    } else {
                        b bVar = this.f15119f.get(cVar);
                        if (bVar != null) {
                            bVar.f15127a.f(bVar.f15128b);
                        }
                    }
                }
            }
        }
        return b();
    }

    public final androidx.media3.common.t b() {
        ArrayList arrayList = this.f15115b;
        if (arrayList.isEmpty()) {
            return androidx.media3.common.t.f4207a;
        }
        int i10 = 0;
        for (int i11 = 0; i11 < arrayList.size(); i11++) {
            c cVar = (c) arrayList.get(i11);
            cVar.f15133d = i10;
            i10 += cVar.f15130a.f5050w.o();
        }
        return new d1(arrayList, this.f15122j);
    }

    public final void c() {
        Iterator it = this.f15120g.iterator();
        while (it.hasNext()) {
            c cVar = (c) it.next();
            if (cVar.f15132c.isEmpty()) {
                b bVar = this.f15119f.get(cVar);
                if (bVar != null) {
                    bVar.f15127a.f(bVar.f15128b);
                }
                it.remove();
            }
        }
    }

    public final void d(c cVar) {
        if (cVar.f15134e && cVar.f15132c.isEmpty()) {
            b remove = this.f15119f.remove(cVar);
            remove.getClass();
            i.c cVar2 = remove.f15128b;
            androidx.media3.exoplayer.source.i iVar = remove.f15127a;
            iVar.e(cVar2);
            a aVar = remove.f15129c;
            iVar.d(aVar);
            iVar.m(aVar);
            this.f15120g.remove(cVar);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v0, types: [h2.s0, androidx.media3.exoplayer.source.i$c] */
    public final void e(c cVar) {
        androidx.media3.exoplayer.source.g gVar = cVar.f15130a;
        ?? r1 = new i.c() { // from class: h2.s0
            @Override // androidx.media3.exoplayer.source.i.c
            public final void a(androidx.media3.exoplayer.source.i iVar, androidx.media3.common.t tVar) {
                ((i0) a1.this.f15118e).f15296p.g(22);
            }
        };
        a aVar = new a(cVar);
        this.f15119f.put(cVar, new b(gVar, r1, aVar));
        int i10 = d2.y.f11361a;
        Looper myLooper = Looper.myLooper();
        if (myLooper == null) {
            myLooper = Looper.getMainLooper();
        }
        gVar.a(new Handler(myLooper, null), aVar);
        Looper myLooper2 = Looper.myLooper();
        if (myLooper2 == null) {
            myLooper2 = Looper.getMainLooper();
        }
        gVar.l(new Handler(myLooper2, null), aVar);
        gVar.o(r1, this.f15124l, this.f15114a);
    }

    public final void f(androidx.media3.exoplayer.source.h hVar) {
        IdentityHashMap<androidx.media3.exoplayer.source.h, c> identityHashMap = this.f15116c;
        c remove = identityHashMap.remove(hVar);
        remove.getClass();
        remove.f15130a.n(hVar);
        remove.f15132c.remove(((androidx.media3.exoplayer.source.f) hVar).f5041a);
        if (!identityHashMap.isEmpty()) {
            c();
        }
        d(remove);
    }

    public final void g(int i10, int i11) {
        for (int i12 = i11 - 1; i12 >= i10; i12--) {
            ArrayList arrayList = this.f15115b;
            c cVar = (c) arrayList.remove(i12);
            this.f15117d.remove(cVar.f15131b);
            int i13 = -cVar.f15130a.f5050w.o();
            for (int i14 = i12; i14 < arrayList.size(); i14++) {
                ((c) arrayList.get(i14)).f15133d += i13;
            }
            cVar.f15134e = true;
            if (this.f15123k) {
                d(cVar);
            }
        }
    }
}
