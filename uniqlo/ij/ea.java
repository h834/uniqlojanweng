package ij;

import android.content.Context;
import android.graphics.Typeface;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductItemAboutTitleBindingImpl.java */
/* loaded from: classes2.dex */
public final class ea extends da {
    public static final SparseIntArray I;

    @NonNull
    public final ImageView G;
    public long H;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        I = sparseIntArray;
        sparseIntArray.put(R.id.layout_title, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ea(@NonNull View view, h1.f fVar) {
        super(fVar, view, r1, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, I);
        View view2 = (View) b02[3];
        this.H = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        ImageView imageView = (ImageView) b02[2];
        this.G = imageView;
        imageView.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        Drawable drawable;
        Typeface typeface;
        int i10;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        h1.n nVar = this.F;
        String str = this.E;
        long j13 = j10 & 9;
        boolean z10 = false;
        z10 = false;
        if (j13 != 0) {
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
            if (j13 != 0) {
                if (z10) {
                    j11 = j10 | 32;
                    j12 = 128;
                } else {
                    j11 = j10 | 16;
                    j12 = 64;
                }
                j10 = j11 | j12;
            }
            Context context = this.G.getContext();
            if (z10) {
                i10 = R.drawable.ic_subtract;
            } else {
                i10 = R.drawable.ic_plus;
            }
            drawable = j.a.a(context, i10);
            typeface = Typeface.defaultFromStyle(z10 ? 1 : 0);
        } else {
            drawable = null;
            typeface = null;
        }
        long j14 = 10 & j10;
        if ((j10 & 9) != 0) {
            lj.b.m(this.C, z10);
            this.G.setBackground(drawable);
            this.D.setTypeface(typeface);
        }
        if (j14 != 0) {
            i1.i.c(this.D, str);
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
            this.H = 8L;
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
            this.H |= 1;
        }
        return true;
    }

    @Override // ij.da
    public final void n0(h1.n nVar) {
        k0(0, nVar);
        this.F = nVar;
        synchronized (this) {
            this.H |= 1;
        }
        o(43);
        f0();
    }

    @Override // ij.da
    public final void o0(String str) {
        this.E = str;
        synchronized (this) {
            this.H |= 2;
        }
        o(198);
        f0();
    }

    @Override // ij.da
    public final void p0(wl.i1 i1Var) {
    }
}
