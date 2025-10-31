package i9;

import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.AppBarLayout;
import com.uniqlo.sg.catalogue.R;
import g9.b;
import h1.v;

/* compiled from: LibPaymentFragmentDpayRegistrationWebBindingImpl.java */
/* loaded from: classes.dex */
public final class x1 extends w1 {
    public static final v.f J;
    public long I;

    static {
        v.f fVar = new v.f(5);
        J = fVar;
        fVar.a(1, new int[]{4}, new int[]{R.layout.lib_view_progressbar}, new String[]{"lib_view_progressbar"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public x1(@NonNull View view, h1.f fVar) {
        super(fVar, view, (AppBarLayout) r0[1], (e3) r0[4], (Toolbar) r0[2], (WebView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 5, J, null);
        this.I = -1L;
        this.C.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        e3 e3Var = this.D;
        if (e3Var != null) {
            e3Var.f15088s = this;
        }
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004d  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0074  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0083  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x008f  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        boolean z10;
        String str2;
        h1.m<String, String> mVar;
        h1.o<String> oVar;
        b.C0196b c0196b;
        h1.o<String> oVar2;
        synchronized (this) {
            j10 = this.I;
            this.I = 0L;
        }
        q9.g gVar = this.G;
        if ((119 & j10) != 0) {
            if ((j10 & 97) != 0) {
                if (gVar != null) {
                    oVar2 = gVar.f28300s;
                } else {
                    oVar2 = null;
                }
                k0(0, oVar2);
                if (oVar2 != null) {
                    str = oVar2.f15070b;
                    if ((j10 & 98) != 0) {
                        if (gVar != null) {
                            c0196b = gVar.f14665e;
                        } else {
                            c0196b = null;
                        }
                        k0(1, c0196b);
                        if (c0196b != null) {
                            z10 = c0196b.f15069b;
                            if ((j10 & 116) != 0) {
                                if (gVar != null) {
                                    mVar = gVar.f28301t;
                                    oVar = gVar.f28299r;
                                } else {
                                    oVar = null;
                                    mVar = null;
                                }
                                m0(2, mVar, h1.v.f15078z);
                                k0(4, oVar);
                                if (oVar != null) {
                                    str2 = oVar.f15070b;
                                } else {
                                    str2 = null;
                                }
                                if ((98 & j10) != 0) {
                                    this.D.n0(Boolean.valueOf(z10));
                                }
                                if ((97 & j10) != 0) {
                                    this.E.setTitle(str);
                                }
                                if ((j10 & 116) != 0) {
                                    o9.q.a(this.F, str2, mVar);
                                }
                                this.D.D();
                            }
                        }
                    }
                    z10 = false;
                    if ((j10 & 116) != 0) {
                    }
                }
            }
            str = null;
            if ((j10 & 98) != 0) {
            }
            z10 = false;
            if ((j10 & 116) != 0) {
            }
        } else {
            str = null;
            z10 = false;
        }
        str2 = null;
        mVar = null;
        if ((98 & j10) != 0) {
        }
        if ((97 & j10) != 0) {
        }
        if ((j10 & 116) != 0) {
        }
        this.D.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.I != 0) {
                return true;
            }
            if (this.D.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.I = 64L;
        }
        this.D.Z();
        f0();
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
                            this.I |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.I |= 8;
                    }
                    return true;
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

    @Override // i9.w1
    public final void n0(q9.g gVar) {
        this.G = gVar;
        synchronized (this) {
            this.I |= 32;
        }
        o(211);
        f0();
    }
}
