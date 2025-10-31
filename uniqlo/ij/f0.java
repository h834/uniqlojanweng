package ij;

import android.content.res.Resources;
import android.view.View;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellAccountMenuSectionHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class f0 extends e0 {

    @NonNull
    public final View D;
    public long E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public f0(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 1, null, null);
        this.E = -1L;
        View view2 = (View) b02[0];
        this.D = view2;
        view2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        Resources resources;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        Boolean bool = this.C;
        long j12 = j10 & 3;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j12 != 0) {
                if (i02) {
                    j11 = 8;
                } else {
                    j11 = 4;
                }
                j10 |= j11;
            }
            if (i02) {
                resources = this.D.getResources();
                i10 = R.dimen.no_space;
            } else {
                resources = this.D.getResources();
                i10 = R.dimen.m_spacing;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
        }
        if ((j10 & 3) != 0) {
            lj.b.r(this.D, f10);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.E != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.E = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.e0
    public final void n0(Boolean bool) {
        this.C = bool;
        synchronized (this) {
            this.E |= 1;
        }
        o(57);
        f0();
    }
}
