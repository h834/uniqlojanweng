package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellFavoriteProductEmptyBindingImpl.java */
/* loaded from: classes2.dex */
public final class j2 extends i2 {
    public static final SparseIntArray H;
    public long G;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        H = sparseIntArray;
        sparseIntArray.put(R.id.textView3, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j2(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (TextView) r0[2], (LinearLayout) r0[0]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, H);
        ImageView imageView = (ImageView) b02[1];
        this.G = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        int i10;
        float f11;
        int i11;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        Boolean bool = this.F;
        long j13 = j10 & 3;
        int i12 = 0;
        if (j13 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j13 != 0) {
                if (i02) {
                    j11 = j10 | 8 | 32 | 128;
                    j12 = 512;
                } else {
                    j11 = j10 | 4 | 16 | 64;
                    j12 = 256;
                }
                j10 = j11 | j12;
            }
            Resources resources = this.D.getResources();
            if (i02) {
                f10 = resources.getDimension(R.dimen.s_spacing);
            } else {
                f10 = resources.getDimension(R.dimen.m_spacing);
            }
            TextView textView = this.D;
            if (i02) {
                i11 = R.color.text_hint;
            } else {
                i11 = R.color.primary_black;
            }
            i10 = h1.v.I(textView, i11);
            if (i02) {
                f11 = this.E.getResources().getDimension(R.dimen.xl_spacing);
            } else {
                f11 = this.E.getResources().getDimension(R.dimen.m_spacing);
            }
            if (!i02) {
                i12 = 8;
            }
        } else {
            f10 = 0.0f;
            i10 = 0;
            f11 = 0.0f;
        }
        if ((j10 & 3) != 0) {
            this.C.setVisibility(i12);
            lj.b.r(this.D, f10);
            this.D.setTextColor(i10);
            lj.b.p(this.E, f11);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.G != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.G = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.i2
    public final void n0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.G |= 1;
        }
        o(95);
        f0();
    }
}
