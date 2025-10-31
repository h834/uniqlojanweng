package ij;

import android.text.TextUtils;
import android.view.View;
import android.widget.ImageView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductItemDefaultStylingBindingImpl.java */
/* loaded from: classes2.dex */
public final class ua extends ta implements c.a {
    public final mj.c F;
    public long G;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ua(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 2, null, null);
        this.G = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        long j11;
        synchronized (this) {
            j10 = this.G;
            this.G = 0L;
        }
        xl.k kVar = this.D;
        long j12 = j10 & 5;
        int i10 = 0;
        String str = null;
        if (j12 != 0) {
            if (kVar != null) {
                str = kVar.f35959b;
            }
            boolean isEmpty = TextUtils.isEmpty(str);
            if (j12 != 0) {
                if (isEmpty) {
                    j11 = 16;
                } else {
                    j11 = 8;
                }
                j10 |= j11;
            }
            if (isEmpty) {
                i10 = 4;
            }
            z10 = !isEmpty;
        } else {
            z10 = false;
        }
        String str2 = str;
        if ((j10 & 5) != 0) {
            this.C.setVisibility(i10);
            lj.b.l(this.C, str2, false, lj.m0.THUMBNAIL, false, false, null);
            i1.j.b(this.C, this.F, z10);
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
            this.G = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        xl.k item = this.D;
        wl.i1 i1Var = this.E;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            hj.a.b(i1Var.H, "Styling", "Click_Styling", "StylingBook", 0L, i1Var.D3, null, null, null, null, null, item.f35958a, null, null, null, 126904);
            hj.j.t(i1Var.I, "styling", "click_styling", item.f35958a, null, null, i1Var.R1.f15070b, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
            i1Var.A0.c(new Pair<>(item, xl.e1.BOOK));
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ta
    public final void n0(xl.k kVar) {
        this.D = kVar;
        synchronized (this) {
            this.G |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.ta
    public final void o0(wl.i1 i1Var) {
        this.E = i1Var;
        synchronized (this) {
            this.G |= 2;
        }
        o(207);
        f0();
    }
}
