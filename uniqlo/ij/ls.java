package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: LineUpImagePlusTextBindingImpl.java */
/* loaded from: classes2.dex */
public final class ls extends ks implements c.a {
    public final mj.c K;
    public long L;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ls(@NonNull View view, h1.f fVar) {
        super(view, (ImageView) r0[1], (TextView) r0[2], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:14:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:16:0x003f  */
    /* JADX WARN: Removed duplicated region for block: B:18:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:20:0x005b  */
    /* JADX WARN: Removed duplicated region for block: B:23:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004c  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        String str2;
        ek.j0 j0Var;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        boolean z10 = this.H;
        String str3 = this.G;
        ek.n0 n0Var = this.F;
        long j11 = 33 & j10;
        long j12 = 34 & j10;
        long j13 = 36 & j10;
        if (j13 != 0) {
            if (n0Var != null) {
                j0Var = n0Var.f13138d;
            } else {
                j0Var = null;
            }
            if (j0Var != null) {
                str = j0Var.f13103a;
                if ((j10 & 32) != 0) {
                    this.C.setOnClickListener(this.K);
                }
                if (j12 == 0) {
                    str2 = str;
                    lj.b.l(this.D, str3, false, null, false, false, null);
                } else {
                    str2 = str;
                }
                if (j11 != 0) {
                    TextView textView = this.E;
                    Intrinsics.checkNotNullParameter(textView, "<this>");
                    textView.setTypeface(null, z10 ? 1 : 0);
                }
                if (j13 == 0) {
                    i1.i.c(this.E, str2);
                    return;
                }
                return;
            }
        }
        str = null;
        if ((j10 & 32) != 0) {
        }
        if (j12 == 0) {
        }
        if (j11 != 0) {
        }
        if (j13 == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 32L;
        }
        f0();
    }

    /* JADX WARN: Removed duplicated region for block: B:22:0x0057  */
    @Override // mj.c.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, int i10) {
        boolean z10;
        boolean z11;
        String str;
        boolean z12;
        zl.c cVar = this.I;
        ek.n0 lineUpItem = this.F;
        boolean z13 = true;
        if (cVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            cVar.getClass();
            Intrinsics.checkNotNullParameter(lineUpItem, "lineUpItem");
            long currentTimeMillis = System.currentTimeMillis();
            if (currentTimeMillis - cVar.f38537u1 >= cVar.f38538v1 && !cVar.K0.f15069b) {
                cVar.f38537u1 = currentTimeMillis;
                lj.g.d(cVar.f38766j1, lineUpItem);
                h1.n nVar = cVar.f38764i1;
                String str2 = lineUpItem.f13140f;
                if (str2 != null) {
                    if (str2.length() > 0) {
                        z12 = true;
                    } else {
                        z12 = false;
                    }
                    if (z12) {
                        z11 = true;
                        lj.g.c(nVar, z11);
                        str = lineUpItem.f13140f;
                        if (str != null && str.length() != 0) {
                            z13 = false;
                        }
                        if (z13) {
                            Integer num = cVar.H0;
                            gk.w wVar = gk.w.RECOMMENDED;
                            int value = wVar.getValue();
                            if (num == null || num.intValue() != value) {
                                cVar.G0.s(wVar);
                                Integer num2 = cVar.f38749a0;
                                int value2 = wVar.getValue();
                                cVar.f38780s.getClass();
                                zl.f3.b(value2, num2);
                                cVar.H0 = Integer.valueOf(wVar.getValue());
                                return;
                            }
                        }
                        cVar.G1.c(y9.g.f36739a);
                    }
                }
                z11 = false;
                lj.g.c(nVar, z11);
                str = lineUpItem.f13140f;
                if (str != null) {
                    z13 = false;
                }
                if (z13) {
                }
                cVar.G1.c(y9.g.f36739a);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.ks
    public final void o0(String str) {
        this.G = str;
        synchronized (this) {
            this.L |= 2;
        }
        o(64);
        f0();
    }

    @Override // ij.ks
    public final void p0(boolean z10) {
        this.H = z10;
        synchronized (this) {
            this.L |= 1;
        }
        o(93);
        f0();
    }

    @Override // ij.ks
    public final void q0(ek.n0 n0Var) {
        this.F = n0Var;
        synchronized (this) {
            this.L |= 4;
        }
        o(103);
        f0();
    }

    @Override // ij.ks
    public final void r0(zl.c cVar) {
        this.I = cVar;
        synchronized (this) {
            this.L |= 8;
        }
        o(211);
        f0();
    }

    @Override // ij.ks
    public final void n0(ek.t tVar) {
    }
}
