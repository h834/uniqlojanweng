package i2;

import android.os.Looper;
import android.util.SparseArray;
import androidx.media3.common.p;
import androidx.media3.common.t;
import androidx.media3.exoplayer.ExoPlaybackException;
import androidx.media3.exoplayer.source.i;
import com.facebook.stetho.websocket.CloseCodes;
import d2.j;
import i2.b;
import java.io.IOException;
import java.util.List;
import xd.n0;
import xd.o0;
import xd.t;
import xd.u;

/* compiled from: DefaultAnalyticsCollector.java */
/* loaded from: classes.dex */
public final class c0 implements i2.a {

    /* renamed from: a, reason: collision with root package name */
    public final d2.b f16778a;

    /* renamed from: b, reason: collision with root package name */
    public final t.b f16779b;

    /* renamed from: c, reason: collision with root package name */
    public final t.c f16780c;

    /* renamed from: d, reason: collision with root package name */
    public final a f16781d;

    /* renamed from: e, reason: collision with root package name */
    public final SparseArray<b.a> f16782e;

    /* renamed from: f, reason: collision with root package name */
    public d2.j<b> f16783f;

    /* renamed from: i, reason: collision with root package name */
    public androidx.media3.common.p f16784i;

    /* renamed from: p, reason: collision with root package name */
    public d2.g f16785p;

    /* renamed from: q, reason: collision with root package name */
    public boolean f16786q;

    /* compiled from: DefaultAnalyticsCollector.java */
    /* loaded from: classes.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        public final t.b f16787a;

        /* renamed from: b, reason: collision with root package name */
        public xd.t<i.b> f16788b;

        /* renamed from: c, reason: collision with root package name */
        public o0 f16789c;

        /* renamed from: d, reason: collision with root package name */
        public i.b f16790d;

        /* renamed from: e, reason: collision with root package name */
        public i.b f16791e;

        /* renamed from: f, reason: collision with root package name */
        public i.b f16792f;

        public a(t.b bVar) {
            this.f16787a = bVar;
            t.b bVar2 = xd.t.f35504b;
            this.f16788b = n0.f35468e;
            this.f16789c = o0.f35472i;
        }

        public static i.b b(androidx.media3.common.p pVar, xd.t<i.b> tVar, i.b bVar, t.b bVar2) {
            Object l10;
            int i10;
            androidx.media3.common.t P = pVar.P();
            int m4 = pVar.m();
            if (P.p()) {
                l10 = null;
            } else {
                l10 = P.l(m4);
            }
            if (!pVar.g() && !P.p()) {
                i10 = P.f(m4, bVar2, false).b(d2.y.K(pVar.Z()) - bVar2.f4217e);
            } else {
                i10 = -1;
            }
            for (int i11 = 0; i11 < tVar.size(); i11++) {
                i.b bVar3 = tVar.get(i11);
                if (c(bVar3, l10, pVar.g(), pVar.F(), pVar.r(), i10)) {
                    return bVar3;
                }
            }
            if (tVar.isEmpty() && bVar != null) {
                if (c(bVar, l10, pVar.g(), pVar.F(), pVar.r(), i10)) {
                    return bVar;
                }
            }
            return null;
        }

        public static boolean c(i.b bVar, Object obj, boolean z10, int i10, int i11, int i12) {
            if (!bVar.f156a.equals(obj)) {
                return false;
            }
            int i13 = bVar.f157b;
            if ((!z10 || i13 != i10 || bVar.f158c != i11) && (z10 || i13 != -1 || bVar.f160e != i12)) {
                return false;
            }
            return true;
        }

        public final void a(u.a<i.b, androidx.media3.common.t> aVar, i.b bVar, androidx.media3.common.t tVar) {
            if (bVar == null) {
                return;
            }
            if (tVar.b(bVar.f156a) != -1) {
                aVar.b(bVar, tVar);
                return;
            }
            androidx.media3.common.t tVar2 = (androidx.media3.common.t) this.f16789c.get(bVar);
            if (tVar2 != null) {
                aVar.b(bVar, tVar2);
            }
        }

