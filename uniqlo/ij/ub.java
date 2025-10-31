package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fastretailing.data.product.entity.SalesPriceSummary;
import com.uniqlo.ja.catalogue.view.widget.AutoFitChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.ja.catalogue.view.widget.SimilarProductHorizontalScrollView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import mj.c;
import xl.j1;

/* compiled from: CellProductItemSimilarProductTheProductYouAreViewingBindingImpl.java */
/* loaded from: classes2.dex */
public final class ub extends tb implements c.a {
    public static final SparseIntArray X;
    public final mj.c U;
    public final mj.c V;
    public long W;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        X = sparseIntArray;
        sparseIntArray.put(R.id.bg_color_chips, 5);
        sparseIntArray.put(R.id.colorChips, 6);
        sparseIntArray.put(R.id.productDescription, 7);
        sparseIntArray.put(R.id.genderSize, 8);
        sparseIntArray.put(R.id.productName, 9);
        sparseIntArray.put(R.id.pricePromotion, 10);
        sparseIntArray.put(R.id.productComparisonTableFirstLabel, 11);
        sparseIntArray.put(R.id.productComparisonTableSecondLabel, 12);
        sparseIntArray.put(R.id.productComparisonTableThirdLabel, 13);
        sparseIntArray.put(R.id.productComparisonTableFirst, 14);
        sparseIntArray.put(R.id.productComparisonTableSecond, 15);
        sparseIntArray.put(R.id.productComparisonTableThird, 16);
        sparseIntArray.put(R.id.comparisonGuideLine, 17);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ub(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r11, r16, (ImageView) r17[1], (TextView) r17[9], (PriceView) r17[4], (TextView) r17[3], (ConstraintLayout) r17[0]);
        Object[] b02 = h1.v.b0(fVar, view, 18, null, X);
        AutoFitChipImagesView autoFitChipImagesView = (AutoFitChipImagesView) b02[6];
        CheckBox checkBox = (CheckBox) b02[2];
        TextView textView = (TextView) b02[8];
        FlagView flagView = (FlagView) b02[10];
        TextView textView2 = (TextView) b02[14];
        TextView textView3 = (TextView) b02[11];
        TextView textView4 = (TextView) b02[15];
        TextView textView5 = (TextView) b02[12];
        TextView textView6 = (TextView) b02[16];
        TextView textView7 = (TextView) b02[13];
        this.W = -1L;
        this.D.setTag(null);
        this.M.setTag(null);
        this.O.setTag(null);
        this.P.setTag(null);
        this.Q.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.U = new mj.c(this, 2);
        this.V = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        List<xl.g0> list;
        String str;
        String str2;
        h1.n nVar;
        SalesPriceSummary salesPriceSummary;
        synchronized (this) {
            j10 = this.W;
            this.W = 0L;
        }
        xl.j1 j1Var = this.S;
        long j11 = 11 & j10;
        boolean z13 = false;
        if (j11 != 0) {
            if ((j10 & 10) != 0) {
                if (j1Var != null) {
                    salesPriceSummary = j1Var.f35944o;
                    list = j1Var.f35945p;
                    str2 = j1Var.f35938i;
                    if (j1Var.f35947r == j1.b.SIMILAR_PRODUCT) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    z12 = lj.o0.f(j1Var.f35946q);
                } else {
                    z11 = false;
                    z12 = false;
                    salesPriceSummary = null;
                    list = null;
                    str2 = null;
                }
                if (salesPriceSummary != null) {
                    z10 = salesPriceSummary.getDiscountFlag();
                } else {
                    z10 = false;
                }
            } else {
                z10 = false;
                z11 = false;
                z12 = false;
                list = null;
                str2 = null;
            }
            if (j1Var != null) {
                nVar = j1Var.u;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z13 = nVar.f15069b;
            }
            str = str2;
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
            list = null;
            str = null;
        }
        if (j11 != 0) {
            i1.e.a(this.D, z13);
        }
        if ((8 & j10) != 0) {
            this.D.setOnClickListener(this.U);
        }
        if ((j10 & 10) != 0) {
            ImageView imageView = this.M;
            lj.b.l(imageView, str, false, null, false, false, j.a.a(imageView.getContext(), R.drawable.ic_noimage_gray));
            PriceView.e(this.O, null, list, Boolean.valueOf(z10));
            lj.b.w(this.P, z12, null, null);
            i1.j.b(this.Q, this.V, z11);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.W != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.W = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                xl.j1 j1Var = this.S;
                SimilarProductHorizontalScrollView.a aVar = this.R;
                if (aVar != null) {
                    z10 = true;
                }
                if (z10) {
                    aVar.g(j1Var);
                    return;
                }
                return;
            }
            return;
        }
        xl.j1 j1Var2 = this.S;
        SimilarProductHorizontalScrollView.a aVar2 = this.R;
        if (aVar2 != null) {
            z10 = true;
        }
        if (z10) {
            aVar2.m(j1Var2);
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
            this.W |= 1;
        }
        return true;
    }

    @Override // ij.tb
    public final void n0(SimilarProductHorizontalScrollView.a aVar) {
        this.R = aVar;
        synchronized (this) {
            this.W |= 4;
        }
        o(130);
        f0();
    }

    @Override // ij.tb
    public final void o0(xl.j1 j1Var) {
        this.S = j1Var;
        synchronized (this) {
            this.W |= 2;
        }
        o(145);
        f0();
    }
}
