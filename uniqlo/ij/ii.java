package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.Space;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fastretailing.data.product.entity.UserInfo;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellUserStylingListItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class ii extends hi implements c.a {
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
    public ii(@NonNull View view, h1.f fVar) {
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
        String str;
        String str2;
        String str3;
        String str4;
        boolean z10;
        String str5;
        String str6;
        String str7;
        String str8;
        UserInfo userInfo;
        int i10;
        boolean z11;
        int i11;
        long j11;
        synchronized (this) {
            j10 = this.P;
            this.P = 0L;
        }
        xl.r1 r1Var = this.L;
        vm.i iVar = this.M;
        String str9 = null;
        float f10 = 0.0f;
        if ((j10 & 7) != 0) {
            long j12 = j10 & 5;
            if (j12 != 0) {
                if (r1Var != null) {
                    str8 = r1Var.f36067b;
                    userInfo = r1Var.f36068c;
                } else {
                    str8 = null;
                    userInfo = null;
                }
                if (userInfo != null) {
                    i10 = userInfo.getHeight();
                    str6 = userInfo.getSize();
                    str7 = userInfo.getImage();
                    str5 = userInfo.getName();
                } else {
                    str5 = null;
                    str6 = null;
                    str7 = null;
                    i10 = 0;
                }
                if (i10 == 0) {
                    z11 = true;
                } else {
                    z11 = false;
                }
                if (j12 != 0) {
                    if (z11) {
                        j11 = 16;
                    } else {
                        j11 = 8;
                    }
                    j10 |= j11;
                }
                Resources resources = this.D.getResources();
                if (z11) {
                    i11 = R.dimen.xxs_spacing;
                } else {
                    i11 = R.dimen.no_space;
                }
                String str10 = str8;
                f10 = resources.getDimension(i11);
                str3 = str10;
            } else {
                str3 = null;
                str5 = null;
                str6 = null;
                str7 = null;
            }
            if (iVar != null) {
                z10 = iVar.f33530q instanceof an.c2;
            } else {
                z10 = false;
            }
            if (r1Var != null) {
                str9 = r1Var.c(z10);
            }
            str = str5;
            str2 = str6;
            str4 = str7;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
            z10 = false;
        }
        if ((j10 & 6) != 0) {
            lj.b.m(this.C, z10);
        }
        if ((7 & j10) != 0) {
            i1.i.c(this.D, str9);
        }
        if ((5 & j10) != 0) {
            i1.j.d(this.D, f10);
            lj.b.l(this.E, str4, false, lj.m0.PRODUCT_DETAIL_CHIP, true, false, null);
            lj.b.l(this.F, str3, false, lj.m0.THUMBNAIL, false, false, null);
            i1.i.c(this.I, str);
            i1.i.c(this.J, str2);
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
        xl.r1 item = this.L;
        vm.i iVar = this.M;
        if (iVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            iVar.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            iVar.u.c(item);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.hi
    public final void n0(xl.r1 r1Var) {
        this.L = r1Var;
        synchronized (this) {
            this.P |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.hi
    public final void o0(vm.i iVar) {
        this.M = iVar;
        synchronized (this) {
            this.P |= 2;
        }
        o(207);
        f0();
    }
}
