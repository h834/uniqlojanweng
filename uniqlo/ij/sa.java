package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.RatingBar;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductItemCommentHeaderBindingImpl.java */
/* loaded from: classes2.dex */
public final class sa extends ra implements c.a {
    public static final SparseIntArray N;

    @NonNull
    public final TextView K;
    public final mj.c L;
    public long M;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.guidelineLeft, 9);
        sparseIntArray.put(R.id.guidelineRight, 10);
        sparseIntArray.put(R.id.TextViewComment, 11);
        sparseIntArray.put(R.id.commentListDivider, 12);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public sa(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, (TextView) r0[5], (TextView) r0[6], (LinearLayout) r0[1], (TextView) r0[3], (RatingBar) r0[2], (TextView) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 13, null, N);
        View view2 = (View) b02[7];
        this.M = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        TextView textView = (TextView) b02[8];
        this.K = textView;
        textView.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        float f10;
        boolean z10;
        int i10;
        String str;
        String str2;
        boolean z11;
        h1.n nVar;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        boolean z16;
        Integer num;
        boolean z17;
        h1.o<String> oVar;
        h1.n nVar2;
        long j11;
        long j12;
        h1.o<String> oVar2;
        String str3;
        h1.p pVar;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        wl.i1 i1Var = this.J;
        float f11 = 0.0f;
        if ((415 & j10) != 0) {
            if ((j10 & 385) != 0) {
                if (i1Var != null) {
                    pVar = i1Var.N1;
                } else {
                    pVar = null;
                }
                k0(0, pVar);
                if (pVar != null) {
                    f11 = pVar.f15071b;
                }
            }
            if ((j10 & 384) != 0 && i1Var != null) {
                z10 = i1Var.L instanceof an.t1;
            } else {
                z10 = false;
            }
            if ((j10 & 386) != 0) {
                if (i1Var != null) {
                    nVar = i1Var.V2;
                } else {
                    nVar = null;
                }
                k0(1, nVar);
                if (nVar != null) {
                    z12 = nVar.f15069b;
                } else {
                    z12 = false;
                }
                z14 = !z12;
            } else {
                z12 = false;
                z14 = false;
                nVar = null;
            }
            if ((j10 & 388) != 0) {
                if (i1Var != null) {
                    oVar2 = i1Var.Q1;
                } else {
                    oVar2 = null;
                }
                k0(2, oVar2);
                if (oVar2 != null) {
                    str3 = oVar2.f15070b;
                } else {
                    str3 = null;
                }
                str2 = this.I.getResources().getString(R.string.text_app_review_number_display, str3);
            } else {
                str2 = null;
            }
            if ((j10 & 394) != 0) {
                if (i1Var != null) {
                    nVar2 = i1Var.U2;
                } else {
                    nVar2 = null;
                }
                k0(3, nVar2);
                if (nVar2 != null) {
                    z11 = nVar2.f15069b;
                } else {
                    z11 = false;
                }
                if ((j10 & 392) != 0) {
                    if (z11) {
                        j12 = 1024;
                    } else {
                        j12 = 512;
                    }
                    j10 |= j12;
                }
                if ((j10 & 394) != 0) {
                    if (z11) {
                        j11 = 16384;
                    } else {
                        j11 = 8192;
                    }
                    j10 |= j11;
                }
                if ((j10 & 392) != 0) {
                    if (z11) {
                        i10 = h1.v.I(this.I, R.color.primary_black);
                    } else {
                        i10 = h1.v.I(this.I, R.color.noticeable);
                    }
                } else {
                    i10 = 0;
                }
                z13 = !z11;
                if ((j10 & 394) != 0) {
                    if (z13) {
                        j10 |= 4096;
                    } else {
                        j10 |= 2048;
                    }
                }
            } else {
                i10 = 0;
                z11 = false;
                z13 = false;
            }
            if ((j10 & 400) != 0) {
                if (i1Var != null) {
                    oVar = i1Var.O1;
                } else {
                    oVar = null;
                }
                k0(4, oVar);
                if (oVar != null) {
                    str = oVar.f15070b;
                    f10 = f11;
                }
            }
            f10 = f11;
            str = null;
        } else {
            f10 = 0.0f;
            z10 = false;
            i10 = 0;
            str = null;
            str2 = null;
            z11 = false;
            nVar = null;
            z12 = false;
            z13 = false;
            z14 = false;
        }
        if ((j10 & 20480) != 0) {
            if (i1Var != null) {
                nVar = i1Var.V2;
            }
            k0(1, nVar);
            if (nVar != null) {
                z12 = nVar.f15069b;
            }
            if ((j10 & 4096) != 0) {
                z14 = !z12;
            }
        }
        boolean z18 = z14;
        long j13 = j10 & 394;
        if (j13 != 0) {
            if (z13) {
                z16 = z18;
            } else {
                z16 = false;
            }
            if (z11) {
                z17 = z12;
            } else {
                z17 = false;
            }
            z15 = z17;
        } else {
            z15 = false;
            z16 = false;
        }
        if (j13 != 0) {
            num = null;
            lj.b.w(this.C, z16, null, null);
            lj.b.w(this.K, z15, null, null);
        } else {
            num = null;
        }
        if ((384 & j10) != 0) {
            lj.b.w(this.D, z10, num, num);
        }
        if ((386 & j10) != 0) {
            lj.b.w(this.E, z18, num, num);
        }
        if ((256 & j10) != 0) {
            this.F.setOnClickListener(this.L);
        }
        if ((400 & j10) != 0) {
            i1.i.c(this.G, str);
        }
        if ((j10 & 385) != 0) {
            RatingBar ratingBar = this.H;
            Intrinsics.checkNotNullParameter(ratingBar, "<this>");
            Intrinsics.checkNotNullParameter(ratingBar, "<this>");
            if (f10 % 1 >= 0.5f) {
                ratingBar.setRating(((int) f10) + 0.5f);
            } else {
                ratingBar.setRating((int) f10);
            }
        }
        if ((388 & j10) != 0) {
            i1.i.c(this.I, str2);
        }
        if ((j10 & 392) != 0) {
            this.I.setTextColor(i10);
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
            this.M = 256L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wl.i1 i1Var = this.J;
        if (i1Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            i1Var.K1(gk.v.LIST);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            return false;
                        }
                        if (i11 != 0) {
                            return false;
                        }
                        synchronized (this) {
                            this.M |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.M |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    @Override // ij.ra
    public final void n0(wl.i1 i1Var) {
        this.J = i1Var;
        synchronized (this) {
            this.M |= 128;
        }
        o(207);
        f0();
    }
}
