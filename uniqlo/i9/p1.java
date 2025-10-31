package i9;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import android.widget.LinearLayout;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import androidx.swiperefreshlayout.widget.SwipeRefreshLayout;
import com.fastretailing.uqpay.screens.cardlist.CustomLinearLayoutManager;
import com.uniqlo.sg.catalogue.R;
import kotlin.jvm.internal.Intrinsics;
import m9.b;

/* compiled from: LibPaymentFragmentCardListBindingImpl.java */
/* loaded from: classes.dex */
public final class p1 extends o1 implements b.a {
    public static final SparseIntArray L;
    public final m9.b J;
    public long K;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        L = sparseIntArray;
        sparseIntArray.put(R.id.login_container, 5);
        sparseIntArray.put(R.id.login_title, 6);
        sparseIntArray.put(R.id.suspend_payment_container, 7);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public p1(@NonNull View view, h1.f fVar) {
        super(fVar, view, r6, r7, r8, (ConstraintLayout) r0[7], (SwipeRefreshLayout) r0[3]);
        Object[] b02 = h1.v.b0(fVar, view, 8, null, L);
        RecyclerView recyclerView = (RecyclerView) b02[4];
        Button button = (Button) b02[2];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.K = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        ((LinearLayout) b02[0]).setTag(null);
        this.G.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.J = new m9.b(this, 1);
        Z();
    }

    /* JADX WARN: Removed duplicated region for block: B:17:0x0037  */
    /* JADX WARN: Removed duplicated region for block: B:31:0x0062  */
    /* JADX WARN: Removed duplicated region for block: B:38:0x007a  */
    /* JADX WARN: Removed duplicated region for block: B:45:0x0099  */
    /* JADX WARN: Removed duplicated region for block: B:51:0x00b5  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00d0  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x00dd  */
    /* JADX WARN: Removed duplicated region for block: B:60:0x00e9  */
    /* JADX WARN: Removed duplicated region for block: B:63:? A[RETURN, SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:71:0x005a  */
    @Override // h1.v
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void C() {
        long j10;
        float f10;
        boolean z10;
        boolean z11;
        boolean z12;
        float f11;
        boolean z13;
        long j11;
        h1.n nVar;
        h1.n nVar2;
        h1.n nVar3;
        long j12;
        h1.n nVar4;
        synchronized (this) {
            j10 = this.K;
            this.K = 0L;
        }
        p9.t tVar = this.H;
        if ((63 & j10) != 0) {
            if ((j10 & 49) != 0) {
                if (tVar != null) {
                    nVar4 = tVar.f27327s;
                } else {
                    nVar4 = null;
                }
                k0(0, nVar4);
                if (nVar4 != null) {
                    z10 = nVar4.f15069b;
                    j11 = j10 & 50;
                    if (j11 == 0) {
                        if (tVar != null) {
                            nVar3 = tVar.J;
                        } else {
                            nVar3 = null;
                        }
                        k0(1, nVar3);
                        if (nVar3 != null) {
                            z11 = nVar3.f15069b;
                        } else {
                            z11 = false;
                        }
                        if (j11 != 0) {
                            if (z11) {
                                j12 = 128;
                            } else {
                                j12 = 64;
                            }
                            j10 |= j12;
                        }
                        if (z11) {
                            f10 = 1.0f;
                        } else {
                            f10 = 0.5f;
                        }
                    } else {
                        f10 = 0.0f;
                        z11 = false;
                    }
                    if ((j10 & 52) != 0) {
                        if (tVar != null) {
                            nVar2 = tVar.f27326r;
                        } else {
                            nVar2 = null;
                        }
                        k0(2, nVar2);
                        if (nVar2 != null) {
                            z12 = nVar2.f15069b;
                            if ((j10 & 56) != 0) {
                                if (tVar != null) {
                                    nVar = tVar.J;
                                } else {
                                    nVar = null;
                                }
                                k0(3, nVar);
                                if (nVar != null) {
                                    float f12 = f10;
                                    z13 = nVar.f15069b;
                                    f11 = f12;
                                    if ((50 & j10) != 0) {
                                        if (h1.v.f15074v >= 11) {
                                            this.C.setAlpha(f11);
                                        }
                                        SwipeRefreshLayout layout = this.G;
                                        Intrinsics.checkNotNullParameter(layout, "layout");
                                        layout.setEnabled(z11);
                                    }
                                    if ((56 & j10) != 0) {
                                        RecyclerView recyclerView = this.C;
                                        Intrinsics.checkNotNullParameter(recyclerView, "<this>");
                                        RecyclerView.n layoutManager = recyclerView.getLayoutManager();
                                        Intrinsics.d(layoutManager, "null cannot be cast to non-null type com.fastretailing.uqpay.screens.cardlist.CustomLinearLayoutManager");
                                        ((CustomLinearLayoutManager) layoutManager).M = z13;
                                    }
                                    if ((32 & j10) != 0) {
                                        this.D.setOnClickListener(this.J);
                                    }
                                    if ((j10 & 49) != 0) {
                                        l9.c.a(this.E, z10, null, null);
                                    }
                                    if ((j10 & 52) == 0) {
                                        l9.c.a(this.G, z12, null, null);
                                        return;
                                    }
                                    return;
                                }
                            }
                        }
                    }
                    z12 = false;
                    if ((j10 & 56) != 0) {
                    }
                }
            }
            z10 = false;
            j11 = j10 & 50;
            if (j11 == 0) {
            }
            if ((j10 & 52) != 0) {
            }
            z12 = false;
            if ((j10 & 56) != 0) {
            }
        } else {
            f10 = 0.0f;
            z10 = false;
            z11 = false;
            z12 = false;
        }
        f11 = f10;
        z13 = false;
        if ((50 & j10) != 0) {
        }
        if ((56 & j10) != 0) {
        }
        if ((32 & j10) != 0) {
        }
        if ((j10 & 49) != 0) {
        }
        if ((j10 & 52) == 0) {
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.K != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.K = 32L;
        }
        f0();
    }

    @Override // m9.b.a
    public final void a(View view, int i10) {
        boolean z10;
        p9.t tVar = this.H;
        if (tVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            tVar.z(true);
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
                        this.K |= 8;
                    }
                    return true;
                }
                if (i11 != 0) {
                    return false;
                }
                synchronized (this) {
                    this.K |= 4;
                }
                return true;
            }
            if (i11 != 0) {
                return false;
            }
            synchronized (this) {
                this.K |= 2;
            }
            return true;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.K |= 1;
        }
        return true;
    }

    @Override // i9.o1
    public final void n0(p9.t tVar) {
        this.H = tVar;
        synchronized (this) {
            this.K |= 16;
        }
        o(211);
        f0();
    }
}
