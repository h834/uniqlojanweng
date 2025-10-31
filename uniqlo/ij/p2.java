package ij;

import android.content.Context;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.FavoriteButton;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellFavoriteSizeSelectionBindingImpl.java */
/* loaded from: classes2.dex */
public final class p2 extends o2 implements c.a {
    public final mj.c I;
    public final mj.c J;
    public long K;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p2(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[1], (ConstraintLayout) r0[0], (FavoriteButton) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 1);
        this.J = new mj.c(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:19:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        boolean z10;
        boolean z11;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        pk.p pVar = this.F;
        long j11 = 9 & j10;
        boolean z12 = false;
        if (j11 != 0 && pVar != null) {
            Context context = this.f15082e.getContext();
            Intrinsics.checkNotNullParameter(context, "context");
            String str2 = pVar.f27581a;
            pk.b bVar = pVar.f27586f;
            if (bVar != null) {
                String str3 = bVar.f27545a;
                if (str3 != null && str3.length() != 0) {
                    z11 = false;
                } else {
                    z11 = true;
                }
                if (!z11) {
                    str = str2 + " " + context.getString(R.string.text_size_multiplication_sign) + " " + bVar.f27545a;
                    if (!pVar.f27587g) {
                        pk.b bVar2 = pVar.f27586f;
                        if (bVar2 != null) {
                            z10 = bVar2.f27549e;
                        }
                    } else {
                        z10 = pVar.f27584d;
                    }
                    z12 = z10;
                }
            }
            str = String.valueOf(str2);
            if (!pVar.f27587g) {
            }
            z12 = z10;
        } else {
            str = null;
        }
        if (j11 != 0) {
            i1.i.c(this.C, str);
            this.E.setFavorite(z12);
        }
        if ((j10 & 8) != 0) {
            this.D.setOnClickListener(this.I);
            this.E.setOnClickListener(this.J);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                pk.p pVar = this.F;
                pk.a aVar = this.G;
                pk.k kVar = this.H;
                if (kVar != null) {
                    z10 = true;
                }
                if (z10) {
                    kVar.x(view, aVar, pVar);
                    return;
                }
                return;
            }
            return;
        }
        pk.p pVar2 = this.F;
        pk.a aVar2 = this.G;
        pk.k kVar2 = this.H;
        if (kVar2 != null) {
            z10 = true;
        }
        if (z10) {
            kVar2.x(this.E, aVar2, pVar2);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.o2
    public final void n0(pk.a aVar) {
        this.G = aVar;
        synchronized (this) {
            this.K |= 2;
        }
        o(25);
        f0();
    }

    @Override // ij.o2
    public final void o0(pk.p pVar) {
        this.F = pVar;
        synchronized (this) {
            this.K |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.o2
    public final void p0(pk.k kVar) {
        this.H = kVar;
        synchronized (this) {
            this.K |= 4;
        }
        o(207);
        f0();
    }
}
