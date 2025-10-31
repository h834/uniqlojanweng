package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.RatingView;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: ViewReviewRatingBindingImpl.java */
/* loaded from: classes2.dex */
public final class zw extends yw implements c.a {
    public final mj.c G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zw(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RatingView) r0[2], (TextView) r0[1], (TextView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.H = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        String str;
        h1.o<hm.j> oVar;
        hm.j jVar;
        Integer num;
        Float f11;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        gm.l lVar = this.F;
        long j11 = 7 & j10;
        String str2 = null;
        if (j11 != 0) {
            if (lVar != null) {
                oVar = lVar.f14934w;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                jVar = oVar.f15070b;
            } else {
                jVar = null;
            }
            if (jVar != null) {
                f11 = jVar.f16029a;
                num = jVar.f16030b;
            } else {
                num = null;
                f11 = null;
            }
            str = this.D.getResources().getString(R.string.review_average_title, f11);
            f10 = h1.v.g0(f11);
            if (num != null) {
                str2 = num.toString();
            }
        } else {
            f10 = 0.0f;
            str = null;
        }
        if (j11 != 0) {
            RatingView.b(this.C, f10);
            RatingView.c(this.C, str2);
            i1.i.c(this.D, str);
        }
        if ((j10 & 4) != 0) {
            this.E.setOnClickListener(this.G);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        gm.l lVar = this.F;
        if (lVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            String str = lVar.f14931s;
            if (str != null) {
                lVar.u.c(str);
            } else {
                Intrinsics.k("productId");
                throw null;
            }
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
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.yw
    public final void n0(gm.l lVar) {
        this.F = lVar;
        synchronized (this) {
            this.H |= 2;
        }
        o(159);
        f0();
    }
}
