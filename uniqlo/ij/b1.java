package ij;

import android.content.res.Resources;
import android.text.TextUtils;
import android.view.View;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import mj.c;

/* compiled from: CellCategoryHeaderDataBindingImpl.java */
/* loaded from: classes2.dex */
public final class b1 extends a1 implements c.a {
    public final mj.c I;
    public long J;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b1(@NonNull View view, h1.f fVar) {
        super(view, (TextView) r0[1], (TextView) r0[2], (ConstraintLayout) r0[0], fVar);
        Object[] b02 = h1.v.b0(fVar, view, 3, null, null);
        this.J = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x006b  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0076  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x008a  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x00ac  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:45:0x007c  */
    /* JADX WARN: Removed duplicated region for block: B:46:0x0070  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        boolean z10;
        String str;
        String str2;
        float f10;
        long j11;
        boolean z11;
        boolean z12;
        long j12;
        fk.g gVar;
        ek.r rVar;
        fk.i iVar;
        int i11;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        ek.x xVar = this.F;
        Boolean bool = this.H;
        long j13 = j10 & 17;
        if (j13 != 0) {
            Resources resources = this.f15082e.getContext().getResources();
            if (xVar != null) {
                str = xVar.f13265b;
                str2 = xVar.f13264a;
                rVar = xVar.f13269f;
                gVar = xVar.f13267d;
            } else {
                gVar = null;
                rVar = null;
                str = null;
                str2 = null;
            }
            if (str2 != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (j13 != 0) {
                if (z10) {
                    j10 |= 64;
                } else {
                    j10 |= 32;
                }
            }
            if (rVar != null) {
                iVar = rVar.f13193a;
            } else {
                iVar = null;
            }
            if (gVar != null) {
                i11 = gVar.getTextSize();
            } else {
                i11 = 0;
            }
            if (iVar != null) {
                i10 = iVar.getGravity();
            } else {
                i10 = 0;
            }
            if (resources != null) {
                f10 = resources.getDimension(i11);
                j11 = j10 & 24;
                if (j11 == 0) {
                    z11 = h1.v.i0(bool);
                } else {
                    z11 = false;
                }
                if ((64 & j10) == 0) {
                    z12 = true ^ TextUtils.isEmpty(str2);
                } else {
                    z12 = false;
                }
                j12 = 17 & j10;
                if (j12 != 0 || !z10) {
                    z12 = false;
                }
                if (j12 != 0) {
                    i1.i.c(this.C, str2);
                    this.C.setGravity(i10);
                    this.C.setTextSize(0, f10);
                    lj.b.w(this.C, z12, null, null);
                    i1.i.c(this.E, str);
                }
                if ((j10 & 16) != 0) {
                    this.E.setOnClickListener(this.I);
                }
                if (j11 == 0) {
                    lj.b.w(this.E, z11, null, null);
                    return;
                }
                return;
            }
        } else {
            i10 = 0;
            z10 = false;
            str = null;
            str2 = null;
        }
        f10 = 0.0f;
        j11 = j10 & 24;
        if (j11 == 0) {
        }
        if ((64 & j10) == 0) {
        }
        j12 = 17 & j10;
        if (j12 != 0) {
        }
        z12 = false;
        if (j12 != 0) {
        }
        if ((j10 & 16) != 0) {
        }
        if (j11 == 0) {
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
            this.J = 16L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        ak.d dVar = this.G;
        ek.x xVar = this.F;
        boolean z11 = true;
        if (dVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            if (xVar == null) {
                z11 = false;
            }
            if (z11) {
                dVar.x(xVar.f13270i);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.a1
    public final void o0(Boolean bool) {
        this.H = bool;
        synchronized (this) {
            this.J |= 8;
        }
        o(101);
        f0();
    }

    @Override // ij.a1
    public final void p0(ek.x xVar) {
        this.F = xVar;
        synchronized (this) {
            this.J |= 1;
        }
        o(103);
        f0();
    }

    @Override // ij.a1
    public final void q0(ak.d dVar) {
        this.G = dVar;
        synchronized (this) {
            this.J |= 2;
        }
        o(211);
        f0();
    }

    @Override // ij.a1
    public final void n0(ek.t tVar) {
    }
}
