package ij;

import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.uniqlo.sg.catalogue.R;
import h1.v;
import java.util.concurrent.TimeUnit;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import mj.h;
import mj.i;

/* compiled from: FragmentFavoriteProductListBindingImpl.java */
/* loaded from: classes2.dex */
public final class zl extends yl implements c.a, i.a, h.a {
    public static final v.f N;
    public final mj.c J;
    public final mj.i K;
    public final mj.h L;
    public long M;

    static {
        v.f fVar = new v.f(6);
        N = fVar;
        fVar.a(1, new int[]{5}, new int[]{R.layout.view_progressbar}, new String[]{"view_progressbar"});
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public zl(@NonNull View view, h1.f fVar) {
        super(fVar, view, (ow) r0[5], (ConstraintLayout) r0[1], (RecyclerView) r0[4], (SwipeRefreshLayout) r0[3], (TextView) r0[2]);
        Object[] b02 = h1.v.b0(fVar, view, 6, N, null);
        this.M = -1L;
        ow owVar = this.C;
        if (owVar != null) {
            owVar.f15088s = this;
        }
        this.D.setTag(null);
        ((LinearLayout) b02[0]).setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new mj.c(this, 1);
        this.K = new mj.i(this, 3);
        this.L = new mj.h(this, 2);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:100:0x0104  */
    /* JADX WARN: Removed duplicated region for block: B:101:0x00dc  */
    /* JADX WARN: Removed duplicated region for block: B:102:0x00c4  */
    /* JADX WARN: Removed duplicated region for block: B:106:0x00b7  */
    /* JADX WARN: Removed duplicated region for block: B:111:0x0082  */
    /* JADX WARN: Removed duplicated region for block: B:17:0x003c  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x0054  */
    /* JADX WARN: Removed duplicated region for block: B:49:0x00a1  */
    /* JADX WARN: Removed duplicated region for block: B:59:0x00c0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x00cd  */
    /* JADX WARN: Removed duplicated region for block: B:71:0x00e3  */
    /* JADX WARN: Removed duplicated region for block: B:79:0x010b  */
    /* JADX WARN: Removed duplicated region for block: B:84:0x0123  */
    /* JADX WARN: Removed duplicated region for block: B:87:0x0133  */
    /* JADX WARN: Removed duplicated region for block: B:90:0x014f  */
    /* JADX WARN: Removed duplicated region for block: B:93:0x0160  */
    /* JADX WARN: Removed duplicated region for block: B:95:0x016c  */
    /* JADX WARN: Removed duplicated region for block: B:99:0x011c  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        int i10;
        boolean z10;
        boolean z11;
        boolean z12;
        int i11;
        boolean z13;
        h1.q qVar;
        long j11;
        String str;
        long j12;
        String str2;
        h1.n nVar;
        h1.n nVar2;
        long j13;
        h1.n nVar3;
        h1.q qVar2;
        synchronized (this) {
            j10 = this.M;
            this.M = 0L;
        }
        mk.v vVar = this.H;
        if ((379 & j10) != 0) {
            if ((j10 & 322) != 0) {
                if (vVar != null) {
                    qVar2 = vVar.L;
                } else {
                    qVar2 = null;
                }
                k0(1, qVar2);
                if (qVar2 != null) {
                    i10 = qVar2.f15072b;
                    if ((j10 & 328) != 0) {
                        if (vVar != null) {
                            nVar3 = vVar.K;
                        } else {
                            nVar3 = null;
                        }
                        k0(3, nVar3);
                        if (nVar3 != null) {
                            z11 = nVar3.f15069b;
                            if ((j10 & 369) != 0) {
                                if (vVar != null) {
                                    nVar2 = vVar.Q;
                                } else {
                                    nVar2 = null;
                                }
                                k0(5, nVar2);
                                if (nVar2 != null) {
                                    z10 = nVar2.f15069b;
                                } else {
                                    z10 = false;
                                }
                                if ((j10 & 353) != 0) {
                                    if (z10) {
                                        j10 |= 1024;
                                    } else {
                                        j10 |= 512;
                                    }
                                }
                                if ((j10 & 368) != 0) {
                                    if (z10) {
                                        j13 = 16384;
                                    } else {
                                        j13 = 8192;
                                    }
                                    j10 |= j13;
                                }
                            } else {
                                z10 = false;
                            }
                        }
                    }
                    z11 = false;
                    if ((j10 & 369) != 0) {
                    }
                }
            }
            i10 = 0;
            if ((j10 & 328) != 0) {
            }
            z11 = false;
            if ((j10 & 369) != 0) {
            }
        } else {
            i10 = 0;
            z10 = false;
            z11 = false;
        }
        if ((512 & j10) != 0) {
            if (vVar != null) {
                nVar = vVar.R;
            } else {
                nVar = null;
            }
            k0(0, nVar);
            if (nVar != null) {
                z12 = nVar.f15069b;
                if ((8192 & j10) == 0) {
                    if (vVar != null) {
                        qVar = vVar.P;
                    } else {
                        qVar = null;
                    }
                    k0(4, qVar);
                    if (qVar != null) {
                        i11 = qVar.f15072b;
                    } else {
                        i11 = 0;
                    }
                    if (i11 == -1) {
                        z13 = true;
                    } else {
                        z13 = false;
                    }
                } else {
                    i11 = 0;
                    z13 = false;
                    qVar = null;
                }
                if ((j10 & 353) == 0) {
                    if (z10) {
                        z12 = true;
                    }
                } else {
                    z12 = false;
                }
                j11 = j10 & 368;
                if (j11 == 0) {
                    if (z10) {
                        z13 = true;
                    }
                    if (j11 != 0) {
                        if (z13) {
                            j10 |= 4096;
                        } else {
                            j10 |= 2048;
                        }
                    }
                } else {
                    z13 = false;
                }
                if ((j10 & 2048) == 0) {
                    if (vVar != null) {
                        qVar = vVar.P;
                    }
                    k0(4, qVar);
                    if (qVar != null) {
                        i11 = qVar.f15072b;
                    }
                    str = this.G.getResources().getString(R.string.text_search_result_num, Integer.valueOf(i11));
                } else {
                    str = null;
                }
                j12 = j10 & 368;
                if (j12 == 0) {
                    if (z13) {
                        str = this.G.getResources().getString(R.string.text_searching);
                    }
                    str2 = str;
                } else {
                    str2 = null;
                }
                if ((j10 & 353) != 0) {
                    this.C.n0(Boolean.valueOf(z12));
                }
                if ((256 & j10) != 0) {
                    this.D.setOnClickListener(this.J);
                    lj.b.v(this.E, this.K);
                    lj.b.u(this.F, this.L);
                }
                if ((322 & j10) != 0) {
                    RecyclerView recyclerView = this.E;
                    Intrinsics.checkNotNullParameter(recyclerView, "<this>");
                    recyclerView.setPadding(0, 0, 0, i10);
                }
                if ((j10 & 328) != 0) {
                    SwipeRefreshLayout swipeRefreshLayout = this.F;
                    Intrinsics.checkNotNullParameter(swipeRefreshLayout, "<this>");
                    swipeRefreshLayout.setRefreshing(z11);
                }
                if (j12 != 0) {
                    i1.i.c(this.G, str2);
                }
                this.C.D();
            }
        }
        z12 = false;
        if ((8192 & j10) == 0) {
        }
        if ((j10 & 353) == 0) {
        }
        j11 = j10 & 368;
        if (j11 == 0) {
        }
        if ((j10 & 2048) == 0) {
        }
        j12 = j10 & 368;
        if (j12 == 0) {
        }
        if ((j10 & 353) != 0) {
        }
        if ((256 & j10) != 0) {
        }
        if ((322 & j10) != 0) {
        }
        if ((j10 & 328) != 0) {
        }
        if (j12 != 0) {
        }
        this.C.D();
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.M != 0) {
                return true;
            }
            if (this.C.X()) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.M = 256L;
        }
        this.C.Z();
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        mk.v vVar = this.H;
        if (vVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            vVar.I.c(an.o1.f1589a);
        }
    }

    @Override // mj.h.a
    public final void d(int i10) {
        boolean z10;
        mk.v vVar = this.H;
        if (vVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            vVar.K.s(true);
            vVar.x(vVar.z(), true);
            hr.h0 r10 = wq.j.A(1L, TimeUnit.SECONDS, vVar.f23286w).r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, new mk.l(vVar), 3), vVar.f29715i);
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            if (i10 != 5) {
                                return false;
                            }
                            if (i11 != 0) {
                                return false;
                            }
                            synchronized (this) {
                                this.M |= 32;
                            }
                            return true;
                        }
                        if (i11 != 0) {
                            return false;
                        }
                        synchronized (this) {
                            this.M |= 16;
                        }
                        return true;
                    }
                    if (i11 != 0) {
                        return false;
                    }
                    synchronized (this) {
                        this.M |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.M |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.M |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.M |= 1;
        }
        return true;
    }

    @Override // ij.yl
    public final void n0(mk.v vVar) {
        this.H = vVar;
        synchronized (this) {
            this.M |= 64;
        }
        o(207);
        f0();
    }

    @Override // mj.i.a
    public final void f(int i10, int i11) {
    }
}
