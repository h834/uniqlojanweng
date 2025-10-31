package lo;

import a2.p;
import am.i;
import an.a0;
import an.m;
import android.app.Activity;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.net.Uri;
import android.os.Bundle;
import android.util.DisplayMetrics;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.GridLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.sg.catalogue.R;
import ek.c0;
import ek.g1;
import ek.h1;
import ek.j0;
import ek.k1;
import ek.n0;
import ek.o;
import ek.o0;
import ek.q1;
import ek.r1;
import ek.t;
import ek.x;
import hr.h0;
import ij.so;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ln.f;
import mo.f0;
import mo.g;
import mo.h;
import mo.k;
import mo.k0;
import mo.l;
import mo.q;
import ms.j;
import okhttp3.OkHttpClient;
import org.jetbrains.annotations.NotNull;
import sn.n;
import w7.v;
import xl.b0;
import zl.i0;
import zl.m1;
import zr.z;

/* compiled from: PLPBottomSheet.kt */
@Metadata
/* loaded from: classes2.dex */
public final class b extends com.google.android.material.bottomsheet.c implements ie0 {
    public static int I0;
    public k7.b A0;
    public so B0;
    public m1 C0;

    @NotNull
    public final xq.a D0 = new xq.a();
    public int E0;
    public int F0;
    public ek.f G0;
    public List<xl.e> H0;

    /* renamed from: v0, reason: collision with root package name */
    public OkHttpClient f22703v0;

    /* renamed from: w0, reason: collision with root package name */
    public r0.b f22704w0;

    /* renamed from: x0, reason: collision with root package name */
    public a0 f22705x0;

    /* renamed from: y0, reason: collision with root package name */
    public i0 f22706y0;

    /* renamed from: z0, reason: collision with root package name */
    public fn.a f22707z0;

    /* compiled from: PLPBottomSheet.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: PLPBottomSheet.kt */
    /* renamed from: lo.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public /* synthetic */ class C0301b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f22708a;

