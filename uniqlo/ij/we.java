package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.RatingView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellReviewBindingImpl.java */
/* loaded from: classes2.dex */
public final class we extends ve {
    public static final SparseIntArray M;
    public long L;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        M = sparseIntArray;
        sparseIntArray.put(R.id.review_helpful_flag, 9);
        sparseIntArray.put(R.id.review_helpful_count, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public we(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, (TextView) r14[8], (TextView) r14[5], (RatingView) r14[3], (TextView) r14[1]);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, M);
        TextView textView = (TextView) b02[7];
        TextView textView2 = (TextView) b02[4];
        TextView textView3 = (TextView) b02[2];
        TextView textView4 = (TextView) b02[6];
        this.L = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        String str3;
        Long l10;
        String str4;
        int i10;
        String str5;
        String str6;
        String str7;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        hm.g gVar = this.K;
        long j11 = j10 & 5;
        String str8 = null;
        Integer num = null;
        if (j11 != 0) {
            if (gVar != null) {
                String str9 = gVar.f16006d;
                Integer num2 = gVar.f16009i;
                str = gVar.f16004b;
                str6 = gVar.f16010p;
                str3 = gVar.f16008f;
                l10 = gVar.f16011q;
                str7 = gVar.b(this.f15082e.getContext());
                str2 = gVar.f16007e;
                str5 = str9;
                num = num2;
            } else {
                str5 = null;
                str = null;
                str2 = null;
                str6 = null;
                str3 = null;
                l10 = null;
                str7 = null;
            }
            String str10 = str6;
            i10 = h1.v.h0(num);
            str8 = str7;
            str4 = str10;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            l10 = null;
            str4 = null;
            i10 = 0;
            str5 = null;
        }
        if (j11 != 0) {
            i1.i.c(this.C, str8);
            i1.i.c(this.D, str);
            lj.b.e(this.E, l10);
            i1.i.c(this.F, str5);
            i1.i.c(this.G, str2);
            i1.i.c(this.H, str3);
            RatingView.b(this.I, i10);
            i1.i.c(this.J, str4);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ve
    public final void n0(hm.g gVar) {
        this.K = gVar;
        synchronized (this) {
            this.L |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.ve
    public final void o0(gm.l lVar) {
    }
}
