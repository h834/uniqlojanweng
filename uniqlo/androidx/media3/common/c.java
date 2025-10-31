package androidx.media3.common;

import androidx.media3.common.t;
import androidx.media3.exoplayer.source.i;
import h2.b1;
import h2.d0;

/* compiled from: BasePlayer.java */
/* loaded from: classes.dex */
public abstract class c implements p {

    /* renamed from: a, reason: collision with root package name */
    public final t.c f3914a = new t.c();

    @Override // androidx.media3.common.p
    public final boolean B() {
        if (c() != -1) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.common.p
    public final boolean C() {
        d0 d0Var = (d0) this;
        if (d0Var.z() == 3 && d0Var.j() && d0Var.N() == 0) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.common.p
    public final boolean H(int i10) {
        d0 d0Var = (d0) this;
        d0Var.B0();
        return d0Var.N.f4183a.f3937a.get(i10);
    }

    @Override // androidx.media3.common.p
    public final boolean L() {
        d0 d0Var = (d0) this;
        t P = d0Var.P();
        if (!P.p() && P.m(d0Var.G(), this.f3914a).f4229q) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.common.p
    public final void U() {
        d0 d0Var = (d0) this;
        if (!d0Var.P().p() && !d0Var.g()) {
            if (B()) {
                int c10 = c();
                if (c10 != -1) {
                    if (c10 == d0Var.G()) {
                        d0(d0Var.G(), -9223372036854775807L, true);
                        return;
                    } else {
                        e0(c10, 9);
                        return;
                    }
                }
                return;
            }
            if (b0() && L()) {
                e0(d0Var.G(), 9);
            }
        }
    }

    @Override // androidx.media3.common.p
    public final void V() {
        d0 d0Var = (d0) this;
        d0Var.B0();
        f0(12, d0Var.f15211v);
    }

    @Override // androidx.media3.common.p
    public final void X() {
        d0 d0Var = (d0) this;
        d0Var.B0();
        f0(11, -d0Var.u);
    }

    @Override // androidx.media3.common.p
    public final void b() {
        ((d0) this).v0(false);
    }

    @Override // androidx.media3.common.p
    public final boolean b0() {
        d0 d0Var = (d0) this;
        t P = d0Var.P();
        if (!P.p() && P.m(d0Var.G(), this.f3914a).a()) {
            return true;
        }
        return false;
    }

    public final int c() {
        d0 d0Var = (d0) this;
        t P = d0Var.P();
        if (P.p()) {
            return -1;
        }
        int G = d0Var.G();
        d0Var.B0();
        int i10 = d0Var.F;
        if (i10 == 1) {
            i10 = 0;
        }
        d0Var.B0();
        return P.e(G, i10, d0Var.G);
    }

    public final int c0() {
        d0 d0Var = (d0) this;
        t P = d0Var.P();
        if (P.p()) {
            return -1;
        }
        int G = d0Var.G();
        d0Var.B0();
        int i10 = d0Var.F;
        if (i10 == 1) {
            i10 = 0;
        }
        d0Var.B0();
        return P.k(G, i10, d0Var.G);
    }

    public abstract void d0(int i10, long j10, boolean z10);

    public final void e0(int i10, int i11) {
        d0(i10, -9223372036854775807L, false);
    }

    @Override // androidx.media3.common.p
    public final void f() {
        ((d0) this).v0(true);
    }

    public final void f0(int i10, long j10) {
        long l10;
        d0 d0Var = (d0) this;
        long Z = d0Var.Z() + j10;
        d0Var.B0();
        if (d0Var.g()) {
            b1 b1Var = d0Var.f15197i0;
            i.b bVar = b1Var.f15145b;
            Object obj = bVar.f156a;
            t tVar = b1Var.f15144a;
            t.b bVar2 = d0Var.f15204n;
            tVar.g(obj, bVar2);
            l10 = d2.y.U(bVar2.a(bVar.f157b, bVar.f158c));
        } else {
            l10 = d0Var.l();
        }
        if (l10 != -9223372036854775807L) {
            Z = Math.min(Z, l10);
        }
        d0(d0Var.G(), Math.max(Z, 0L), false);
    }

    @Override // androidx.media3.common.p
    public final void i(int i10, long j10) {
        d0(i10, j10, false);
    }

    @Override // androidx.media3.common.p
    public final long l() {
        d0 d0Var = (d0) this;
        t P = d0Var.P();
        if (P.p()) {
            return -9223372036854775807L;
        }
        return d2.y.U(P.m(d0Var.G(), this.f3914a).f4233v);
    }

    @Override // androidx.media3.common.p
    public final void p() {
        e0(((d0) this).G(), 4);
    }

    @Override // androidx.media3.common.p
    public final boolean q() {
        if (c0() != -1) {
            return true;
        }
        return false;
    }

    @Override // androidx.media3.common.p
    public final void t(long j10) {
        d0(((d0) this).G(), j10, false);
    }

    @Override // androidx.media3.common.p
    public final void u() {
        int c02;
        d0 d0Var = (d0) this;
        if (!d0Var.P().p() && !d0Var.g()) {
            boolean q10 = q();
            if (b0() && !y()) {
                if (q10 && (c02 = c0()) != -1) {
                    if (c02 == d0Var.G()) {
                        d0(d0Var.G(), -9223372036854775807L, true);
                        return;
                    } else {
                        e0(c02, 7);
                        return;
                    }
                }
                return;
            }
            if (q10) {
                long Z = d0Var.Z();
                d0Var.B0();
                if (Z <= 3000) {
                    int c03 = c0();
                    if (c03 != -1) {
                        if (c03 == d0Var.G()) {
                            d0(d0Var.G(), -9223372036854775807L, true);
                            return;
                        } else {
                            e0(c03, 7);
                            return;
                        }
                    }
                    return;
                }
            }
            d0(d0Var.G(), 0L, false);
        }
    }

    @Override // androidx.media3.common.p
    public final boolean y() {
        d0 d0Var = (d0) this;
        t P = d0Var.P();
        if (!P.p() && P.m(d0Var.G(), this.f3914a).f4228p) {
            return true;
        }
        return false;
    }
}
