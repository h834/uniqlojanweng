package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import bk.a;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductSubCategorySearchBindingImpl.java */
/* loaded from: classes2.dex */
public final class od extends nd {
    public long G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public od(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[1], (TextView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.G = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        a.C0076a c0076a = this.E;
        long j11 = j10 & 3;
        if (j11 != 0 && c0076a != null) {
            String str3 = c0076a.f6838b;
            str = c0076a.f6837a;
            str2 = str3;
        } else {
            str = null;
            str2 = null;
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
            lj.b.l(this.D, str2, false, null, false, false, null);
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

    @Override // ij.nd
    public final void n0(a.C0076a c0076a) {
        this.E = c0076a;
        synchronized (this) {
            this.G |= 1;
        }
        o(191);
        f0();
    }
}
