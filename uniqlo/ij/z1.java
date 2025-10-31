package ij;

import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellDefaultStylingListItemsBindingImpl.java */
/* loaded from: classes2.dex */
public final class z1 extends y1 implements c.a {

    @NonNull
    public final ConstraintLayout F;
    public final mj.c G;
    public long H;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public z1(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.H = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.F = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.H;
            this.H = 0L;
        }
        xl.c1 c1Var = this.D;
        long j11 = 5 & j10;
        if (j11 != 0 && c1Var != null) {
            str = c1Var.a();
        } else {
            str = null;
        }
        String str2 = str;
        if (j11 != 0) {
            lj.b.l(this.C, str2, false, lj.m0.THUMBNAIL, false, false, null);
        }
        if ((j10 & 4) != 0) {
            this.F.setOnClickListener(this.G);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.H != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.H = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        xl.c1 item = this.D;
        vm.v vVar = this.E;
        if (vVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            vVar.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            vVar.f33564s.c(item);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.y1
    public final void n0(xl.c1 c1Var) {
        this.D = c1Var;
        synchronized (this) {
            this.H |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.y1
    public final void o0(vm.v vVar) {
        this.E = vVar;
        synchronized (this) {
            this.H |= 2;
        }
        o(207);
        f0();
    }
}
