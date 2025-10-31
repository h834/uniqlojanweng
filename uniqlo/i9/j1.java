package i9;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.util.SparseIntArray;
import android.view.View;
import android.widget.EditText;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.appbar.AppBarLayout;
import com.uniqlo.sg.catalogue.R;
import g9.b;
import h1.v;
import kotlin.jvm.internal.Intrinsics;
import m9.a;
import m9.b;
import m9.c;

/* compiled from: LibPaymentFragmentBankSelectionBindingImpl.java */
/* loaded from: classes.dex */
public final class j1 extends i1 implements c.a, b.a, a.InterfaceC0309a {
    public static final v.f Q;
    public static final SparseIntArray R;
    public final c3 J;

    @NonNull
    public final ImageButton K;
    public final m9.c L;
    public final m9.b M;
    public final m9.a N;
    public final a O;
    public long P;

    /* compiled from: LibPaymentFragmentBankSelectionBindingImpl.java */
    /* loaded from: classes.dex */
    public class a implements h1.h {
        public a() {
        }

        @Override // h1.h
        public final void a() {
            boolean z10;
            j1 j1Var = j1.this;
            String a10 = i1.i.a(j1Var.E);
            u9.x0 x0Var = j1Var.H;
            boolean z11 = true;
            if (x0Var != null) {
                z10 = true;
            } else {
                z10 = false;
            }
            if (z10) {
                h1.o<String> oVar = x0Var.f32458q;
                if (oVar == null) {
                    z11 = false;
                }
                if (z11) {
                    oVar.s(a10);
                }
            }
        }
    }

    static {
        v.f fVar = new v.f(9);
        Q = fVar;
        fVar.a(1, new int[]{5}, new int[]{R.layout.lib_payment_view_progressbar}, new String[]{"lib_payment_view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.toolbar, 6);
        sparseIntArray.put(R.id.search_icon, 7);
        sparseIntArray.put(R.id.bank_list, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public j1(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, (LinearLayout) r0[2], (Toolbar) r0[6]);
        Object[] b02 = h1.v.b0(fVar, view, 9, Q, R);
        AppBarLayout appBarLayout = (AppBarLayout) b02[1];
        RecyclerView recyclerView = (RecyclerView) b02[8];
        EditText editText = (EditText) b02[3];
        this.O = new a();
        this.P = -1L;
        this.C.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        c3 c3Var = (c3) b02[5];
        this.J = c3Var;
        if (c3Var != null) {
            c3Var.f15088s = this;
        }
        ImageButton imageButton = (ImageButton) b02[4];
        this.K = imageButton;
        imageButton.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.L = new m9.c(this, 1);
        this.M = new m9.b(this, 3);
        this.N = new m9.a(this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0036  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x004e  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0066  */
    /* JADX WARN: Removed duplicated region for block: B:66:0x0094  */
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
        h1.n nVar;
        boolean z12;
        int i10;
        long j12;
        b.C0196b c0196b;
        h1.o<String> oVar;
        h1.n nVar2;
        synchronized (this) {
            j10 = this.P;
            this.P = 0L;
        }
        u9.x0 x0Var = this.H;
        if ((63 & j10) != 0) {
            if ((j10 & 49) != 0) {
                if (x0Var != null) {
                    nVar2 = x0Var.f32460s;
                } else {
                    nVar2 = null;
                }
                k0(0, nVar2);
                if (nVar2 != null) {
                    z10 = nVar2.f15069b;
                    if ((j10 & 50) != 0) {
                        if (x0Var != null) {
                            oVar = x0Var.f32458q;
                        } else {
                            oVar = null;
                        }
                        k0(1, oVar);
                        if (oVar != null) {
                            str = oVar.f15070b;
                            if ((j10 & 52) != 0) {
                                if (x0Var != null) {
                                    c0196b = x0Var.f14665e;
                                } else {
                                    c0196b = null;
                                }
                                k0(2, c0196b);
                                if (c0196b != null) {
                                    z11 = c0196b.f15069b;
                                    j11 = j10 & 56;
                                    if (j11 == 0) {
                                        if (x0Var != null) {
                                            nVar = x0Var.f32459r;
                                        } else {
                                            nVar = null;
                                        }
                                        k0(3, nVar);
                                        if (nVar != null) {
                                            z12 = nVar.f15069b;
                                        } else {
                                            z12 = false;
                                        }
                                        if (j11 != 0) {
                                            if (z12) {
                                                j12 = 128;
                                            } else {
                                                j12 = 64;
                                            }
                                            j10 |= j12;
                                        }
                                        Context context = this.F.getContext();
                                        if (z12) {
                                            i10 = R.drawable.lib_payment_bank_search_bar_focus_in;
                                        } else {
                                            i10 = R.drawable.lib_payment_bank_search_bar_focus_out;
                                        }
                                        drawable = j.a.a(context, i10);
                                    } else {
                                        drawable = null;
                                    }
                                }
                            }
                            z11 = false;
                            j11 = j10 & 56;
                            if (j11 == 0) {
                            }
                        }
                    }
                    str = null;
                    if ((j10 & 52) != 0) {
                    }
                    z11 = false;
                    j11 = j10 & 56;
                    if (j11 == 0) {
                    }
                }
            }
            z10 = false;
            if ((j10 & 50) != 0) {
            }
            str = null;
            if ((j10 & 52) != 0) {
            }
            z11 = false;
            j11 = j10 & 56;
            if (j11 == 0) {
            }
        } else {
            drawable = null;
            str = null;
            z10 = false;
            z11 = false;
        }
        if ((j10 & 52) != 0) {
            this.J.n0(z11);
        }
        if ((32 & j10) != 0) {
            this.K.setOnClickListener(this.M);
            this.E.setOnFocusChangeListener(this.L);
            EditText editText = this.E;
            m9.a onEnterKey = this.N;
            Intrinsics.checkNotNullParameter(editText, "<this>");
            Intrinsics.checkNotNullParameter(onEnterKey, "onEnterKey");
            editText.setOnKeyListener(new o9.p(onEnterKey, 0));
            i1.i.d(this.E, null, this.O);
        }
        if ((49 & j10) != 0) {
            l9.c.a(this.K, z10, null, null);
        }
        if ((50 & j10) != 0) {
            i1.i.c(this.E, str);
        }
        if ((j10 & 56) != 0) {
            this.F.setBackground(drawable);
        }
        this.J.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.P != 0) {
                return true;
            }
            if (this.J.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.P = 32L;
        }
        this.J.Z();
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        u9.x0 x0Var = this.H;
        if (x0Var != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            x0Var.f32458q.s("");
            x0Var.u.c(y9.g.f36739a);
        }
    }

    @Override // m9.c.a
    public final void b(int i10, boolean z10) {
        boolean z11;
        String str;
        u9.x0 x0Var = this.H;
        if (x0Var != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            x0Var.f32459r.s(z10);
            if (z10) {
                h1.o<String> oVar = x0Var.f32458q;
                String str2 = oVar.f15070b;
                if (str2 != null) {
                    str = kotlin.text.r.S(str2).toString();
                } else {
                    str = null;
                }
                oVar.s(str);
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        return false;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.P |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.P |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.P |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.P |= 1;
        }
        return true;
    }

    @Override // i9.i1
    public final void n0(u9.x0 x0Var) {
        this.H = x0Var;
        synchronized (this) {
            this.P |= 16;
        }
        o(211);
        f0();
    }
}
