package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.CheckBox;
import android.widget.ImageButton;
import android.widget.LinearLayout;
import android.widget.RelativeLayout;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.AppCompatCheckBox;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: LayoutBottomNavigationWithSearchBarBindingImpl.java */
/* loaded from: classes2.dex */
public final class fq extends eq implements c.a {
    public static final v.f P;
    public static final SparseIntArray Q;
    public final mj.c K;
    public final mj.c L;
    public final mj.c M;
    public final mj.c N;
    public long O;

    static {
        v.f fVar = new v.f(9);
        P = fVar;
        fVar.a(1, new int[]{6}, new int[]{R.layout.layout_bottom_search_bar}, new String[]{"layout_bottom_search_bar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        Q = sparseIntArray;
        sparseIntArray.put(R.id.layout_bottom_background, 7);
        sparseIntArray.put(R.id.bottom_navigation_menu, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public fq(@NonNull View view, h1.f fVar) {
        super(fVar, view, r4, (LinearLayout) r0[1], (gq) r0[6], (AppCompatCheckBox) r0[3], (AppCompatCheckBox) r0[2], (AppCompatCheckBox) r0[5], (ImageButton) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 9, P, Q);
        RelativeLayout relativeLayout = (RelativeLayout) b02[0];
        this.O = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        gq gqVar = this.E;
        if (gqVar != null) {
            gqVar.f15088s = this;
        }
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.K = new mj.c(this, 4);
        this.L = new mj.c(this, 2);
        this.M = new mj.c(this, 3);
        this.N = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        String str;
        String str2;
        String str3;
        boolean z10;
        int i10;
        boolean z11;
        boolean z12;
        int i11;
        h1.o<an.e1> oVar;
        an.e1 e1Var;
        boolean z13;
        boolean z14;
        int i12;
        int i13;
        long j11;
        long j12;
        synchronized (this) {
            j10 = this.O;
            this.O = 0L;
        }
        rk.d dVar = this.J;
        if ((j10 & 8) != 0) {
            str = an.e1.MEMBERSHIP.getTag();
            str2 = an.e1.Default.getTag();
            str3 = an.e1.HOME.getTag();
        } else {
            str = null;
            str2 = null;
            str3 = null;
        }
        long j13 = j10 & 13;
        if (j13 != 0) {
            if (dVar != null) {
                oVar = dVar.f29747s;
            } else {
                oVar = null;
            }
            k0(0, oVar);
            if (oVar != null) {
                e1Var = oVar.f15070b;
            } else {
                e1Var = null;
            }
            boolean z15 = true;
            if (e1Var == an.e1.Default) {
                z13 = true;
            } else {
                z13 = false;
            }
            if (e1Var == an.e1.MEMBERSHIP) {
                z14 = true;
            } else {
                z14 = false;
            }
            if (e1Var != an.e1.HOME) {
                z15 = false;
            }
            if (j13 != 0) {
                if (z13) {
                    j11 = j10 | 32;
                    j12 = 128;
                } else {
                    j11 = j10 | 16;
                    j12 = 64;
                }
                j10 = j11 | j12;
            }
            if (z13) {
                i12 = 4;
            } else {
                i12 = 0;
            }
            if (z13) {
                i13 = 0;
            } else {
                i13 = 8;
            }
            z12 = z14;
            z11 = z15;
            i10 = i12;
            z10 = z13;
            i11 = i13;
        } else {
            z10 = false;
            i10 = 0;
            z11 = false;
            z12 = false;
            i11 = 0;
        }
        if ((j10 & 12) != 0) {
            this.E.n0(dVar);
        }
        if ((j10 & 8) != 0) {
            this.F.setTag(str2);
            this.F.setOnClickListener(this.L);
            this.G.setTag(str3);
            this.G.setOnClickListener(this.N);
            this.H.setTag(str);
            this.H.setOnClickListener(this.K);
            lj.b.a(this.M, this.I);
        }
        if ((j10 & 13) != 0) {
            this.F.setVisibility(i11);
            i1.e.a(this.F, z10);
            this.G.setVisibility(i10);
            i1.e.a(this.G, z11);
            i1.e.a(this.H, z12);
        }
        this.E.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.O != 0) {
                return true;
            }
            if (this.E.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.O = 8L;
        }
        this.E.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        CheckBox checkBox;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 != 3) {
                    if (i10 == 4) {
                        rk.d dVar = this.J;
                        if (dVar != null) {
                            z10 = true;
                        }
                        if (z10) {
                            dVar.u(an.e1.MEMBERSHIP, view);
                            return;
                        }
                        return;
                    }
                    return;
                }
                rk.d dVar2 = this.J;
                if (dVar2 != null) {
                    z10 = true;
                }
                if (z10) {
                    dVar2.f29749v.c(an.o1.f1589a);
                    return;
                }
                return;
            }
            rk.d dVar3 = this.J;
            if (dVar3 != null) {
                z10 = true;
            }
            if (z10) {
                an.e1 tab = an.e1.Default;
                dVar3.getClass();
                Intrinsics.checkNotNullParameter(tab, "tab");
                h1.o<an.e1> oVar = dVar3.f29747s;
                if (oVar.f15070b == tab) {
                    dVar3.f29748t.c(tab);
                } else {
                    dVar3.u.c(tab);
                }
                if (tab == an.e1.HOME) {
                    oVar.s(tab);
                } else {
                    oVar.s(tab);
                }
                if (view instanceof CheckBox) {
                    checkBox = (CheckBox) view;
                } else {
                    checkBox = null;
                }
                if (checkBox != null) {
                    checkBox.setChecked(true);
                    return;
                }
                return;
            }
            return;
        }
        rk.d dVar4 = this.J;
        if (dVar4 != null) {
            z10 = true;
        }
        if (z10) {
            dVar4.u(an.e1.HOME, view);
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
                this.O |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.O |= 1;
        }
        return true;
    }

    @Override // ij.eq
    public final void n0(rk.d dVar) {
        this.J = dVar;
        synchronized (this) {
            this.O |= 4;
        }
        o(207);
        f0();
    }
}
