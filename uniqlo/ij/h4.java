package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.constraintlayout.widget.Guideline;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellHomeImagePlusTextBindingImpl.java */
/* loaded from: classes2.dex */
public final class h4 extends g4 implements c.a {
    public static final SparseIntArray L;

    @NonNull
    public final ConstraintLayout I;
    public final mj.c J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.text_info_container, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public h4(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10, (Guideline) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, L);
        TextView textView = (TextView) b02[5];
        ImageView imageView = (ImageView) b02[2];
        TextView textView2 = (TextView) b02[4];
        TextView textView3 = (TextView) b02[7];
        PriceView priceView = (PriceView) b02[6];
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.I = constraintLayout;
        constraintLayout.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        float f11;
        int i10;
        int i11;
        int i12;
        boolean z10;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        long j11 = j10 & 9;
        if (j11 != 0) {
            int h02 = h1.v.h0(null);
            int h03 = h1.v.h0(null);
            int h04 = h1.v.h0(null);
            if (j11 != 0) {
                j10 |= 256;
            }
            if ((j10 & 9) != 0) {
                j10 = j10 | 16 | 64;
            }
            i10 = j0.a.getColor(this.f15082e.getContext(), h02);
            i11 = j0.a.getColor(this.f15082e.getContext(), h03);
            i12 = j0.a.getColor(this.f15082e.getContext(), h04);
            f10 = this.G.getResources().getDimension(R.dimen.no_space);
            f11 = this.C.getResources().getDimension(R.dimen.no_space);
            z10 = true;
        } else {
            f10 = 0.0f;
            f11 = 0.0f;
            i10 = 0;
            i11 = 0;
            i12 = 0;
            z10 = false;
        }
        long j12 = j10 & 10;
        if ((9 & j10) != 0) {
            lj.b.n(this.C, f11);
            i1.i.c(this.C, null);
            lj.b.w(this.C, z10, null, null);
            lj.b.l(this.D, null, false, null, false, false, null);
            i1.i.c(this.E, null);
            i1.i.c(this.F, null);
            this.F.setTextColor(i11);
            lj.b.w(this.F, z10, null, null);
            lj.b.n(this.G, f10);
            PriceView.a(this.G, Integer.valueOf(i10));
            this.G.setVisibility(0);
            PriceView.e(this.G, Integer.valueOf(i12), null, null);
            lj.b.w(this.G, z10, null, null);
            Guideline guideline = this.H;
            Intrinsics.checkNotNullParameter(guideline, "guideline");
            ViewGroup.LayoutParams layoutParams = guideline.getLayoutParams();
            Intrinsics.d(layoutParams, "null cannot be cast to non-null type androidx.constraintlayout.widget.ConstraintLayout.LayoutParams");
            ConstraintLayout.b bVar = (ConstraintLayout.b) layoutParams;
            bVar.f2811c = 0.0f;
            guideline.setLayoutParams(bVar);
        }
        if (j12 != 0) {
            this.F.setIncludeFontPadding(false);
        }
        if ((j10 & 8) != 0) {
            this.I.setOnClickListener(this.J);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
