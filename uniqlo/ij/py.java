package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.FrameLayout;
import android.widget.ImageButton;
import androidx.annotation.NonNull;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import mj.a;
import mj.c;
import mj.e;
import mj.k;

/* compiled from: ViewStoreSelectionSearchBindingImpl.java */
/* loaded from: classes2.dex */
public final class py extends oy implements c.a, k.a, a.InterfaceC0311a, e.a {
    public static final SparseIntArray K;

    @NonNull
    public final ImageButton E;
    public final mj.c F;
    public final mj.k G;
    public final mj.a H;
    public final mj.e I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.search_view, 3);
        sparseIntArray.put(R.id.search_icon, 4);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public py(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3);
        Object[] b02 = h1.v.b0(fVar, view, 5, null, K);
        EditText editText = (EditText) b02[1];
        this.J = -1L;
        ((FrameLayout) b02[0]).setTag(null);
        ImageButton imageButton = (ImageButton) b02[2];
        this.E = imageButton;
        imageButton.setTag(null);
        this.C.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.F = new mj.c(this, 4);
        this.G = new mj.k(this, 2);
        this.H = new mj.a(this);
        this.I = new mj.e(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:16:0x0034  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        boolean z10;
        String str;
        h1.n nVar;
        h1.o<String> oVar;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        um.z zVar = this.D;
        if ((15 & j10) != 0) {
            if ((j10 & 13) != 0) {
                if (zVar != null) {
                    oVar = zVar.G;
                } else {
                    oVar = null;
                }
                k0(0, oVar);
                if (oVar != null) {
                    str = oVar.f15070b;
                    if ((j10 & 14) != 0) {
                        if (zVar != null) {
                            nVar = zVar.F;
                        } else {
                            nVar = null;
                        }
                        k0(1, nVar);
                        if (nVar != null) {
                            z10 = nVar.f15069b;
                        }
                    }
                    z10 = false;
                }
            }
            str = null;
            if ((j10 & 14) != 0) {
            }
            z10 = false;
        } else {
            z10 = false;
            str = null;
        }
        if ((8 & j10) != 0) {
            this.E.setOnClickListener(this.F);
            this.C.setOnFocusChangeListener(this.I);
            EditText editText = this.C;
            mj.a onEnterKey = this.H;
            Intrinsics.checkNotNullParameter(editText, "<this>");
            Intrinsics.checkNotNullParameter(onEnterKey, "onEnterKey");
            editText.setOnKeyListener(new o9.p(onEnterKey, 0));
            i1.i.d(this.C, this.G, null);
        }
        if ((14 & j10) != 0) {
            lj.b.w(this.E, z10, null, null);
        }
        if ((j10 & 13) != 0) {
            i1.i.c(this.C, str);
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
        um.z zVar = this.D;
        if (zVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            zVar.N = "";
            zVar.G.s("");
            zVar.A(false);
        }
    }

    @Override // mj.e.a
    public final void b(int i10, boolean z10) {
        boolean z11;
        um.z zVar = this.D;
        if (zVar != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            zVar.M.s(z10);
            if (!z10) {
                zVar.f32758v.c(an.o1.f1589a);
            }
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
        um.z zVar = this.D;
        boolean z11 = true;
        if (zVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            zVar.getClass();
            Intrinsics.checkNotNullParameter(query, "query");
            String obj = query.toString();
            zVar.N = obj;
            zVar.G.s(obj);
            h1.n nVar = zVar.F;
            if (zVar.N.length() <= 0) {
                z11 = false;
            }
            nVar.s(z11);
        }
    }

    @Override // ij.oy
    public final void n0(um.z zVar) {
        this.D = zVar;
        synchronized (this) {
            this.J |= 4;
        }
        o(207);
        f0();
    }
}
