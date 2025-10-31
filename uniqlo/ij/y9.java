package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;
import xl.t;

/* compiled from: CellProductImagePlusTextBindingImpl.java */
/* loaded from: classes2.dex */
public final class y9 extends x9 implements c.a {
    public static final SparseIntArray L;
    public final mj.c J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.vertical_guideline, 6);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y9(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, L);
        TextView textView = (TextView) b02[5];
        TextView textView2 = (TextView) b02[3];
        ImageView imageView = (ImageView) b02[2];
        TextView textView3 = (TextView) b02[4];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        boolean z11;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        t.a aVar = this.I;
        long j11 = 5 & j10;
        boolean z12 = false;
        if (j11 != 0) {
            if (aVar != null) {
                str5 = aVar.h;
                str2 = aVar.f36086k;
                str3 = aVar.f36084i;
                str = aVar.f36085j;
            } else {
                str = null;
                str5 = null;
                str2 = null;
                str3 = null;
            }
            if (str2 != null) {
                z11 = str2.isEmpty();
            } else {
                z11 = false;
            }
            if (str != null) {
                z12 = str.isEmpty();
            }
            z10 = !z11;
            z12 = !z12;
            str4 = str5;
        } else {
            z10 = false;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
            lj.b.w(this.C, z12, null, null);
            i1.i.c(this.D, str2);
            lj.b.w(this.D, z10, null, null);
            lj.b.l(this.E, str4, false, null, false, false, null);
            i1.i.c(this.F, str3);
        }
        if ((j10 & 4) != 0) {
            this.G.setOnClickListener(this.J);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.i1 i1Var = this.H;
        t.a aVar = this.I;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.H1(aVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.x9
    public final void n0(t.a aVar) {
        this.I = aVar;
        synchronized (this) {
            this.K |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.x9
    public final void o0(wl.i1 i1Var) {
        this.H = i1Var;
        synchronized (this) {
            this.K |= 2;
        }
        o(211);
        f0();
    }
}
