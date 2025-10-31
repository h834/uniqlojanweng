package ij;

import android.text.TextUtils;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;

/* compiled from: CellProductItemMaterialBindingImpl.java */
/* loaded from: classes2.dex */
public final class eb extends db {
    public static final SparseIntArray R;
    public long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.left_guideline, 14);
        sparseIntArray.put(R.id.right_guideline, 15);
        sparseIntArray.put(R.id.divider, 16);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public eb(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, r8, r9, r10, r11, r12, r17, r18, r19);
        Object[] b02 = h1.v.b0(fVar, view, 17, null, R);
        TextView textView = (TextView) b02[12];
        TextView textView2 = (TextView) b02[13];
        TextView textView3 = (TextView) b02[11];
        TextView textView4 = (TextView) b02[3];
        TextView textView5 = (TextView) b02[6];
        TextView textView6 = (TextView) b02[5];
        TextView textView7 = (TextView) b02[10];
        TextView textView8 = (TextView) b02[2];
        TextView textView9 = (TextView) b02[1];
        TextView textView10 = (TextView) b02[8];
        TextView textView11 = (TextView) b02[7];
        TextView textView12 = (TextView) b02[9];
        TextView textView13 = (TextView) b02[4];
        this.Q = -1L;
        ((ConstraintLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        this.L.setTag(null);
        this.M.setTag(null);
        this.N.setTag(null);
        this.O.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:101:0x0211  */
    /* JADX WARN: Removed duplicated region for block: B:104:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:112:0x016b  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0143  */
    /* JADX WARN: Removed duplicated region for block: B:91:0x018a  */
    /* JADX WARN: Removed duplicated region for block: B:98:0x019d  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        String str2;
        boolean z10;
        String str3;
        boolean z11;
        boolean z12;
        String str4;
        String str5;
        String str6;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        boolean z17;
        long j11;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        boolean z23;
        h1.o<cm.a> oVar;
        cm.a aVar;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        long j17;
        long j18;
        boolean z24;
        boolean z25;
        String str7;
        synchronized (this) {
            j10 = this.Q;
            this.Q = 0L;
        }
        wl.i1 i1Var = this.P;
        long j19 = j10 & 7;
        boolean z26 = true;
        if (j19 != 0) {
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
                str4 = aVar.f7559v;
                str5 = aVar.f7558t;
                str6 = aVar.f7544e;
                String str8 = aVar.f7550l;
                if (str8.length() > 0) {
                    z24 = true;
                } else {
                    z24 = false;
                }
                str3 = aVar.f7543d;
                if (z24) {
                    if (str3.length() > 0) {
                        z25 = true;
                    } else {
                        z25 = false;
                    }
                    if (z25 && !Intrinsics.a(str3, "<br>")) {
                        str7 = "<br><br>".concat(str3);
                    } else {
                        str7 = "";
                    }
                    str3 = a0.f.h(str8, str7);
                }
                str = aVar.f7560w;
                str2 = aVar.u;
            } else {
                str = null;
                str2 = null;
                str3 = null;
                str4 = null;
                str5 = null;
                str6 = null;
            }
            boolean isEmpty = TextUtils.isEmpty(str4);
            boolean isEmpty2 = TextUtils.isEmpty(str5);
            boolean isEmpty3 = TextUtils.isEmpty(str6);
            boolean isEmpty4 = TextUtils.isEmpty(str3);
            z11 = !isEmpty;
            z12 = !isEmpty2;
            z10 = !isEmpty3;
            z13 = !isEmpty4;
            z14 = !TextUtils.isEmpty(str);
            z15 = !TextUtils.isEmpty(str2);
            if (j19 != 0) {
                if (z11) {
                    j18 = 256;
                } else {
                    j18 = 128;
                }
                j10 |= j18;
            }
            if ((j10 & 7) != 0) {
                if (z12) {
                    j17 = 64;
                } else {
                    j17 = 32;
                }
                j10 |= j17;
            }
            if ((j10 & 7) != 0) {
                if (z13) {
                    j15 = j10 | 1024;
                    j16 = 16384;
                } else {
                    j15 = j10 | 512;
                    j16 = 8192;
                }
                j10 = j15 | j16;
            }
            if ((j10 & 7) != 0) {
                if (z14) {
                    j13 = j10 | 16;
                    j14 = 262144;
                } else {
                    j13 = j10 | 8;
                    j14 = 131072;
                }
                j10 = j13 | j14;
            }
            if ((j10 & 7) != 0) {
                if (z15) {
                    j12 = 65536;
                } else {
                    j12 = 32768;
                }
                j10 |= j12;
            }
        } else {
            str = null;
            str2 = null;
            z10 = false;
            str3 = null;
            z11 = false;
            z12 = false;
            str4 = null;
            str5 = null;
            str6 = null;
            z13 = false;
            z14 = false;
            z15 = false;
        }
        boolean z27 = z10;
        long j20 = j10 & 7;
        if (j20 != 0) {
            if (!z14) {
                z26 = z11;
            }
            if (j20 != 0) {
                if (z26) {
                    j10 |= 4096;
                } else {
                    j10 |= 2048;
                }
            }
        } else {
            z26 = false;
        }
        if ((j10 & 345408) != 0) {
            if (i1Var != null) {
                z16 = i1Var.C1();
            } else {
                z16 = false;
            }
            if ((j10 & 328960) != 0) {
                z17 = !z16;
                j11 = 7 & j10;
                if (j11 == 0) {
                    if (z12) {
                        z18 = z16;
                    } else {
                        z18 = false;
                    }
                    if (z11) {
                        z19 = z17;
                    } else {
                        z19 = false;
                    }
                    if (z13) {
                        z20 = z17;
                    } else {
                        z20 = false;
                    }
                    if (z13) {
                        z21 = z16;
                    } else {
                        z21 = false;
                    }
                    if (z15) {
                        z23 = z17;
                    } else {
                        z23 = false;
                    }
                    if (z14) {
                        z22 = z17;
                    } else {
                        z22 = false;
                    }
                } else {
                    z18 = false;
                    z19 = false;
                    z20 = false;
                    z21 = false;
                    z22 = false;
                    z23 = false;
                }
                boolean z28 = z22;
                String str9 = str4;
                boolean z29 = z23;
                boolean z30 = z21;
                boolean z31 = z19;
                if ((j10 & 4096) != 0) {
                    if (i1Var != null) {
                        z16 = i1Var.C1();
                    }
                    z17 = !z16;
                }
                if (j11 != 0 || !z26) {
                    z17 = false;
                }
                boolean z32 = z17;
                if (j11 != 0) {
                    lj.b.i(this.C, str3);
                    lj.b.w(this.C, z30, null, null);
                    lj.b.i(this.D, str5);
                    lj.b.w(this.D, z18, null, null);
                    lj.b.w(this.E, z30, null, null);
                    lj.b.w(this.F, z20, null, null);
                    this.G.setText(str2);
                    lj.b.w(this.G, z29, null, null);
                    lj.b.w(this.H, z29, null, null);
                    lj.b.w(this.I, z32, null, null);
                    lj.b.i(this.J, str6);
                    lj.b.w(this.J, z27, null, null);
                    lj.b.w(this.K, z27, null, null);
                    this.L.setText(str);
                    lj.b.w(this.L, z28, null, null);
                    lj.b.w(this.M, z28, null, null);
                    lj.b.i(this.N, str9);
                    lj.b.w(this.N, z31, null, null);
                    lj.b.i(this.O, str3);
                    lj.b.w(this.O, z20, null, null);
                }
                if ((j10 & 4) == 0) {
                    TextView textView = this.K;
                    i1.i.c(textView, textView.getResources().getString(R.string.text_fabric));
                    return;
                }
                return;
            }
        } else {
            z16 = false;
        }
        z17 = false;
        j11 = 7 & j10;
        if (j11 == 0) {
        }
        boolean z282 = z22;
        String str92 = str4;
        boolean z292 = z23;
        boolean z302 = z21;
        boolean z312 = z19;
        if ((j10 & 4096) != 0) {
        }
        if (j11 != 0) {
        }
        z17 = false;
        boolean z322 = z17;
        if (j11 != 0) {
        }
        if ((j10 & 4) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.Q != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.Q = 4L;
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
            this.Q |= 1;
        }
        return true;
    }

    @Override // ij.db
    public final void n0(wl.i1 i1Var) {
        this.P = i1Var;
        synchronized (this) {
            this.Q |= 2;
        }
        o(207);
        f0();
    }
}
