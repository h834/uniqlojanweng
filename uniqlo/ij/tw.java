package ij;

import android.util.SparseIntArray;
import android.view.View;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.ja.catalogue.view.widget.AutoFitChipImagesView;
import com.uniqlo.ja.catalogue.view.widget.FavoriteCheckBox;
import com.uniqlo.ja.catalogue.view.widget.FlagView;
import com.uniqlo.ja.catalogue.view.widget.PriceView;
import com.uniqlo.sg.catalogue.R;
import java.util.List;
import java.util.NoSuchElementException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.c;

/* compiled from: ViewQueryRelaxationItemBindingImpl.java */
/* loaded from: classes2.dex */
public final class tw extends sw implements c.a {
    public static final SparseIntArray R;

    @NonNull
    public final ConstraintLayout N;
    public final mj.c O;
    public final mj.c P;
    public long Q;

    static {
        SparseIntArray sparseIntArray = new SparseIntArray();
        R = sparseIntArray;
        sparseIntArray.put(R.id.product_content_container, 8);
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public tw(@NonNull View view, h1.f fVar) {
        super(fVar, view, r3, r4, r5, r6, r7, (TextView) r13[4], (ImageView) r13[1]);
        Object[] b02 = h1.v.b0(fVar, view, 9, null, R);
        AutoFitChipImagesView autoFitChipImagesView = (AutoFitChipImagesView) b02[3];
        FavoriteCheckBox favoriteCheckBox = (FavoriteCheckBox) b02[2];
        FlagView flagView = (FlagView) b02[7];
        FlagView flagView2 = (FlagView) b02[5];
        PriceView priceView = (PriceView) b02[6];
        this.Q = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[0];
        this.N = constraintLayout;
        constraintLayout.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        this.I.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.O = new mj.c(this, 2);
        this.P = new mj.c(this, 1);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        boolean z11;
        boolean z12;
        String str;
        List<xl.g0> list;
        List<String> list2;
        String str2;
        String str3;
        boolean z13;
        boolean z14;
        boolean z15;
        String str4;
        h1.n nVar;
        synchronized (this) {
            j10 = this.Q;
            this.Q = 0L;
        }
        zl.g0 g0Var = this.K;
        zl.m1 m1Var = this.J;
        float f10 = 0.0f;
        if ((43 & j10) != 0) {
            if ((j10 & 34) != 0 && g0Var != null) {
                str4 = g0Var.f38615e;
                list = g0Var.f38625x;
                z12 = g0Var.f38614d;
                list2 = g0Var.f38619q;
                str2 = g0Var.f38611a;
            } else {
                str4 = null;
                list = null;
                z12 = false;
                list2 = null;
                str2 = null;
            }
            if ((j10 & 42) != 0 && g0Var != null) {
                str = g0Var.f38612b;
                f10 = g0Var.f38613c;
            } else {
                str = null;
            }
            if ((j10 & 35) != 0) {
                if (g0Var != null) {
                    nVar = g0Var.E;
                    if (nVar == null) {
                        Intrinsics.k("isFavoriteObservable");
                        throw null;
                    }
                } else {
                    nVar = null;
                }
                z10 = false;
                k0(0, nVar);
                if (nVar != null) {
                    z11 = nVar.f15069b;
                    str3 = str4;
                }
            } else {
                z10 = false;
            }
            str3 = str4;
            z11 = z10;
        } else {
            z10 = false;
            z11 = false;
            z12 = false;
            str = null;
            list = null;
            list2 = null;
            str2 = null;
            str3 = null;
        }
        long j11 = j10 & 42;
        if (j11 != 0) {
            if ((j10 & 40) != 0 && m1Var != null) {
                z14 = m1Var.I();
            } else {
                z14 = z10;
            }
            if (m1Var != null) {
                z15 = m1Var.f38756d1;
            } else {
                z15 = z10;
            }
            z13 = z15;
            z10 = z14;
        } else {
            z13 = z10;
        }
        if ((j10 & 34) != 0) {
            this.C.setChipList(list2);
            FlagView.b(this.E, list, Boolean.TRUE);
            FlagView.b(this.F, list, Boolean.FALSE);
            PriceView.e(this.G, null, list, Boolean.valueOf(z12));
            i1.i.c(this.H, str2);
            lj.b.l(this.I, str3, true, lj.m0.THUMBNAIL_SMALL, false, false, null);
        }
        if ((35 & j10) != 0) {
            i1.e.a(this.D, z11);
        }
        if ((32 & j10) != 0) {
            this.D.setOnClickListener(this.O);
            this.N.setOnClickListener(this.P);
        }
        if ((j10 & 40) != 0) {
            FavoriteCheckBox.c(this.D, z10);
        }
        if (j11 != 0) {
            PriceView.g(this.G, Float.valueOf(f10), str, false, Boolean.FALSE, null, null, false, z13);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.Q != 0) {
                return true;
            }
            return false;
        }
    }

