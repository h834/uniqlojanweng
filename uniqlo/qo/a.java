package qo;

import am.e;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import h1.k;
import ij.c3;
import ij.lj;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AllFiltersFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends com.google.android.material.bottomsheet.c implements ie0 {
    public static final /* synthetic */ int I0 = 0;
    public an.a0 A0;
    public dm.y B0;
    public zl.m1 C0;
    public an.s1 D0;
    public lj E0;

    @NotNull
    public final xq.a F0 = new xq.a();

    @NotNull
    public final gp.e<gp.h> G0 = new gp.e<>();
    public List<e.a> H0;

    /* renamed from: v0, reason: collision with root package name */
    public fn.a f28622v0;

    /* renamed from: w0, reason: collision with root package name */
    public r0.b f28623w0;

    /* renamed from: x0, reason: collision with root package name */
    public q8.a1 f28624x0;

    /* renamed from: y0, reason: collision with root package name */
    public an.i1 f28625y0;

    /* renamed from: z0, reason: collision with root package name */
    public hj.j f28626z0;

    /* compiled from: AllFiltersFragment.kt */
    /* renamed from: qo.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public /* synthetic */ class C0391a {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f28627a;

        static {
            int[] iArr = new int[em.b.values().length];
            try {
                iArr[em.b.STORE.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[em.b.SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[em.b.COLOR.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[em.b.TAXONOMY.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[em.b.PRICE.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[em.b.OTHER.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f28627a = iArr;
        }
    }

    /* compiled from: BindingExt.kt */
    /* loaded from: classes2.dex */
    public static final class b extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h1.k f28628a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f28629b;

        public b(h1.o oVar, a aVar) {
            this.f28628a = oVar;
            this.f28629b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // h1.k.a
        public final void e(int i10, @NotNull h1.k sender) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof h1.o) {
                e.g gVar = (e.g) ((h1.o) sender).f15070b;
                if (gVar != null) {
                    a aVar = this.f28629b;
                    dm.y yVar = aVar.B0;
                    if (yVar != null) {
                        yVar.B.c(gVar);
                        dm.y yVar2 = aVar.B0;
                        if (yVar2 != null) {
                            yVar2.S = gVar;
                            return;
                        } else {
                            Intrinsics.k("searchFilterViewModel");
                            throw null;
                        }
                    }
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
                return;
            }
            throw new IllegalStateException("onPropertyChanged called with sender: " + sender.getClass().getSimpleName() + " which is not holder of listener: " + this.f28628a);
        }
    }

    /* compiled from: BindingExt.kt */
    /* loaded from: classes2.dex */
    public static final class c extends k.a {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ h1.k f28630a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ a f28631b;

        public c(h1.o oVar, a aVar) {
            this.f28630a = oVar;
            this.f28631b = aVar;
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // h1.k.a
        public final void e(int i10, @NotNull h1.k sender) {
            Intrinsics.checkNotNullParameter(sender, "sender");
            if (sender instanceof h1.o) {
                e.c cVar = (e.c) ((h1.o) sender).f15070b;
                if (cVar != null) {
                    a aVar = this.f28631b;
                    dm.y yVar = aVar.B0;
                    if (yVar != null) {
                        yVar.C.c(cVar);
                        dm.y yVar2 = aVar.B0;
                        if (yVar2 != null) {
                            yVar2.T = cVar;
                            return;
                        } else {
                            Intrinsics.k("searchFilterViewModel");
                            throw null;
                        }
                    }
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
                return;
            }
            throw new IllegalStateException("onPropertyChanged called with sender: " + sender.getClass().getSimpleName() + " which is not holder of listener: " + this.f28630a);
        }
    }

    public static final ArrayList A0(a aVar) {
        u0 u0Var;
        gp.e<gp.h> eVar = aVar.G0;
        int m4 = eVar.m();
        ArrayList arrayList = new ArrayList(m4);
        for (int i10 = 0; i10 < m4; i10++) {
            arrayList.add(eVar.I(i10));
        }
        ArrayList arrayList2 = new ArrayList();
        Iterator it = arrayList.iterator();
        while (it.hasNext()) {
            gp.i iVar = (gp.i) it.next();
            if (iVar instanceof u0) {
                u0Var = (u0) iVar;
            } else {
                u0Var = null;
            }
            if (u0Var != null) {
                arrayList2.add(u0Var);
            }
        }
        return arrayList2;
    }

    /* JADX WARN: Code restructure failed: missing block: B:29:0x0061, code lost:
    
        if (r4 != false) goto L27;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void B0(a aVar, em.b bVar, c3 c3Var) {
        String y10;
        boolean z10;
        e.h hVar;
        String str;
        boolean z11;
        e.h hVar2;
        String str2;
        e.h hVar3;
        String str3;
        boolean z12;
        aVar.getClass();
        String str4 = null;
        boolean z13 = true;
        switch (C0391a.f28627a[bVar.ordinal()]) {
            case 1:
                dm.y yVar = aVar.B0;
                if (yVar != null) {
                    e.c cVar = yVar.T;
                    if (cVar == null) {
                        cVar = e.c.ONLINE_ONLY;
                    }
                    y10 = aVar.y(cVar.getLabelId());
                    break;
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
            case 2:
                dm.y yVar2 = aVar.B0;
                if (yVar2 != null) {
                    y10 = J0(yVar2.U, x.f28779a);
                    break;
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
            case 3:
                dm.y yVar3 = aVar.B0;
                if (yVar3 != null) {
                    y10 = J0(yVar3.V, y.f28789a);
                    break;
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
            case 4:
                String[] elements = new String[3];
                dm.y yVar4 = aVar.B0;
                if (yVar4 != null) {
                    List<e.h> F = yVar4.F.F();
                    if (F != null && zr.z.p(F, yVar4.f12111f0)) {
                        z10 = true;
                    } else {
                        z10 = false;
                    }
                    if (z10) {
                        hVar = yVar4.f12111f0;
                    } else {
                        hVar = null;
                    }
                    if (hVar == null || (str = hVar.f1257b) == null) {
                        dm.y yVar5 = aVar.B0;
                        if (yVar5 != null) {
                            e.h hVar4 = yVar5.f12111f0;
                            if (hVar4 != null) {
                                str = hVar4.f1257b;
                            } else {
                                str = null;
                            }
                        } else {
                            Intrinsics.k("searchFilterViewModel");
                            throw null;
                        }
                    }
                    elements[0] = str;
                    dm.y yVar6 = aVar.B0;
                    if (yVar6 != null) {
                        List<e.h> F2 = yVar6.G.F();
                        if (F2 != null && zr.z.p(F2, yVar6.g0)) {
                            z11 = true;
                        } else {
                            z11 = false;
                        }
                        if (z11) {
                            hVar2 = yVar6.g0;
                        } else {
                            hVar2 = null;
                        }
                        if (hVar2 == null || (str2 = hVar2.f1257b) == null) {
                            dm.y yVar7 = aVar.B0;
                            if (yVar7 != null) {
                                e.h hVar5 = yVar7.g0;
                                if (hVar5 != null) {
                                    str2 = hVar5.f1257b;
                                } else {
                                    str2 = null;
                                }
                            } else {
                                Intrinsics.k("searchFilterViewModel");
                                throw null;
                            }
                        }
                        elements[1] = str2;
                        dm.y yVar8 = aVar.B0;
                        if (yVar8 != null) {
                            List<e.h> F3 = yVar8.H.F();
                            if (F3 == null || !zr.z.p(F3, yVar8.f12112h0)) {
                                z13 = false;
                            }
                            if (z13) {
                                hVar3 = yVar8.f12112h0;
                            } else {
                                hVar3 = null;
                            }
                            if (hVar3 != null && (str3 = hVar3.f1257b) != null) {
                                str4 = str3;
                            } else {
                                dm.y yVar9 = aVar.B0;
                                if (yVar9 != null) {
                                    e.h hVar6 = yVar9.f12112h0;
                                    if (hVar6 != null) {
                                        str4 = hVar6.f1257b;
                                    }
                                } else {
                                    Intrinsics.k("searchFilterViewModel");
                                    throw null;
                                }
                            }
                            elements[2] = str4;
                            Intrinsics.checkNotNullParameter(elements, "elements");
                            y10 = zr.z.z(zr.m.h(elements), " > ", null, null, null, 62);
                            break;
                        } else {
                            Intrinsics.k("searchFilterViewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("searchFilterViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
                break;
            case 5:
                dm.y yVar10 = aVar.B0;
                if (yVar10 != null) {
                    if (!yVar10.X.isEmpty()) {
                        dm.y yVar11 = aVar.B0;
                        if (yVar11 != null) {
                            e.d dVar = (e.d) yVar11.X.get(0);
                            dm.y yVar12 = aVar.B0;
                            if (yVar12 != null) {
                                e.d dVar2 = (e.d) yVar12.X.get(1);
                                if (dVar.f1248a == 0) {
                                    if (dVar2.f1249b == Float.MAX_VALUE) {
                                        z12 = true;
                                        break;
                                    } else {
                                        z12 = false;
                                        break;
                                    }
                                }
                                y10 = aVar.x().getString(R.string.price_range_subtitle, aVar.I0(dVar), aVar.I0(dVar2));
                                Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
                                break;
                            } else {
                                Intrinsics.k("searchFilterViewModel");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("searchFilterViewModel");
                            throw null;
                        }
                    }
                    y10 = "";
                    break;
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
            case 6:
                dm.y yVar13 = aVar.B0;
                if (yVar13 != null) {
                    y10 = J0(yVar13.W, z.f28793a);
                    break;
                } else {
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
            default:
                throw new NoWhenBranchMatchedException();
        }
        Intrinsics.c(y10);
        dm.w wVar = c3Var.G;
        if (wVar != null) {
            h1.o<String> oVar = wVar.f12103s;
            lj.g.d(oVar, y10);
            h1.n nVar = wVar.f12104t;
            Intrinsics.checkNotNullParameter(oVar, "<this>");
            lj.g.c(nVar, lj.o0.f(oVar.f15070b));
        }
    }

    public static String J0(ArrayList arrayList, Function1 function1) {
        return zr.z.z(arrayList, ", ", null, null, function1, 30);
    }

    public final dm.w C0(em.b bVar) {
        androidx.lifecycle.p0 b9;
        r0.b bVar2 = this.f28623w0;
        if (bVar2 != null) {
            String name = bVar.name();
            if (name == null) {
                b9 = new androidx.lifecycle.r0(this, bVar2).a(dm.w.class);
            } else {
                b9 = new androidx.lifecycle.r0(this, bVar2).b(dm.w.class, name);
            }
            dm.w wVar = (dm.w) b9;
            lj.g.d(wVar.f12101q, y(bVar.getTitle()));
            dm.y yVar = this.B0;
            if (yVar != null) {
                yVar.y(bVar, wVar);
                return wVar;
            }
            Intrinsics.k("searchFilterViewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    public final c0 D0(em.c cVar) {
        gp.e<gp.h> eVar = this.G0;
        int m4 = eVar.m();
        if (m4 >= 0) {
            int i10 = 0;
            while (true) {
                gp.i I = eVar.I(i10);
                Intrinsics.checkNotNullExpressionValue(I, "getItem(...)");
                if (I instanceof c0) {
                    c0 c0Var = (c0) I;
                    if (c0Var.f28645f.getFilterTypes().contains(cVar)) {
                        return c0Var;
                    }
                }
                if (i10 == m4) {
                    break;
                }
                i10++;
            }
        }
        throw new IllegalArgumentException("Not found " + cVar);
    }

    public final u0 E0(em.b bVar) {
        gp.e<gp.h> eVar = this.G0;
        int m4 = eVar.m();
        if (m4 >= 0) {
            int i10 = 0;
            while (true) {
                gp.i I = eVar.I(i10);
                Intrinsics.checkNotNullExpressionValue(I, "getItem(...)");
                if (I instanceof u0) {
                    u0 u0Var = (u0) I;
                    if (u0Var.f28763f == bVar) {
                        return u0Var;
                    }
                }
                if (i10 == m4) {
                    break;
                }
                i10++;
            }
        }
        throw new IllegalArgumentException("Not found " + bVar);
    }

    public final boolean F0() {
        Boolean bool;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            bool = Boolean.valueOf(bundle.getBoolean("form_target_Key_search"));
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final boolean G0() {
        Boolean bool;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            bool = Boolean.valueOf(bundle.getBoolean("from_text_search"));
        } else {
            bool = null;
        }
        if (bool != null) {
            return bool.booleanValue();
        }
        throw new IllegalStateException("Required value was null.".toString());
    }

    public final zl.m1 H0() {
        if (G0()) {
            r0.b bVar = this.f28623w0;
            if (bVar != null) {
                Fragment h02 = h0();
                Intrinsics.checkNotNullExpressionValue(h02, "requireParentFragment(...)");
                androidx.lifecycle.p0 a10 = new androidx.lifecycle.r0(h02, bVar).a(zl.n.class);
                Intrinsics.d(a10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productlist.KeywordProductListViewModel");
                return (zl.n) a10;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        r0.b bVar2 = this.f28623w0;
        if (bVar2 != null) {
            Fragment h03 = h0();
            Intrinsics.checkNotNullExpressionValue(h03, "requireParentFragment(...)");
            androidx.lifecycle.p0 a11 = new androidx.lifecycle.r0(h03, bVar2).a(zl.c.class);
            Intrinsics.d(a11, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.screen.productlist.CategoryProductListViewModel");
            return (zl.c) a11;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    public final String I0(e.d dVar) {
        boolean z10;
        if (dVar.f1249b == Float.MAX_VALUE) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            String y10 = y(R.string.text_app_price_max);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            return y10;
        }
        an.s1 s1Var = this.D0;
        if (s1Var != null) {
            return dVar.a(s1Var);
        }
        Intrinsics.k("region");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f28623w0;
        if (bVar != null) {
            this.B0 = (dm.y) new androidx.lifecycle.r0(this, bVar).a(dm.y.class);
            this.C0 = H0();
            q8.a1 a1Var = this.f28624x0;
            if (a1Var != null) {
                this.D0 = lj.l0.a(a1Var);
                return;
            } else {
                Intrinsics.k("regionPreferences");
                throw null;
            }
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    public final hr.f0 K0(tr.a source1, em.c cVar) {
        dm.y yVar = this.B0;
        if (yVar != null) {
            a0 a0Var = new a0(cVar);
            tr.b<em.b> bVar = yVar.L;
            bVar.getClass();
            hr.s source2 = new hr.s(bVar, a0Var);
            Intrinsics.checkNotNullExpressionValue(source2, "filter(...)");
            Intrinsics.checkNotNullParameter(source1, "source1");
            Intrinsics.checkNotNullParameter(source2, "source2");
            wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
            Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
            b0 b0Var = b0.f28637a;
            f10.getClass();
            hr.f0 f0Var = new hr.f0(f10, b0Var);
            Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
            return f0Var;
        }
        Intrinsics.k("searchFilterViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        this.F0.d();
        super.O();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        super.X();
        Dialog dialog = this.f3505q0;
        if (dialog != null) {
            View findViewById = dialog.findViewById(R.id.design_bottom_sheet);
            Intrinsics.c(findViewById);
            BottomSheetBehavior D = BottomSheetBehavior.D(findViewById);
            Intrinsics.checkNotNullExpressionValue(D, "from(...)");
            D.f9053t = (int) (x().getDisplayMetrics().heightPixels * 0.9d);
        }
    }

    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        Collection collection;
        Collection collection2;
        Collection collection3;
        Collection collection4;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = lj.M;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        lj ljVar = (lj) h1.v.Y(from, R.layout.dialog_filter, null, false, null);
        Intrinsics.checkNotNullExpressionValue(ljVar, "inflate(...)");
        this.E0 = ljVar;
        if (ljVar != null) {
            dm.y yVar = this.B0;
            if (yVar != null) {
                ljVar.n0(yVar);
                dm.y yVar2 = this.B0;
                if (yVar2 != null) {
                    if (yVar2.f12115q.a1() && !F0()) {
                        yVar2.S = H0().f38793z.f15070b;
                        yVar2.T = H0().A.f15070b;
                    }
                    ArrayList arrayList = yVar2.V;
                    Collection collection5 = (List) H0().B.f15070b;
                    if (collection5 == null) {
                        collection = zr.b0.f39229a;
                    } else {
                        collection = collection5;
                    }
                    arrayList.addAll(collection);
                    ArrayList arrayList2 = yVar2.U;
                    Collection collection6 = (List) H0().C.f15070b;
                    if (collection6 == null) {
                        collection2 = zr.b0.f39229a;
                    } else {
                        collection2 = collection6;
                    }
                    arrayList2.addAll(collection2);
                    ArrayList arrayList3 = yVar2.X;
                    Collection collection7 = (List) H0().D.f15070b;
                    if (collection7 == null) {
                        collection3 = zr.b0.f39229a;
                    } else {
                        collection3 = collection7;
                    }
                    arrayList3.addAll(collection3);
                    if (!F0()) {
                        ArrayList arrayList4 = yVar2.W;
                        Collection collection8 = (List) H0().H.f15070b;
                        if (collection8 == null) {
                            collection4 = zr.b0.f39229a;
                        } else {
                            collection4 = collection8;
                        }
                        arrayList4.addAll(collection4);
                    }
                    if (H0() instanceof zl.n) {
                        yVar2.B(H0().E.f15070b);
                        yVar2.A(H0().F.f15070b);
                        yVar2.f12112h0 = H0().G.f15070b;
                        dm.y.C(yVar2, G0(), H0().f38755d0, H0().e0, ((zl.n) H0()).t1, null, null, this.H0, null, H0().f38749a0, 176);
                    } else {
                        zl.c cVar = (zl.c) H0();
                        dm.y.C(yVar2, G0(), cVar.f38755d0, cVar.e0, null, cVar.b0(), cVar.A1, this.H0, cVar, cVar.f38749a0, 8);
                    }
                    h1.o<e.g> oVar = H0().f38793z;
                    oVar.h(new b(oVar, this));
                    h1.o<e.c> oVar2 = H0().A;
                    oVar2.h(new c(oVar2, this));
                    dm.y yVar3 = this.B0;
                    if (yVar3 != null) {
                        cr.k h = or.c.h(a0.a.h(K0(yVar3.B, em.c.STORE), "observeOn(...)"), null, null, new m(this), 3);
                        xq.a aVar = this.F0;
                        or.a.a(h, aVar);
                        dm.y yVar4 = this.B0;
                        if (yVar4 != null) {
                            or.a.a(or.c.h(a0.a.h(K0(yVar4.C, em.c.INVENTORY_CONDITION), "observeOn(...)"), null, null, new p(this), 3), aVar);
                            dm.y yVar5 = this.B0;
                            if (yVar5 != null) {
                                or.a.a(or.c.h(a0.a.h(K0(yVar5.E, em.c.SIZE), "observeOn(...)"), null, null, new q(this), 3), aVar);
                                dm.y yVar6 = this.B0;
                                if (yVar6 != null) {
                                    hr.f0 f0Var = new hr.f0(K0(yVar6.D, em.c.COLOR).r(vq.b.a()), new r(this));
                                    Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
                                    or.a.a(or.c.h(f0Var, null, null, new s(this), 3), aVar);
                                    dm.y yVar7 = this.B0;
                                    if (yVar7 != null) {
                                        or.a.a(or.c.h(a0.a.h(K0(yVar7.J, em.c.PRICE), "observeOn(...)"), null, null, new t(this), 3), aVar);
                                        dm.y yVar8 = this.B0;
                                        if (yVar8 != null) {
                                            hr.f0 f0Var2 = new hr.f0(K0(yVar8.I, em.c.OTHER).r(vq.b.a()), new u(this));
                                            Intrinsics.checkNotNullExpressionValue(f0Var2, "map(...)");
                                            or.a.a(or.c.h(f0Var2, null, null, new v(this), 3), aVar);
                                            dm.y yVar9 = this.B0;
                                            if (yVar9 != null) {
                                                em.c cVar2 = em.c.GENDER;
                                                or.a.a(or.c.h(a0.a.h(K0(yVar9.F, cVar2), "observeOn(...)"), null, null, new w(this), 3), aVar);
                                                dm.y yVar10 = this.B0;
                                                if (yVar10 != null) {
                                                    or.a.a(or.c.h(a0.a.h(K0(yVar10.G, em.c.CATEGORY), "observeOn(...)"), null, null, new qo.c(this), 3), aVar);
                                                    dm.y yVar11 = this.B0;
                                                    if (yVar11 != null) {
                                                        or.a.a(or.c.h(a0.a.h(K0(yVar11.H, em.c.SUBCATEGORY), "observeOn(...)"), null, null, new d(this), 3), aVar);
                                                        dm.y yVar12 = this.B0;
                                                        if (yVar12 != null) {
                                                            or.a.a(or.c.h(yVar12.f12117s, null, null, new e(this), 3), aVar);
                                                            dm.y yVar13 = this.B0;
                                                            if (yVar13 != null) {
                                                                or.a.a(or.c.h(yVar13.u, null, null, new f(this), 3), aVar);
                                                                dm.y yVar14 = this.B0;
                                                                if (yVar14 != null) {
                                                                    or.a.a(or.c.h(yVar14.f12120w, null, null, new g(this), 3), aVar);
                                                                    dm.y yVar15 = this.B0;
                                                                    if (yVar15 != null) {
                                                                        or.a.a(or.c.h(yVar15.f12121x, null, null, new h(this), 3), aVar);
                                                                        dm.y yVar16 = this.B0;
                                                                        if (yVar16 != null) {
                                                                            or.a.a(or.c.h(yVar16.f12122y, null, null, new i(this), 3), aVar);
                                                                            dm.y yVar17 = this.B0;
                                                                            if (yVar17 != null) {
                                                                                hr.h0 r10 = yVar17.f12113i0.r(vq.b.a());
                                                                                Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                                                or.a.a(or.c.h(r10, null, null, new j(this), 3), aVar);
                                                                                dm.y yVar18 = this.B0;
                                                                                if (yVar18 != null) {
                                                                                    or.a.a(or.c.h(a0.a.h(yVar18.s(), "observeOn(...)"), null, null, new k(this), 3), aVar);
                                                                                    dm.y yVar19 = this.B0;
                                                                                    if (yVar19 != null) {
                                                                                        or.a.a(or.c.h(yVar19.f12108b0, null, null, new l(this), 3), aVar);
                                                                                        dm.y yVar20 = this.B0;
                                                                                        if (yVar20 != null) {
                                                                                            hr.h0 r11 = yVar20.Z.r(vq.b.a());
                                                                                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                                                            or.a.a(or.c.h(r11, null, null, n.f28721a, 3), aVar);
                                                                                            dm.y yVar21 = this.B0;
                                                                                            if (yVar21 != null) {
                                                                                                hr.h0 r12 = yVar21.K.r(vq.b.a());
                                                                                                Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                                                                or.a.a(or.c.h(r12, null, null, new o(this), 3), aVar);
                                                                                                lj ljVar2 = this.E0;
                                                                                                if (ljVar2 != null) {
                                                                                                    ljVar2.H();
                                                                                                    lj ljVar3 = this.E0;
                                                                                                    if (ljVar3 != null) {
                                                                                                        g0();
                                                                                                        ljVar3.J.setLayoutManager(new LinearLayoutManager(1));
                                                                                                        dm.y yVar22 = this.B0;
                                                                                                        if (yVar22 != null) {
                                                                                                            yVar22.J();
                                                                                                            an.a0 a0Var = this.A0;
                                                                                                            if (a0Var != null) {
                                                                                                                boolean a12 = a0Var.a1();
                                                                                                                gp.e<gp.h> eVar = this.G0;
                                                                                                                if (a12 && !F0()) {
                                                                                                                    em.b bVar = em.b.STORE;
                                                                                                                    dm.w C0 = C0(bVar);
                                                                                                                    dm.y yVar23 = this.B0;
                                                                                                                    if (yVar23 != null) {
                                                                                                                        x0 x0Var = new x0(yVar23, C0, true);
                                                                                                                        eVar.D(new u0(C0, x0Var, bVar));
                                                                                                                        eVar.D(x0Var);
                                                                                                                    } else {
                                                                                                                        Intrinsics.k("searchFilterViewModel");
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                }
                                                                                                                if (G0()) {
                                                                                                                    em.b bVar2 = em.b.TAXONOMY;
                                                                                                                    dm.w C02 = C0(bVar2);
                                                                                                                    dm.y yVar24 = this.B0;
                                                                                                                    if (yVar24 != null) {
                                                                                                                        g1 g1Var = new g1(C02, yVar24, cVar2, true);
                                                                                                                        eVar.D(new u0(C02, g1Var, bVar2));
                                                                                                                        eVar.D(g1Var);
                                                                                                                    } else {
                                                                                                                        Intrinsics.k("searchFilterViewModel");
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                }
                                                                                                                if (!F0()) {
                                                                                                                    em.b bVar3 = em.b.OTHER;
                                                                                                                    dm.w C03 = C0(bVar3);
                                                                                                                    j0 j0Var = new j0(C03, true);
                                                                                                                    eVar.D(new u0(C03, j0Var, bVar3));
                                                                                                                    eVar.D(j0Var);
                                                                                                                }
                                                                                                                em.b bVar4 = em.b.SIZE;
                                                                                                                dm.w C04 = C0(bVar4);
                                                                                                                w0 w0Var = new w0(C04, true);
                                                                                                                eVar.D(new u0(C04, w0Var, bVar4));
                                                                                                                eVar.D(w0Var);
                                                                                                                em.b bVar5 = em.b.COLOR;
                                                                                                                dm.w C05 = C0(bVar5);
                                                                                                                g0 g0Var = new g0(C05, true);
                                                                                                                eVar.D(new u0(C05, g0Var, bVar5));
                                                                                                                eVar.D(g0Var);
                                                                                                                dm.y yVar25 = this.B0;
                                                                                                                if (yVar25 != null) {
                                                                                                                    if (yVar25.f12115q.W() && H0().f38755d0 != null) {
                                                                                                                        em.b bVar6 = em.b.PRICE;
                                                                                                                        dm.w C06 = C0(bVar6);
                                                                                                                        dm.y yVar26 = this.B0;
                                                                                                                        if (yVar26 != null) {
                                                                                                                            am.e eVar2 = H0().f38755d0;
                                                                                                                            Intrinsics.c(eVar2);
                                                                                                                            List<e.d> list = eVar2.f1237e;
                                                                                                                            an.s1 s1Var = this.D0;
                                                                                                                            if (s1Var != null) {
                                                                                                                                t0 t0Var = new t0(C06, yVar26, list, s1Var, true);
                                                                                                                                eVar.D(new u0(C06, t0Var, bVar6));
                                                                                                                                eVar.D(t0Var);
                                                                                                                            } else {
                                                                                                                                Intrinsics.k("region");
                                                                                                                                throw null;
                                                                                                                            }
                                                                                                                        } else {
                                                                                                                            Intrinsics.k("searchFilterViewModel");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                    }
                                                                                                                    lj ljVar4 = this.E0;
                                                                                                                    if (ljVar4 != null) {
                                                                                                                        ljVar4.J.setAdapter(eVar);
                                                                                                                        lj ljVar5 = this.E0;
                                                                                                                        if (ljVar5 != null) {
                                                                                                                            RecyclerView sections = ljVar5.J;
                                                                                                                            Intrinsics.checkNotNullExpressionValue(sections, "sections");
                                                                                                                            Intrinsics.checkNotNullExpressionValue(v0.x.a(sections, new qo.b(sections, this)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
                                                                                                                            lj ljVar6 = this.E0;
                                                                                                                            if (ljVar6 != null) {
                                                                                                                                dialog.setContentView(ljVar6.f15082e);
                                                                                                                                hj.j jVar = this.f28626z0;
                                                                                                                                if (jVar != null) {
                                                                                                                                    Intrinsics.checkNotNullParameter(this, "fragment");
                                                                                                                                    hj.j.j(jVar, "/app/search/filter", a.class.getName(), null, null, null, null, "l3", null, 188);
                                                                                                                                    return;
                                                                                                                                } else {
                                                                                                                                    Intrinsics.k("firebaseAnalyticsManager");
                                                                                                                                    throw null;
                                                                                                                                }
                                                                                                                            }
                                                                                                                            Intrinsics.k("binding");
                                                                                                                            throw null;
                                                                                                                        }
                                                                                                                        Intrinsics.k("binding");
                                                                                                                        throw null;
                                                                                                                    }
                                                                                                                    Intrinsics.k("binding");
                                                                                                                    throw null;
                                                                                                                }
                                                                                                                Intrinsics.k("searchFilterViewModel");
                                                                                                                throw null;
                                                                                                            }
                                                                                                            Intrinsics.k("featureFlagsConfiguration");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        Intrinsics.k("searchFilterViewModel");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    Intrinsics.k("binding");
                                                                                                    throw null;
                                                                                                }
                                                                                                Intrinsics.k("binding");
                                                                                                throw null;
                                                                                            }
                                                                                            Intrinsics.k("searchFilterViewModel");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("searchFilterViewModel");
                                                                                        throw null;
                                                                                    }
                                                                                    Intrinsics.k("searchFilterViewModel");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("searchFilterViewModel");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("searchFilterViewModel");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("searchFilterViewModel");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("searchFilterViewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("searchFilterViewModel");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("searchFilterViewModel");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("searchFilterViewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("searchFilterViewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("searchFilterViewModel");
                                                throw null;
                                            }
                                            Intrinsics.k("searchFilterViewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("searchFilterViewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("searchFilterViewModel");
                                    throw null;
                                }
                                Intrinsics.k("searchFilterViewModel");
                                throw null;
                            }
                            Intrinsics.k("searchFilterViewModel");
                            throw null;
                        }
                        Intrinsics.k("searchFilterViewModel");
                        throw null;
                    }
                    Intrinsics.k("searchFilterViewModel");
                    throw null;
                }
                Intrinsics.k("searchFilterViewModel");
                throw null;
            }
            Intrinsics.k("searchFilterViewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
