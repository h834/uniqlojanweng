package ij;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: ViewStyleHintListItemCountBindingImpl.java */
/* loaded from: classes2.dex */
public final class bz extends az {

    @NonNull
    public final TextView D;
    public long E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public bz(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.E = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        TextView textView = (TextView) b02[1];
        this.D = textView;
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        vm.f fVar = this.C;
        long j11 = j10 & 7;
        String str = null;
        h1.q qVar = null;
        if (j11 != 0) {
            if (fVar != null) {
                qVar = fVar.f33519z;
            }
            k0(0, qVar);
            if (qVar != null) {
                i10 = qVar.f15072b;
            } else {
                i10 = 0;
            }
            str = this.D.getResources().getString(R.string.text_search_result_num, String.valueOf(i10));
        }
        if (j11 != 0) {
            i1.i.c(this.D, str);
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
            this.E = 4L;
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
            this.E |= 1;
        }
        return true;
    }

    @Override // ij.az
    public final void n0(vm.f fVar) {
        this.C = fVar;
        synchronized (this) {
            this.E |= 2;
        }
        o(207);
        f0();
    }
}
