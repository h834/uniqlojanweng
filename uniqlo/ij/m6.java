package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.ja.catalogue.view.widget.RatingView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellListProdcutItemBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class m6 extends l6 implements c.a {
    public static final SparseIntArray V;

    @NonNull
    public final ConstraintLayout R;
    public final mj.c S;
    public final mj.c T;
    public long U;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        V = sparseIntArray;
        sparseIntArray.put(R.id.text_info_container, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public m6(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r11, r17);
        Object[] b02 = h1.v.b0(fVar, view, 13, null, V);
        TextView textView = (TextView) b02[5];
        ImageView imageView = (ImageView) b02[2];
        ChipImagesView chipImagesView = (ChipImagesView) b02[3];
        FavoriteButton favoriteButton = (FavoriteButton) b02[11];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[10];
        FlagView flagView = (FlagView) b02[8];
        FlagView flagView2 = (FlagView) b02[7];
        PriceView priceView = (PriceView) b02[6];
        RatingView ratingView = (RatingView) b02[9];
        TextView textView2 = (TextView) b02[4];
        this.U = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[1];
        this.R = constraintLayout2;
        constraintLayout2.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.S = new mj.c(this, 1);
        this.T = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        long j11;
        boolean z10;
        boolean z11;
        boolean z12;
        float f10;
        List<xl.g0> list;
        String str;
        String str2;
        Float f11;
        List<String> list2;
        String str3;
        String str4;
        Float f12;
        String str5;
        String str6;
        Integer num;
        Float f13;
        String str7;
        Float f14;
        String str8;
        String str9;
        long j12;
        h1.n nVar;
        String str10;
        String str11;
        Float f15;
        List<xl.g0> list3;
        Integer num2;
        boolean z13;
        long j13;
        synchronized (this) {
            j10 = this.U;
            this.U = 0L;
        }
        xl.b0 b0Var = this.N;
        String str12 = this.O;
        String str13 = this.P;
        Boolean bool = this.Q;
        float f16 = 0.0f;
        if ((j10 & 67) != 0) {
            long j14 = j10 & 66;
            if (j14 != 0) {
                if (b0Var != null) {
                    str11 = b0Var.f35832v;
                    f14 = b0Var.f35825n;
                    str3 = b0Var.f35815c;
                    f15 = b0Var.f35833w;
                    str8 = b0Var.f35814b;
                    List<xl.g0> list4 = b0Var.f35818f;
                    str10 = b0Var.f35826o;
                    list2 = b0Var.f35820i;
                    list3 = list4;
                    num2 = b0Var.u;
                    str9 = b0Var.f35813a;
                    f13 = b0Var.f35816d;
                } else {
                    f13 = null;
                    str10 = null;
                    str11 = null;
                    f14 = null;
                    f15 = null;
                    str8 = null;
                    list2 = null;
                    str3 = null;
                    list3 = null;
                    num2 = null;
                    str9 = null;
                }
                float g0 = h1.v.g0(f15);
                if (h1.v.h0(num2) == 0) {
                    z13 = true;
                } else {
                    z13 = false;
                }
                if (j14 != 0) {
                    if (z13) {
                        j13 = 256;
                    } else {
                        j13 = 128;
                    }
                    j10 |= j13;
                }
                z12 = !z13;
                String str14 = str11;
                str7 = str10;
                list = list3;
                f16 = g0;
                str2 = str14;
            } else {
                f13 = null;
                list = null;
                str7 = null;
                f14 = null;
                z12 = false;
                str2 = null;
                str8 = null;
                list2 = null;
                str3 = null;
                str9 = null;
            }
            if (b0Var != null) {
                nVar = b0Var.f35834x;
                j12 = j10;
            } else {
                j12 = j10;
                nVar = null;
            }
            z10 = false;
            k0(0, nVar);
            if (nVar != null) {
                z11 = nVar.f15069b;
            } else {
                z11 = false;
            }
            str5 = str8;
            f11 = f14;
            str = str9;
            f12 = f13;
            j11 = j12;
            float f17 = f16;
            str4 = str7;
            f10 = f17;
        } else {
            j11 = j10;
            z10 = false;
            z11 = false;
            z12 = false;
            f10 = 0.0f;
            list = null;
            str = null;
            str2 = null;
            f11 = null;
            list2 = null;
            str3 = null;
            str4 = null;
            f12 = null;
            str5 = null;
        }
        long j15 = j11 & 72;
        long j16 = j11 & 80;
        long j17 = j11 & 96;
        if (j17 != 0) {
            z10 = h1.v.i0(bool);
        }
        if ((j11 & 66) != 0) {
            i1.i.c(this.C, str);
            lj.b.l(this.D, str5, false, null, false, false, null);
            ChipImagesView chipImagesView = this.E;
            Boolean bool2 = Boolean.TRUE;
            str6 = str13;
            ChipImagesView.a(chipImagesView, list2, bool2, null);
            FlagView.b(this.H, list, bool2);
            FlagView flagView = this.I;
            Boolean bool3 = Boolean.FALSE;
            FlagView.b(flagView, list, bool3);
            PriceView.g(this.J, f12, str3, false, bool3, f11, str4, false, false);
            num = null;
            PriceView.e(this.J, null, list, null);
            RatingView.a(this.K, f10);
            RatingView.c(this.K, str2);
            lj.b.w(this.K, z12, null, null);
        } else {
            str6 = str13;
            num = null;
        }
        if (j15 != 0) {
            lj.b.j(this.D, str12);
        }
        if (j17 != 0) {
            lj.b.w(this.E, z10, num, num);
        }
        if ((67 & j11) != 0) {
            this.F.setFavorite(z11);
        }
        if ((j11 & 64) != 0) {
            lj.b.a(this.T, this.G);
            this.R.setOnClickListener(this.S);
        }
        if (j16 != 0) {
            i1.i.c(this.L, str6);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.U != 0) {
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
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                zl.m1 m1Var = this.M;
                xl.b0 b0Var = this.N;
                if (m1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    m1Var.L(this.F, b0Var);
                    return;
                }
                return;
            }
            return;
        }
        zl.m1 m1Var2 = this.M;
        xl.b0 item = this.N;
        if (m1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            m1Var2.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            m1Var2.f38759f1.c(item);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.U |= 1;
        }
        return true;
    }

    @Override // ij.l6
    public final void n0(String str) {
        this.P = str;
        synchronized (this) {
            this.U |= 16;
        }
        o(50);
        f0();
    }

    @Override // ij.l6
    public final void o0(String str) {
        this.O = str;
        synchronized (this) {
            this.U |= 8;
        }
        o(67);
        f0();
    }

    @Override // ij.l6
    public final void p0(xl.b0 b0Var) {
        this.N = b0Var;
        synchronized (this) {
            this.U |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.l6
    public final void q0(Boolean bool) {
        this.Q = bool;
        synchronized (this) {
            this.U |= 32;
        }
        o(166);
        f0();
    }

    @Override // ij.l6
    public final void r0(zl.m1 m1Var) {
        this.M = m1Var;
        synchronized (this) {
            this.U |= 4;
        }
        o(211);
        f0();
    }
}
