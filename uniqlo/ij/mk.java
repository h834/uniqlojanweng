package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.Button;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.data.product.entity.LimitedPurchase;
import com.uniqlo.sg.catalogue.R;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import mj.c;
import vt.a;

/* compiled from: DialogStoreChangeSkuBindingImpl.java */
/* loaded from: classes2.dex */
public final class mk extends lk implements c.a {
    public static final SparseIntArray K;
    public final mj.c I;
    public long J;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        K = sparseIntArray;
        sparseIntArray.put(R.id.headerView, 2);
        sparseIntArray.put(R.id.title, 3);
        sparseIntArray.put(R.id.sections_layout, 4);
        sparseIntArray.put(R.id.sections, 5);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public mk(@NonNull View view, h1.f fVar) {
        super(fVar, view, r7, r8, r9, r10);
        Object[] b02 = h1.v.b0(fVar, view, 6, null, K);
        Button button = (Button) b02[1];
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[2];
        RecyclerView recyclerView = (RecyclerView) b02[5];
        ConstraintLayout constraintLayout2 = (ConstraintLayout) b02[4];
        this.J = -1L;
        this.C.setTag(null);
        ((ConstraintLayout) b02[0]).setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.I = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        synchronized (this) {
            j10 = this.J;
            this.J = 0L;
        }
        if ((j10 & 2) != 0) {
            this.C.setOnClickListener(this.I);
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
            this.J = 2L;
        }
        f0();
    }

    /* JADX WARN: Removed duplicated region for block: B:51:0x00cb  */
    /* JADX WARN: Removed duplicated region for block: B:54:0x00e2  */
    @Override // mj.c.a
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void a(View view, int i10) {
        boolean z10;
        tm.b bVar;
        Object obj;
        String str;
        String str2;
        String str3;
        boolean z11;
        boolean z12;
        boolean z13;
        boolean z14;
        String str4;
        String str5;
        String str6;
        pm.l lVar = this.G;
        if (lVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            tm.a aVar = lVar.f27650v;
            LimitedPurchase limitedPurchase = null;
            if (aVar != null) {
                h1.o<xl.s0> oVar = lVar.f27646q;
                h1.o<xl.w0> oVar2 = lVar.f27645p;
                h1.o<xl.d0> oVar3 = lVar.f27644i;
                List<tm.b> list = aVar.f31776f;
                if (list != null) {
                    Iterator<T> it = list.iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            tm.b bVar2 = (tm.b) obj;
                            xl.d0 d0Var = oVar3.f15070b;
                            if (d0Var != null) {
                                xl.d0 d0Var2 = bVar2.f31780b;
                                if (d0Var2 != null) {
                                    str6 = d0Var2.f35844a;
                                } else {
                                    str6 = null;
                                }
                                z11 = Intrinsics.a(d0Var.f35844a, str6);
                            } else {
                                z11 = true;
                            }
                            xl.w0 w0Var = oVar2.f15070b;
                            if (w0Var != null) {
                                xl.w0 w0Var2 = bVar2.f31785g;
                                if (w0Var2 != null) {
                                    str5 = w0Var2.f36160a;
                                } else {
                                    str5 = null;
                                }
                                z12 = Intrinsics.a(w0Var.f36160a, str5);
                            } else {
                                z12 = true;
                            }
                            xl.s0 s0Var = oVar.f15070b;
                            if (s0Var != null) {
                                xl.s0 s0Var2 = bVar2.f31788k;
                                if (s0Var2 != null) {
                                    str4 = s0Var2.f36071a;
                                } else {
                                    str4 = null;
                                }
                                z13 = Intrinsics.a(s0Var.f36071a, str4);
                            } else {
                                z13 = true;
                            }
                            if (z11 && z12 && z13) {
                                z14 = true;
                            } else {
                                z14 = false;
                            }
                            if (z14) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    bVar = (tm.b) obj;
                    if (bVar != null) {
                        a.C0488a c0488a = vt.a.f33658a;
                        xl.d0 d0Var3 = bVar.f31780b;
                        if (d0Var3 != null) {
                            str = d0Var3.f35847d;
                        } else {
                            str = null;
                        }
                        xl.w0 w0Var3 = bVar.f31785g;
                        if (w0Var3 != null) {
                            str2 = w0Var3.f36162c;
                        } else {
                            str2 = null;
                        }
                        xl.s0 s0Var3 = bVar.f31788k;
                        if (s0Var3 != null) {
                            str3 = s0Var3.f36073c;
                        } else {
                            str3 = null;
                        }
                        StringBuilder n10 = a2.p.n("selected sku, color name: ", str, ", size name: ", str2, ", pld name: ");
                        n10.append(str3);
                        c0488a.a(n10.toString(), new Object[0]);
                        gk.x xVar = gk.x.UNKNOWN;
                        zr.b0 b0Var = zr.b0.f39229a;
                        xl.d0 d0Var4 = oVar3.f15070b;
                        xl.w0 w0Var4 = oVar2.f15070b;
                        xl.s0 s0Var4 = oVar.f15070b;
                        if (bVar != null) {
                            limitedPurchase = bVar.f31789l;
                        }
                        tm.b bVar3 = new tm.b("", d0Var4, null, "", -1.0d, null, w0Var4, -1, xVar, b0Var, s0Var4, limitedPurchase);
                        if (bVar == null) {
                            bVar = bVar3;
                        }
                        lVar.f27648s.c(bVar);
                        return;
                    }
                }
                bVar = null;
                gk.x xVar2 = gk.x.UNKNOWN;
                zr.b0 b0Var2 = zr.b0.f39229a;
                xl.d0 d0Var42 = oVar3.f15070b;
                xl.w0 w0Var42 = oVar2.f15070b;
                xl.s0 s0Var42 = oVar.f15070b;
                if (bVar != null) {
                }
                tm.b bVar32 = new tm.b("", d0Var42, null, "", -1.0d, null, w0Var42, -1, xVar2, b0Var2, s0Var42, limitedPurchase);
                if (bVar == null) {
                }
                lVar.f27648s.c(bVar);
                return;
            }
            Intrinsics.k("product");
            throw null;
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // ij.lk
    public final void n0(pm.l lVar) {
        this.G = lVar;
        synchronized (this) {
            this.J |= 1;
        }
        o(207);
        f0();
    }
}
