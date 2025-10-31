package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.AutoFitChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.ja.catalogue.view.widget.RatingView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductItemNextModelItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class gb extends fb implements c.a {
    public static final SparseIntArray T;

    @NonNull
    public final ConstraintLayout N;

    @NonNull
    public final TextView O;

    @NonNull
    public final RatingView P;
    public final mj.c Q;
    public final mj.c R;
    public long S;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        T = sparseIntArray;
        sparseIntArray.put(R.id.product_image_container, 10);
        sparseIntArray.put(R.id.product_content_container, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gb(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, (ImageView) r13[1], (TextView) r13[5]);
        Object[] b02 = h1.v.b0(fVar, view, 12, null, T);
        AutoFitChipImagesView autoFitChipImagesView = (AutoFitChipImagesView) b02[3];
        FavoriteCheckBox favoriteCheckBox = (FavoriteCheckBox) b02[2];
        FlagView flagView = (FlagView) b02[8];
        FlagView flagView2 = (FlagView) b02[6];
        PriceView priceView = (PriceView) b02[7];
        this.S = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.N = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) b02[4];
        this.O = textView;
        textView.setTag(null);
        RatingView ratingView = (RatingView) b02[9];
        this.P = ratingView;
        ratingView.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.Q = new mj.c(this, 1);
        this.R = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        String str;
        List<xl.g0> list;
        float f10;
        List<String> list2;
        boolean z11;
        float f11;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z12;
        float f12;
        boolean z13;
        String str6;
        long j11;
        float dimension;
        long j12;
        String str7;
        String str8;
        boolean z14;
        int i10;
        String str9;
        String str10;
        String str11;
        synchronized (this) {
            j10 = this.S;
            this.S = 0L;
        }
        xl.m0 m0Var = this.K;
        String str12 = this.M;
        Boolean bool = this.L;
        wl.i1 i1Var = this.J;
        if ((17 & j10) != 0) {
            if (m0Var != null) {
                String str13 = m0Var.f35985e;
                boolean z15 = m0Var.f35984d;
                String str14 = m0Var.f35982b;
                float f13 = m0Var.f35991l;
                List<xl.g0> list3 = m0Var.f35995p;
                String str15 = m0Var.f35992m;
                List<String> list4 = m0Var.f35988i;
                int i11 = m0Var.f35989j;
                boolean z16 = m0Var.f35997r;
                String str16 = m0Var.f35981a;
                str7 = m0Var.f35996q;
                f11 = m0Var.f35983c;
                z11 = z15;
                str11 = str13;
                str8 = str16;
                z14 = z16;
                i10 = i11;
                list2 = list4;
                str9 = str15;
                list = list3;
                f10 = f13;
                str10 = str14;
            } else {
                str7 = null;
                str8 = null;
                f11 = 0.0f;
                z14 = false;
                i10 = 0;
                list2 = null;
                str9 = null;
                list = null;
                f10 = 0.0f;
                str10 = null;
                z11 = false;
                str11 = null;
            }
            String str17 = str9 + ',';
            if (i10 > 0) {
                z10 = true;
            } else {
                z10 = false;
            }
            str = String.valueOf(i10);
            String str18 = str11;
            str2 = a0.f.h(str17 + ' ', str7);
            str3 = str10;
            str4 = str8;
            z12 = z14;
            str5 = str18;
        } else {
            z10 = false;
            str = null;
            list = null;
            f10 = 0.0f;
            list2 = null;
            z11 = false;
            f11 = 0.0f;
            str2 = null;
            str3 = null;
            str4 = null;
            str5 = null;
            z12 = false;
        }
        long j13 = j10 & 20;
        if (j13 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j13 != 0) {
                if (i02) {
                    j12 = 64;
                } else {
                    j12 = 32;
                }
                j10 |= j12;
            }
            if (i02) {
                j11 = j10;
                dimension = this.N.getResources().getDimension(R.dimen.m_spacing);
            } else {
                j11 = j10;
                dimension = this.N.getResources().getDimension(R.dimen.no_spacer);
            }
            f12 = dimension;
            j10 = j11;
        } else {
            f12 = 0.0f;
        }
        long j14 = j10 & 24;
        if (j14 != 0 && i1Var != null) {
            z13 = i1Var.B1();
        } else {
            z13 = false;
        }
        if ((j10 & 17) != 0) {
            str6 = str12;
            this.C.setChipList(list2);
            i1.e.a(this.D, z12);
            FlagView.b(this.E, list, Boolean.TRUE);
            FlagView flagView = this.F;
            Boolean bool2 = Boolean.FALSE;
            FlagView.b(flagView, list, bool2);
            i1.i.c(this.O, str2);
            RatingView.b(this.P, f10);
            RatingView.c(this.P, str);
            lj.b.w(this.P, z10, null, null);
            PriceView.g(this.G, Float.valueOf(f11), str3, false, bool2, null, null, false, false);
            PriceView.e(this.G, null, list, Boolean.valueOf(z11));
            lj.b.l(this.H, str5, true, lj.m0.THUMBNAIL_SMALL, false, false, null);
            i1.i.c(this.I, str4);
        } else {
            str6 = str12;
        }
        if ((16 & j10) != 0) {
            this.D.setOnClickListener(this.R);
            this.N.setOnClickListener(this.Q);
        }
        if (j14 != 0) {
            FavoriteCheckBox.c(this.D, z13);
        }
        if ((j10 & 20) != 0) {
            i1.j.c(this.N, f12);
        }
        if ((j10 & 18) != 0) {
            lj.b.j(this.H, str6);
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
            this.S = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        String str;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                xl.m0 item = this.K;
                Boolean bool = this.L;
                wl.i1 i1Var = this.J;
                if (i1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    boolean booleanValue = bool.booleanValue();
                    i1Var.getClass();
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (i1Var.f34587n4 != null && !booleanValue) {
                        i1Var.U1(i1Var.i0(), item);
                    } else {
                        xl.c0 c0Var = i1Var.f34592o4;
                        if (c0Var != null && booleanValue) {
                            if (c0Var != null) {
                                i1Var.U1(c0Var, item);
                            } else {
                                Intrinsics.k("collectionModelProduct");
                                throw null;
                            }
                        }
                    }
                    String str2 = item.h;
                    if (str2 != null) {
                        hj.j jVar = i1Var.I;
                        String str3 = item.f35981a;
                        double d5 = item.f35983c;
                        Double valueOf = Double.valueOf(d5);
                        Double valueOf2 = Double.valueOf(d5);
                        if (booleanValue) {
                            str = "product_detail_setup_products";
                        } else {
                            str = "product_detail_next_model_products";
                        }
                        jVar.n(str2, str3, valueOf, valueOf2, null, str, item.f35986f, item.f35987g);
                        return;
                    }
                    return;
                }
                return;
            }
            return;
        }
        xl.m0 item2 = this.K;
        Boolean bool2 = this.L;
        wl.i1 i1Var2 = this.J;
        if (i1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            boolean booleanValue2 = bool2.booleanValue();
            i1Var2.getClass();
            Intrinsics.checkNotNullParameter(item2, "item");
            i1Var2.f34602q4 = booleanValue2;
            i1Var2.f34631x0.c(item2);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.fb
    public final void n0(String str) {
        this.M = str;
        synchronized (this) {
            this.S |= 2;
        }
        o(67);
        f0();
    }

    @Override // ij.fb
    public final void o0(Boolean bool) {
        this.L = bool;
        synchronized (this) {
            this.S |= 4;
        }
        o(94);
        f0();
    }

    @Override // ij.fb
    public final void p0(xl.m0 m0Var) {
        this.K = m0Var;
        synchronized (this) {
            this.S |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.fb
    public final void q0(wl.i1 i1Var) {
        this.J = i1Var;
        synchronized (this) {
            this.S |= 8;
        }
        o(207);
        f0();
    }
}
