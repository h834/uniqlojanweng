package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellUserStylingListItemsBindingImpl.java */
/* loaded from: classes2.dex */
public final class ki extends ji implements c.a {
    public static final SparseIntArray Q;

    @NonNull
    public final ConstraintLayout N;
    public final mj.c O;
    public long P;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.model_info_layout, 7);
        sparseIntArray.put(R.id.left_space, 8);
        sparseIntArray.put(R.id.size, 9);
        sparseIntArray.put(R.id.right_space, 10);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ki(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r16);
        Object[] b02 = h1.v.b0(fVar, view, 11, null, Q);
        TextView textView = (TextView) b02[5];
        TextView textView2 = (TextView) b02[4];
        ImageView imageView = (ImageView) b02[2];
        ImageView imageView2 = (ImageView) b02[1];
        Space space = (Space) b02[8];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[7];
        TextView textView3 = (TextView) b02[3];
        TextView textView4 = (TextView) b02[6];
        Space space2 = (Space) b02[10];
        this.P = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[0];
        this.N = constraintLayout2;
        constraintLayout2.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.O = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        String str;
        String str2;
        String str3;
        String str4;
        boolean z10;
        boolean z11;
        xl.q1 q1Var;
        String str5;
        boolean z12;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.P;
            this.P = 0L;
        }
        xl.s1 s1Var = this.L;
        vm.v vVar = this.M;
        long j12 = j10 & 5;
        String str6 = null;
        if (j12 != 0) {
            if (s1Var != null) {
                str2 = s1Var.f36076b;
                q1Var = s1Var.f36077c;
            } else {
                q1Var = null;
                str2 = null;
            }
            if (q1Var != null) {
                String str7 = q1Var.f36048d;
                str5 = q1Var.f36045a;
                String a10 = q1Var.a();
                str3 = q1Var.f36046b;
                str = str7;
                str6 = a10;
            } else {
                str = null;
                str5 = null;
                str3 = null;
            }
            if (str6 == "-") {
                z12 = true;
            } else {
                z12 = false;
            }
            if (j12 != 0) {
                if (z12) {
                    j11 = 16;
                } else {
                    j11 = 8;
                }
                j10 |= j11;
            }
            Resources resources = this.D.getResources();
            if (z12) {
                i10 = R.dimen.xxs_spacing;
            } else {
                i10 = R.dimen.no_space;
            }
            f10 = resources.getDimension(i10);
            str4 = str5;
        } else {
            f10 = 0.0f;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        long j13 = j10 & 6;
        if (j13 != 0) {
            if (vVar != null) {
                z11 = vVar.f33562q.c0();
            } else {
                z11 = false;
            }
            z10 = !z11;
        } else {
            z10 = false;
        }
        if (j13 != 0) {
            lj.b.m(this.C, z10);
        }
        if ((j10 & 5) != 0) {
            i1.i.c(this.D, str6);
            i1.j.d(this.D, f10);
            lj.b.l(this.E, str4, false, lj.m0.PRODUCT_DETAIL_CHIP, true, false, null);
            lj.b.l(this.F, str2, false, lj.m0.THUMBNAIL, false, false, null);
            i1.i.c(this.I, str3);
            i1.i.c(this.J, str);
        }
        if ((j10 & 4) != 0) {
            this.N.setOnClickListener(this.O);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.P != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.P = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        xl.s1 item = this.L;
        vm.v vVar = this.M;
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

    @Override // ij.ji
    public final void n0(xl.s1 s1Var) {
        this.L = s1Var;
        synchronized (this) {
            this.P |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.ji
    public final void o0(vm.v vVar) {
        this.M = vVar;
        synchronized (this) {
            this.P |= 2;
        }
        o(207);
        f0();
    }
}
