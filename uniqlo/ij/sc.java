package ij;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.fastretailing.data.product.entity.UserInfo;
import com.uniqlo.sg.catalogue.R;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductItemUserStylingBindingImpl.java */
/* loaded from: classes2.dex */
public final class sc extends rc implements c.a {
    public static final SparseIntArray N;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.model_info_layout, 7);
        sparseIntArray.put(R.id.size, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sc(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10, r11, r12);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, N);
        TextView textView = (TextView) b02[5];
        TextView textView2 = (TextView) b02[4];
        ImageView imageView = (ImageView) b02[2];
        ImageView imageView2 = (ImageView) b02[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[7];
        TextView textView3 = (TextView) b02[3];
        TextView textView4 = (TextView) b02[6];
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        String str3;
        float f10;
        int i10;
        boolean z10;
        boolean z11;
        String str4;
        String str5;
        String str6;
        boolean z12;
        int i11;
        String str7;
        UserInfo userInfo;
        int i12;
        int i13;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        xl.r1 r1Var = this.J;
        wl.i1 i1Var = this.K;
        String str8 = null;
        float f11 = 0.0f;
        if ((j10 & 7) != 0) {
            long j13 = j10 & 5;
            if (j13 != 0) {
                if (r1Var != null) {
                    str7 = r1Var.f36067b;
                    userInfo = r1Var.f36068c;
                } else {
                    str7 = null;
                    userInfo = null;
                }
                boolean isEmpty = TextUtils.isEmpty(str7);
                if (j13 != 0) {
                    if (isEmpty) {
                        j12 = 16;
                    } else {
                        j12 = 8;
                    }
                    j10 |= j12;
                }
                if (userInfo != null) {
                    i12 = userInfo.getHeight();
                    str5 = userInfo.getSize();
                    str6 = userInfo.getImage();
                    str2 = userInfo.getName();
                } else {
                    str2 = null;
                    str5 = null;
                    str6 = null;
                    i12 = 0;
                }
                if (isEmpty) {
                    i11 = 4;
                } else {
                    i11 = 0;
                }
                boolean z13 = true;
                z12 = !isEmpty;
                if (i12 != 0) {
                    z13 = false;
                }
                if ((j10 & 5) != 0) {
                    if (z13) {
                        j11 = 64;
                    } else {
                        j11 = 32;
                    }
                    j10 |= j11;
                }
                Resources resources = this.D.getResources();
                if (z13) {
                    i13 = R.dimen.xxs_spacing;
                } else {
                    i13 = R.dimen.no_space;
                }
                String str9 = str7;
                f11 = resources.getDimension(i13);
                str = str9;
            } else {
                str = null;
                str2 = null;
                str5 = null;
                str6 = null;
                z12 = false;
                i11 = 0;
            }
            if (i1Var != null) {
                z11 = i1Var.L instanceof an.c2;
            } else {
                z11 = false;
            }
            if (r1Var != null) {
                str8 = r1Var.c(z11);
            }
            f10 = f11;
            z10 = z12;
            str4 = str5;
            str3 = str6;
            i10 = i11;
        } else {
            str = null;
            str2 = null;
            str3 = null;
            f10 = 0.0f;
            i10 = 0;
            z10 = false;
            z11 = false;
            str4 = null;
        }
        if ((j10 & 6) != 0) {
            lj.b.m(this.C, z11);
        }
        if ((7 & j10) != 0) {
            i1.i.c(this.D, str8);
        }
        if ((j10 & 5) != 0) {
            i1.j.d(this.D, f10);
            lj.b.l(this.E, str3, false, lj.m0.PRODUCT_DETAIL_CHIP, true, false, null);
            this.F.setVisibility(i10);
            lj.b.l(this.F, str, false, lj.m0.THUMBNAIL, false, false, null);
            i1.j.b(this.F, this.L, z10);
            i1.i.c(this.H, str2);
            i1.i.c(this.I, str4);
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
            this.M = 4L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        xl.r1 item = this.J;
        wl.i1 i1Var = this.K;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            hj.a.b(i1Var.H, "Styling", "Click_Styling", "StyleHint", 0L, i1Var.D3, null, null, null, null, null, null, item.f36066a, null, null, 122808);
            hj.j.t(i1Var.I, "stylehint", "click_styling", item.f36066a, null, null, i1Var.R1.f15070b, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
            i1Var.A0.c(new Pair<>(item, xl.e1.HINT));
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.rc
    public final void n0(xl.r1 r1Var) {
        this.J = r1Var;
        synchronized (this) {
            this.M |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.rc
    public final void o0(wl.i1 i1Var) {
        this.K = i1Var;
        synchronized (this) {
            this.M |= 2;
        }
        o(207);
        f0();
    }
}
