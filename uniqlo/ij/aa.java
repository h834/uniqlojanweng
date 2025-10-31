package ij;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;

/* compiled from: CellProductItemAboutContentBindingImpl.java */
/* loaded from: classes2.dex */
public final class aa extends z9 {
    public static final SparseIntArray O;

    @NonNull
    public final ConstraintLayout M;
    public long N;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        O = sparseIntArray;
        sparseIntArray.put(R.id.product_material_id_label, 9);
        sparseIntArray.put(R.id.product_material_others, 10);
        sparseIntArray.put(R.id.divider, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public aa(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, r9, r10, (TextView) r0[5], (TextView) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 12, null, O);
        TextView textView = (TextView) b02[1];
        TextView textView2 = (TextView) b02[3];
        TextView textView3 = (TextView) b02[2];
        TextView textView4 = (TextView) b02[6];
        TextView textView5 = (TextView) b02[8];
        this.N = -1L;
        this.C.setTag(null);
        ((LinearLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[7];
        this.M = constraintLayout;
        constraintLayout.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:36:0x0093  */
    /* JADX WARN: Removed duplicated region for block: B:39:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00bb  */
    /* JADX WARN: Removed duplicated region for block: B:56:0x00e0  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x00f0  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0101  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x010f  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x0116  */
    /* JADX WARN: Removed duplicated region for block: B:73:0x012a  */
    /* JADX WARN: Removed duplicated region for block: B:76:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0127  */
    /* JADX WARN: Removed duplicated region for block: B:78:0x00f8  */
    /* JADX WARN: Removed duplicated region for block: B:80:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x00ad  */
    /* JADX WARN: Removed duplicated region for block: B:83:0x009a  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        String str;
        String str2;
        boolean z10;
        boolean z11;
        String str3;
        String str4;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        long j11;
        long j12;
        boolean z16;
        long j13;
        boolean z17;
        Integer num;
        h1.o<cm.a> oVar;
        cm.a aVar;
        String str5;
        xl.y yVar;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        String str6 = this.K;
        Integer num2 = this.L;
        wl.i1 i1Var = this.J;
        if ((j10 & 20) != 0) {
            i10 = h1.v.h0(num2);
        } else {
            i10 = 0;
        }
        long j14 = j10 & 25;
        if (j14 != 0) {
            if (i1Var != null) {
                oVar = i1Var.B1;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                aVar = oVar.f15070b;
            } else {
                aVar = null;
            }
            if (aVar != null) {
                str5 = aVar.f7559v;
                str = aVar.f7549k;
                str3 = aVar.f7556r;
                str2 = aVar.f7561x;
            } else {
                str = null;
                str2 = null;
                str5 = null;
                str3 = null;
            }
            z11 = TextUtils.isEmpty(str5);
            boolean isEmpty = TextUtils.isEmpty(str);
            if (j14 != 0) {
                if (z11) {
                    j10 |= 64;
                } else {
                    j10 |= 32;
                }
            }
            z10 = !isEmpty;
            long j15 = j10 & 24;
            if (j15 != 0) {
                if (i1Var != null) {
                    yVar = i1Var.f34605r3;
                } else {
                    yVar = null;
                }
                if (yVar != null) {
                    str4 = yVar.S;
                } else {
                    str4 = null;
                }
                z12 = !TextUtils.isEmpty(str4);
                if (j15 != 0) {
                    if (z12) {
                        j10 |= 1024;
                    } else {
                        j10 |= 512;
                    }
                }
                if ((j10 & 64) == 0) {
                    z13 = !TextUtils.isEmpty(str2);
                } else {
                    z13 = false;
                }
                if ((j10 & 1024) == 0) {
                    if (i1Var != null) {
                        z14 = i1Var.C1();
                    } else {
                        z14 = false;
                    }
                    z15 = !z14;
                } else {
                    z14 = false;
                    z15 = false;
                }
                j11 = j10 & 25;
                if (j11 == 0) {
                    if (!z11) {
                        z13 = false;
                    }
                    if (j11 != 0) {
                        if (z13) {
                            j10 |= 256;
                        } else {
                            j10 |= 128;
                        }
                    }
                } else {
                    z13 = false;
                }
                j12 = j10 & 24;
                if (j12 == 0 && z12) {
                    z16 = z15;
                } else {
                    z16 = false;
                }
                if ((j10 & 256) != 0) {
                    if (i1Var != null) {
                        z14 = i1Var.C1();
                    }
                    z15 = !z14;
                }
                j13 = j10 & 25;
                if (j13 == 0) {
                    if (!z13) {
                        z15 = false;
                    }
                    z17 = z15;
                } else {
                    z17 = false;
                }
                if ((j10 & 18) != 0) {
                    lj.b.i(this.C, str6);
                }
                if ((j10 & 20) != 0) {
                    this.M.setVisibility(i10);
                }
                if (j12 == 0) {
                    lj.b.i(this.D, str4);
                    num = null;
                    lj.b.w(this.D, z16, null, null);
                    lj.b.w(this.E, z16, null, null);
                } else {
                    num = null;
                }
                if (j13 == 0) {
                    lj.b.i(this.F, str2);
                    lj.b.w(this.F, z17, num, num);
                    i1.i.c(this.G, str3);
                    lj.b.i(this.H, str);
                    lj.b.w(this.H, z10, num, num);
                    lj.b.w(this.I, z10, num, num);
                    return;
                }
                return;
            }
        } else {
            str = null;
            str2 = null;
            z10 = false;
            z11 = false;
            str3 = null;
        }
        str4 = null;
        z12 = false;
        if ((j10 & 64) == 0) {
        }
        if ((j10 & 1024) == 0) {
        }
        j11 = j10 & 25;
        if (j11 == 0) {
        }
        j12 = j10 & 24;
        if (j12 == 0) {
        }
        z16 = false;
        if ((j10 & 256) != 0) {
        }
        j13 = j10 & 25;
        if (j13 == 0) {
        }
        if ((j10 & 18) != 0) {
        }
        if ((j10 & 20) != 0) {
        }
        if (j12 == 0) {
        }
        if (j13 == 0) {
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
            this.N = 16L;
        }
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 1;
        }
        return true;
    }

    @Override // ij.z9
    public final void n0(String str) {
        this.K = str;
        synchronized (this) {
            this.N |= 2;
        }
        o(26);
        f0();
    }

    @Override // ij.z9
    public final void o0(Integer num) {
        this.L = num;
        synchronized (this) {
            this.N |= 4;
        }
        o(174);
        f0();
    }

    @Override // ij.z9
    public final void p0(wl.i1 i1Var) {
        this.J = i1Var;
        synchronized (this) {
            this.N |= 8;
        }
        o(207);
        f0();
    }
}
