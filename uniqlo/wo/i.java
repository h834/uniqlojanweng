package wo;

import a2.p;
import an.r;
import an.s;
import android.app.Dialog;
import android.content.Context;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import h1.o;
import hr.h0;
import ij.lk;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import jj.ie0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import pm.j;
import pm.k;
import pm.l;
import pm.l0;
import v0.x;
import xl.d0;
import xl.s0;
import xl.w0;
import zr.b0;
import zr.k0;
import zr.q;
import zr.z;

/* compiled from: ChangeSkuBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class i extends com.google.android.material.bottomsheet.c implements ie0 {
    public static final /* synthetic */ int D0 = 0;
    public lk A0;

    @NotNull
    public final xq.a B0 = new xq.a();

    @NotNull
    public final gp.e<gp.h> C0 = new gp.e<>();

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f34859v0;

    /* renamed from: w0, reason: collision with root package name */
    public r f34860w0;

    /* renamed from: x0, reason: collision with root package name */
    public sm.d f34861x0;

    /* renamed from: y0, reason: collision with root package name */
    public l0 f34862y0;

    /* renamed from: z0, reason: collision with root package name */
    public l f34863z0;

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f34859v0;
        if (bVar != null) {
            v f02 = f0();
            this.f34861x0 = (sm.d) p.e(f02, "requireActivity(...)", f02, bVar, sm.d.class);
            r0.b bVar2 = this.f34859v0;
            if (bVar2 != null) {
                v f03 = f0();
                this.f34862y0 = (l0) p.e(f03, "requireActivity(...)", f03, bVar2, l0.class);
                r0.b bVar3 = this.f34859v0;
                if (bVar3 != null) {
                    this.f34863z0 = (l) new r0(this, bVar3).a(l.class);
                    return;
                } else {
                    Intrinsics.k("viewModelFactory");
                    throw null;
                }
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        this.B0.d();
        super.O();
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void X() {
        com.google.android.material.bottomsheet.b bVar;
        FrameLayout frameLayout;
        super.X();
        Dialog dialog = this.f3505q0;
        if (dialog instanceof com.google.android.material.bottomsheet.b) {
            bVar = (com.google.android.material.bottomsheet.b) dialog;
        } else {
            bVar = null;
        }
        if (bVar != null && (frameLayout = (FrameLayout) bVar.findViewById(R.id.design_bottom_sheet)) != null) {
            BottomSheetBehavior D = BottomSheetBehavior.D(frameLayout);
            Intrinsics.checkNotNullExpressionValue(D, "from(...)");
            D.K(3);
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r6v28, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r6v29, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r6v4 */
    /* JADX WARN: Type inference failed for: r6v5 */
    /* JADX WARN: Type inference failed for: r6v6, types: [java.util.List<xl.s0>, java.lang.Object] */
    /* JADX WARN: Type inference failed for: r7v23, types: [zr.b0] */
    /* JADX WARN: Type inference failed for: r7v24, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r7v6 */
    /* JADX WARN: Type inference failed for: r7v7 */
    /* JADX WARN: Type inference failed for: r7v8, types: [java.util.List<xl.w0>, java.lang.Object] */
    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        Map<String, d0> map;
        ?? r72;
        ?? r62;
        hr.l a10;
        Object obj;
        Object obj2;
        Object obj3;
        String str;
        s0 s0Var;
        String str2;
        w0 w0Var;
        String str3;
        d0 d0Var;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(g0());
        int i11 = lk.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        lk lkVar = (lk) h1.v.Y(from, R.layout.dialog_store_change_sku, null, false, null);
        Intrinsics.checkNotNullExpressionValue(lkVar, "inflate(...)");
        this.A0 = lkVar;
        if (lkVar != null) {
            l lVar = this.f34863z0;
            if (lVar != null) {
                lkVar.n0(lVar);
                l lVar2 = this.f34863z0;
                if (lVar2 != null) {
                    sm.d dVar = this.f34861x0;
                    if (dVar != null) {
                        tm.a product = dVar.B;
                        if (product != null) {
                            Intrinsics.checkNotNullParameter(product, "product");
                            lVar2.f27650v = product;
                            k kVar = new k(lVar2);
                            o<d0> oVar = lVar2.f27644i;
                            oVar.h(new pm.h(oVar, kVar));
                            o<w0> oVar2 = lVar2.f27645p;
                            oVar2.h(new pm.i(oVar2, kVar));
                            o<s0> oVar3 = lVar2.f27646q;
                            oVar3.h(new j(oVar3, kVar));
                            List<d0> list = product.f31777g;
                            if (list != null) {
                                List<d0> list2 = list;
                                int a11 = k0.a(q.i(list2));
                                if (a11 < 16) {
                                    a11 = 16;
                                }
                                map = new LinkedHashMap<>(a11);
                                for (d0 d0Var2 : list2) {
                                    String str4 = product.f31773c.get(d0Var2.f35845b);
                                    if (str4 == null) {
                                        str4 = "";
                                    }
                                    map.put(str4, d0Var2);
                                }
                            } else {
                                map = null;
                            }
                            if (map == null) {
                                map = zr.l0.d();
                            }
                            Intrinsics.checkNotNullParameter(map, "<set-?>");
                            lVar2.f27641d = map;
                            List<w0> list3 = product.h;
                            if (list3 != null) {
                                r72 = new ArrayList();
                                for (Object obj4 : list3) {
                                    if (Intrinsics.a(((w0) obj4).f36163d, Boolean.FALSE)) {
                                        r72.add(obj4);
                                    }
                                }
                            } else {
                                r72 = 0;
                            }
                            if (r72 == 0) {
                                r72 = b0.f39229a;
                            }
                            Intrinsics.checkNotNullParameter(r72, "<set-?>");
                            lVar2.f27642e = r72;
                            List<s0> list4 = product.f31778i;
                            if (list4 != null) {
                                r62 = new ArrayList();
                                for (Object obj5 : list4) {
                                    if (Intrinsics.a(((s0) obj5).f36074d, Boolean.FALSE)) {
                                        r62.add(obj5);
                                    }
                                }
                            } else {
                                r62 = 0;
                            }
                            if (r62 == 0) {
                                r62 = b0.f39229a;
                            }
                            Intrinsics.checkNotNullParameter(r62, "<set-?>");
                            lVar2.f27643f = r62;
                            r rVar = this.f34860w0;
                            if (rVar != null) {
                                cr.k a12 = rVar.a();
                                xq.a aVar = this.B0;
                                or.a.a(a12, aVar);
                                lk lkVar2 = this.A0;
                                if (lkVar2 != null) {
                                    g0();
                                    lkVar2.E.setLayoutManager(new LinearLayoutManager(1));
                                    ArrayList arrayList = new ArrayList();
                                    h hVar = new h(arrayList, this);
                                    l lVar3 = this.f34863z0;
                                    if (lVar3 != null) {
                                        Map<String, d0> map2 = lVar3.f27641d;
                                        if (map2 != null) {
                                            hVar.invoke(z.M(map2.values()), pm.a.COLOR);
                                            l lVar4 = this.f34863z0;
                                            if (lVar4 != null) {
                                                List<w0> list5 = lVar4.f27642e;
                                                if (list5 != null) {
                                                    hVar.invoke(list5, pm.a.SIZE);
                                                    l lVar5 = this.f34863z0;
                                                    if (lVar5 != null) {
                                                        List<s0> list6 = lVar5.f27643f;
                                                        if (list6 != null) {
                                                            hVar.invoke(list6, pm.a.LENGTH);
                                                            gp.e<gp.h> eVar = this.C0;
                                                            eVar.E(arrayList);
                                                            lk lkVar3 = this.A0;
                                                            if (lkVar3 != null) {
                                                                lkVar3.E.setAdapter(eVar);
                                                                lk lkVar4 = this.A0;
                                                                if (lkVar4 != null) {
                                                                    ConstraintLayout sectionsLayout = lkVar4.F;
                                                                    Intrinsics.checkNotNullExpressionValue(sectionsLayout, "sectionsLayout");
                                                                    Intrinsics.checkNotNullExpressionValue(x.a(sectionsLayout, new g(sectionsLayout, this)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
                                                                    l lVar6 = this.f34863z0;
                                                                    if (lVar6 != null) {
                                                                        h0 r10 = lVar6.f27647r.r(vq.b.a());
                                                                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                                        or.a.a(or.c.h(r10, null, null, new e(this), 3), aVar);
                                                                        l lVar7 = this.f34863z0;
                                                                        if (lVar7 != null) {
                                                                            h0 r11 = lVar7.f27648s.r(vq.b.a());
                                                                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                                            r rVar2 = this.f34860w0;
                                                                            if (rVar2 != null) {
                                                                                a10 = an.p.a(r11, rVar2, s.f1595a);
                                                                                or.a.a(or.c.h(a10, null, null, new f(this), 3), aVar);
                                                                                l lVar8 = this.f34863z0;
                                                                                if (lVar8 != null) {
                                                                                    sm.d dVar2 = this.f34861x0;
                                                                                    if (dVar2 != null) {
                                                                                        tm.b bVar = dVar2.C.f15070b;
                                                                                        Map<String, d0> map3 = lVar8.f27641d;
                                                                                        if (map3 != null) {
                                                                                            Iterator it = map3.values().iterator();
                                                                                            while (true) {
                                                                                                if (it.hasNext()) {
                                                                                                    obj = it.next();
                                                                                                    String str5 = ((d0) obj).f35844a;
                                                                                                    if (bVar != null && (d0Var = bVar.f31780b) != null) {
                                                                                                        str3 = d0Var.f35844a;
                                                                                                    } else {
                                                                                                        str3 = null;
                                                                                                    }
                                                                                                    if (Intrinsics.a(str5, str3)) {
                                                                                                        break;
                                                                                                    }
                                                                                                } else {
                                                                                                    obj = null;
                                                                                                    break;
                                                                                                }
                                                                                            }
                                                                                            lVar8.f27644i.s(obj);
                                                                                            List<w0> list7 = lVar8.f27642e;
                                                                                            if (list7 != null) {
                                                                                                Iterator it2 = list7.iterator();
                                                                                                while (true) {
                                                                                                    if (it2.hasNext()) {
                                                                                                        obj2 = it2.next();
                                                                                                        String str6 = ((w0) obj2).f36160a;
                                                                                                        if (bVar != null && (w0Var = bVar.f31785g) != null) {
                                                                                                            str2 = w0Var.f36160a;
                                                                                                        } else {
                                                                                                            str2 = null;
                                                                                                        }
                                                                                                        if (Intrinsics.a(str6, str2)) {
                                                                                                            break;
                                                                                                        }
                                                                                                    } else {
                                                                                                        obj2 = null;
                                                                                                        break;
                                                                                                    }
                                                                                                }
                                                                                                lVar8.f27645p.s(obj2);
                                                                                                List<s0> list8 = lVar8.f27643f;
                                                                                                if (list8 != null) {
                                                                                                    Iterator it3 = list8.iterator();
                                                                                                    while (true) {
                                                                                                        if (it3.hasNext()) {
                                                                                                            obj3 = it3.next();
                                                                                                            String str7 = ((s0) obj3).f36071a;
                                                                                                            if (bVar != null && (s0Var = bVar.f31788k) != null) {
                                                                                                                str = s0Var.f36071a;
                                                                                                            } else {
                                                                                                                str = null;
                                                                                                            }
                                                                                                            if (Intrinsics.a(str7, str)) {
                                                                                                                break;
                                                                                                            }
                                                                                                        } else {
                                                                                                            obj3 = null;
                                                                                                            break;
                                                                                                        }
                                                                                                    }
                                                                                                    lVar8.f27646q.s(obj3);
                                                                                                    lk lkVar5 = this.A0;
                                                                                                    if (lkVar5 != null) {
                                                                                                        dialog.setContentView(lkVar5.f15082e);
                                                                                                        return;
                                                                                                    } else {
                                                                                                        Intrinsics.k("binding");
                                                                                                        throw null;
                                                                                                    }
                                                                                                }
                                                                                                Intrinsics.k("lengths");
                                                                                                throw null;
                                                                                            }
                                                                                            Intrinsics.k("sizes");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("colors");
                                                                                        throw null;
                                                                                    }
                                                                                    Intrinsics.k("storeListProductViewModel");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("viewModel");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("doubleClickPreventer");
                                                                            throw null;
                                                                        }
                                                                        Intrinsics.k("viewModel");
                                                                        throw null;
                                                                    }
                                                                    Intrinsics.k("viewModel");
                                                                    throw null;
                                                                }
                                                                Intrinsics.k("binding");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("binding");
                                                            throw null;
                                                        }
                                                        Intrinsics.k("lengths");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("viewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("sizes");
                                                throw null;
                                            }
                                            Intrinsics.k("viewModel");
                                            throw null;
                                        }
                                        Intrinsics.k("colors");
                                        throw null;
                                    }
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                                Intrinsics.k("binding");
                                throw null;
                            }
                            Intrinsics.k("doubleClickPreventer");
                            throw null;
                        }
                        Intrinsics.k("storeProduct");
                        throw null;
                    }
                    Intrinsics.k("storeListProductViewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
