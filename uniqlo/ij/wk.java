package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.Unit;
import mj.c;

/* compiled from: DialogTermsofusePrivacypolicyBindingImpl.java */
/* loaded from: classes2.dex */
public final class wk extends vk implements c.a {
    public static final SparseIntArray K;
    public final mj.c H;
    public final mj.c I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.guidelineLeft, 4);
        sparseIntArray.put(R.id.guidelineRight, 5);
        sparseIntArray.put(R.id.main_text_container, 6);
        sparseIntArray.put(R.id.divider1, 7);
        sparseIntArray.put(R.id.divider2, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public wk(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, (TextView) r0[3], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, K);
        TextView textView = (TextView) b02[1];
        this.J = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new mj.c(this, 2);
        this.I = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        ml.d dVar = this.F;
        long j11 = 3 & j10;
        if (j11 != 0 && dVar != null) {
            str = dVar.z();
        } else {
            str = null;
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
        }
        if ((j10 & 2) != 0) {
            this.D.setOnClickListener(this.H);
            this.E.setOnClickListener(this.I);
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
                ml.d dVar = this.F;
                if (dVar != null) {
                    z10 = true;
                }
                if (z10) {
                    dVar.C.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            return;
        }
        ml.d dVar2 = this.F;
        if (dVar2 != null) {
            z10 = true;
        }
        if (z10) {
            dVar2.B.c(Unit.f21786a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.vk
    public final void n0(ml.d dVar) {
        this.F = dVar;
        synchronized (this) {
            this.J |= 1;
        }
        o(207);
        f0();
    }
}
