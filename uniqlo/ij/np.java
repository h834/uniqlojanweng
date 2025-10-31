package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: FragmentTellUsAboutYouBindingImpl.java */
/* loaded from: classes2.dex */
public final class np extends mp implements c.a {
    public static final SparseIntArray K;
    public final mj.c H;
    public final mj.c I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.gifTellMe, 3);
        sparseIntArray.put(R.id.textWelcome, 4);
        sparseIntArray.put(R.id.textTitle, 5);
        sparseIntArray.put(R.id.divider, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public np(@NonNull View view, h1.f fVar) {
        super(view, r6, r7, r8, fVar);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, K);
        Button button = (Button) b02[1];
        Button button2 = (Button) b02[2];
        ImageView imageView = (ImageView) b02[3];
        this.J = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 1);
        this.I = new mj.c(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        if ((j10 & 2) != 0) {
            this.C.setOnClickListener(this.H);
            this.D.setOnClickListener(this.I);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.J != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.J = 2L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                km.d dVar = this.F;
                if (dVar != null) {
                    z10 = true;
                }
                if (z10) {
                    dVar.f21469e.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        km.d dVar2 = this.F;
        if (dVar2 != null) {
            z10 = true;
        }
        if (z10) {
            dVar2.f21468d.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.mp
    public final void n0(km.d dVar) {
        this.F = dVar;
        synchronized (this) {
            this.J |= 1;
        }
        o(208);
        f0();
    }
}
