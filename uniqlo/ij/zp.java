package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.cmsER.VideoImageERWidget;
import com.uniqlo.sg.catalogue.R;
import h1.v;

/* compiled from: ImagePlusTextErWidgetBindingImpl.java */
/* loaded from: classes2.dex */
public final class zp extends yp {
    public static final v.f R;
    public static final SparseIntArray S;

    @NonNull
    public final ConstraintLayout P;
    public long Q;

    static {
        v.f fVar = new v.f(12);
        R = fVar;
        fVar.a(4, new int[]{5, 6, 7, 8, 9, 10}, new int[]{R.layout.cell_category_image_plus_text, R.layout.cell_product_category_search, R.layout.cell_image_plus_text_horizontal_bottom_sheet, R.layout.cell_featured_item_list, R.layout.cell_list_image_text_bottom_sheet, R.layout.cell_image_plus_text_line_up}, new String[]{"cell_category_image_plus_text", "cell_product_category_search", "cell_image_plus_text_horizontal_bottom_sheet", "cell_featured_item_list", "cell_list_image_text_bottom_sheet", "cell_image_plus_text_line_up"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        S = sparseIntArray;
        sparseIntArray.put(R.id.image_video_widget, 11);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zp(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r15[3], (TextView) r15[2], (c1) r15[5], (f9) r15[6], (j6) r15[9], (x5) r15[7], (u2) r15[8], (VideoImageERWidget) r15[11], (z5) r15[10], (ConstraintLayout) r15[1]);
        Object[] b02 = h1.v.b0(fVar, view, 12, R, S);
        this.Q = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        c1 c1Var = this.E;
        if (c1Var != null) {
            c1Var.f15088s = this;
        }
        f9 f9Var = this.F;
        if (f9Var != null) {
            f9Var.f15088s = this;
        }
        j6 j6Var = this.G;
        if (j6Var != null) {
            j6Var.f15088s = this;
        }
        x5 x5Var = this.H;
        if (x5Var != null) {
            x5Var.f15088s = this;
        }
        u2 u2Var = this.I;
        if (u2Var != null) {
            u2Var.f15088s = this;
        }
        z5 z5Var = this.K;
        if (z5Var != null) {
            z5Var.f15088s = this;
        }
        this.L.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[4];
        this.P = constraintLayout;
        constraintLayout.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        int i10;
        int i11;
        int i12;
        String str;
        int i13;
        int i14;
        String str2;
        int i15;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        int i16;
        int i17;
        int i18;
        long j11;
        long j12;
        long j13;
        long j14;
        long j15;
        long j16;
        synchronized (this) {
            j10 = this.Q;
            this.Q = 0L;
        }
        boolean z17 = this.N;
        ek.j0 j0Var = this.M;
        if ((j10 & 320) != 0) {
            z10 = !z17;
        } else {
            z10 = false;
        }
        long j17 = j10 & 384;
        if (j17 != 0) {
            if (j0Var != null) {
                z16 = ((Boolean) j0Var.f13115v.getValue()).booleanValue();
                z15 = ((Boolean) j0Var.f13116w.getValue()).booleanValue();
                str2 = j0Var.f13104b;
                str = j0Var.f13103a;
                z14 = ((Boolean) j0Var.f13117x.getValue()).booleanValue();
                z11 = ((Boolean) j0Var.f13113s.getValue()).booleanValue();
                z12 = ((Boolean) j0Var.f13114t.getValue()).booleanValue();
                z13 = ((Boolean) j0Var.u.getValue()).booleanValue();
            } else {
                z11 = false;
                z12 = false;
                z13 = false;
                str = null;
                z14 = false;
                z15 = false;
                str2 = null;
                z16 = false;
            }
            if (j17 != 0) {
                if (z16) {
                    j16 = 4096;
                } else {
                    j16 = 2048;
                }
                j10 |= j16;
            }
            if ((j10 & 384) != 0) {
                if (z15) {
                    j15 = 1024;
                } else {
                    j15 = 512;
                }
                j10 |= j15;
            }
            if ((j10 & 384) != 0) {
                if (z14) {
                    j14 = 262144;
                } else {
                    j14 = 131072;
                }
                j10 |= j14;
            }
            if ((j10 & 384) != 0) {
                if (z11) {
                    j13 = 65536;
                } else {
                    j13 = 32768;
                }
                j10 |= j13;
            }
            if ((j10 & 384) != 0) {
                if (z12) {
                    j12 = 1048576;
                } else {
                    j12 = 524288;
                }
                j10 |= j12;
            }
            if ((j10 & 384) != 0) {
                if (z13) {
                    j11 = 16384;
                } else {
                    j11 = 8192;
                }
                j10 |= j11;
            }
            if (z16) {
                i15 = 0;
            } else {
                i15 = 8;
            }
            if (z15) {
                i16 = 0;
            } else {
                i16 = 8;
            }
            if (z14) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            if (z11) {
                i17 = 0;
            } else {
                i17 = 8;
            }
            if (z12) {
                i11 = 0;
            } else {
                i11 = 8;
            }
            if (z13) {
                i18 = 0;
            } else {
                i18 = 8;
            }
            i12 = i18;
            int i19 = i16;
            i14 = i17;
            i10 = i19;
        } else {
            i10 = 0;
            i11 = 0;
            i12 = 0;
            str = null;
            i13 = 0;
            i14 = 0;
            str2 = null;
            i15 = 0;
        }
        if ((384 & j10) != 0) {
            i1.i.c(this.C, str2);
            i1.i.c(this.D, str);
            this.E.f15082e.setVisibility(i14);
            this.F.f15082e.setVisibility(i11);
            this.G.f15082e.setVisibility(i10);
            this.H.f15082e.setVisibility(i12);
            this.I.f15082e.setVisibility(i15);
            this.K.f15082e.setVisibility(i13);
        }
        if ((j10 & 320) != 0) {
            lj.b.w(this.L, z17, null, null);
            lj.b.w(this.P, z10, null, null);
        }
        this.E.D();
        this.F.D();
        this.H.D();
        this.I.D();
        this.G.D();
        this.K.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.Q != 0) {
                return true;
            }
            if (this.E.X() || this.F.X() || this.H.X() || this.I.X() || this.G.X() || this.K.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.Q = 256L;
        }
        this.E.Z();
        this.F.Z();
        this.H.Z();
        this.I.Z();
        this.G.Z();
        this.K.Z();
        f0();
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return false;
                            }
                            if (i11 != 0) {
                                return false;
                            }
                            synchronized (this) {
                                this.Q |= 32;
                            }
                            return true;
                        }
                        if (i11 != 0) {
                            return false;
                        }
                        synchronized (this) {
                            this.Q |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.Q |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.Q |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.Q |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 1;
        }
        return true;
    }

    @Override // ij.yp
    public final void n0(ek.j0 j0Var) {
        this.M = j0Var;
        synchronized (this) {
            this.Q |= 128;
        }
        o(66);
        f0();
    }

    @Override // ij.yp
    public final void o0() {
        this.N = true;
        synchronized (this) {
            this.Q |= 64;
        }
        o(78);
        f0();
    }
}
