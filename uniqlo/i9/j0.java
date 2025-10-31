package i9;

import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: LibPaymentCellCardOptionBindingImpl.java */
/* loaded from: classes.dex */
public final class j0 extends i0 {
    public static final SparseIntArray J;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.option_divider, 3);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j0(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[1], (TextView) r0[2], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, J);
        this.I = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        boolean z10 = this.G;
        String str = this.E;
        Drawable drawable = this.F;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        if ((j10 & 12) != 0) {
            this.C.setImageDrawable(drawable);
        }
        if (j11 != 0) {
            this.D.setEnabled(z10);
        }
        if (j12 != 0) {
            i1.i.c(this.D, str);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 8L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // i9.i0
    public final void n0(boolean z10) {
        this.G = z10;
        synchronized (this) {
            this.I |= 1;
        }
        o(40);
        f0();
    }

    @Override // i9.i0
    public final void o0(Drawable drawable) {
        this.F = drawable;
        synchronized (this) {
            this.I |= 4;
        }
        o(60);
        f0();
    }

    @Override // i9.i0
    public final void p0(String str) {
        this.E = str;
        synchronized (this) {
            this.I |= 2;
        }
        o(198);
        f0();
    }
}
