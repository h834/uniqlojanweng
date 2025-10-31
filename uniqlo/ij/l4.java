package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellHomeLinkListBindingImpl.java */
/* loaded from: classes2.dex */
public final class l4 extends k4 implements c.a {

    @NonNull
    public final ConstraintLayout D;

    @NonNull
    public final TextView E;
    public final mj.c F;
    public long G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public l4(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.G = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.D = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) b02[2];
        this.E = textView;
        textView.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        int i10;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        long j11 = 9 & j10;
        if (j11 != 0) {
            i10 = h1.v.h0(null);
        } else {
            i10 = 0;
        }
        if (j11 != 0) {
            this.C.setImageResource(i10);
            lj.b.w(this.C, false, null, null);
            i1.i.c(this.E, null);
        }
        if ((j10 & 8) != 0) {
            this.D.setOnClickListener(this.F);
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
            this.G = 8L;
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
