package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.ja.catalogue.view.widget.RatingView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import mj.c;

/* compiled from: CellProductSearchBindingImpl.java */
/* loaded from: classes2.dex */
public final class cd extends bd implements c.a {
    public static final SparseIntArray T;

    @NonNull
    public final ConstraintLayout P;
    public final mj.c Q;
    public final mj.c R;
    public long S;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(R.id.product_content_container, 11);
        sparseIntArray.put(R.id.guidelineLeft, 12);
        sparseIntArray.put(R.id.guidelineRight, 13);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public cd(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, (ImageView) r16[1], (TextView) r16[3], (TextView) r16[2], (RatingView) r16[7]);
        Object[] b02 = h1.v.b0(fVar, view, 14, null, T);
        ChipImagesView chipImagesView = (ChipImagesView) b02[9];
        FavoriteCheckBox favoriteCheckBox = (FavoriteCheckBox) b02[10];
        FlagView flagView = (FlagView) b02[6];
        FlagView flagView2 = (FlagView) b02[4];
        TextView textView = (TextView) b02[8];
        PriceView priceView = (PriceView) b02[5];
        this.S = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.P = constraintLayout;
        constraintLayout.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.Q = new mj.c(this, 1);
        this.R = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:54:0x011b  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x0185  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x0195  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x019e  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01a8  */
    /* JADX WARN: Removed duplicated region for block: B:66:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:67:0x0178  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        int i10;
        boolean z12;
        boolean z13;
        float f10;
        String str;
        String str2;
        List<xl.g0> list;
        String str3;
        List<String> list2;
        String str4;
        String str5;
        boolean z14;
        boolean z15;
        long j11;
        boolean z16;
        boolean z17;
        an.a0 a0Var;
        List<xl.g0> list3;
        String str6;
        String str7;
        boolean z18;
        Boolean bool;
        int i11;
        boolean z19;
        boolean z20;
        long j12;
        long j13;
        synchronized (this) {
            j10 = this.S;
            this.S = 0L;
        }
        zl.g0 g0Var = this.M;
        zl.m1 m1Var = this.N;
        String str8 = this.O;
        if ((j10 & 11) != 0) {
            long j14 = j10 & 9;
            if (j14 != 0) {
                if (g0Var != null) {
                    str2 = g0Var.f38621s;
                    str6 = g0Var.f38615e;
                    z19 = g0Var.F;
                    z12 = g0Var.f38614d;
                    f10 = g0Var.f38622t;
                    boolean z21 = g0Var.f38627z;
                    list3 = g0Var.f38625x;
                    str3 = g0Var.G;
                    list2 = g0Var.f38619q;
                    z18 = z21;
                    int i12 = g0Var.f38620r;
                    str7 = g0Var.f38611a;
                    i11 = i12;
                } else {
                    i11 = 0;
                    z19 = false;
                    z12 = false;
                    f10 = 0.0f;
                    list3 = null;
                    str2 = null;
                    str6 = null;
                    str3 = null;
                    list2 = null;
                    str7 = null;
                    z18 = false;
                }
                if (j14 != 0) {
                    if (z19) {
                        j13 = 128;
                    } else {
                        j13 = 64;
                    }
                    j10 |= j13;
                }
                if (z19) {
                    i10 = 0;
                } else {
                    i10 = 4;
                }
                if (i11 == 0) {
                    z20 = true;
                } else {
                    z20 = false;
                }
                if ((j10 & 9) != 0) {
                    if (z20) {
                        j12 = 512;
                    } else {
                        j12 = 256;
                    }
                    j10 |= j12;
                }
                z13 = true;
                z11 = !z20;
            } else {
                z13 = true;
                z11 = false;
                i10 = 0;
                z12 = false;
                f10 = 0.0f;
                list3 = null;
                str2 = null;
                str6 = null;
                str3 = null;
                list2 = null;
                str7 = null;
                z18 = false;
            }
            if (g0Var != null) {
                bool = g0Var.D;
            } else {
                bool = null;
            }
            if (h1.v.i0(bool) != z13) {
                z13 = false;
            }
            if ((j10 & 11) != 0) {
                if (z13) {
                    j10 |= 32;
                } else {
                    j10 |= 16;
                }
            }
            str4 = str6;
            z10 = z18;
            list = list3;
            str = str7;
        } else {
            z10 = false;
            z11 = false;
            i10 = 0;
            z12 = false;
            z13 = false;
            f10 = 0.0f;
            str = null;
            str2 = null;
            list = null;
            str3 = null;
            list2 = null;
            str4 = null;
        }
        long j15 = j10 & 10;
        if (j15 != 0 && m1Var != null) {
            str5 = str8;
            z14 = m1Var.I();
        } else {
            str5 = str8;
            z14 = false;
        }
        long j16 = j10 & 12;
        if ((j10 & 32) != 0) {
            if (m1Var != null) {
                a0Var = m1Var.f38787w;
            } else {
                a0Var = null;
            }
            if (a0Var != null) {
                z15 = a0Var.a1();
                j11 = j10 & 11;
                if (j11 != 0 || !z13) {
                    z15 = false;
                }
                if ((j10 & 9) == 0) {
                    ChipImagesView chipImagesView = this.C;
                    z16 = z15;
                    Boolean bool2 = Boolean.TRUE;
                    z17 = z14;
                    ChipImagesView.a(chipImagesView, list2, bool2, 5);
                    i1.e.a(this.D, z10);
                    FlagView.b(this.E, list, bool2);
                    FlagView.b(this.F, list, Boolean.FALSE);
                    PriceView.e(this.H, null, list, Boolean.valueOf(z12));
                    lj.b.l(this.I, str4, true, lj.m0.THUMBNAIL, false, false, null);
                    i1.i.c(this.J, str);
                    this.K.setVisibility(i10);
                    i1.i.c(this.K, str3);
                    RatingView.a(this.L, f10);
                    RatingView.c(this.L, str2);
                    lj.b.w(this.L, z11, null, null);
                } else {
                    z16 = z15;
                    z17 = z14;
                }
                if ((j10 & 8) != 0) {
                    lj.b.a(this.R, this.D);
                    this.P.setOnClickListener(this.Q);
                }
                if (j15 != 0) {
                    FavoriteCheckBox.c(this.D, z17);
                }
                if (j11 != 0) {
                    lj.b.w(this.G, z16, null, null);
                }
                if (j16 == 0) {
                    lj.b.j(this.I, str5);
                    return;
                }
                return;
            }
        }
        z15 = false;
        j11 = j10 & 11;
        if (j11 != 0) {
        }
        z15 = false;
        if ((j10 & 9) == 0) {
        }
        if ((j10 & 8) != 0) {
        }
        if (j15 != 0) {
        }
        if (j11 != 0) {
        }
        if (j16 == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.S != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.S = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                zl.m1 m1Var = this.N;
                zl.g0 g0Var = this.M;
                if (m1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    m1Var.M(g0Var);
                    return;
                }
                return;
            }
            return;
        }
        zl.m1 m1Var2 = this.N;
        zl.g0 g0Var2 = this.M;
        if (m1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            m1Var2.O(g0Var2);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.bd
    public final void n0(String str) {
        this.O = str;
        synchronized (this) {
            this.S |= 4;
        }
        o(67);
        f0();
    }

    @Override // ij.bd
    public final void o0(zl.g0 g0Var) {
        this.M = g0Var;
        synchronized (this) {
            this.S |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.bd
    public final void p0(zl.m1 m1Var) {
        this.N = m1Var;
        synchronized (this) {
            this.S |= 2;
        }
        o(211);
        f0();
    }
}
