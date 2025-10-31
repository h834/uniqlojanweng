package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.journeyapps.barcodescanner.DecoratedBarcodeView;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import rj.a;
import tl.j;

/* compiled from: FragmentStoremodeBindingImpl.java */
/* loaded from: classes2.dex */
public final class bp extends ap implements c.a {
    public static final v.f V;
    public static final SparseIntArray W;
    public final mj.c Q;
    public final mj.c R;
    public final mj.c S;
    public final mj.c T;
    public long U;

    static {
        v.f fVar = new v.f(18);
        V = fVar;
        fVar.a(1, new int[]{8}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        W = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 9);
        sparseIntArray.put(R.id.collapsing_toolbar, 10);
        sparseIntArray.put(R.id.app_toolbar, 11);
        sparseIntArray.put(R.id.barcodeView, 12);
        sparseIntArray.put(R.id.scan_grid, 13);
        sparseIntArray.put(R.id.store_mode_menu_background, 14);
        sparseIntArray.put(R.id.text_store_mode, 15);
        sparseIntArray.put(R.id.scanProductsRecyclerView, 16);
        sparseIntArray.put(R.id.payment_area_top_shadow, 17);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public bp(@NonNull View view, h1.f fVar) {
        super(fVar, view, r4, r5, r6, r7, r8, r9, r10, r11, r12, r17, (TextView) r16[2]);
        Object[] b02 = h1.v.b0(fVar, view, 18, V, W);
        Toolbar toolbar = (Toolbar) b02[11];
        DecoratedBarcodeView decoratedBarcodeView = (DecoratedBarcodeView) b02[12];
        ImageView imageView = (ImageView) b02[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[5];
        TextView textView = (TextView) b02[6];
        ow owVar = (ow) b02[8];
        TextView textView2 = (TextView) b02[7];
        ImageView imageView2 = (ImageView) b02[13];
        RecyclerView recyclerView = (RecyclerView) b02[16];
        TextView textView3 = (TextView) b02[3];
        this.U = -1L;
        this.E.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        ((ConstraintLayout) b02[1]).setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        ow owVar2 = this.H;
        if (owVar2 != null) {
            owVar2.f15088s = this;
        }
        this.I.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.Q = new mj.c(this, 3);
        this.R = new mj.c(this, 1);
        this.S = new mj.c(this, 4);
        this.T = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:25:0x0051  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x004a  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        h1.n nVar;
        h1.n nVar2;
        boolean z14;
        a.b bVar;
        synchronized (this) {
            j10 = this.U;
            this.U = 0L;
        }
        tl.j jVar = this.N;
        String str = this.O;
        if ((87 & j10) != 0) {
            if ((j10 & 81) != 0) {
                if (jVar != null) {
                    bVar = jVar.f29714f;
                } else {
                    bVar = null;
                }
                k0(0, bVar);
                if (bVar != null) {
                    z11 = bVar.f15069b;
                    if ((j10 & 82) == 0) {
                        if (jVar != null) {
                            nVar2 = jVar.O;
                        } else {
                            nVar2 = null;
                        }
                        k0(1, nVar2);
                        if (nVar2 != null) {
                            z14 = nVar2.f15069b;
                        } else {
                            z14 = false;
                        }
                        z13 = true ^ z14;
                    } else {
                        z13 = false;
                    }
                    if ((j10 & 84) != 0) {
                        if (jVar != null) {
                            nVar = jVar.P;
                        } else {
                            nVar = null;
                        }
                        k0(2, nVar);
                        if (nVar != null) {
                            z10 = nVar.f15069b;
                            z12 = z13;
                        }
                    }
                    z12 = z13;
                    z10 = false;
                }
            }
            z11 = false;
            if ((j10 & 82) == 0) {
            }
            if ((j10 & 84) != 0) {
            }
            z12 = z13;
            z10 = false;
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
        }
        long j11 = 96 & j10;
        if ((82 & j10) != 0) {
            this.E.setEnabled(z12);
            lj.b.w(this.F, z12, null, null);
        }
        if ((64 & j10) != 0) {
            this.E.setOnClickListener(this.T);
            this.G.setOnClickListener(this.Q);
            this.I.setOnClickListener(this.S);
            this.M.setOnClickListener(this.R);
        }
        if ((84 & j10) != 0) {
            lj.b.w(this.G, z10, null, null);
        }
        if ((j10 & 81) != 0) {
            this.H.n0(Boolean.valueOf(z11));
        }
        if (j11 != 0) {
            i1.i.c(this.L, str);
        }
        this.H.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.U != 0) {
                return true;
            }
            if (this.H.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.U = 64L;
        }
        this.H.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        long j10;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        tl.j jVar = this.N;
                        if (jVar != null) {
                            z10 = true;
                        }
                        if (z10) {
                            jVar.B();
                            return;
                        }
                        return;
                    }
                    return;
                }
                tl.j jVar2 = this.N;
                if (jVar2 != null) {
                    z10 = true;
                }
                if (z10) {
                    jVar2.F.c(j.a.ONBOARDING);
                    hj.j jVar3 = jVar2.f31744t;
                    String str = jVar2.S;
                    if (str != null) {
                        Long g4 = kotlin.text.m.g(str);
                        if (g4 != null) {
                            j10 = g4.longValue();
                        } else {
                            j10 = 0;
                        }
                        hj.j.t(jVar3, "personal_check_out", "uniqlo_pay_registration", "in_pco_scan_screen", null, null, null, Long.valueOf(j10), null, null, null, null, null, null, null, null, null, null, null, null, 1048504);
                        return;
                    }
                    Intrinsics.k("storeId");
                    throw null;
                }
                return;
            }
            tl.j jVar4 = this.N;
            if (jVar4 != null) {
                z10 = true;
            }
            if (z10) {
                jVar4.B.c(an.o1.f1589a);
                return;
            }
            return;
        }
        tl.j jVar5 = this.N;
        if (jVar5 != null) {
            z10 = true;
        }
        if (z10) {
            jVar5.C.c(an.o1.f1589a);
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
                        this.U |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.U |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.U |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.U |= 1;
        }
        return true;
    }

    @Override // ij.ap
    public final void n0(String str) {
        this.O = str;
        synchronized (this) {
            this.U |= 32;
        }
        o(187);
        f0();
    }

    @Override // ij.ap
    public final void o0(tl.j jVar) {
        this.N = jVar;
        synchronized (this) {
            this.U |= 16;
        }
        o(208);
        f0();
    }
}
