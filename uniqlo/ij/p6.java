package ij;

import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: CellMemberIconItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class p6 extends o6 implements c.a {

    @NonNull
    public final ConstraintLayout F;

    @NonNull
    public final TextView G;

    @NonNull
    public final TextView H;
    public final mj.c I;
    public long J;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p6(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ImageView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 4, null, null);
        this.J = -1L;
        this.C.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.F = constraintLayout;
        constraintLayout.setTag(null);
        TextView textView = (TextView) b02[1];
        this.G = textView;
        textView.setTag(null);
        TextView textView2 = (TextView) b02[3];
        this.H = textView2;
        textView2.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:38:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:41:0x00b8  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        int i10;
        String str2;
        boolean z10;
        String str3;
        h1.o<String> oVar;
        int i11;
        Integer num;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        gl.c menu = this.D;
        gl.j jVar = this.E;
        long j11 = 14 & j10;
        if (j11 != 0 && menu != null) {
            str = menu.getTitleArg();
        } else {
            str = null;
        }
        boolean z11 = false;
        if ((15 & j10) != 0) {
            if (j11 != 0) {
                if (jVar != null) {
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    gl.c cVar = gl.c.COUPON;
                    if (menu == cVar && jVar.T && !jVar.f14894y.v0()) {
                        num = menu.getIconExtra();
                    } else {
                        num = menu.getIcon();
                    }
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    if (jVar.f14894y.v0() && menu == cVar && jVar.T) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    Intrinsics.checkNotNullParameter(menu, "menu");
                    i11 = menu.getTitleRes();
                } else {
                    i11 = 0;
                    z10 = false;
                    num = null;
                }
                i10 = h1.v.h0(num);
                str2 = this.f15082e.getContext().getString(i11, str);
            } else {
                z10 = false;
                i10 = 0;
                str2 = null;
            }
            if ((j10 & 13) != 0) {
                if (jVar != null) {
                    oVar = jVar.F;
                } else {
                    oVar = null;
                }
                k0(0, oVar);
                if (oVar != null) {
                    str3 = oVar.f15070b;
                    if (j11 != 0) {
                        this.C.setImageResource(i10);
                        lj.b.w(this.G, z10, null, null);
                        i1.i.c(this.H, str2);
                    }
                    if ((8 & j10) != 0) {
                        this.F.setOnClickListener(this.I);
                    }
                    if ((j10 & 13) == 0) {
                        i1.i.c(this.G, str3);
                        return;
                    }
                    return;
                }
            }
            z11 = z10;
        } else {
            i10 = 0;
            str2 = null;
        }
        z10 = z11;
        str3 = null;
        if (j11 != 0) {
        }
        if ((8 & j10) != 0) {
        }
        if ((j10 & 13) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.J != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.J = 8L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        gl.j jVar = this.E;
        gl.c cVar = this.D;
        if (jVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            jVar.y(cVar);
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
            this.J |= 1;
        }
        return true;
    }

    @Override // ij.o6
    public final void n0(gl.c cVar) {
        this.D = cVar;
        synchronized (this) {
            this.J |= 2;
        }
        o(120);
        f0();
    }

    @Override // ij.o6
    public final void o0(gl.j jVar) {
        this.E = jVar;
        synchronized (this) {
            this.J |= 4;
        }
        o(207);
        f0();
    }
}
