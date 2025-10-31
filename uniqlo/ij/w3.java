package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellHomeCategoryModuleItemViewBindingImpl.java */
/* loaded from: classes2.dex */
public final class w3 extends v3 implements c.a {
    public static final SparseIntArray G;

    @NonNull
    public final ConstraintLayout D;
    public final mj.c E;
    public long F;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        G = sparseIntArray;
        sparseIntArray.put(R.id.image, 2);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public w3(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, G);
        this.F = -1L;
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.E = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        long j12 = j10 & 20;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(null);
            if (j12 != 0) {
                if (i02) {
                    j11 = 64;
                } else {
                    j11 = 32;
                }
                j10 |= j11;
            }
            Resources resources = this.D.getResources();
            if (i02) {
                i10 = R.dimen.no_space;
            } else {
                i10 = R.dimen.m_spacing;
            }
            f10 = resources.getDimension(i10);
        } else {
            f10 = 0.0f;
        }
        long j13 = 24 & j10;
        if ((16 & j10) != 0) {
            this.D.setOnClickListener(this.E);
        }
        if ((j10 & 20) != 0) {
            lj.b.r(this.D, f10);
        }
        if (j13 != 0) {
            i1.i.c(this.C, null);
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
            this.F = 16L;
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
