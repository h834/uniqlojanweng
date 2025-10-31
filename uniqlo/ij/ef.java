package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.ChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellSetupProductionItemBottomSheetBindingImpl.java */
/* loaded from: classes2.dex */
public final class ef extends df implements c.a {

    @NonNull
    public final ConstraintLayout P;
    public final mj.c Q;
    public final mj.c R;
    public long S;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ef(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ChipImagesView) r15[4], (FavoriteButton) r15[3], (ConstraintLayout) r15[2], (FlagView) r15[9], (FlagView) r15[7], (PriceView) r15[8], (ImageView) r15[1], (TextView) r15[6], (TextView) r15[5]);
        Object[] b02 = h1.v.b0(fVar, view, 10, null, null);
        this.S = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.P = constraintLayout;
        constraintLayout.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        this.J.setTag(null);
        this.K.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.Q = new mj.c(this, 2);
        this.R = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        String str;
        Float f10;
        List<xl.g0> list;
        Float f11;
        String str2;
        String str3;
        List<String> list2;
        String str4;
        int i10;
        String str5;
        String str6;
        String str7;
        String str8;
        boolean z11;
        h1.n nVar;
        synchronized (this) {
            j10 = this.S;
            this.S = 0L;
        }
        xl.b0 b0Var = this.M;
        String str9 = this.O;
        String str10 = this.N;
        long j11 = 518 & j10;
        if ((519 & j10) != 0) {
            if ((j10 & 516) != 0 && b0Var != null) {
                list = b0Var.f35818f;
                list2 = b0Var.f35820i;
                str3 = b0Var.f35813a;
                str6 = b0Var.f35814b;
            } else {
                list = null;
                str3 = null;
                str6 = null;
                list2 = null;
            }
            if (j11 != 0 && b0Var != null) {
                str8 = b0Var.f35826o;
                f10 = b0Var.f35825n;
                str7 = b0Var.f35815c;
                f11 = b0Var.f35816d;
            } else {
                f10 = null;
                str7 = null;
                f11 = null;
                str8 = null;
            }
            if ((j10 & 517) != 0) {
                if (b0Var != null) {
                    nVar = b0Var.f35834x;
                } else {
                    nVar = null;
                }
                z11 = false;
                k0(0, nVar);
                if (nVar != null) {
                    str2 = str7;
                    str4 = str6;
                    String str11 = str8;
                    z10 = nVar.f15069b;
                    str = str11;
                }
            } else {
                z11 = false;
            }
            str4 = str6;
            str = str8;
            z10 = z11;
            str2 = str7;
        } else {
            z10 = false;
            str = null;
            f10 = null;
            list = null;
            f11 = null;
            str2 = null;
            str3 = null;
            list2 = null;
            str4 = null;
        }
        int i11 = ((j10 & 528) > 0L ? 1 : ((j10 & 528) == 0L ? 0 : -1));
        long j12 = j10 & 544;
        if ((j10 & 516) != 0) {
            ChipImagesView chipImagesView = this.C;
            str5 = str9;
            Boolean bool = Boolean.TRUE;
            i10 = i11;
            ChipImagesView.a(chipImagesView, list2, bool, null);
            FlagView.b(this.F, list, bool);
            FlagView.b(this.G, list, Boolean.FALSE);
            PriceView.e(this.H, null, list, null);
            lj.b.l(this.I, str4, true, lj.m0.THUMBNAIL_SMALL, false, false, null);
            i1.i.c(this.J, str3);
        } else {
            i10 = i11;
            str5 = str9;
        }
        if ((517 & j10) != 0) {
            this.D.setFavorite(z10);
        }
        if ((j10 & 512) != 0) {
            lj.b.a(this.Q, this.E);
            this.P.setOnClickListener(this.R);
        }
        if (j11 != 0) {
            PriceView.g(this.H, f11, str2, false, Boolean.FALSE, f10, str, false, false);
        }
        if (j12 != 0) {
            lj.b.j(this.I, str10);
        }
        if (i10 != 0) {
            i1.i.c(this.K, str5);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.S != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.S = 512L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                zl.m1 m1Var = this.L;
                xl.b0 b0Var = this.M;
                if (m1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    m1Var.L(this.D, b0Var);
                    return;
                }
                return;
            }
            return;
        }
        zl.m1 m1Var2 = this.L;
        xl.b0 item = this.M;
        if (m1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            m1Var2.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            m1Var2.f38759f1.c(item);
        }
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
            this.S |= 1;
        }
        return true;
    }

    @Override // ij.df
    public final void n0(String str) {
        this.O = str;
        synchronized (this) {
            this.S |= 16;
        }
        o(50);
        f0();
    }

    @Override // ij.df
    public final void o0(String str) {
        this.N = str;
        synchronized (this) {
            this.S |= 32;
        }
        o(67);
        f0();
    }

    @Override // ij.df
    public final void p0(xl.b0 b0Var) {
        this.M = b0Var;
        synchronized (this) {
            this.S |= 4;
        }
        o(103);
        f0();
    }

    @Override // ij.df
    public final void q0(zl.m1 m1Var) {
        this.L = m1Var;
        synchronized (this) {
            this.S |= 8;
        }
        o(211);
        f0();
    }
}
