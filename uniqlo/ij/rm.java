package ij;

import android.content.res.Resources;
import android.util.SparseIntArray;
import android.view.View;
import androidx.annotation.NonNull;
import androidx.appcompat.widget.Toolbar;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.viewpager.widget.ViewPager;
import com.google.android.material.tabs.TabLayout;
import com.ogaclejapan.smarttablayout.SmartTabLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import kotlin.jvm.internal.Intrinsics;
import mj.j;
import rj.a;

/* compiled from: FragmentMessageListBindingImpl.java */
/* loaded from: classes2.dex */
public final class rm extends qm implements j.a {
    public static final v.f O;
    public static final SparseIntArray P;
    public final ow L;
    public final mj.j M;
    public long N;

    static {
        v.f fVar = new v.f(10);
        O = fVar;
        fVar.a(1, new int[]{6}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
        SparseIntArray sparseIntArray = new SparseIntArray();
        P = sparseIntArray;
        sparseIntArray.put(R.id.app_bar, 7);
        sparseIntArray.put(R.id.collapsing_toolbar, 8);
        sparseIntArray.put(R.id.view_pager, 9);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public rm(@NonNull View view, h1.f fVar) {
        super(fVar, view, r5, (ViewPager) r0[3], (SmartTabLayout) r0[4], (TabLayout) r0[5], (Toolbar) r0[2], (ViewPager) r0[9]);
        Object[] b02 = h1.v.b0(fVar, view, 10, O, P);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.N = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ((CoordinatorLayout) b02[0]).setTag(null);
        ow owVar = (ow) b02[6];
        this.L = owVar;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.M = new mj.j(this);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:28:0x0069  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x007f  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        String str;
        boolean z10;
        boolean z11;
        boolean z12;
        boolean z13;
        h1.n nVar;
        h1.n nVar2;
        a.b bVar;
        Resources resources;
        int i10;
        long j11;
        synchronized (this) {
            j10 = this.N;
            this.N = 0L;
        }
        Boolean bool = this.J;
        kl.g gVar = this.I;
        long j12 = j10 & 40;
        TabLayout.d dVar = null;
        if (j12 != 0) {
            boolean i02 = h1.v.i0(bool);
            if (j12 != 0) {
                if (i02) {
                    j11 = 128;
                } else {
                    j11 = 64;
                }
                j10 |= j11;
            }
            if (i02) {
                resources = this.G.getResources();
                i10 = R.string.text_app_messagebox_notification;
            } else {
                resources = this.G.getResources();
                i10 = R.string.text_notification;
            }
            str = resources.getString(i10);
        } else {
            str = null;
        }
        if ((55 & j10) != 0) {
            if ((j10 & 49) != 0) {
                if (gVar != null) {
                    bVar = gVar.f29714f;
                } else {
                    bVar = null;
                }
                k0(0, bVar);
                if (bVar != null) {
                    z11 = bVar.f15069b;
                    if ((j10 & 50) != 0) {
                        if (gVar != null) {
                            nVar2 = gVar.f21451w;
                        } else {
                            nVar2 = null;
                        }
                        k0(1, nVar2);
                        if (nVar2 != null) {
                            z13 = nVar2.f15069b;
                            if ((j10 & 52) != 0) {
                                if (gVar != null) {
                                    nVar = gVar.f21452x;
                                } else {
                                    nVar = null;
                                }
                                k0(2, nVar);
                                if (nVar != null) {
                                    z10 = nVar.f15069b;
                                    z12 = z13;
                                }
                            }
                            z12 = z13;
                            z10 = false;
                        }
                    }
                    z13 = false;
                    if ((j10 & 52) != 0) {
                    }
                    z12 = z13;
                    z10 = false;
                }
            }
            z11 = false;
            if ((j10 & 50) != 0) {
            }
            z13 = false;
            if ((j10 & 52) != 0) {
            }
            z12 = z13;
            z10 = false;
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
        }
        if ((50 & j10) != 0) {
            lj.b.w(this.D, z12, null, null);
        }
        if ((52 & j10) != 0) {
            lj.b.w(this.E, z10, null, null);
        }
        if ((j10 & 49) != 0) {
            this.L.n0(Boolean.valueOf(z11));
        }
        if ((32 & j10) != 0) {
            TabLayout tabLayout = this.F;
            mj.j l10 = this.M;
            Intrinsics.checkNotNullParameter(tabLayout, "<this>");
            Intrinsics.checkNotNullParameter(l10, "l");
            Object tag = tabLayout.getTag(823540209);
            if (tag != null) {
                if (tag instanceof TabLayout.d) {
                    dVar = (TabLayout.d) tag;
                }
                if (dVar != null) {
                    tabLayout.T.remove(dVar);
                }
            }
            tabLayout.setTag(823540209, lj.s0.b(tabLayout, new lj.d(l10)));
        }
        if ((j10 & 40) != 0) {
            this.G.setTitle(str);
        }
        this.L.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.N != 0) {
                return true;
            }
            if (this.L.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.N = 32L;
        }
        this.L.Z();
        f0();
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
                    this.N |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.N |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.N |= 1;
        }
        return true;
    }

    @Override // ij.qm
    public final void n0(Boolean bool) {
        this.J = bool;
        synchronized (this) {
            this.N |= 8;
        }
        o(100);
        f0();
    }

    @Override // ij.qm
    public final void o0(kl.g gVar) {
        this.I = gVar;
        synchronized (this) {
            this.N |= 16;
        }
        o(207);
        f0();
    }
}