    @Override // h1.v
    public final void Z() {
        synchronized (this) {
            this.Q = 32L;
        }
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        List<zl.m3> list;
        List<zl.m3> list2;
        boolean z10 = false;
        if (i10 != 1) {
            if (i10 == 2) {
                zl.g0 item = this.K;
                zl.m1 m1Var = this.J;
                String query = this.L;
                if (m1Var != null) {
                    z10 = true;
                }
                if (z10) {
                    m1Var.getClass();
                    Intrinsics.checkNotNullParameter(query, "query");
                    Intrinsics.checkNotNullParameter(item, "item");
                    if (m1Var.I()) {
                        String str = item.f38616f;
                        String str2 = item.A;
                        if (str2 == null) {
                            str2 = "00";
                        }
                        m1Var.B0.c(new Pair<>(str, str2));
                        return;
                    }
                    boolean z11 = !item.f38627z;
                    Pair<? extends List<String>, ? extends List<zl.m3>> pair = m1Var.f38761h0;
                    if (pair != null && (list2 = (List) pair.f21785b) != null) {
                        for (zl.m3 m3Var : list2) {
                            if (Intrinsics.a(m3Var.f38809a, query)) {
                                List<zl.g0> list3 = m3Var.f38810b;
                                int indexOf = list3.indexOf(item);
                                if (indexOf >= 0) {
                                    zl.g0 a10 = zl.g0.a(item, z11);
                                    list3.remove(indexOf);
                                    list3.add(indexOf, a10);
                                    m1Var.V.c(list2);
                                    if (z11) {
                                        m1Var.f38778r.u1(item.f38616f, item.f38611a, item.f38617i, item.f38624w, null, null, item.f38618p, true);
                                        return;
                                    } else {
                                        m1Var.f38778r.E2(new gk.k(item.f38617i, item.f38624w, null, null, item.f38618p));
                                        return;
                                    }
                                }
                                return;
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                    return;
                }
                return;
            }
            return;
        }
        zl.g0 productItem = this.K;
        zl.m1 m1Var2 = this.J;
        String query2 = this.L;
        Integer num = this.M;
        if (m1Var2 != null) {
            z10 = true;
        }
        if (z10) {
            int intValue = num.intValue();
            m1Var2.getClass();
            Intrinsics.checkNotNullParameter(query2, "query");
            Intrinsics.checkNotNullParameter(productItem, "productItem");
            Intrinsics.checkNotNullParameter(view, "view");
            Pair<? extends List<String>, ? extends List<zl.m3>> pair2 = m1Var2.f38761h0;
            if (pair2 != null && (list = (List) pair2.f21785b) != null) {
                for (zl.m3 m3Var2 : list) {
                    if (Intrinsics.a(m3Var2.f38809a, query2)) {
                        List<zl.g0> list4 = m3Var2.f38810b;
                        for (Object obj : list4) {
                            if (Intrinsics.a(((zl.g0) obj).f38616f, productItem.f38616f)) {
                                int indexOf2 = list4.indexOf(obj);
                                if (indexOf2 >= 0) {
                                    m1Var2.f38767k0.c(new Pair<>(view, productItem));
                                    hj.j.t(m1Var2.u, "queryrelaxation", "click_product", productItem.f38617i, null, null, null, null, null, null, null, null, null, null, ag.x.f("row_", intValue + 1), Integer.valueOf(indexOf2 + 1), m1Var2.f38763i0, null, null, null, 933880);
                                    return;
                                }
                                return;
                            }
                        }
                        throw new NoSuchElementException("Collection contains no element matching the predicate.");
                    }
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        if (i10 != 0) {
            return false;
        }
        if (i11 != 0) {
            return false;
        }
        synchronized (this) {
            this.Q |= 1;
        }
        return true;
    }

    @Override // ij.sw
    public final void n0(zl.g0 g0Var) {
        this.K = g0Var;
        synchronized (this) {
            this.Q |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.sw
    public final void o0(zl.m1 m1Var) {
        this.J = m1Var;
        synchronized (this) {
            this.Q |= 8;
        }
        o(147);
        f0();
    }

    @Override // ij.sw
    public final void p0(String str) {
        this.L = str;
        synchronized (this) {
            this.Q |= 4;
        }
        o(152);
        f0();
    }

    @Override // ij.sw
    public final void q0(Integer num) {
        this.M = num;
        synchronized (this) {
            this.Q |= 16;
        }
        o(160);
        f0();
    }
}
