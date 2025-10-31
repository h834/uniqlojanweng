package androidx.media3.exoplayer.source;

import android.os.Handler;
import androidx.media3.common.t;
import androidx.media3.exoplayer.drm.b;
import androidx.media3.exoplayer.source.i;
import androidx.media3.exoplayer.source.j;
import d2.y;
import i2.i0;
import java.io.IOException;
import java.util.HashMap;
import java.util.Iterator;

/* compiled from: CompositeMediaSource.java */
/* loaded from: classes.dex */
public abstract class c<T> extends androidx.media3.exoplayer.source.a {

    /* renamed from: p, reason: collision with root package name */
    public final HashMap<T, b<T>> f5012p = new HashMap<>();

    /* renamed from: q, reason: collision with root package name */
    public Handler f5013q;

    /* renamed from: r, reason: collision with root package name */
    public e2.i f5014r;

    /* compiled from: CompositeMediaSource.java */
    /* loaded from: classes.dex */
    public final class a implements j, androidx.media3.exoplayer.drm.b {

        /* renamed from: a, reason: collision with root package name */
        public final T f5015a;

        /* renamed from: b, reason: collision with root package name */
        public j.a f5016b;

        /* renamed from: c, reason: collision with root package name */
        public b.a f5017c;

        public a(T t7) {
            this.f5016b = c.this.p(null);
            this.f5017c = new b.a(c.this.f4997d.f4655c, 0, null);
            this.f5015a = t7;
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void G(int i10, i.b bVar) {
            if (b(i10, bVar)) {
                this.f5017c.c();
            }
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void N(int i10, i.b bVar, t2.j jVar, t2.k kVar) {
            if (b(i10, bVar)) {
                this.f5016b.f(jVar, k(kVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void Q(int i10, i.b bVar, t2.k kVar) {
            if (b(i10, bVar)) {
                this.f5016b.p(k(kVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void S(int i10, i.b bVar) {
            if (b(i10, bVar)) {
                this.f5017c.a();
            }
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void V(int i10, i.b bVar, t2.k kVar) {
            if (b(i10, bVar)) {
                this.f5016b.c(k(kVar));
            }
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void X(int i10, i.b bVar, t2.j jVar, t2.k kVar, IOException iOException, boolean z10) {
            if (b(i10, bVar)) {
                this.f5016b.l(jVar, k(kVar), iOException, z10);
            }
        }

        public final boolean b(int i10, i.b bVar) {
            i.b bVar2;
            T t7 = this.f5015a;
            c cVar = c.this;
            if (bVar != null) {
                bVar2 = cVar.x(t7, bVar);
                if (bVar2 == null) {
                    return false;
                }
            } else {
                bVar2 = null;
            }
            int z10 = cVar.z(i10, t7);
            j.a aVar = this.f5016b;
            if (aVar.f5058a != z10 || !y.a(aVar.f5059b, bVar2)) {
                this.f5016b = new j.a(cVar.f4996c.f5060c, z10, bVar2, 0L);
            }
            b.a aVar2 = this.f5017c;
            if (aVar2.f4653a != z10 || !y.a(aVar2.f4654b, bVar2)) {
                this.f5017c = new b.a(cVar.f4997d.f4655c, z10, bVar2);
                return true;
            }
            return true;
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void f0(int i10, i.b bVar, t2.j jVar, t2.k kVar) {
            if (b(i10, bVar)) {
                this.f5016b.o(jVar, k(kVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void h0(int i10, i.b bVar) {
            if (b(i10, bVar)) {
                this.f5017c.f();
            }
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void j0(int i10, i.b bVar, int i11) {
            if (b(i10, bVar)) {
                this.f5017c.d(i11);
            }
        }

        public final t2.k k(t2.k kVar) {
            long j10 = kVar.f31426f;
            c cVar = c.this;
            T t7 = this.f5015a;
            long y10 = cVar.y(j10, t7);
            long j11 = kVar.f31427g;
            long y11 = cVar.y(j11, t7);
            if (y10 == kVar.f31426f && y11 == j11) {
                return kVar;
            }
            return new t2.k(kVar.f31421a, kVar.f31422b, kVar.f31423c, kVar.f31424d, kVar.f31425e, y10, y11);
        }

        @Override // androidx.media3.exoplayer.source.j
        public final void m0(int i10, i.b bVar, t2.j jVar, t2.k kVar) {
            if (b(i10, bVar)) {
                this.f5016b.i(jVar, k(kVar));
            }
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void n0(int i10, i.b bVar) {
            if (b(i10, bVar)) {
                this.f5017c.b();
            }
        }

        @Override // androidx.media3.exoplayer.drm.b
        public final void o0(int i10, i.b bVar, Exception exc) {
            if (b(i10, bVar)) {
                this.f5017c.e(exc);
            }
        }
    }

    /* compiled from: CompositeMediaSource.java */
    /* loaded from: classes.dex */
    public static final class b<T> {

        /* renamed from: a, reason: collision with root package name */
        public final i f5019a;

        /* renamed from: b, reason: collision with root package name */
        public final i.c f5020b;

        /* renamed from: c, reason: collision with root package name */
        public final c<T>.a f5021c;

        public b(i iVar, t2.b bVar, a aVar) {
            this.f5019a = iVar;
            this.f5020b = bVar;
            this.f5021c = aVar;
        }
    }

    public abstract void A(T t7, i iVar, androidx.media3.common.t tVar);

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r1v2, types: [t2.b, androidx.media3.exoplayer.source.i$c] */
    public final void B(final T t7, i iVar) {
        HashMap<T, b<T>> hashMap = this.f5012p;
        ac.g.c(!hashMap.containsKey(t7));
        ?? r1 = new i.c() { // from class: t2.b
            @Override // androidx.media3.exoplayer.source.i.c
            public final void a(androidx.media3.exoplayer.source.i iVar2, t tVar) {
                androidx.media3.exoplayer.source.c.this.A(t7, iVar2, tVar);
            }
        };
        a aVar = new a(t7);
        hashMap.put(t7, new b<>(iVar, r1, aVar));
        Handler handler = this.f5013q;
        handler.getClass();
        iVar.a(handler, aVar);
        Handler handler2 = this.f5013q;
        handler2.getClass();
        iVar.l(handler2, aVar);
        e2.i iVar2 = this.f5014r;
        i0 i0Var = this.f5000i;
        ac.g.j(i0Var);
        iVar.o(r1, iVar2, i0Var);
        if (!(!this.f4995b.isEmpty())) {
            iVar.f(r1);
        }
    }

    @Override // androidx.media3.exoplayer.source.i
    public void h() {
        Iterator<b<T>> it = this.f5012p.values().iterator();
        while (it.hasNext()) {
            it.next().f5019a.h();
        }
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void q() {
        for (b<T> bVar : this.f5012p.values()) {
            bVar.f5019a.f(bVar.f5020b);
        }
    }

    @Override // androidx.media3.exoplayer.source.a
    public final void r() {
        for (b<T> bVar : this.f5012p.values()) {
            bVar.f5019a.b(bVar.f5020b);
        }
    }

    @Override // androidx.media3.exoplayer.source.a
    public void w() {
        HashMap<T, b<T>> hashMap = this.f5012p;
        for (b<T> bVar : hashMap.values()) {
            bVar.f5019a.e(bVar.f5020b);
            i iVar = bVar.f5019a;
            c<T>.a aVar = bVar.f5021c;
            iVar.d(aVar);
            iVar.m(aVar);
        }
        hashMap.clear();
    }

    public abstract i.b x(T t7, i.b bVar);

    public long y(long j10, Object obj) {
        return j10;
    }

    public int z(int i10, Object obj) {
        return i10;
    }
}
