package ij;

import android.graphics.Typeface;
import android.graphics.drawable.ColorDrawable;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import bk.a;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductCategorySearchNewBindingImpl.java */
/* loaded from: classes2.dex */
public final class j9 extends i9 {
    public long G;

    public j9(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.G = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        int i10;
        int i11;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        a.c cVar = this.D;
        Boolean bool = this.E;
        Typeface typeface = null;
        if ((j10 & 5) != 0 && cVar != null) {
            str = cVar.f6845a;
        } else {
            str = null;
        }
        long j13 = j10 & 6;
        if (j13 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j13 != 0) {
                if (i02) {
                    j11 = j10 | 16;
                    j12 = 64;
                } else {
                    j11 = j10 | 8;
                    j12 = 32;
                }
                j10 = j11 | j12;
            }
            TextView textView = this.C;
            if (i02) {
                i11 = R.color.tertiary_gray_050;
            } else {
                i11 = R.color.primary_white;
            }
            i10 = h1.v.I(textView, i11);
            typeface = Typeface.defaultFromStyle(i02 ? 1 : 0);
        } else {
            i10 = 0;
        }
        if ((6 & j10) != 0) {
            this.C.setBackground(new ColorDrawable(i10));
            this.C.setTypeface(typeface);
        }
        if ((j10 & 5) != 0) {
            i1.i.c(this.C, str);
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
            this.G = 4L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.i9
    public final void n0(a.c cVar) {
        this.D = cVar;
        synchronized (this) {
            this.G |= 1;
        }
        o(18);
        f0();
    }

    @Override // ij.i9
    public final void o0(Boolean bool) {
        this.E = bool;
        synchronized (this) {
            this.G |= 2;
        }
        o(162);
        f0();
    }
}
