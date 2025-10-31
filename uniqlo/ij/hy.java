package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewStoreDetailTimeLabelBindingImpl.java */
/* loaded from: classes2.dex */
public final class hy extends gy {

    @NonNull
    public final TextView E;
    public long F;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public hy(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 1, null, null);
        this.F = -1L;
        TextView textView = (TextView) b02[0];
        this.E = textView;
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.F;
            this.F = 0L;
        }
        String str = this.C;
        long j11 = j10 & 3;
        boolean z10 = false;
        if (j11 != 0) {
            if (str != null) {
                z10 = str.isEmpty();
            }
            z10 = !z10;
        }
        if (j11 != 0) {
            i1.i.c(this.E, str);
            lj.b.w(this.E, z10, null, null);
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
            this.F = 2L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.gy
    public final void n0(String str) {
        this.C = str;
        synchronized (this) {
            this.F |= 1;
        }
        o(194);
        f0();
    }
}
