package zo;

import an.i1;
import android.app.Dialog;
import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.constraintlayout.widget.ConstraintLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.p0;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import gk.a0;
import gk.b0;
import gk.y;
import hr.f0;
import hr.h0;
import hr.s0;
import ij.mg;
import ij.tk;
import java.util.List;
import jj.ie0;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import ms.z;
import org.jetbrains.annotations.NotNull;
import pm.l0;
import pm.w;
import pm.x;

/* compiled from: StoreListFilterBottomSheetDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends com.google.android.material.bottomsheet.c implements ie0 {

    @NotNull
    public static final C0552a E0;
    public static final /* synthetic */ ts.h<Object>[] F0;
    public l0 A0;

    @NotNull
    public final an.i B0 = an.j.a(this);

    @NotNull
    public final gp.e<gp.h> C0 = new gp.e<>();

    @NotNull
    public final xq.a D0 = new xq.a();

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f39177v0;

    /* renamed from: w0, reason: collision with root package name */
    public i1 f39178w0;

    /* renamed from: x0, reason: collision with root package name */
    public an.r f39179x0;

    /* renamed from: y0, reason: collision with root package name */
    public hj.j f39180y0;

    /* renamed from: z0, reason: collision with root package name */
    public pm.s f39181z0;

    /* compiled from: StoreListFilterBottomSheetDialog.kt */
    /* renamed from: zo.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0552a {
    }

    /* compiled from: StoreListFilterBottomSheetDialog.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f39182a;

        /* renamed from: b, reason: collision with root package name */
        public static final /* synthetic */ int[] f39183b;

        static {
            int[] iArr = new int[b0.values().length];
            try {
                iArr[b0.NORMAL.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[b0.LARGE_STORE.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[b0.FLAGSHIP_STORE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            f39182a = iArr;
            int[] iArr2 = new int[pm.r.values().length];
            try {
                iArr2[pm.r.STORE_TYPE.ordinal()] = 1;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[pm.r.STORE_SIZE.ordinal()] = 2;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr2[pm.r.PARKING_LOT.ordinal()] = 3;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr2[pm.r.PREFECTURE.ordinal()] = 4;
            } catch (NoSuchFieldError unused7) {
            }
            f39183b = iArr2;
        }
    }

    static {
        ms.l lVar = new ms.l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogStoreListFilterBinding;");
        z.f23717a.getClass();
        F0 = new ts.h[]{lVar};
        E0 = new C0552a();
    }

    /* JADX WARN: Code restructure failed: missing block: B:50:0x0095, code lost:
    
        if (r0 != null) goto L54;
     */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static final void A0(a aVar, pm.r rVar, mg mgVar) {
        int i10;
        Integer num;
        aVar.getClass();
        int i11 = b.f39183b[rVar.ordinal()];
        String str = null;
        String str2 = "";
        if (i11 != 1) {
            if (i11 != 2) {
                if (i11 != 3) {
                    if (i11 == 4) {
                        pm.s sVar = aVar.f39181z0;
                        if (sVar != null) {
                            y yVar = sVar.f27720w.f15070b;
                            if (yVar != null && ((num = yVar.f14873c) == null || (str = aVar.y(num.intValue())) == null)) {
                                str = yVar.f14872b;
                            }
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    } else {
                        throw new NoWhenBranchMatchedException();
                    }
                } else {
                    pm.s sVar2 = aVar.f39181z0;
                    if (sVar2 != null) {
                        str = zr.z.z(sVar2.f27719v, ",", null, null, new m(aVar), 30);
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
            } else {
                pm.s sVar3 = aVar.f39181z0;
                if (sVar3 != null) {
                    b0 b0Var = sVar3.f27721x.f15070b;
                    if (b0Var == null) {
                        i10 = -1;
                    } else {
                        i10 = b.f39182a[b0Var.ordinal()];
                    }
                    if (i10 != 1) {
                        if (i10 == 2 || i10 == 3) {
                            pm.s sVar4 = aVar.f39181z0;
                            if (sVar4 != null) {
                                b0 b0Var2 = sVar4.f27721x.f15070b;
                                if (b0Var2 != null) {
                                    Integer label = b0Var2.getLabel();
                                    if (label != null) {
                                        str = aVar.y(label.intValue());
                                    }
                                }
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        }
                        str = "";
                    } else {
                        str = aVar.y(R.string.text_filter_not_spefified);
                    }
                } else {
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }
        } else {
            pm.s sVar5 = aVar.f39181z0;
            if (sVar5 != null) {
                str = zr.z.z(sVar5.u, ",", null, null, new l(aVar), 30);
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }
        pm.o oVar = mgVar.I;
        if (oVar != null) {
            if (str != null) {
                str2 = str;
            }
            h1.o<String> oVar2 = oVar.f27698r;
            lj.g.d(oVar2, str2);
            h1.n nVar = oVar.f27699s;
            Intrinsics.checkNotNullParameter(oVar2, "<this>");
            lj.g.c(nVar, o0.f(oVar2.f15070b));
        }
    }

    public final pm.o B0(pm.r type) {
        p0 b9;
        r0.b bVar = this.f39177v0;
        if (bVar != null) {
            String name = type.name();
            if (name == null) {
                b9 = new r0(this, bVar).a(pm.o.class);
            } else {
                b9 = new r0(this, bVar).b(pm.o.class, name);
            }
            pm.o viewModel = (pm.o) b9;
            viewModel.getClass();
            Intrinsics.checkNotNullParameter(type, "<set-?>");
            viewModel.u = type;
            lj.g.d(viewModel.f27697q, y(type.getTitle()));
            pm.s sVar = this.f39181z0;
            if (sVar != null) {
                Intrinsics.checkNotNullParameter(type, "type");
                Intrinsics.checkNotNullParameter(viewModel, "viewModel");
                sVar.K.put(type, viewModel);
                or.a.a(or.c.h(viewModel.f27692d, null, null, new pm.t(sVar, type), 3), sVar.f29715i);
                return viewModel;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    public final q C0(pm.r rVar) {
        gp.e<gp.h> eVar = this.C0;
        int m4 = eVar.m();
        if (m4 >= 0) {
            int i10 = 0;
            while (true) {
                gp.i I = eVar.I(i10);
                Intrinsics.checkNotNullExpressionValue(I, "getItem(...)");
                if (I instanceof q) {
                    q qVar = (q) I;
                    if (qVar.f39203i == rVar) {
                        return qVar;
                    }
                }
                if (i10 == m4) {
                    break;
                }
                i10++;
            }
        }
        throw new IllegalArgumentException("Not found " + rVar);
    }

    public final tk D0() {
        return (tk) this.B0.a(this, F0[0]);
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f39177v0;
        if (bVar != null) {
            this.f39181z0 = (pm.s) new r0(this, bVar).a(pm.s.class);
            r0.b bVar2 = this.f39177v0;
            if (bVar2 != null) {
                androidx.fragment.app.v f02 = f0();
                this.A0 = (l0) a2.p.e(f02, "requireActivity(...)", f02, bVar2, l0.class);
                return;
            } else {
                Intrinsics.k("viewModelFactory");
                throw null;
            }
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        this.D0.d();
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

    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        List<gk.z> list;
        List<a0> list2;
        y yVar;
        b0 b0Var;
        String str;
        String str2;
        String str3;
        boolean z10;
        hr.l a10;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = tk.M;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        tk tkVar = (tk) h1.v.Y(from, R.layout.dialog_store_list_filter, null, false, null);
        Intrinsics.checkNotNullExpressionValue(tkVar, "inflate(...)");
        this.B0.b(this, F0[0], tkVar);
        tk D0 = D0();
        pm.s sVar = this.f39181z0;
        if (sVar != null) {
            D0.n0(sVar);
            an.r rVar = this.f39179x0;
            if (rVar != null) {
                cr.k a11 = rVar.a();
                xq.a aVar = this.D0;
                or.a.a(a11, aVar);
                pm.s sVar2 = this.f39181z0;
                if (sVar2 != null) {
                    l0 l0Var = this.A0;
                    if (l0Var != null) {
                        pm.q qVar = l0Var.f27660l0;
                        if (qVar != null) {
                            list = qVar.f27710e;
                        } else {
                            list = null;
                        }
                        if (list == null) {
                            list = zr.b0.f39229a;
                        }
                        sVar2.u.addAll(list);
                        l0 l0Var2 = this.A0;
                        if (l0Var2 != null) {
                            pm.q qVar2 = l0Var2.f27660l0;
                            if (qVar2 != null) {
                                list2 = qVar2.f27711f;
                            } else {
                                list2 = null;
                            }
                            if (list2 == null) {
                                list2 = zr.b0.f39229a;
                            }
                            sVar2.f27719v.addAll(list2);
                            l0 l0Var3 = this.A0;
                            if (l0Var3 != null) {
                                pm.q qVar3 = l0Var3.f27660l0;
                                if (qVar3 == null || (yVar = qVar3.f27708c) == null) {
                                    yVar = y.f14869d;
                                }
                                sVar2.f27720w.s(yVar);
                                l0 l0Var4 = this.A0;
                                if (l0Var4 != null) {
                                    pm.q qVar4 = l0Var4.f27660l0;
                                    if (qVar4 == null || (b0Var = qVar4.f27709d) == null) {
                                        b0Var = b0.NORMAL;
                                    }
                                    sVar2.f27721x.s(b0Var);
                                    l0 l0Var5 = this.A0;
                                    if (l0Var5 != null) {
                                        pm.q qVar5 = l0Var5.f27660l0;
                                        if (qVar5 != null) {
                                            str = qVar5.f27707b;
                                        } else {
                                            str = null;
                                        }
                                        sVar2.J.s(str);
                                        l0 l0Var6 = this.A0;
                                        if (l0Var6 != null) {
                                            pm.q qVar6 = l0Var6.f27660l0;
                                            if (qVar6 != null) {
                                                str2 = qVar6.f27707b;
                                            } else {
                                                str2 = null;
                                            }
                                            if (str2 == null) {
                                                str2 = "";
                                            }
                                            Intrinsics.checkNotNullParameter(str2, "<set-?>");
                                            sVar2.M = str2;
                                            Bundle bundle = this.f3302i;
                                            if (bundle != null) {
                                                str3 = bundle.getString("skuCode");
                                            } else {
                                                str3 = null;
                                            }
                                            if (str3 != null) {
                                                Intrinsics.checkNotNullParameter(str3, "<set-?>");
                                                sVar2.N = str3;
                                                h1.n nVar = sVar2.f27722y;
                                                Bundle bundle2 = this.f3302i;
                                                if (bundle2 != null) {
                                                    z10 = bundle2.getBoolean("storeWithNoSkuCode");
                                                } else {
                                                    z10 = false;
                                                }
                                                nVar.s(z10);
                                                l0 l0Var7 = this.A0;
                                                if (l0Var7 != null) {
                                                    String z11 = l0Var7.z();
                                                    Intrinsics.checkNotNullParameter(z11, "<set-?>");
                                                    sVar2.O = z11;
                                                    sVar2.y();
                                                    pm.s sVar3 = this.f39181z0;
                                                    if (sVar3 != null) {
                                                        com.uniqlo.ja.catalogue.screen.storelist.a aVar2 = sVar3.f27714p;
                                                        wq.j<qm.d> I3 = aVar2.I3();
                                                        wq.o oVar = sVar3.f27717s;
                                                        s0 x10 = I3.x(oVar);
                                                        wq.o oVar2 = sVar3.f27716r;
                                                        h0 r10 = x10.r(oVar2);
                                                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                        cr.k h = or.c.h(r10, pm.u.f27729a, null, new pm.v(sVar3), 2);
                                                        xq.a aVar3 = sVar3.f29715i;
                                                        or.a.a(h, aVar3);
                                                        h0 r11 = aVar2.f5().x(oVar).r(oVar2);
                                                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                        or.a.a(or.c.h(r11, w.f27733a, null, new x(sVar3), 2), aVar3);
                                                        h0 r12 = aVar2.l2().r(oVar2);
                                                        Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                                        or.a.a(or.c.h(r12, null, null, new pm.y(sVar3), 3), aVar3);
                                                        pm.s sVar4 = this.f39181z0;
                                                        if (sVar4 != null) {
                                                            h0 r13 = sVar4.C.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                            or.a.a(or.c.h(r13, null, null, new c(this), 3), aVar);
                                                            pm.s sVar5 = this.f39181z0;
                                                            if (sVar5 != null) {
                                                                h0 r14 = sVar5.D.r(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                                or.a.a(or.c.h(r14, null, null, new d(this), 3), aVar);
                                                                pm.s sVar6 = this.f39181z0;
                                                                if (sVar6 != null) {
                                                                    an.r rVar2 = this.f39179x0;
                                                                    if (rVar2 != null) {
                                                                        a10 = an.p.a(sVar6.B, rVar2, an.s.f1595a);
                                                                        or.a.a(or.c.h(ag.x.e(a10, "observeOn(...)"), null, null, new e(this), 3), aVar);
                                                                        pm.s sVar7 = this.f39181z0;
                                                                        if (sVar7 != null) {
                                                                            or.a.a(or.c.h(sVar7.A, null, null, new f(this), 3), aVar);
                                                                            pm.s sVar8 = this.f39181z0;
                                                                            if (sVar8 != null) {
                                                                                xq.b v4 = sVar8.s().r(vq.b.a()).v(new g(this), ar.a.f6230e, ar.a.f6228c);
                                                                                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                                                                or.a.a(v4, aVar);
                                                                                pm.s sVar9 = this.f39181z0;
                                                                                if (sVar9 != null) {
                                                                                    h0 r15 = sVar9.f27723z.r(vq.b.a());
                                                                                    Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                                                    or.a.a(or.c.h(r15, null, null, new h(this), 3), aVar);
                                                                                    pm.s sVar10 = this.f39181z0;
                                                                                    if (sVar10 != null) {
                                                                                        pm.r rVar3 = pm.r.PREFECTURE;
                                                                                        n nVar2 = new n(rVar3);
                                                                                        tr.b<pm.r> bVar = sVar10.f27723z;
                                                                                        bVar.getClass();
                                                                                        hr.s source2 = new hr.s(bVar, nVar2);
                                                                                        Intrinsics.checkNotNullExpressionValue(source2, "filter(...)");
                                                                                        tr.a<List<y>> source1 = sVar10.f27718t;
                                                                                        Intrinsics.checkNotNullParameter(source1, "source1");
                                                                                        Intrinsics.checkNotNullParameter(source2, "source2");
                                                                                        wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
                                                                                        Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
                                                                                        yq.j jVar = o.f39198a;
                                                                                        f10.getClass();
                                                                                        f0 f0Var = new f0(f10, jVar);
                                                                                        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
                                                                                        or.a.a(or.c.h(a0.a.h(f0Var, "observeOn(...)"), i.f39192a, null, new j(this), 2), aVar);
                                                                                        pm.s sVar11 = this.f39181z0;
                                                                                        if (sVar11 != null) {
                                                                                            sVar11.f27714p.l5();
                                                                                            pm.s sVar12 = this.f39181z0;
                                                                                            if (sVar12 != null) {
                                                                                                sVar12.x();
                                                                                                tk D02 = D0();
                                                                                                g0();
                                                                                                D02.E.setLayoutManager(new LinearLayoutManager(1));
                                                                                                gp.i[] iVarArr = new gp.i[5];
                                                                                                pm.s sVar13 = this.f39181z0;
                                                                                                if (sVar13 != null) {
                                                                                                    iVarArr[0] = new t(sVar13);
                                                                                                    pm.o B0 = B0(pm.r.STORE_TYPE);
                                                                                                    pm.s sVar14 = this.f39181z0;
                                                                                                    if (sVar14 != null) {
                                                                                                        iVarArr[1] = new q(B0, sVar14);
                                                                                                        pm.o B02 = B0(pm.r.STORE_SIZE);
                                                                                                        pm.s sVar15 = this.f39181z0;
                                                                                                        if (sVar15 != null) {
                                                                                                            iVarArr[2] = new q(B02, sVar15);
                                                                                                            pm.o B03 = B0(pm.r.PARKING_LOT);
                                                                                                            pm.s sVar16 = this.f39181z0;
                                                                                                            if (sVar16 != null) {
                                                                                                                iVarArr[3] = new q(B03, sVar16);
                                                                                                                pm.o B04 = B0(rVar3);
                                                                                                                pm.s sVar17 = this.f39181z0;
                                                                                                                if (sVar17 != null) {
                                                                                                                    iVarArr[4] = new q(B04, sVar17);
                                                                                                                    List e10 = zr.p.e(iVarArr);
                                                                                                                    gp.e<gp.h> eVar = this.C0;
                                                                                                                    eVar.E(e10);
                                                                                                                    D0().E.setAdapter(eVar);
                                                                                                                    ConstraintLayout storeListFilter = D0().K;
                                                                                                                    Intrinsics.checkNotNullExpressionValue(storeListFilter, "storeListFilter");
                                                                                                                    Intrinsics.checkNotNullExpressionValue(v0.x.a(storeListFilter, new k(storeListFilter, this)), "View.doOnPreDraw(\n    cr…dd(this) { action(this) }");
                                                                                                                    dialog.setContentView(D0().f15082e);
                                                                                                                    return;
                                                                                                                }
                                                                                                                Intrinsics.k("viewModel");
                                                                                                                throw null;
                                                                                                            }
                                                                                                            Intrinsics.k("viewModel");
                                                                                                            throw null;
                                                                                                        }
                                                                                                        Intrinsics.k("viewModel");
                                                                                                        throw null;
                                                                                                    }
                                                                                                    Intrinsics.k("viewModel");
                                                                                                    throw null;
                                                                                                }
                                                                                                Intrinsics.k("viewModel");
                                                                                                throw null;
                                                                                            }
                                                                                            Intrinsics.k("viewModel");
                                                                                            throw null;
                                                                                        }
                                                                                        Intrinsics.k("viewModel");
                                                                                        throw null;
                                                                                    }
                                                                                    Intrinsics.k("viewModel");
                                                                                    throw null;
                                                                                }
                                                                                Intrinsics.k("viewModel");
                                                                                throw null;
                                                                            }
                                                                            Intrinsics.k("viewModel");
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
                                                        Intrinsics.k("viewModel");
                                                        throw null;
                                                    }
                                                    Intrinsics.k("viewModel");
                                                    throw null;
                                                }
                                                Intrinsics.k("storeListViewModel");
                                                throw null;
                                            }
                                            throw new IllegalStateException("Required value was null.".toString());
                                        }
                                        Intrinsics.k("storeListViewModel");
                                        throw null;
                                    }
                                    Intrinsics.k("storeListViewModel");
                                    throw null;
                                }
                                Intrinsics.k("storeListViewModel");
                                throw null;
                            }
                            Intrinsics.k("storeListViewModel");
                            throw null;
                        }
                        Intrinsics.k("storeListViewModel");
                        throw null;
                    }
                    Intrinsics.k("storeListViewModel");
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
}
