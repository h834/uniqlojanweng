package ij;

import android.content.res.Resources;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: AnnotationErBindingImpl.java */
/* loaded from: classes2.dex */
public final class z extends y {
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.H = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        int i10;
        String str;
        int i11;
        Resources resources;
        int i12;
        long j11;
        Integer num;
        fk.a aVar;
        int i13;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        ek.b bVar = this.E;
        Boolean bool = this.F;
        float f11 = 0.0f;
        fk.c cVar = null;
        if ((j10 & 10) != 0) {
            Resources resources2 = this.f15082e.getContext().getResources();
            if (bVar != null) {
                cVar = bVar.f13002e;
                num = bVar.f13000c;
                aVar = bVar.f13001d;
                str = bVar.f12999b;
            } else {
                str = null;
                num = null;
                aVar = null;
            }
            if (cVar != null) {
                i13 = cVar.getTextSize();
            } else {
                i13 = 0;
            }
            int h02 = h1.v.h0(num);
            if (aVar != null) {
                i10 = aVar.getGravity();
            } else {
                i10 = 0;
            }
            if (resources2 != null) {
                f10 = resources2.getDimension(i13);
            } else {
                f10 = 0.0f;
            }
            i11 = j0.a.getColor(this.f15082e.getContext(), h02);
        } else {
            f10 = 0.0f;
            i10 = 0;
            str = null;
            i11 = 0;
        }
        long j12 = j10 & 12;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j12 != 0) {
                if (i02) {
                    j11 = 32;
                } else {
                    j11 = 16;
                }
                j10 |= j11;
            }
            if (i02) {
                resources = this.D.getResources();
                i12 = R.dimen.xm_spacing;
            } else {
                resources = this.D.getResources();
                i12 = R.dimen.no_space;
            }
            f11 = resources.getDimension(i12);
        }
        if ((j10 & 10) != 0) {
            this.C.setGravity(i10);
            this.C.setTextColor(i11);
            this.C.setTextSize(0, f10);
            i1.i.c(this.C, str);
        }
        if ((j10 & 12) != 0) {
            lj.b.q(this.D, f11);
            lj.b.o(this.D, f11);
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
        return false;
    }

    @Override // ij.y
    public final void n0(ek.b bVar) {
        this.E = bVar;
        synchronized (this) {
            this.H |= 2;
        }
        o(6);
        f0();
    }

    @Override // ij.y
    public final void o0(Boolean bool) {
        this.F = bool;
        synchronized (this) {
            this.H |= 4;
        }
        o(116);
        f0();
    }
}