        static {
            int[] iArr = new int[CmsContentVariantType.values().length];
            try {
                iArr[CmsContentVariantType.CAROUSEL_GRID.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[CmsContentVariantType.CLASS_CATEGORY_ITEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            try {
                iArr[CmsContentVariantType.HORIZONTAL_LARGE.ordinal()] = 3;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr[CmsContentVariantType.HORIZONTAL_SMALL.ordinal()] = 4;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr[CmsContentVariantType.HORIZONTAL_EXTRA_SMALL.ordinal()] = 5;
            } catch (NoSuchFieldError unused5) {
            }
            try {
                iArr[CmsContentVariantType.LINE_UP.ordinal()] = 6;
            } catch (NoSuchFieldError unused6) {
            }
            f22708a = iArr;
        }
    }

    /* compiled from: PLPBottomSheet.kt */
    /* loaded from: classes2.dex */
    public static final class c extends j implements Function1<b0, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(b0 b0Var) {
            String str;
            String str2;
            String str3;
            String str4;
            am.d dVar;
            String str5;
            i iVar;
            String str6;
            b0 b0Var2 = b0Var;
            Intrinsics.c(b0Var2);
            int i10 = b.I0;
            b bVar = b.this;
            bVar.getClass();
            List<i> list = b0Var2.f35829r;
            if (list == null || (iVar = (i) z.v(list)) == null || (str6 = iVar.f1269a) == null) {
                str = "";
            } else {
                str = str6;
            }
            List<am.d> list2 = b0Var2.f35830s;
            if (list2 == null || (dVar = (am.d) z.v(list2)) == null || (str5 = dVar.f1231a) == null) {
                str2 = "";
            } else {
                str2 = str5;
            }
            if (b0Var2.f35821j != null && (str3 = b0Var2.f35822k) != null) {
                boolean a10 = Intrinsics.a(b0Var2.h, Boolean.TRUE);
                xq.a aVar = bVar.D0;
                if (a10) {
                    i0 i0Var = bVar.f22706y0;
                    if (i0Var != null) {
                        or.a.a(or.c.j(i0Var.G(b0Var2.f35821j, str3, null, null, b0Var2.f35823l), null, new lo.d(b0Var2, str3), 1), aVar);
                    } else {
                        Intrinsics.k("useCase");
                        throw null;
                    }
                } else {
                    i0 i0Var2 = bVar.f22706y0;
                    if (i0Var2 != null) {
                        String str7 = b0Var2.f35817e;
                        if (str7 == null) {
                            str4 = "";
                        } else {
                            str4 = str7;
                        }
                        String str8 = b0Var2.f35813a;
                        if (str8 == null) {
                            str8 = "";
                        }
                        or.a.a(or.c.j(i0Var2.F(str4, str8, b0Var2.f35821j, str3, str, str2, b0Var2.f35823l), null, new lo.e(b0Var2, str3), 1), aVar);
                    } else {
                        Intrinsics.k("useCase");
                        throw null;
                    }
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: PLPBottomSheet.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function1<b0, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(b0 b0Var) {
            b0 b0Var2 = b0Var;
            fn.a aVar = b.this.f22707z0;
            if (aVar != null) {
                String str = b0Var2.f35817e;
                if (str == null) {
                    str = "";
                }
                fn.a.z(aVar, str, null, null, null, null, null, null, b0Var2.f35824m, null, null, false, null, 16126);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: PLPBottomSheet.kt */
    /* loaded from: classes2.dex */
    public static final class e extends j implements Function1<t, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(t tVar) {
            t tVar2 = tVar;
            Intrinsics.c(tVar2);
            int i10 = b.I0;
            b bVar = b.this;
            bVar.getClass();
            if (tVar2 instanceof ek.c) {
                fn.a aVar = bVar.f22707z0;
                if (aVar != null) {
                    v f02 = bVar.f0();
                    Intrinsics.checkNotNullExpressionValue(f02, "requireActivity(...)");
                    a0 a0Var = bVar.f22705x0;
                    if (a0Var != null) {
                        k7.b bVar2 = bVar.A0;
                        if (bVar2 != null) {
                            ek.c cVar = (ek.c) tVar2;
                            m mVar = new m(new n(aVar, f02, a0Var, bVar2, cVar.f13028d));
                            Uri parse = Uri.parse(cVar.f13029e);
                            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                            mVar.a(parse);
                        } else {
                            Intrinsics.k("endpoint");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("featureFlagsConfiguration");
                        throw null;
                    }
                } else {
                    Intrinsics.k("navigator");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: PLPBottomSheet.kt */
    /* loaded from: classes2.dex */
    public static final class f extends BottomSheetBehavior.d {
        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void b(@NotNull View bottomSheet, float f10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }

        @Override // com.google.android.material.bottomsheet.BottomSheetBehavior.d
        public final void c(@NotNull View bottomSheet, int i10) {
            Intrinsics.checkNotNullParameter(bottomSheet, "bottomSheet");
        }
    }

    static {
        new a();
    }

    @NotNull
    public final hp.a A0(@NotNull Context context, o oVar, @NotNull m1 productListViewModel, @NotNull OkHttpClient videoOkHttpClient) {
        List<String> list;
        List<String> list2;
        int i10;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(videoOkHttpClient, "videoOkHttpClient");
        Intrinsics.checkNotNullParameter(productListViewModel, "productListViewModel");
        if (oVar instanceof ek.b) {
            return new mo.b((ek.b) oVar, true);
        }
        if (oVar instanceof x) {
            return new g((x) oVar, productListViewModel, true);
        }
        if (oVar instanceof ek.z) {
            return new f.e((ek.z) oVar);
        }
        if (oVar instanceof ek.b0) {
            return new h(oVar);
        }
        if (oVar instanceof j0) {
            CmsContentVariantType cmsContentVariantType = ((j0) oVar).f13110p;
            if (cmsContentVariantType == null) {
                i10 = -1;
            } else {
                i10 = C0301b.f22708a[cmsContentVariantType.ordinal()];
            }
            switch (i10) {
                case 1:
                    return new mo.o(oVar, videoOkHttpClient);
                case 2:
                    return new mo.i(oVar, videoOkHttpClient);
                case 3:
                    return new k(oVar, productListViewModel, videoOkHttpClient);
                case 4:
                    return new mo.m(oVar, videoOkHttpClient);
                case 5:
                    return new l(oVar, videoOkHttpClient);
                case 6:
                    return new mo.n(oVar, videoOkHttpClient);
                default:
                    return new mn.a();
            }
        }
        if (oVar instanceof c0) {
            return new mo.j(context, oVar, productListViewModel, videoOkHttpClient);
        }
        if (oVar instanceof o0) {
            return new q((o0) oVar, productListViewModel);
        }
        if (oVar instanceof g1) {
            g1 g1Var = (g1) oVar;
            v.a aVar = w7.v.Companion;
            String E = productListViewModel.E();
            aVar.getClass();
            f0 f0Var = new f0(context, productListViewModel, g1Var, v.a.a(E));
            h1 h1Var = g1Var.f13071c;
            if (h1Var != null) {
                list = h1Var.f13081a;
            } else {
                list = null;
            }
            i0 i0Var = productListViewModel.f38774p;
            i0Var.I(0, list);
            h1 h1Var2 = g1Var.f13071c;
            if (h1Var2 != null) {
                list2 = h1Var2.f13081a;
            } else {
                list2 = null;
            }
            or.a.a(or.c.h(a0.a.h(i0Var.D3(list2), "observeOn(...)"), null, null, new lo.c(f0Var, oVar), 3), this.D0);
            return f0Var;
        }
        if (oVar instanceof k1) {
            return new f.j((k1) oVar, null);
        }
        if (oVar instanceof q1) {
            return new mo.c((q1) oVar);
        }
        if (oVar instanceof r1) {
            return new k0(context, videoOkHttpClient, (r1) oVar, true);
        }
        return new mn.a();
    }

    @NotNull
    public final OkHttpClient B0() {
        OkHttpClient okHttpClient = this.f22703v0;
        if (okHttpClient != null) {
            return okHttpClient;
        }
        Intrinsics.k("videoOkHttpClient");
        throw null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f22704w0;
        if (bVar != null) {
            r0.b bVar2 = this.f22704w0;
            if (bVar2 != null) {
                Fragment h02 = h0();
                m1 m1Var = (m1) p.d(h02, "requireParentFragment(...)", h02, bVar2, m1.class);
                this.C0 = m1Var;
                if (m1Var != null) {
                    TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                    h0 r10 = m1Var.f38757e1.h(50L, timeUnit).r(vq.b.a());
                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                    cr.k h = or.c.h(r10, null, null, new c(), 3);
                    xq.a aVar = this.D0;
                    or.a.a(h, aVar);
                    m1 m1Var2 = this.C0;
                    if (m1Var2 != null) {
                        h0 r11 = m1Var2.f38759f1.h(50L, timeUnit).r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                        or.a.a(or.c.h(r11, null, null, new d(), 3), aVar);
                        long integer = x().getInteger(R.integer.delay_ripple);
                        m1 m1Var3 = this.C0;
                        if (m1Var3 != null) {
                            or.a.a(or.c.h(a0.a.g(m1Var3.f38753c0.y(400L, timeUnit).i(integer, timeUnit), "observeOn(...)"), null, null, new e(), 3), aVar);
                            return;
                        } else {
                            Intrinsics.k("productListViewModel");
                            throw null;
                        }
                    }
                    Intrinsics.k("productListViewModel");
                    throw null;
                }
                Intrinsics.k("productListViewModel");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = so.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        so soVar = (so) h1.v.Y(inflater, R.layout.fragment_sticky_bottom_sheet, viewGroup, false, null);
        this.B0 = soVar;
        Intrinsics.c(soVar);
        View view = soVar.f15082e;
        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
        return view;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.D0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void O() {
        super.O();
        this.B0 = null;
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void Y() {
        Object obj;
        int i10;
        View B;
        RecyclerView recyclerView;
        so soVar = this.B0;
        GridLayoutManager gridLayoutManager = null;
        if (soVar != null && (recyclerView = soVar.D) != null) {
            obj = recyclerView.getLayoutManager();
        } else {
            obj = null;
        }
        if (obj instanceof GridLayoutManager) {
            gridLayoutManager = (GridLayoutManager) obj;
        }
        if (gridLayoutManager != null) {
            int Z0 = gridLayoutManager.Z0();
            this.E0 = Z0;
            if (Z0 >= 0 && (B = gridLayoutManager.B(Z0)) != null) {
                i10 = B.getTop();
            } else {
                i10 = 0;
            }
            this.F0 = i10;
        }
        super.Y();
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r8v10 */
    /* JADX WARN: Type inference failed for: r8v11, types: [java.util.ArrayList] */
    /* JADX WARN: Type inference failed for: r8v6, types: [mn.a] */
    /* JADX WARN: Type inference failed for: r8v8, types: [kotlin.Unit] */
    /* JADX WARN: Type inference failed for: r8v9, types: [java.lang.Object] */
    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        RecyclerView recyclerView;
        RecyclerView recyclerView2;
        RecyclerView recyclerView3;
        o oVar;
        List<o> list;
        ?? aVar;
        boolean z10;
        List<o> list2;
        Intrinsics.checkNotNullParameter(view, "view");
        gp.e eVar = new gp.e();
        u();
        GridLayoutManager gridLayoutManager = new GridLayoutManager(1);
        so soVar = this.B0;
        Throwable th2 = null;
        if (soVar != null) {
            recyclerView = soVar.D;
        } else {
            recyclerView = null;
        }
        if (recyclerView != null) {
            recyclerView.setLayoutManager(gridLayoutManager);
        }
        so soVar2 = this.B0;
        if (soVar2 != null) {
            recyclerView2 = soVar2.D;
        } else {
            recyclerView2 = null;
        }
        if (recyclerView2 != null) {
            recyclerView2.setAdapter(eVar);
        }
        ek.f fVar = this.G0;
        if (fVar != null) {
            so soVar3 = this.B0;
            if (soVar3 != null) {
                soVar3.n0(fVar.f13055c);
            }
            ek.f fVar2 = this.G0;
            if (fVar2 != null && (list = fVar2.f13056d) != null) {
                List<o> list3 = list;
                ArrayList arrayList = new ArrayList(zr.q.i(list3));
                for (o oVar2 : list3) {
                    Context g0 = g0();
                    Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
                    OkHttpClient B0 = B0();
                    m1 m1Var = this.C0;
                    if (m1Var != null) {
                        eVar.D(A0(g0, oVar2, m1Var, B0));
                        if (oVar2 instanceof n0) {
                            List<o> list4 = ((n0) oVar2).f13139e;
                            if (list4 != null) {
                                List<o> list5 = list4;
                                aVar = new ArrayList(zr.q.i(list5));
                                for (o oVar3 : list5) {
                                    Context g02 = g0();
                                    Intrinsics.checkNotNullExpressionValue(g02, "requireContext(...)");
                                    OkHttpClient B02 = B0();
                                    m1 m1Var2 = this.C0;
                                    if (m1Var2 != null) {
                                        eVar.D(A0(g02, oVar3, m1Var2, B02));
                                        aVar.add(Unit.f21786a);
                                    } else {
                                        Intrinsics.k("productListViewModel");
                                        throw th2;
                                    }
                                }
                            } else {
                                aVar = th2;
                            }
                        } else if (oVar2 instanceof ek.a) {
                            ek.a aVar2 = (ek.a) oVar2;
                            String str = aVar2.f12991b;
                            if (str == null) {
                                str = "";
                            }
                            mo.a aVar3 = new mo.a(str);
                            Boolean bool = aVar2.f12992c;
                            if (bool != null) {
                                z10 = bool.booleanValue();
                            } else {
                                z10 = false;
                            }
                            gp.b bVar = new gp.b(aVar3, z10);
                            List<o> list6 = aVar2.f12993d;
                            if (list6 != null) {
                                List<o> list7 = list6;
                                ArrayList arrayList2 = new ArrayList(zr.q.i(list7));
                                for (o oVar4 : list7) {
                                    Context g03 = g0();
                                    Intrinsics.checkNotNullExpressionValue(g03, "requireContext(...)");
                                    OkHttpClient B03 = B0();
                                    m1 m1Var3 = this.C0;
                                    if (m1Var3 != null) {
                                        bVar.q(A0(g03, oVar4, m1Var3, B03));
                                        if ((oVar4 instanceof n0) && (list2 = ((n0) oVar4).f13139e) != null) {
                                            List<o> list8 = list2;
                                            ArrayList arrayList3 = new ArrayList(zr.q.i(list8));
                                            for (o oVar5 : list8) {
                                                b bVar2 = new b();
                                                Context g04 = g0();
                                                Intrinsics.checkNotNullExpressionValue(g04, "requireContext(...)");
                                                OkHttpClient B04 = B0();
                                                m1 m1Var4 = this.C0;
                                                if (m1Var4 != null) {
                                                    bVar.q(bVar2.A0(g04, oVar5, m1Var4, B04));
                                                    arrayList3.add(Unit.f21786a);
                                                    th2 = null;
                                                } else {
                                                    Intrinsics.k("productListViewModel");
                                                    throw null;
                                                }
                                            }
                                        }
                                        arrayList2.add(Unit.f21786a);
                                    } else {
                                        Intrinsics.k("productListViewModel");
                                        throw th2;
                                    }
                                }
                            }
                            eVar.D(bVar);
                            aVar = Unit.f21786a;
                        } else {
                            aVar = new mn.a();
                        }
                        arrayList.add(aVar);
                        th2 = null;
                    } else {
                        Intrinsics.k("productListViewModel");
                        throw null;
                    }
                }
            }
        }
        List<xl.e> list9 = this.H0;
        if (list9 != null) {
            for (xl.e eVar2 : list9) {
                so soVar4 = this.B0;
                if (soVar4 != null) {
                    soVar4.n0(g0().getString(R.string.text_bis_available_notes));
                }
                ek.n nVar = eVar2.f35856b;
                if (nVar != null) {
                    oVar = nVar.f13133a;
                } else {
                    oVar = null;
                }
                Context g05 = g0();
                Intrinsics.checkNotNullExpressionValue(g05, "requireContext(...)");
                OkHttpClient B05 = B0();
                m1 m1Var5 = this.C0;
                if (m1Var5 != null) {
                    eVar.D(A0(g05, oVar, m1Var5, B05));
                } else {
                    Intrinsics.k("productListViewModel");
                    throw null;
                }
            }
        }
        so soVar5 = this.B0;
        if (soVar5 != null && (recyclerView3 = soVar5.D) != null) {
            recyclerView3.post(new n1.g(this, 27));
        }
    }

    @Override // com.google.android.material.bottomsheet.c, i.o, androidx.fragment.app.n
    @NotNull
    public final Dialog v0(Bundle bundle) {
        Dialog v02 = super.v0(bundle);
        Intrinsics.checkNotNullExpressionValue(v02, "onCreateDialog(...)");
        v02.setOnShowListener(new DialogInterface.OnShowListener() { // from class: lo.a
            @Override // android.content.DialogInterface.OnShowListener
            public final void onShow(DialogInterface dialogInterface) {
                int i10;
                boolean z10;
                int i11 = b.I0;
                b this$0 = b.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                Intrinsics.checkNotNullParameter(dialogInterface, "dialogInterface");
                this$0.getClass();
                FrameLayout frameLayout = (FrameLayout) ((com.google.android.material.bottomsheet.b) dialogInterface).findViewById(R.id.design_bottom_sheet);
                if (frameLayout != null) {
                    BottomSheetBehavior.D(frameLayout).K(4);
                    ViewGroup.LayoutParams layoutParams = frameLayout.getLayoutParams();
                    Intrinsics.checkNotNullExpressionValue(layoutParams, "getLayoutParams(...)");
                    DisplayMetrics displayMetrics = new DisplayMetrics();
                    ((Activity) this$0.g0()).getWindowManager().getDefaultDisplay().getMetrics(displayMetrics);
                    layoutParams.height = (displayMetrics.heightPixels * 90) / 100;
                    so soVar = this$0.B0;
                    if (soVar != null) {
                        RecyclerView recyclerView = soVar.D;
                        if (recyclerView != null && recyclerView.getHeight() == 0) {
                            z10 = true;
                        } else {
                            z10 = false;
                        }
                        if (!z10) {
                            so soVar2 = this$0.B0;
                            Intrinsics.c(soVar2);
                            int height = soVar2.D.getHeight();
                            so soVar3 = this$0.B0;
                            Intrinsics.c(soVar3);
                            int height2 = soVar3.C.getHeight() + height;
                            so soVar4 = this$0.B0;
                            Intrinsics.c(soVar4);
                            i10 = soVar4.F.getHeight() + height2 + 70;
                            b.I0 = i10;
                            frameLayout.setLayoutParams(layoutParams);
                            BottomSheetBehavior.D(frameLayout).R = false;
                            BottomSheetBehavior.D(frameLayout).J(b.I0);
                            BottomSheetBehavior.D(frameLayout).I(true);
                        }
                    }
                    i10 = 800;
                    b.I0 = i10;
                    frameLayout.setLayoutParams(layoutParams);
                    BottomSheetBehavior.D(frameLayout).R = false;
                    BottomSheetBehavior.D(frameLayout).J(b.I0);
                    BottomSheetBehavior.D(frameLayout).I(true);
                }
            }
        });
        ((com.google.android.material.bottomsheet.b) v02).f().x(new f());
        return v02;
    }
}