        public final void d(androidx.media3.common.t tVar) {
            u.a<i.b, androidx.media3.common.t> aVar = new u.a<>(4);
            if (this.f16788b.isEmpty()) {
                a(aVar, this.f16791e, tVar);
                if (!a7.g.I(this.f16792f, this.f16791e)) {
                    a(aVar, this.f16792f, tVar);
                }
                if (!a7.g.I(this.f16790d, this.f16791e) && !a7.g.I(this.f16790d, this.f16792f)) {
                    a(aVar, this.f16790d, tVar);
                }
            } else {
                for (int i10 = 0; i10 < this.f16788b.size(); i10++) {
                    a(aVar, this.f16788b.get(i10), tVar);
                }
                if (!this.f16788b.contains(this.f16790d)) {
                    a(aVar, this.f16790d, tVar);
                }
            }
            this.f16789c = aVar.a();
        }
    }

    public c0(d2.b bVar) {
        bVar.getClass();
        this.f16778a = bVar;
        int i10 = d2.y.f11361a;
        Looper myLooper = Looper.myLooper();
        this.f16783f = new d2.j<>(myLooper == null ? Looper.getMainLooper() : myLooper, bVar, new a2.b(8));
        t.b bVar2 = new t.b();
        this.f16779b = bVar2;
        this.f16780c = new t.c();
        this.f16781d = new a(bVar2);
        this.f16782e = new SparseArray<>();
    }

    @Override // androidx.media3.common.p.c
    public final void A(final boolean z10) {
        final b.a q02 = q0();
        v0(q02, 3, new j.a(q02, z10) { // from class: i2.w
            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.p.c
    public final void B() {
        b.a q02 = q0();
        v0(q02, -1, new a1.g(q02, 2));
    }

    @Override // androidx.media3.common.p.c
    public final void C(ExoPlaybackException exoPlaybackException) {
        b.a q02;
        a2.m mVar;
        if ((exoPlaybackException instanceof ExoPlaybackException) && (mVar = exoPlaybackException.f4401p) != null) {
            q02 = s0(new i.b(mVar));
        } else {
            q02 = q0();
        }
        v0(q02, 10, new c(2, q02, exoPlaybackException));
    }

    @Override // androidx.media3.common.p.c
    public final void D(int i10, boolean z10) {
        b.a q02 = q0();
        v0(q02, 5, new androidx.activity.b(i10, q02, z10));
    }

    @Override // androidx.media3.common.p.c
    public final void E(float f10) {
        b.a u02 = u0();
        v0(u02, 22, new a0.f(u02, f10));
    }

    @Override // androidx.media3.common.p.c
    public final void F(int i10) {
        b.a q02 = q0();
        v0(q02, 4, new h2.y(q02, i10, 1));
    }

    @Override // androidx.media3.exoplayer.drm.b
    public final void G(int i10, i.b bVar) {
        b.a t02 = t0(i10, bVar);
        v0(t02, 1025, new a2.j(t02, 0));
    }

    @Override // i2.a
    public final void H() {
        if (!this.f16786q) {
            b.a q02 = q0();
            this.f16786q = true;
            v0(q02, -1, new ag.v(q02, 1));
        }
    }

    @Override // androidx.media3.common.p.c
    public final void I(boolean z10) {
        b.a q02 = q0();
        v0(q02, 9, new f3.a(q02, z10));
    }

    @Override // androidx.media3.common.p.c
    public final void J(androidx.media3.common.o oVar) {
        b.a q02 = q0();
        v0(q02, 12, new d(0, q02, oVar));
    }

    @Override // i2.a
    public final void K(n0 n0Var, i.b bVar) {
        androidx.media3.common.p pVar = this.f16784i;
        pVar.getClass();
        a aVar = this.f16781d;
        aVar.getClass();
        aVar.f16788b = xd.t.q(n0Var);
        if (!n0Var.isEmpty()) {
            aVar.f16791e = (i.b) n0Var.get(0);
            bVar.getClass();
            aVar.f16792f = bVar;
        }
        if (aVar.f16790d == null) {
            aVar.f16790d = a.b(pVar, aVar.f16788b, aVar.f16791e, aVar.f16787a);
        }
        aVar.d(pVar.P());
    }

    @Override // androidx.media3.common.p.c
    public final void L(ExoPlaybackException exoPlaybackException) {
        b.a q02;
        a2.m mVar;
        if ((exoPlaybackException instanceof ExoPlaybackException) && (mVar = exoPlaybackException.f4401p) != null) {
            q02 = s0(new i.b(mVar));
        } else {
            q02 = q0();
        }
        v0(q02, 10, new e(2, q02, exoPlaybackException));
    }

    @Override // androidx.media3.common.p.c
    public final void M(int i10, boolean z10) {
        b.a q02 = q0();
        v0(q02, 30, new e3.b(i10, q02, z10));
    }

    @Override // androidx.media3.exoplayer.source.j
    public final void N(int i10, i.b bVar, final t2.j jVar, final t2.k kVar) {
        final b.a t02 = t0(i10, bVar);
        v0(t02, CloseCodes.PROTOCOL_ERROR, new j.a(t02, jVar, kVar) { // from class: i2.k
            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.p.c
    public final void O(final int i10) {
        androidx.media3.common.p pVar = this.f16784i;
        pVar.getClass();
        a aVar = this.f16781d;
        aVar.f16790d = a.b(pVar, aVar.f16788b, aVar.f16791e, aVar.f16787a);
        aVar.d(pVar.P());
        final b.a q02 = q0();
        v0(q02, 0, new j.a(q02, i10) { // from class: i2.h
            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.p.c
    public final void P(androidx.media3.common.l lVar) {
        b.a q02 = q0();
        v0(q02, 14, new y(1, q02, lVar));
    }

    @Override // androidx.media3.exoplayer.source.j
    public final void Q(int i10, i.b bVar, t2.k kVar) {
        b.a t02 = t0(i10, bVar);
        v0(t02, 1005, new z(t02, kVar, 0));
    }

    @Override // androidx.media3.exoplayer.drm.b
    public final void S(int i10, i.b bVar) {
        b.a t02 = t0(i10, bVar);
        v0(t02, 1023, new ag.v(t02, 2));
    }

    @Override // androidx.media3.common.p.c
    public final void T(androidx.media3.common.w wVar) {
        b.a q02 = q0();
        v0(q02, 19, new g(2, q02, wVar));
    }

    @Override // androidx.media3.common.p.c
    public final void U(int i10) {
        b.a q02 = q0();
        v0(q02, 8, new v(q02, i10, 1));
    }

    @Override // androidx.media3.exoplayer.source.j
    public final void V(int i10, i.b bVar, t2.k kVar) {
        b.a t02 = t0(i10, bVar);
        v0(t02, 1004, new z(t02, kVar, 1));
    }

    @Override // androidx.media3.exoplayer.source.j
    public final void X(int i10, i.b bVar, final t2.j jVar, final t2.k kVar, final IOException iOException, final boolean z10) {
        final b.a t02 = t0(i10, bVar);
        v0(t02, 1003, new j.a(t02, jVar, kVar, iOException, z10) { // from class: i2.i

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ t2.k f16846a;

            {
                this.f16846a = kVar;
            }

            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).g(this.f16846a);
            }
        });
    }

    @Override // androidx.media3.common.p.c
    public final void Y(androidx.media3.common.x xVar) {
        b.a q02 = q0();
        v0(q02, 2, new e(1, q02, xVar));
    }

    @Override // androidx.media3.common.p.c
    public final void Z(List<c2.a> list) {
        b.a q02 = q0();
        v0(q02, 27, new d(2, q02, list));
    }

    @Override // i2.a
    public final void a() {
        d2.g gVar = this.f16785p;
        ac.g.j(gVar);
        gVar.c(new androidx.activity.e(this, 4));
    }

    @Override // androidx.media3.common.p.c
    public final void a0(androidx.media3.common.f fVar) {
        b.a q02 = q0();
        v0(q02, 29, new d(1, q02, fVar));
    }

    @Override // androidx.media3.common.p.c
    public final void b(androidx.media3.common.y yVar) {
        b.a u02 = u0();
        v0(u02, 25, new c(3, u02, yVar));
    }

    @Override // androidx.media3.common.p.c
    public final void b0(final androidx.media3.common.k kVar, final int i10) {
        final b.a q02 = q0();
        v0(q02, 1, new j.a(q02, kVar, i10) { // from class: i2.n
            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // i2.a
    public final void c(h2.f fVar) {
        b.a s02 = s0(this.f16781d.f16791e);
        v0(s02, 1020, new j(2, fVar, s02));
    }

    @Override // androidx.media3.common.p.c
    public final void c0(final int i10, final boolean z10) {
        final b.a q02 = q0();
        v0(q02, -1, new j.a(i10, q02, z10) { // from class: i2.a0
            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // i2.a
    public final void d(String str) {
        b.a u02 = u0();
        v0(u02, 1019, new c(0, u02, str));
    }

    @Override // i2.a
    public final void e(int i10, long j10) {
        b.a s02 = s0(this.f16781d.f16791e);
        v0(s02, 1021, new a2.p(i10, j10, s02));
    }

    @Override // i2.a
    public final void e0(g0 g0Var) {
        this.f16783f.a(g0Var);
    }

    @Override // i2.a
    public final void f(androidx.media3.common.i iVar, h2.g gVar) {
        b.a u02 = u0();
        v0(u02, 1009, new q(1, u02, iVar, gVar));
    }

    @Override // androidx.media3.exoplayer.source.j
    public final void f0(int i10, i.b bVar, t2.j jVar, t2.k kVar) {
        b.a t02 = t0(i10, bVar);
        v0(t02, CloseCodes.NORMAL_CLOSURE, new q(0, t02, jVar, kVar));
    }

    @Override // i2.a
    public final void g(androidx.media3.common.i iVar, h2.g gVar) {
        b.a u02 = u0();
        v0(u02, 1017, new b0(0, u02, iVar, gVar));
    }

    @Override // x2.d.a
    public final void g0(final long j10, final int i10, final long j11) {
        i.b bVar;
        a aVar = this.f16781d;
        if (aVar.f16788b.isEmpty()) {
            bVar = null;
        } else {
            bVar = (i.b) aj.t.N(aVar.f16788b);
        }
        final b.a s02 = s0(bVar);
        v0(s02, CloseCodes.CLOSED_ABNORMALLY, new j.a(i10, j10, j11) { // from class: i2.t

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ int f16858b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ long f16859c;

            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).e(b.a.this, this.f16858b, this.f16859c);
            }
        });
    }

    @Override // i2.a
    public final void h(String str) {
        b.a u02 = u0();
        v0(u02, 1012, new y(0, u02, str));
    }

    @Override // androidx.media3.exoplayer.drm.b
    public final void h0(int i10, i.b bVar) {
        b.a t02 = t0(i10, bVar);
        v0(t02, 1027, new ag.v(t02, 0));
    }

    @Override // i2.a
    public final void i(final long j10, final int i10, final long j11) {
        final b.a u02 = u0();
        v0(u02, CloseCodes.UNEXPECTED_CONDITION, new j.a(u02, i10, j10, j11) { // from class: i2.r
            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // i2.a
    public final void i0(androidx.media3.common.p pVar, Looper looper) {
        boolean z10;
        if (this.f16784i != null && !this.f16781d.f16788b.isEmpty()) {
            z10 = false;
        } else {
            z10 = true;
        }
        ac.g.i(z10);
        pVar.getClass();
        this.f16784i = pVar;
        this.f16785p = this.f16778a.b(looper, null);
        d2.j<b> jVar = this.f16783f;
        this.f16783f = new d2.j<>(jVar.f11317d, looper, jVar.f11314a, new g(1, this, pVar));
    }

    @Override // i2.a
    public final void j(int i10, long j10) {
        b.a s02 = s0(this.f16781d.f16791e);
        v0(s02, 1018, new a0.a(i10, j10, s02));
    }

    @Override // androidx.media3.exoplayer.drm.b
    public final void j0(int i10, i.b bVar, int i11) {
        b.a t02 = t0(i10, bVar);
        v0(t02, 1022, new h2.x(t02, i11, 1));
    }

    @Override // androidx.media3.common.p.c
    public final void k(androidx.media3.common.m mVar) {
        b.a q02 = q0();
        v0(q02, 28, new c(1, q02, mVar));
    }

    @Override // androidx.media3.common.p.c
    public final void k0(final int i10, final int i11) {
        final b.a u02 = u0();
        v0(u02, 24, new j.a(u02, i10, i11) { // from class: i2.p
            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.p.c
    public final void l(final boolean z10) {
        final b.a u02 = u0();
        v0(u02, 23, new j.a(u02, z10) { // from class: i2.u
            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.p.c
    public final void l0(p.a aVar) {
        b.a q02 = q0();
        v0(q02, 13, new g(0, q02, aVar));
    }

    @Override // i2.a
    public final void m(h2.f fVar) {
        b.a s02 = s0(this.f16781d.f16791e);
        v0(s02, 1013, new d(4, s02, fVar));
    }

    @Override // androidx.media3.exoplayer.source.j
    public final void m0(int i10, i.b bVar, t2.j jVar, t2.k kVar) {
        b.a t02 = t0(i10, bVar);
        v0(t02, 1001, new b0(1, t02, jVar, kVar));
    }

    @Override // i2.a
    public final void n(Exception exc) {
        b.a u02 = u0();
        v0(u02, 1014, new x(u02, exc, 1));
    }

    @Override // androidx.media3.exoplayer.drm.b
    public final void n0(int i10, i.b bVar) {
        b.a t02 = t0(i10, bVar);
        v0(t02, 1026, new a2.j(t02, 1));
    }

    @Override // i2.a
    public final void o(final long j10) {
        final b.a u02 = u0();
        v0(u02, 1010, new j.a(u02, j10) { // from class: i2.o
            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.exoplayer.drm.b
    public final void o0(int i10, i.b bVar, Exception exc) {
        b.a t02 = t0(i10, bVar);
        v0(t02, 1024, new x(t02, exc, 0));
    }

    @Override // i2.a
    public final void p(Exception exc) {
        b.a u02 = u0();
        v0(u02, 1029, new x(u02, exc, 2));
    }

    @Override // androidx.media3.common.p.c
    public final void p0(final boolean z10) {
        final b.a q02 = q0();
        v0(q02, 7, new j.a(q02, z10) { // from class: i2.m
            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // i2.a
    public final void q(Exception exc) {
        b.a u02 = u0();
        v0(u02, 1030, new e(0, u02, exc));
    }

    public final b.a q0() {
        return s0(this.f16781d.f16790d);
    }

    @Override // i2.a
    public final void r(final long j10, final Object obj) {
        final b.a u02 = u0();
        v0(u02, 26, new j.a(u02, obj, j10) { // from class: i2.s

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ Object f16856a;

            {
                this.f16856a = obj;
            }

            @Override // d2.j.a
            public final void invoke(Object obj2) {
                ((b) obj2).getClass();
            }
        });
    }

    public final b.a r0(androidx.media3.common.t tVar, int i10, i.b bVar) {
        i.b bVar2;
        boolean z10;
        long U;
        if (tVar.p()) {
            bVar2 = null;
        } else {
            bVar2 = bVar;
        }
        long d5 = this.f16778a.d();
        boolean z11 = true;
        if (tVar.equals(this.f16784i.P()) && i10 == this.f16784i.G()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (bVar2 != null && bVar2.a()) {
            if (!z10 || this.f16784i.F() != bVar2.f157b || this.f16784i.r() != bVar2.f158c) {
                z11 = false;
            }
            if (z11) {
                U = this.f16784i.Z();
            }
            U = 0;
        } else if (z10) {
            U = this.f16784i.x();
        } else {
            if (!tVar.p()) {
                U = d2.y.U(tVar.m(i10, this.f16780c).u);
            }
            U = 0;
        }
        return new b.a(d5, tVar, i10, bVar2, U, this.f16784i.P(), this.f16784i.G(), this.f16781d.f16790d, this.f16784i.Z(), this.f16784i.h());
    }

    @Override // i2.a
    public final void s(h2.f fVar) {
        b.a u02 = u0();
        v0(u02, 1015, new j(0, fVar, u02));
    }

    public final b.a s0(i.b bVar) {
        androidx.media3.common.t tVar;
        boolean z10;
        this.f16784i.getClass();
        if (bVar == null) {
            tVar = null;
        } else {
            tVar = (androidx.media3.common.t) this.f16781d.f16789c.get(bVar);
        }
        if (bVar != null && tVar != null) {
            return r0(tVar, tVar.g(bVar.f156a, this.f16779b).f4215c, bVar);
        }
        int G = this.f16784i.G();
        androidx.media3.common.t P = this.f16784i.P();
        if (G < P.o()) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            P = androidx.media3.common.t.f4207a;
        }
        return r0(P, G, null);
    }

    @Override // i2.a
    public final void t(h2.f fVar) {
        b.a u02 = u0();
        v0(u02, 1007, new j(1, fVar, u02));
    }

    public final b.a t0(int i10, i.b bVar) {
        this.f16784i.getClass();
        boolean z10 = true;
        if (bVar != null) {
            if (((androidx.media3.common.t) this.f16781d.f16789c.get(bVar)) == null) {
                z10 = false;
            }
            if (z10) {
                return s0(bVar);
            }
            return r0(androidx.media3.common.t.f4207a, i10, bVar);
        }
        androidx.media3.common.t P = this.f16784i.P();
        if (i10 >= P.o()) {
            z10 = false;
        }
        if (!z10) {
            P = androidx.media3.common.t.f4207a;
        }
        return r0(P, i10, null);
    }

    @Override // androidx.media3.common.p.c
    public final void u(c2.b bVar) {
        b.a q02 = q0();
        v0(q02, 27, new d(3, q02, bVar));
    }

    public final b.a u0() {
        return s0(this.f16781d.f16792f);
    }

    @Override // i2.a
    public final void v(long j10, long j11, String str) {
        b.a u02 = u0();
        v0(u02, 1016, new ag.x(u02, str, j11, j10));
    }

    public final void v0(b.a aVar, int i10, j.a<b> aVar2) {
        this.f16782e.put(i10, aVar);
        this.f16783f.e(i10, aVar2);
    }

    @Override // i2.a
    public final void w(final long j10, final long j11, final String str) {
        final b.a u02 = u0();
        v0(u02, 1008, new j.a(u02, str, j11, j10) { // from class: i2.l
            @Override // d2.j.a
            public final void invoke(Object obj) {
                ((b) obj).getClass();
            }
        });
    }

    @Override // androidx.media3.common.p.c
    public final void x(int i10) {
        b.a q02 = q0();
        v0(q02, 6, new v(q02, i10, 0));
    }

    @Override // androidx.media3.common.p.c
    public final void y(int i10, p.d dVar, p.d dVar2) {
        if (i10 == 1) {
            this.f16786q = false;
        }
        androidx.media3.common.p pVar = this.f16784i;
        pVar.getClass();
        a aVar = this.f16781d;
        aVar.f16790d = a.b(pVar, aVar.f16788b, aVar.f16791e, aVar.f16787a);
        b.a q02 = q0();
        v0(q02, 11, new f(i10, dVar, dVar2, q02));
    }

    @Override // androidx.media3.common.p.c
    public final void R() {
    }

    @Override // androidx.media3.common.p.c
    public final void W() {
    }

    @Override // androidx.media3.common.p.c
    public final void d0() {
    }

    @Override // androidx.media3.common.p.c
    public final void z(p.b bVar) {
    }
}
