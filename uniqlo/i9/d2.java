package i9;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.uniqlo.sg.catalogue.R;
import m9.b;

/* compiled from: LibPaymentFragmentPayWebBindingImpl.java */
/* loaded from: classes.dex */
public final class d2 extends c2 implements b.a {
    public static final SparseIntArray J;
    public final m9.b H;
    public long I;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        J = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public d2(@NonNull View view, h1.f fVar) {
        super(fVar, view, (TextView) r0[3], (Toolbar) r0[1], (WebView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, J);
        this.I = -1L;
        ((CoordinatorLayout) b02[0]).setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.H = new m9.b(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0038  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0050  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x006d  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008d  */
    /* JADX WARN: Removed duplicated region for block: B:40:? A[RETURN, SYNTHETIC] */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        String str2;
        String str3;
        boolean z10;
        h1.n nVar;
        h1.o<String> oVar;
        h1.o<String> oVar2;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        o9.v vVar = this.F;
        if ((31 & j10) != 0) {
            if ((j10 & 25) != 0) {
                if (vVar != null) {
                    oVar2 = vVar.f25759r;
                } else {
                    oVar2 = null;
                }
                k0(0, oVar2);
                if (oVar2 != null) {
                    str = oVar2.f15070b;
                    if ((j10 & 26) != 0) {
                        if (vVar != null) {
                            oVar = vVar.f25758q;
                        } else {
                            oVar = null;
                        }
                        k0(1, oVar);
                        if (oVar != null) {
                            str2 = oVar.f15070b;
                            if ((j10 & 28) != 0) {
                                if (vVar != null) {
                                    nVar = vVar.f25760s;
                                } else {
                                    nVar = null;
                                }
                                k0(2, nVar);
                                if (nVar != null) {
                                    String str4 = str2;
                                    z10 = nVar.f15069b;
                                    str3 = str4;
                                    if ((28 & j10) != 0) {
                                        this.C.setFocusable(z10);
                                        i1.j.b(this.C, this.H, z10);
                                        l9.c.a(this.C, z10, null, null);
                                    }
                                    if ((25 & j10) != 0) {
                                        this.D.setTitle(str);
                                    }
                                    if ((j10 & 26) == 0) {
                                        o9.q.a(this.E, str3, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                    str2 = null;
                    if ((j10 & 28) != 0) {
                    }
                }
            }
            str = null;
            if ((j10 & 26) != 0) {
            }
            str2 = null;
            if ((j10 & 28) != 0) {
            }
        } else {
            str = null;
            str2 = null;
        }
        str3 = str2;
        z10 = false;
        if ((28 & j10) != 0) {
        }
        if ((25 & j10) != 0) {
        }
        if ((j10 & 26) == 0) {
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
            this.I = 16L;
        }
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        o9.v vVar = this.F;
        if (vVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            vVar.f25761t.c(y9.g.f36739a);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    return false;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.I |= 4;
                }
                return true;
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

    @Override // i9.c2
    public final void n0(o9.v vVar) {
        this.F = vVar;
        synchronized (this) {
            this.I |= 8;
        }
        o(211);
        f0();
    }
}
