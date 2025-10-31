package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.webkit.WebView;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import com.google.android.material.appbar.CollapsingToolbarLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.jvm.internal.Intrinsics;
import rj.a;

/* compiled from: FragmentWebBindingImpl.java */
/* loaded from: classes2.dex */
public final class rp extends qp {
    public static final v.f M;
    public static final SparseIntArray N;
    public final fz K;
    public long L;

    static {
        v.f fVar = new v.f(9);
        M = fVar;
        fVar.a(0, new int[]{6}, new int[]{R.layout.view_iq_chat_button}, new String[]{"view_iq_chat_button"});
        fVar.a(1, new int[]{4}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        fVar.a(2, new int[]{5}, new int[]{R.layout.web_navigation}, new String[]{"web_navigation"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        N = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 7);
        sparseIntArray.put(R.id.toolbar, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rp(@NonNull View view, h1.f fVar) {
        super(fVar, view, (CollapsingToolbarLayout) r0[1], (CoordinatorLayout) r0[0], (jv) r0[6], (ow) r0[4], (Toolbar) r0[8], (WebView) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 9, M, N);
        this.L = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        jv jvVar = this.E;
        if (jvVar != null) {
            jvVar.f15088s = this;
        }
        ((ConstraintLayout) b02[2]).setTag(null);
        fz fzVar = (fz) b02[5];
        this.K = fzVar;
        if (fzVar != null) {
            fzVar.f15088s = this;
        }
        ow owVar = this.F;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004f  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:34:0x0078  */
    /* JADX WARN: Removed duplicated region for block: B:37:0x0087  */
    /* JADX WARN: Removed duplicated region for block: B:47:0x00ab  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        String str2;
        boolean z10;
        boolean z11;
        a.b bVar;
        h1.o<String> oVar;
        h1.o<String> oVar2;
        synchronized (this) {
            j10 = this.L;
            this.L = 0L;
        }
        xm.m mVar = this.I;
        if ((122 & j10) != 0) {
            if ((j10 & 98) != 0) {
                if (mVar != null) {
                    oVar2 = mVar.C;
                } else {
                    oVar2 = null;
                }
                k0(1, oVar2);
                if (oVar2 != null) {
                    str = oVar2.f15070b;
                    if ((j10 & 104) != 0) {
                        if (mVar != null) {
                            oVar = mVar.B;
                        } else {
                            oVar = null;
                        }
                        k0(3, oVar);
                        if (oVar != null) {
                            str2 = oVar.f15070b;
                            if ((j10 & 112) != 0) {
                                if (mVar != null) {
                                    bVar = mVar.f29714f;
                                } else {
                                    bVar = null;
                                }
                                k0(4, bVar);
                                if (bVar != null) {
                                    z10 = bVar.f15069b;
                                    if ((j10 & 96) != 0) {
                                        this.E.n0(mVar);
                                        this.K.n0(mVar);
                                    }
                                    if ((112 & j10) != 0) {
                                        this.F.n0(Boolean.valueOf(z10));
                                    }
                                    if ((j10 & 98) != 0) {
                                        WebView webView = this.H;
                                        Intrinsics.checkNotNullParameter(webView, "<this>");
                                        if (str != null && str.length() != 0) {
                                            z11 = false;
                                        } else {
                                            z11 = true;
                                        }
                                        if (!z11) {
                                            webView.loadData(str, "text/html; charset=uft-8", "utf-8");
                                        }
                                    }
                                    if ((j10 & 104) != 0) {
                                        o9.q.a(this.H, str2, null);
                                    }
                                    this.F.D();
                                    this.K.D();
                                    this.E.D();
                                }
                            }
                        }
                    }
                    str2 = null;
                    if ((j10 & 112) != 0) {
                    }
                }
            }
            str = null;
            if ((j10 & 104) != 0) {
            }
            str2 = null;
            if ((j10 & 112) != 0) {
            }
        } else {
            str = null;
            str2 = null;
        }
        z10 = false;
        if ((j10 & 96) != 0) {
        }
        if ((112 & j10) != 0) {
        }
        if ((j10 & 98) != 0) {
        }
        if ((j10 & 104) != 0) {
        }
        this.F.D();
        this.K.D();
        this.E.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.L != 0) {
                return true;
            }
            if (this.F.X() || this.K.X() || this.E.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.L = 64L;
        }
        this.F.Z();
        this.K.Z();
        this.E.Z();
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
                            this.L |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.L |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.L |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.L |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.L |= 1;
        }
        return true;
    }

    @Override // ij.qp
    public final void n0(xm.m mVar) {
        this.I = mVar;
        synchronized (this) {
            this.L |= 32;
        }
        o(207);
        f0();
    }
}
