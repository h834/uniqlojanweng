package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.b;
import mj.c;

/* compiled from: DialogEnablePushNotificationBindingImpl.java */
/* loaded from: classes2.dex */
public final class gj extends fj implements b.a, c.a {
    public static final SparseIntArray N;
    public final mj.b I;
    public final mj.c J;
    public final mj.c K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.user_benefit_image, 5);
        sparseIntArray.put(R.id.user_info, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public gj(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, r9, r10);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, N);
        Button button = (Button) b02[3];
        ImageView imageView = (ImageView) b02[1];
        CheckBox checkBox = (CheckBox) b02[4];
        Button button2 = (Button) b02[2];
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.b(this, 4);
        this.J = new mj.c(this, 2);
        this.K = new mj.c(this, 3);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        if ((j10 & 2) != 0) {
            this.C.setOnClickListener(this.K);
            this.D.setOnClickListener(this.L);
            i1.e.b(this.E, this.I, null);
            this.F.setOnClickListener(this.J);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 2L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    xn.h hVar = this.G;
                    if (hVar != null) {
                        z10 = true;
                    }
                    if (z10) {
                        hVar.f36314a.c(an.o1.f1589a);
                        return;
                    }
                    return;
                }
                return;
            }
            xn.h hVar2 = this.G;
            if (hVar2 != null) {
                z10 = true;
            }
            if (z10) {
                hVar2.f36315b.c(an.o1.f1589a);
                return;
            }
            return;
        }
        xn.h hVar3 = this.G;
        if (hVar3 != null) {
            z10 = true;
        }
        if (z10) {
            hVar3.f36315b.c(an.o1.f1589a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // mj.b.a
    public final void g(CompoundButton compoundButton, boolean z10) {
        boolean z11;
        xn.h hVar = this.G;
        if (hVar != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            hVar.f36316c.c(an.o1.f1589a);
        }
    }

    @Override // ij.fj
    public final void n0(xn.h hVar) {
        this.G = hVar;
        synchronized (this) {
            this.M |= 1;
        }
        o(207);
        f0();
    }
}
