package i9;

import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import m9.b;

/* compiled from: LibPaymentFragmentCardCvvDescriptionBindingImpl.java */
/* loaded from: classes.dex */
public final class l1 extends k1 implements b.a {

    @NonNull
    public final TextView E;
    public final m9.b F;
    public long G;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public l1(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.G = -1L;
        ((CoordinatorLayout) b02[0]).setTag(null);
        TextView textView = (TextView) b02[1];
        this.E = textView;
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new m9.b(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        if ((j10 & 2) != 0) {
            this.E.setOnClickListener(this.F);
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

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        v9.c cVar = this.C;
        if (cVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.f33200p.c(y9.g.f36739a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // i9.k1
    public final void n0(v9.c cVar) {
        this.C = cVar;
        synchronized (this) {
            this.G |= 1;
        }
        o(211);
        f0();
    }
}
