package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import mj.d;
import mj.e;
import mj.k;

/* compiled from: FragmentProductSearchBindingImpl.java */
/* loaded from: classes2.dex */
public final class zn extends yn implements c.a, e.a, k.a, d.a {
    public static final v.f R;
    public static final SparseIntArray S;
    public final mj.c I;
    public final mj.e J;
    public final mj.c K;
    public final mj.c L;
    public final mj.k M;
    public final mj.d N;
    public a O;
    public final a P;
    public long Q;

    /* compiled from: FragmentProductSearchBindingImpl.java */
    /* loaded from: classes2.dex */
    public class a extends v.h {
        public a() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            zn znVar = zn.this;
            String str = znVar.C.G;
            dm.o oVar = znVar.E;
            boolean z11 = true;
            if (oVar != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.o<String> oVar2 = oVar.f12072t;
                if (oVar2 == null) {
                    z11 = false;
                }
                if (z11) {
                    oVar2.s(str);
                }
            }
        }
    }

    static {
        v.f fVar = new v.f(6);
        R = fVar;
        fVar.a(1, new int[]{3}, new int[]{R.layout.view_search_toolbar}, new String[]{"view_search_toolbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 4);
        sparseIntArray.put(R.id.container, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zn(@NonNull View view, h1.f fVar) {
        super(fVar, view, (qx) r0[3], (Toolbar) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 6, R, S);
        this.P = new a();
        this.Q = -1L;
        ((CoordinatorLayout) b02[0]).setTag(null);
        ((LinearLayout) b02[1]).setTag(null);
        qx qxVar = this.C;
        if (qxVar != null) {
            qxVar.f15088s = this;
        }
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 5);
        this.J = new mj.e(this, 3);
        this.K = new mj.c(this, 1);
        this.L = new mj.c(this, 6);
        this.M = new mj.k(this, 4);
        this.N = new mj.d(this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0047  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x006a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:43:0x009e  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00f5  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00fc  */
    /* JADX WARN: Removed duplicated region for block: B:58:0x010d  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x0063  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        boolean z10;
        long j11;
        boolean z11;
        boolean z12;
        long j12;
        boolean z13;
        boolean z14;
        long j13;
        boolean z15;
        h1.n nVar;
        boolean z16;
        h1.n nVar2;
        h1.o<String> oVar;
        synchronized (this) {
            j10 = this.Q;
            this.Q = 0L;
        }
        dm.q qVar = this.F;
        dm.o oVar2 = this.E;
        zl.n nVar3 = this.G;
        if ((j10 & 162) != 0) {
            if (oVar2 != null) {
                oVar = oVar2.f12072t;
            } else {
                oVar = null;
            }
            k0(1, oVar);
            if (oVar != null) {
                str = oVar.f15070b;
            } else {
                str = null;
            }
            if ((j10 & 160) != 0 && oVar2 != null) {
                z10 = oVar2.f12064d.A0();
                j11 = j10 & 220;
                if (j11 == 0) {
                    if (nVar3 != null) {
                        nVar2 = nVar3.f38820x1;
                    } else {
                        nVar2 = null;
                    }
                    k0(3, nVar2);
                    if (nVar2 != null) {
                        z11 = nVar2.f15069b;
                    } else {
                        z11 = false;
                    }
                    if (j11 != 0) {
                        j10 = z11 ? j10 | 512 : j10 | 256;
                    }
                } else {
                    z11 = false;
                }
                if ((j10 & 512) == 0) {
                    if (qVar != null) {
                        nVar = qVar.B;
                    } else {
                        nVar = null;
                    }
                    k0(2, nVar);
                    if (nVar != null) {
                        z16 = nVar.f15069b;
                    } else {
                        z16 = false;
                    }
                    z12 = !z16;
                } else {
                    z12 = false;
                }
                j12 = j10 & 220;
                if (j12 == 0) {
                    if (z11) {
                        z15 = z12;
                    } else {
                        z15 = false;
                    }
                    boolean z17 = z15;
                    z14 = !z15;
                    z13 = z17;
                } else {
                    z13 = false;
                    z14 = false;
                }
                j13 = j10 & 128;
                if (j13 != 0) {
                    this.C.n0(this.K);
                    this.C.o0(this.N);
                    this.C.q0(this.J);
                    this.C.r0(this.M);
                    this.C.s0(this.I);
                    this.C.p0(this.L);
                    qx qxVar = this.C;
                    a aVar = this.O;
                    a aVar2 = this.P;
                    if (aVar != aVar2) {
                        if (aVar != null) {
                            qxVar.c(aVar);
                        }
                        if (aVar2 != null) {
                            qxVar.h(aVar2);
                        }
                    }
                }
                if ((j10 & 160) != 0) {
                    this.C.u0(Boolean.valueOf(z10));
                    this.C.v0(oVar2);
                }
                if ((j10 & 162) != 0) {
                    this.C.t0(str);
                }
                if (j12 != 0) {
                    this.C.w0(Boolean.valueOf(z14));
                    lj.b.w(this.D, z13, null, null);
                }
                if (j13 != 0) {
                    this.O = this.P;
                }
                this.C.D();
            }
        } else {
            str = null;
        }
        z10 = false;
        j11 = j10 & 220;
        if (j11 == 0) {
        }
        if ((j10 & 512) == 0) {
        }
        j12 = j10 & 220;
        if (j12 == 0) {
        }
        j13 = j10 & 128;
        if (j13 != 0) {
        }
        if ((j10 & 160) != 0) {
        }
        if ((j10 & 162) != 0) {
        }
        if (j12 != 0) {
        }
        if (j13 != 0) {
        }
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.Q != 0) {
                return true;
            }
            if (this.C.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.Q = 128L;
        }
        this.C.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 5) {
                if (i10 == 6) {
                    dm.o oVar = this.E;
                    if (oVar != null) {
                        z10 = true;
                    }
                    if (z10) {
                        oVar.f12069q.c(an.o1.f1589a);
                        return;
                    }
                    return;
                }
                return;
            }
            dm.o oVar2 = this.E;
            if (oVar2 != null) {
                z10 = true;
            }
            if (z10) {
                oVar2.f12072t.s("");
                an.o1 o1Var = an.o1.f1589a;
                oVar2.f12068p.c(o1Var);
                oVar2.f12065e.c(o1Var);
                return;
            }
            return;
        }
        dm.o oVar3 = this.E;
        if (oVar3 != null) {
            z10 = true;
        }
        if (z10) {
            oVar3.f12071s.c(an.o1.f1589a);
        }
    }

    @Override // mj.e.a
    public final void b(int i10, boolean z10) {
        boolean z11;
        dm.o oVar = this.E;
        if (oVar != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            if (z10) {
                h1.o<String> oVar2 = oVar.f12072t;
                String str = oVar2.f15070b;
                if (str == null) {
                    str = "";
                }
                oVar2.s(kotlin.text.r.S(str).toString());
            }
            h1.o<Boolean> oVar3 = oVar.f12070r;
            if (z10) {
                oVar3.s(Boolean.FALSE);
            } else {
                oVar3.s(Boolean.TRUE);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return false;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.Q |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.Q |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 1;
        }
        return true;
    }

    @Override // mj.k.a
    public final void e(int i10, CharSequence query) {
        boolean z10;
        dm.o oVar = this.E;
        if (oVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            oVar.getClass();
            Intrinsics.checkNotNullParameter(query, "query");
            oVar.f12072t.s(query.toString());
            oVar.f12066f.c(query.toString());
        }
    }

    @Override // ij.yn
    public final void n0(dm.q qVar) {
        this.F = qVar;
        synchronized (this) {
            this.Q |= 16;
        }
        o(29);
        f0();
    }

    @Override // ij.yn
    public final void o0(zl.n nVar) {
        this.G = nVar;
        synchronized (this) {
            this.Q |= 64;
        }
        o(104);
        f0();
    }

    @Override // ij.yn
    public final void p0(dm.o oVar) {
        this.E = oVar;
        synchronized (this) {
            this.Q |= 32;
        }
        o(211);
        f0();
    }
}
