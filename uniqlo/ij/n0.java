package ij;

import android.view.View;
import android.widget.CheckBox;
import android.widget.CompoundButton;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.cardview.widget.CardView;
import androidx.constraintlayout.widget.ConstraintLayout;
import com.uniqlo.sg.catalogue.R;
import hj.d;
import java.util.ArrayList;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mj.b;
import mj.c;

/* compiled from: CellBarcodeProductBindingImpl.java */
/* loaded from: classes2.dex */
public final class n0 extends m0 implements c.a, b.a {

    @NonNull
    public final ConstraintLayout L;
    public final mj.c M;
    public final mj.b N;
    public long O;

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public n0(@NonNull View view, h1.f fVar) {
        super(fVar, view, (CardView) r0[0], (CheckBox) r0[3], (TextView) r0[5], (TextView) r0[6], (ImageView) r0[2], (TextView) r0[4]);
        Object[] b02 = h1.v.b0(fVar, view, 7, null, null);
        this.O = -1L;
        this.C.setTag(null);
        this.D.setTag(null);
        ConstraintLayout constraintLayout = (ConstraintLayout) b02[1];
        this.L = constraintLayout;
        constraintLayout.setTag(null);
        this.E.setTag(null);
        this.F.setTag(null);
        this.G.setTag(null);
        this.H.setTag(null);
        view.setTag(R.id.dataBinding, this);
        this.M = new mj.c(this, 1);
        this.N = new mj.b(this, 2);
        Z();
    }

    @Override // h1.v
    public final void C() {
        long j10;
        boolean z10;
        String str;
        String str2;
        String str3;
        String str4;
        synchronized (this) {
            j10 = this.O;
            this.O = 0L;
        }
        String str5 = this.K;
        wj.a aVar = this.I;
        long j11 = 9 & j10;
        long j12 = 10 & j10;
        if (j12 != 0 && aVar != null) {
            String str6 = aVar.f34295g;
            String str7 = aVar.f34302o;
            str4 = aVar.f34301n;
            z10 = aVar.h;
            str = aVar.f34293e;
            str3 = str6;
            str2 = str7;
        } else {
            z10 = false;
            str = null;
            str2 = null;
            str3 = null;
            str4 = null;
        }
        if (j12 != 0) {
            i1.e.a(this.D, z10);
            i1.i.c(this.E, str4);
            i1.i.c(this.F, str2);
            lj.b.l(this.G, str3, false, lj.m0.THUMBNAIL_SMALL, false, false, null);
            i1.i.c(this.H, str);
        }
        if ((j10 & 8) != 0) {
            i1.e.b(this.D, this.N, null);
            this.L.setOnClickListener(this.M);
        }
        if (j11 != 0) {
            lj.b.j(this.G, str5);
        }
    }

    @Override // h1.v
    public final boolean X() {
        synchronized (this) {
            if (this.O != 0) {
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
        f0();
    }

    @Override // mj.c.a
    public final void a(View view, int i10) {
        boolean z10;
        wj.y yVar = this.J;
        wj.a item = this.I;
        if (yVar != null) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            yVar.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            List<wj.a> F = yVar.A.F();
            if (F != null) {
                yVar.B.c(new Pair<>(Integer.valueOf(F.indexOf(item)), item));
            }
        }
    }

    @Override // h1.v
    public final boolean d0(Object obj, int i10, int i11) {
        return false;
    }

    @Override // mj.b.a
    public final void g(CompoundButton compoundButton, boolean z10) {
        boolean z11;
        tr.a<List<wj.a>> aVar;
        List<wj.a> F;
        int indexOf;
        String str;
        String str2;
        String str3;
        wj.y yVar = this.J;
        wj.a item = this.I;
        if (yVar != null) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            yVar.getClass();
            Intrinsics.checkNotNullParameter(item, "item");
            if (compoundButton != null) {
                lj.b.b(null, compoundButton);
            }
            if (item.h != z10 && (F = (aVar = yVar.A).F()) != null && (indexOf = F.indexOf(item)) >= 0) {
                ArrayList O = zr.z.O(F);
                String productId = item.f34289a;
                String l1Id = item.f34290b;
                String str4 = item.f34291c;
                String str5 = item.f34292d;
                String name = item.f34293e;
                String repColorDisplayCode = item.f34294f;
                String imageUrl = item.f34295g;
                List<xl.d0> colors = item.f34296i;
                List<xl.w0> sizes = item.f34297j;
                List<xl.s0> plds = item.f34298k;
                String str6 = item.f34299l;
                Double d5 = item.f34300m;
                Intrinsics.checkNotNullParameter(productId, "productId");
                Intrinsics.checkNotNullParameter(l1Id, "l1Id");
                Intrinsics.checkNotNullParameter(name, "name");
                Intrinsics.checkNotNullParameter(repColorDisplayCode, "repColorDisplayCode");
                Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
                Intrinsics.checkNotNullParameter(colors, "colors");
                Intrinsics.checkNotNullParameter(sizes, "sizes");
                Intrinsics.checkNotNullParameter(plds, "plds");
                O.set(indexOf, new wj.a(productId, l1Id, str4, str5, name, repColorDisplayCode, imageUrl, z10, colors, sizes, plds, str6, d5));
                aVar.c(O);
                xl.d0 d0Var = (xl.d0) zr.z.v(item.f34296i);
                if (d0Var != null) {
                    str = d0Var.f35844a;
                } else {
                    str = null;
                }
                if (str == null) {
                    str = "";
                }
                String str7 = item.f34291c;
                if (z10) {
                    yVar.f34350p.u1(item.f34289a, item.f34293e, item.f34290b, str, null, null, str7, false);
                    hj.a aVar2 = yVar.f34354t;
                    if (str7 == null) {
                        str3 = "";
                    } else {
                        str3 = str7;
                    }
                    hj.a.b(aVar2, "ScanHistory", "Add_WishlistProduct", null, 0L, str3, null, null, null, null, null, null, null, null, null, 131004);
                    hj.j jVar = yVar.f34356w;
                    String str8 = item.f34290b;
                    String str9 = item.f34293e;
                    Double d10 = item.f34300m;
                    jVar.n(str8, str9, d10, d10, null, "scan_product", item.f34289a, str8);
                    d.a.a(yVar.u, "APPPRODUCTBARCODE", "wishlist_op", item.f34289a, null, 8);
                    return;
                }
                yVar.f34350p.E2(new gk.k(item.f34290b, str, null, null, str7));
                hj.a aVar3 = yVar.f34354t;
                if (str7 == null) {
                    str2 = "";
                } else {
                    str2 = str7;
                }
                hj.a.b(aVar3, "ScanHistory", "Delete_WishlistProduct", null, 0L, str2, null, null, null, null, null, null, null, null, null, 131004);
                d.a.a(yVar.u, "APPPRODUCTBARCODE", "wishlistremove_op", item.f34289a, null, 8);
            }
        }
    }

    @Override // ij.m0
    public final void n0(String str) {
        this.K = str;
        synchronized (this) {
            this.O |= 1;
        }
        o(67);
        f0();
    }

    @Override // ij.m0
    public final void o0(wj.a aVar) {
        this.I = aVar;
        synchronized (this) {
            this.O |= 2;
        }
        o(103);
        f0();
    }

    @Override // ij.m0
    public final void p0(wj.y yVar) {
        this.J = yVar;
        synchronized (this) {
            this.O |= 4;
        }
        o(211);
        f0();
    }
}
