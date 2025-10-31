package ij;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import mj.e;
import mj.k;

/* compiled from: ViewStoreListFilterSearchBindingImpl.java */
/* loaded from: classes2.dex */
public final class ly extends ky implements c.a, e.a, k.a {
    public static final SparseIntArray K;

    @NonNull
    public final ImageButton F;
    public final mj.c G;
    public final mj.e H;
    public final mj.k I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.search_icon, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public ly(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, (LinearLayout) r0[1]);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, K);
        EditText editText = (EditText) b02[2];
        this.J = -1L;
        ((FrameLayout) b02[0]).setTag(null);
        ImageButton imageButton = (ImageButton) b02[3];
        this.F = imageButton;
        imageButton.setTag(null);
        this.C.setTag(null);
        this.D.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.G = new mj.c(this, 3);
        this.H = new mj.e(this, 1);
        this.I = new mj.k(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:33:0x006c  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x0065  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        Drawable drawable;
        String str;
        boolean z10;
        boolean z11;
        long j11;
        h1.o<String> oVar;
        h1.n nVar;
        boolean z12;
        int i10;
        long j12;
        h1.n nVar2;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        pm.s listener = this.E;
        if ((31 & j10) != 0) {
            if ((j10 & 25) != 0) {
                if (listener != null) {
                    nVar2 = listener.F;
                } else {
                    nVar2 = null;
                }
                k0(0, nVar2);
                if (nVar2 != null) {
                    z11 = nVar2.f15069b;
                    j11 = j10 & 26;
                    if (j11 == 0) {
                        if (listener != null) {
                            nVar = listener.E;
                        } else {
                            nVar = null;
                        }
                        k0(1, nVar);
                        if (nVar != null) {
                            z12 = nVar.f15069b;
                        } else {
                            z12 = false;
                        }
                        if (j11 != 0) {
                            if (z12) {
                                j12 = 64;
                            } else {
                                j12 = 32;
                            }
                            j10 |= j12;
                        }
                        Context context = this.D.getContext();
                        if (z12) {
                            i10 = R.drawable.product_search_bar_focus_in;
                        } else {
                            i10 = R.drawable.product_search_bar_focus_out;
                        }
                        drawable = j.a.a(context, i10);
                    } else {
                        drawable = null;
                    }
                    if ((j10 & 28) != 0) {
                        if (listener != null) {
                            oVar = listener.J;
                        } else {
                            oVar = null;
                        }
                        k0(2, oVar);
                        if (oVar != null) {
                            str = oVar.f15070b;
                            z10 = z11;
                        }
                    }
                    z10 = z11;
                    str = null;
                }
            }
            z11 = false;
            j11 = j10 & 26;
            if (j11 == 0) {
            }
            if ((j10 & 28) != 0) {
            }
            z10 = z11;
            str = null;
        } else {
            drawable = null;
            str = null;
            z10 = false;
        }
        if ((j10 & 16) != 0) {
            this.F.setOnClickListener(this.G);
            this.C.setOnFocusChangeListener(this.H);
            i1.i.d(this.C, this.I, null);
        }
        if ((25 & j10) != 0) {
            lj.b.w(this.F, z10, null, null);
        }
        if ((j10 & 28) != 0) {
            i1.i.c(this.C, str);
        }
        if ((24 & j10) != 0) {
            EditText editText = this.C;
            Intrinsics.checkNotNullParameter(editText, "<this>");
            Intrinsics.checkNotNullParameter(listener, "listener");
            editText.setOnKeyListener(new o9.p(listener, 1));
        }
        if ((j10 & 26) != 0) {
            this.D.setBackground(drawable);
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
        pm.s sVar = this.E;
        if (sVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            sVar.M = "";
            sVar.J.s("");
            sVar.y();
            sVar.x();
        }
    }

    @Override // mj.e.a
    public final void b(int i10, boolean z10) {
        boolean z11;
        pm.s sVar = this.E;
        if (sVar != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            sVar.E.s(z10);
            if (!z10) {
                sVar.C.c(an.o1.f1589a);
            }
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
                    this.J |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.J |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.J |= 1;
        }
        return true;
    }

    @Override // mj.k.a
    public final void e(int i10, CharSequence query) {
        boolean z10;
        pm.s sVar = this.E;
        boolean z11 = true;
        if (sVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            sVar.getClass();
            Intrinsics.checkNotNullParameter(query, "query");
            String obj = query.toString();
            sVar.M = obj;
            sVar.J.s(obj);
            h1.n nVar = sVar.F;
            if (sVar.M.length() <= 0) {
                z11 = false;
            }
            nVar.s(z11);
            sVar.y();
        }
    }

    @Override // ij.ky
    public final void n0(pm.s sVar) {
        this.E = sVar;
        synchronized (this) {
            this.J |= 8;
        }
        o(211);
        f0();
    }
}
