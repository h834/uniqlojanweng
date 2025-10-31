package ij;

import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.viewpager2.widget.ViewPager2;
import com.google.android.gms.dynamite.descriptors.com.google.android.gms.measurement.dynamite.ModuleDescriptor;
import com.uniqlo.ja.catalogue.util.shiftindicator.HorizontalDotsIndicator;
import com.uniqlo.sg.catalogue.R;

/* compiled from: PlpMediaCarouselListBindingImpl.java */
/* loaded from: classes2.dex */
public final class dt extends ct {
    public static final SparseIntArray P;
    public long O;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.imagePlaceHolder, 5);
        sparseIntArray.put(R.id.view_pager, 6);
        sparseIntArray.put(R.id.dots_indicator, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public dt(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, (ImageView) r0[4], (ConstraintLayout) r0[3], (ConstraintLayout) r0[0], (ViewPager2) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, P);
        ImageView imageView = (ImageView) b02[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        HorizontalDotsIndicator horizontalDotsIndicator = (HorizontalDotsIndicator) b02[7];
        this.O = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        Drawable drawable;
        Drawable drawable2;
        float f10;
        Resources resources;
        int i10;
        long j11;
        int i11;
        int i12;
        synchronized (this) {
            j10 = this.O;
            this.O = 0L;
        }
        Boolean bool = this.K;
        Boolean bool2 = this.J;
        fk.d dVar = this.M;
        Boolean bool3 = this.L;
        if ((j10 & 17) != 0) {
            z10 = h1.v.i0(bool);
        } else {
            z10 = false;
        }
        if ((j10 & 18) != 0) {
            z11 = h1.v.i0(bool2);
        } else {
            z11 = false;
        }
        if ((j10 & 20) != 0) {
            if (dVar != null) {
                i12 = dVar.getArrowLeft();
                i11 = dVar.getArrowRight();
            } else {
                i11 = 0;
                i12 = 0;
            }
            drawable2 = j0.a.getDrawable(this.f15082e.getContext(), i12);
            drawable = j0.a.getDrawable(this.f15082e.getContext(), i11);
        } else {
            drawable = null;
            drawable2 = null;
        }
        long j12 = j10 & 24;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(bool3);
            if (j12 != 0) {
                if (i02) {
                    j11 = 64;
                } else {
                    j11 = 32;
                }
                j10 |= j11;
            }
            if (i02) {
                resources = this.H.getResources();
                i10 = R.dimen.m_spacing;
            } else {
                resources = this.H.getResources();
                i10 = R.dimen.no_space;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
        }
        if ((j10 & 20) != 0) {
            this.C.setImageDrawable(drawable2);
            this.F.setImageDrawable(drawable);
        }
        if ((j10 & 18) != 0) {
            lj.b.w(this.D, z11, null, null);
        }
        if ((17 & j10) != 0) {
            lj.b.w(this.G, z10, null, null);
        }
        if ((j10 & 24) != 0) {
            lj.b.p(this.H, f10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.O != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.O = 16L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ct
    public final void n0(fk.d dVar) {
        this.M = dVar;
        synchronized (this) {
            this.O |= 4;
        }
        o(7);
        f0();
    }

    @Override // ij.ct
    public final void o0(Boolean bool) {
        this.J = bool;
        synchronized (this) {
            this.O |= 2;
        }
        o(9);
        f0();
    }

    @Override // ij.ct
    public final void p0(Boolean bool) {
        this.L = bool;
        synchronized (this) {
            this.O |= 8;
        }
        o(91);
        f0();
    }

    @Override // ij.ct
    public final void q0(Boolean bool) {
        this.K = bool;
        synchronized (this) {
            this.O |= 1;
        }
        o(ModuleDescriptor.MODULE_VERSION);
        f0();
    }
}
