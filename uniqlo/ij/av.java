package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: ViewHomeRankingItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class av extends zu implements c.a {

    @NonNull
    public final ConstraintLayout K;
    public final mj.c L;
    public final mj.c M;
    public long N;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public av(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ChipImagesView) r14[4], (FavoriteCheckBox) r14[3], (FlagView) r14[8], (FlagView) r14[6], (PriceView) r14[7], (ImageView) r14[2], (TextView) r14[5], (TextView) r14[1]);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, null);
        this.N = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.K = constraintLayout;
        constraintLayout.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 2);
        this.M = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        long j11 = 22 & j10;
        if ((23 & j10) != 0 && (j10 & 21) != 0) {
            k0(0, null);
        }
        long j12 = 24 & j10;
        if (j12 != 0) {
            str = String.valueOf(h1.v.h0(null));
        } else {
            str = null;
        }
        if ((j10 & 20) == 0) {
            if ((21 & j10) != 0) {
                i1.e.a(this.D, false);
            }
            if ((16 & j10) != 0) {
                this.D.setOnClickListener(this.L);
                this.K.setOnClickListener(this.M);
            }
            if ((j10 & 18) != 0) {
                FavoriteCheckBox.c(this.D, false);
                this.J.setIncludeFontPadding(false);
            }
            if (j11 != 0) {
                str2 = str;
                PriceView.g(this.G, null, null, false, Boolean.FALSE, null, null, false, false);
            } else {
                str2 = str;
            }
            if (j12 != 0) {
                i1.i.c(this.J, str2);
                return;
            }
            return;
        }
        ChipImagesView.a(this.C, null, null, null);
        throw null;
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 16L;
        }
        f0();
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
            this.N |= 1;
        }
        return true;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
