package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import mj.k;
import rj.a;

/* compiled from: FragmentBarcodeInputBindingImpl.java */
/* loaded from: classes2.dex */
public final class hl extends gl implements k.a, c.a {
    public static final v.f O;
    public static final SparseIntArray P;

    @NonNull
    public final ImageButton K;
    public final mj.k L;
    public final mj.c M;
    public long N;

    static {
        v.f fVar = new v.f(9);
        O = fVar;
        fVar.a(1, new int[]{4}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.app_toolbar, 5);
        sparseIntArray.put(R.id.snackbar_container, 6);
        sparseIntArray.put(R.id.barcode_input_text, 7);
        sparseIntArray.put(R.id.guide_image, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public hl(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, (EditText) r0[2], (ow) r0[4], (CoordinatorLayout) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 9, O, P);
        AppBarLayout appBarLayout = (AppBarLayout) b02[1];
        Toolbar toolbar = (Toolbar) b02[5];
        LinearLayout linearLayout = (LinearLayout) b02[0];
        this.N = -1L;
        this.C.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ImageButton imageButton = (ImageButton) b02[3];
        this.K = imageButton;
        imageButton.setTag(null);
        ow owVar = this.G;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.k(this, 1);
        this.M = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        boolean z10;
        boolean z11;
        h1.o<String> oVar;
        h1.n nVar;
        a.b bVar;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        wj.e eVar = this.I;
        if ((59 & j10) != 0) {
            if ((j10 & 49) != 0) {
                if (eVar != null) {
                    bVar = eVar.f29714f;
                } else {
                    bVar = null;
                }
                k0(0, bVar);
                if (bVar != null) {
                    z10 = bVar.f15069b;
                    if ((j10 & 50) != 0) {
                        if (eVar != null) {
                            nVar = eVar.f34310v;
                        } else {
                            nVar = null;
                        }
                        k0(1, nVar);
                        if (nVar != null) {
                            z11 = nVar.f15069b;
                            if ((j10 & 56) != 0) {
                                if (eVar != null) {
                                    oVar = eVar.f34311w;
                                } else {
                                    oVar = null;
                                }
                                k0(3, oVar);
                                if (oVar != null) {
                                    str = oVar.f15070b;
                                }
                            }
                            str = null;
                        }
                    }
                    z11 = false;
                    if ((j10 & 56) != 0) {
                    }
                    str = null;
                }
            }
            z10 = false;
            if ((j10 & 50) != 0) {
            }
            z11 = false;
            if ((j10 & 56) != 0) {
            }
            str = null;
        } else {
            str = null;
            z10 = false;
            z11 = false;
        }
        if ((56 & j10) != 0) {
            i1.i.c(this.F, str);
        }
        if ((32 & j10) != 0) {
            i1.i.d(this.F, this.L, null);
            this.K.setOnClickListener(this.M);
        }
        if ((50 & j10) != 0) {
            lj.b.w(this.K, z11, null, null);
        }
        if ((j10 & 49) != 0) {
            this.G.n0(Boolean.valueOf(z10));
        }
        this.G.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            if (this.G.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 32L;
        }
        this.G.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wj.e eVar = this.I;
        if (eVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            eVar.f34311w.s("");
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
                        this.N |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.N |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.N |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 1;
        }
        return true;
    }

    @Override // mj.k.a
    public final void e(int i10, CharSequence query) {
        boolean z10;
        wj.e eVar = this.I;
        boolean z11 = true;
        if (eVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            eVar.getClass();
            Intrinsics.checkNotNullParameter(query, "query");
            String obj = query.toString();
            eVar.f34312x = obj;
            eVar.f34311w.s(obj);
            h1.n nVar = eVar.f34310v;
            if (eVar.f34312x.length() <= 0) {
                z11 = false;
            }
            nVar.s(z11);
            if (eVar.f34312x.length() >= 13) {
                eVar.f34305p.Q1(eVar.f34312x);
                eVar.f34309t.c(an.o1.f1589a);
                hj.j.t(eVar.f34306q, "scan_product", "input_by_customer", query.toString(), null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            }
        }
    }

    @Override // ij.gl
    public final void n0(wj.e eVar) {
        this.I = eVar;
        synchronized (this) {
            this.N |= 16;
        }
        o(211);
        f0();
    }
}
