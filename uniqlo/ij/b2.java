package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import hj.d;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import ok.d;

/* compiled from: CellFavoriteActionMenuBindingImpl.java */
/* loaded from: classes2.dex */
public final class b2 extends a2 implements c.a {
    public static final v.f M;
    public static final SparseIntArray N;
    public final mj.c J;
    public final mj.c K;
    public long L;

    static {
        v.f fVar = new v.f(7);
        M = fVar;
        fVar.a(0, new int[]{5}, new int[]{R.layout.cell_favorite_action_menu_loading}, new String[]{"cell_favorite_action_menu_loading"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.itemRootView, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b2(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, (c2) r0[5], (ImageView) r0[4], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 7, M, N);
        ImageView imageView = (ImageView) b02[1];
        ImageView imageView2 = (ImageView) b02[3];
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        c2 c2Var = this.E;
        if (c2Var != null) {
            c2Var.f15088s = this;
        }
        ((FrameLayout) b02[0]).setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        this.K = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        boolean z10;
        int i11;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        h1.n nVar;
        boolean z11;
        int i12;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        ok.j jVar = this.I;
        if ((j10 & 38) != 0) {
            long j13 = j10 & 36;
            if (j13 != 0) {
                if (jVar != null) {
                    z10 = jVar.f25887g;
                    str7 = jVar.f25881a;
                } else {
                    z10 = false;
                    str7 = null;
                }
                if (j13 != 0) {
                    j10 = z10 ? j10 | 2048 : j10 | 1024;
                }
            } else {
                z10 = false;
                str7 = null;
            }
            if (jVar != null) {
                nVar = jVar.f25888i;
            } else {
                nVar = null;
            }
            k0(1, nVar);
            if (nVar != null) {
                z11 = nVar.f15069b;
            } else {
                z11 = false;
            }
            if ((j10 & 38) != 0) {
                if (z11) {
                    j12 = 128;
                } else {
                    j12 = 64;
                }
                j10 |= j12;
            }
            if (z11) {
                i12 = 0;
            } else {
                i12 = 4;
            }
            boolean z12 = !z11;
            if ((j10 & 38) != 0) {
                if (z12) {
                    j11 = 512;
                } else {
                    j11 = 256;
                }
                j10 |= j11;
            }
            if (z12) {
                i10 = 0;
            } else {
                i10 = 4;
            }
            str = str7;
            i11 = i12;
        } else {
            i10 = 0;
            z10 = false;
            i11 = 0;
            str = null;
        }
        long j14 = 1024 & j10;
        if (j14 != 0 && jVar != null) {
            str4 = jVar.f25884d;
            str2 = jVar.f25883c;
            str3 = jVar.f25885e;
        } else {
            str2 = null;
            str3 = null;
            str4 = null;
        }
        if ((j10 & 3072) != 0) {
            if (jVar != null) {
                str5 = jVar.f25882b;
            } else {
                str5 = null;
            }
            if (j14 != 0) {
                str6 = this.G.getResources().getString(R.string.wishlist_cell_product_color_age, str5, str3, str2, str4);
            } else {
                str6 = null;
            }
        } else {
            str5 = null;
            str6 = null;
        }
        long j15 = 36 & j10;
        if (j15 != 0) {
            if (!z10) {
                str5 = str6;
            }
        } else {
            str5 = null;
        }
        if (j15 != 0) {
            lj.b.l(this.C, str, false, null, false, false, null);
            i1.i.c(this.G, str5);
        }
        if ((32 & j10) != 0) {
            this.D.setOnClickListener(this.J);
            this.F.setOnClickListener(this.K);
        }
        if ((j10 & 38) != 0) {
            this.D.setVisibility(i10);
            this.F.setVisibility(i11);
        }
        this.E.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            if (this.E.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 32L;
        }
        this.E.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                ok.d dVar = this.H;
                ok.j item = this.I;
                if (dVar != null) {
                    z10 = true;
                }
                if (z10) {
                    dVar.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    return;
                }
                return;
            }
            return;
        }
        ok.d dVar2 = this.H;
        ok.j item2 = this.I;
        if (dVar2 != null) {
            z10 = true;
        }
        if (z10) {
            dVar2.getClass();
            Intrinsics.checkNotNullParameter(item2, "item");
            item2.h.s(true);
            dVar2.x(d.a.EMPTY);
            wl.b0 b0Var = dVar2.f25870q;
            gk.k kVar = item2.f25886f;
            dr.q g4 = b0Var.G(kVar.f14828a, kVar.f14829b, kVar.f14830c, kVar.f14831d, kVar.f14832e).f(new q8.i0(4, dVar2, kVar)).g(new ok.e(dVar2));
            Intrinsics.checkNotNullExpressionValue(g4, "doOnError(...)");
            or.a.a(or.c.f(g4, ok.f.f25877a, ok.g.f25878a), dVar2.f29715i);
            d.a.a(dVar2.f25872s, "APPPRODUCT", "wishlistremove_op", kVar.f14834g, null, 8);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    @Override // ij.a2
    public final void o0(ok.j jVar) {
        this.I = jVar;
        synchronized (this) {
            this.L |= 4;
        }
        o(103);
        f0();
    }

    @Override // ij.a2
    public final void p0(ok.d dVar) {
        this.H = dVar;
        synchronized (this) {
            this.L |= 8;
        }
        o(211);
        f0();
    }

    @Override // ij.a2
    public final void n0() {
    }
}
