package ij;

import android.content.res.Resources;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;
import com.uniqlo.sg.catalogue.R;

/* compiled from: FragmentMessageHistoryBindingImpl.java */
/* loaded from: classes2.dex */
public final class pm extends om {
    public long F;

    public pm(@NonNull View view, h1.f fVar) {
        super(fVar, view, (RecyclerView) h1.v.b0(fVar, view, 1, null, null)[0]);
        this.F = -1L;
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        h1.n nVar;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        kl.f fVar = this.D;
        long j12 = j10 & 7;
        if (j12 != 0) {
            if (fVar != null) {
                nVar = fVar.f21444t;
            } else {
                nVar = null;
            }
            boolean z10 = false;
            k0(0, nVar);
            if (nVar != null) {
                z10 = nVar.f15069b;
            }
            if (j12 != 0) {
                if (z10) {
                    j11 = 16;
                } else {
                    j11 = 8;
                }
                j10 |= j11;
            }
            Resources resources = this.C.getResources();
            if (z10) {
                i10 = R.dimen.m_spacing;
            } else {
                i10 = R.dimen.no_space;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
        }
        if ((j10 & 7) != 0) {
            i1.j.c(this.C, f10);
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
            this.F = 4L;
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
            this.F |= 1;
        }
        return true;
    }

    @Override // ij.om
    public final void n0(kl.f fVar) {
        this.D = fVar;
        synchronized (this) {
            this.F |= 2;
        }
        o(207);
        f0();
    }
}
