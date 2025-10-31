package ij;

import android.content.res.Resources;
import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellStoreSelectionBindingImpl.java */
/* loaded from: classes2.dex */
public final class zg extends yg implements c.a {
    public static final SparseIntArray O;

    @NonNull
    public final ConstraintLayout L;
    public final mj.c M;
    public long N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(R.id.divider, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zg(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (ImageView) r0[4], (TextView) r0[5], (TextView) r0[3], (Button) r0[6], (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, O);
        TextView textView = (TextView) b02[2];
        this.N = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.L = constraintLayout;
        constraintLayout.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.M = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        Integer num;
        boolean z10;
        boolean z11;
        String str;
        Integer num2;
        boolean z12;
        boolean z13;
        boolean z14;
        String str2;
        boolean z15;
        String str3;
        String str4;
        String str5;
        Integer num3;
        Resources resources;
        int i10;
        long j11;
        Boolean bool;
        gk.x xVar;
        boolean z16;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        qm.g gVar = this.I;
        Boolean bool2 = this.K;
        long j12 = j10 & 9;
        if (j12 != 0) {
            if (gVar != null) {
                xVar = gVar.f28573g;
                str = gVar.f28567a;
                if (xVar != null) {
                    z16 = true;
                } else {
                    z16 = false;
                }
                z10 = gVar.f28574i;
                bool = gVar.h;
            } else {
                z10 = false;
                bool = null;
                str = null;
                xVar = null;
                z16 = false;
            }
            if (j12 != 0) {
                if (z10) {
                    j10 |= 32;
                } else {
                    j10 |= 16;
                }
            }
            if (xVar != null) {
                num = xVar.getStockTextResId();
                num2 = xVar.getStockImageResId();
            } else {
                num = null;
                num2 = null;
            }
            boolean isEmpty = TextUtils.isEmpty(str);
            boolean i02 = h1.v.i0(bool);
            if (num != null) {
                z12 = true;
            } else {
                z12 = false;
            }
            boolean z17 = !isEmpty;
            boolean z18 = !i02;
            if ((j10 & 9) != 0) {
                if (z12) {
                    j10 |= 128;
                } else {
                    j10 |= 64;
                }
            }
            z11 = h1.v.i0(Boolean.valueOf(z18));
            z13 = z16;
            z14 = z17;
        } else {
            num = null;
            z10 = false;
            z11 = false;
            str = null;
            num2 = null;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        long j13 = j10 & 12;
        if (j13 != 0) {
            boolean i03 = h1.v.i0(bool2);
            if (j13 != 0) {
                if (i03) {
                    j11 = 512;
                } else {
                    j11 = 256;
                }
                j10 |= j11;
            }
            boolean z19 = !i03;
            if (i03) {
                resources = this.G.getResources();
                i10 = R.string.text_selected;
            } else {
                resources = this.G.getResources();
                i10 = R.string.text_semi_order_select;
            }
            str2 = resources.getString(i10);
            z15 = h1.v.i0(Boolean.valueOf(z19));
        } else {
            str2 = null;
            z15 = false;
        }
        if ((j10 & 128) != 0) {
            str3 = this.f15082e.getContext().getString(h1.v.h0(num));
        } else {
            str3 = null;
        }
        if ((32 & j10) != 0) {
            if (gVar != null) {
                num3 = gVar.f28572f;
                str5 = gVar.f28571e;
            } else {
                str5 = null;
                num3 = null;
            }
            str4 = this.f15082e.getContext().getString(h1.v.h0(num3), str5);
        } else {
            str4 = null;
        }
        long j14 = 9 & j10;
        if (j14 != 0) {
            if (!z10) {
                str4 = "";
            }
            if (!z12) {
                str3 = "";
            }
        } else {
            str4 = null;
            str3 = null;
        }
        if (j14 != 0) {
            i1.i.c(this.C, str4);
            lj.b.w(this.C, z10, null, null);
            lj.b.f(this.D, num2);
            boolean z20 = z13;
            lj.b.w(this.D, z20, null, null);
            i1.i.c(this.E, str3);
            lj.b.w(this.E, z20, null, null);
            lj.b.w(this.F, z11, null, null);
            i1.i.c(this.H, str);
            lj.b.w(this.H, z14, null, null);
        }
        if ((8 & j10) != 0) {
            this.L.setOnClickListener(this.M);
        }
        if ((j10 & 12) != 0) {
            i1.i.c(this.G, str2);
            this.G.setEnabled(z15);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        qm.g gVar = this.I;
        um.z zVar = this.J;
        if (zVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            zVar.y(gVar);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.yg
    public final void n0(Boolean bool) {
        this.K = bool;
        synchronized (this) {
            this.N |= 4;
        }
        o(97);
        f0();
    }

    @Override // ij.yg
    public final void o0(qm.g gVar) {
        this.I = gVar;
        synchronized (this) {
            this.N |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.yg
    public final void p0(um.z zVar) {
        this.J = zVar;
        synchronized (this) {
            this.N |= 2;
        }
        o(188);
        f0();
    }
}
