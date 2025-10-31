package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellHomeLinkTextBindingImpl.java */
/* loaded from: classes2.dex */
public final class n4 extends m4 implements c.a {

    @NonNull
    public final ConstraintLayout D;
    public final mj.c E;
    public long F;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n4(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.F = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        int i10;
        int i11;
        int i12;
        int i13;
        long j11;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        if ((j10 & 257) != 0) {
            f10 = h1.v.g0(null);
        } else {
            f10 = 0.0f;
        }
        long j12 = j10 & 288;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(null);
            if (j12 != 0) {
                if (i02) {
                    j11 = 1024;
                } else {
                    j11 = 512;
                }
                j10 |= j11;
            }
            TextView textView = this.C;
            if (i02) {
                i13 = R.color.noticeable;
            } else {
                i13 = R.color.text_disabled;
            }
            i10 = h1.v.I(textView, i13);
        } else {
            i10 = 0;
        }
        if ((258 & j10) != 0 && h1.v.f15074v >= 14) {
            this.C.setAllCaps(false);
        }
        if ((288 & j10) != 0) {
            this.C.setTextColor(i10);
        }
        if ((264 & j10) != 0) {
            lj.b.i(this.C, null);
        }
        if ((257 & j10) != 0) {
            lj.b.h(this.C, f10);
        }
        if ((388 & j10) != 0) {
            TextView textView2 = this.C;
            Float valueOf = Float.valueOf(textView2.getResources().getDimension(R.dimen.m_spacing));
            Float valueOf2 = Float.valueOf(this.C.getResources().getDimension(R.dimen.m_spacing));
            Intrinsics.checkNotNullParameter(textView2, "textView");
            if (valueOf != null) {
                i11 = (int) valueOf.floatValue();
            } else {
                i11 = 0;
            }
            if (valueOf2 != null) {
                i12 = (int) valueOf2.floatValue();
            } else {
                i12 = 0;
            }
            if (lj.o0.f(null)) {
                lj.h.e(textView2.getContext()).p("").K(new lj.c(textView2, true, i11, i12));
            } else if (lj.o0.f(null)) {
                lj.h.e(textView2.getContext()).p("").K(new lj.c(textView2, false, i11, i12));
            } else {
                textView2.setCompoundDrawables(null, null, null, null);
            }
        }
        if ((j10 & 256) != 0) {
            this.D.setOnClickListener(this.E);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.F != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.F = 256L;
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
