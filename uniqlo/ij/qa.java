package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellProductItemCommentFooterBindingImpl.java */
/* loaded from: classes2.dex */
public final class qa extends pa implements c.a {

    @NonNull
    public final ImageView F;
    public final mj.c G;
    public final mj.c H;
    public long I;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public qa(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[3], (TextView) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.I = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        ImageView imageView = (ImageView) b02[2];
        this.F = imageView;
        imageView.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 2);
        this.H = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        int i10;
        boolean z11;
        h1.q qVar;
        int i11;
        h1.n nVar;
        int i12;
        long j11;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        wl.i1 i1Var = this.E;
        boolean z12 = false;
        if ((51 & j10) != 0) {
            long j12 = j10 & 49;
            if (j12 != 0) {
                if (i1Var != null) {
                    nVar = i1Var.V2;
                } else {
                    nVar = null;
                }
                k0(0, nVar);
                if (nVar != null) {
                    z11 = nVar.f15069b;
                } else {
                    z11 = false;
                }
                if (j12 != 0) {
                    if (z11) {
                        j11 = 128;
                    } else {
                        j11 = 64;
                    }
                    j10 |= j11;
                }
                TextView textView = this.C;
                if (z11) {
                    i12 = R.color.noticeable;
                } else {
                    i12 = R.color.tertiary_gray_150;
                }
                i10 = h1.v.I(textView, i12);
            } else {
                i10 = 0;
                z11 = false;
            }
            if ((j10 & 50) != 0) {
                if (i1Var != null) {
                    qVar = i1Var.P1;
                } else {
                    qVar = null;
                }
                k0(1, qVar);
                if (qVar != null) {
                    i11 = qVar.f15072b;
                } else {
                    i11 = 0;
                }
                if (i11 > 2) {
                    z12 = true;
                }
            }
            z10 = z12;
            z12 = z11;
        } else {
            z10 = false;
            i10 = 0;
        }
        if ((49 & j10) != 0) {
            this.C.setEnabled(z12);
            this.C.setTextColor(i10);
            lj.b.w(this.C, z12, null, null);
            lj.b.w(this.F, z12, null, null);
        }
        if ((32 & j10) != 0) {
            this.C.setOnClickListener(this.G);
            this.D.setOnClickListener(this.H);
        }
        if ((j10 & 50) != 0) {
            lj.b.w(this.D, z10, null, null);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 32L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        String str;
        Unit unit;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                wl.i1 i1Var = this.E;
                if (i1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    gk.e0 position = gk.e0.BOTTOM;
                    i1Var.getClass();
                    Intrinsics.checkNotNullParameter(position, "position");
                    if (position == gk.e0.TOP) {
                        str = "product_detail_top";
                    } else {
                        str = "product_detail_bottom";
                    }
                    String str2 = str;
                    hj.j jVar = i1Var.I;
                    String str3 = i1Var.f34557h3;
                    if (str3 != null) {
                        hj.j.t(jVar, "review", "click_write_a_review", str2, null, null, str3, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048536);
                        String str4 = i1Var.f34572k3;
                        tr.b<fo.p3> bVar = i1Var.V;
                        if (str4 != null) {
                            String str5 = i1Var.f34557h3;
                            if (str5 != null) {
                                bVar.c(new fo.c3(ag.x.h(str5, "/", str4)));
                                unit = Unit.f21786a;
                            } else {
                                Intrinsics.k("productId");
                                throw null;
                            }
                        } else {
                            unit = null;
                        }
                        if (unit == null) {
                            String str6 = i1Var.f34557h3;
                            if (str6 != null) {
                                bVar.c(new fo.c3(str6));
                                return;
                            } else {
                                Intrinsics.k("productId");
                                throw null;
                            }
                        }
                        return;
                    }
                    Intrinsics.k("productId");
                    throw null;
                }
                return;
            }
            return;
        }
        wl.i1 i1Var2 = this.E;
        if (i1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            i1Var2.K1(gk.v.MORE);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                return false;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.I |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.I |= 1;
        }
        return true;
    }

    @Override // ij.pa
    public final void n0(wl.i1 i1Var) {
        this.E = i1Var;
        synchronized (this) {
            this.I |= 16;
        }
        o(207);
        f0();
    }
}
