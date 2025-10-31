package ij;

import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellMemberPaymentButtonBindingImpl.java */
/* loaded from: classes2.dex */
public final class s6 extends a4 implements c.a {

    @NonNull
    public final Button C;
    public final mj.c D;
    public long E;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s6(@NonNull View view, h1.f fVar) {
        super(view, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.E = -1L;
        ((LinearLayout) b02[0]).setTag(null);
        Button button = (Button) b02[1];
        this.C = button;
        button.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.D = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.E;
            this.E = 0L;
        }
        if ((j10 & 4) != 0) {
            this.C.setOnClickListener(this.D);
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
        return false;
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
    }
}
