package kn;

import ag.x;
import an.i;
import an.o1;
import an.r;
import an.s;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.widget.FrameLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.bottomsheet.BottomSheetBehavior;
import com.uniqlo.ja.catalogue.view.widget.RecommendationItemWidget;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import h1.n;
import hr.h0;
import hr.s0;
import ij.k3;
import ij.nt;
import ij.xi;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import ms.l;
import org.jetbrains.annotations.NotNull;
import vt.a;
import w7.v;
import xk.a;
import xk.j;
import xl.p;
import xl.v0;
import zr.q;
import zr.z;

/* compiled from: CartAddedDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends com.google.android.material.bottomsheet.c implements ie0 {

    @NotNull
    public static final C0276a F0;
    public static final /* synthetic */ ts.h<Object>[] G0;
    public yj.b A0;
    public j B0;
    public DialogInterface.OnDismissListener E0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f21471v0;

    /* renamed from: w0, reason: collision with root package name */
    public fn.a f21472w0;

    /* renamed from: x0, reason: collision with root package name */
    public hj.a f21473x0;

    /* renamed from: y0, reason: collision with root package name */
    public r f21474y0;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final i f21475z0 = an.j.a(this);

    @NotNull
    public final xq.a C0 = new xq.a();

    @NotNull
    public final gp.e<gp.h> D0 = new gp.e<>();

    /* compiled from: CartAddedDialog.kt */
    /* renamed from: kn.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0276a {
        @NotNull
        public static a a(float f10, @NotNull String currency, int i10, boolean z10, float f11, float f12, boolean z11, yk.a aVar, String str) {
            Intrinsics.checkNotNullParameter(currency, "currency");
            a aVar2 = new a();
            Bundle bundle = new Bundle();
            bundle.putFloat("subtotal", f10);
            bundle.putString("currency", currency);
            bundle.putInt("productCount", i10);
            bundle.putBoolean("hasAlteration", z10);
            bundle.putFloat("alterationTotal", f11);
            bundle.putFloat("total", f12);
            bundle.putBoolean("isProductTypeFlower", z11);
            bundle.putParcelable("itemRecommendationRequest", aVar);
            bundle.putString("gender", str);
            aVar2.k0(bundle);
            return aVar2;
        }
    }

    /* compiled from: CartAddedDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b extends hp.a<k3> {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final String f21476d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f21477e;

        /* renamed from: f, reason: collision with root package name */
        @NotNull
        public final yj.b f21478f;

        public b(@NotNull String content, boolean z10, @NotNull yj.b viewModel) {
            Intrinsics.checkNotNullParameter(content, "content");
            Intrinsics.checkNotNullParameter(viewModel, "viewModel");
            this.f21476d = content;
            this.f21477e = z10;
            this.f21478f = viewModel;
        }

        @Override // gp.i
        public final int e() {
            return R.layout.cell_flower_add_to_cart_description_item;
        }

        @Override // gp.i
        public final boolean r(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            if ((other instanceof b) && Intrinsics.a(((b) other).f21476d, this.f21476d)) {
                return true;
            }
            return false;
        }

        @Override // gp.i
        public final boolean s(@NotNull gp.i<?> other) {
            Intrinsics.checkNotNullParameter(other, "other");
            return other instanceof b;
        }

        @Override // hp.a
        public final void w(k3 k3Var, int i10) {
            k3 viewBinding = k3Var;
            Intrinsics.checkNotNullParameter(viewBinding, "viewBinding");
            viewBinding.n0(this.f21476d);
            viewBinding.o0(Boolean.valueOf(this.f21477e));
            viewBinding.p0(this.f21478f);
        }
    }

    /* compiled from: CartAddedDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<o1, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            aVar.s0();
            hj.a aVar2 = aVar.f21473x0;
            if (aVar2 != null) {
                hj.a.b(aVar2, "Cart", "Click_Checkout", "Products", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                fn.a aVar3 = aVar.f21472w0;
                if (aVar3 != null) {
                    aVar3.d(null);
                    return Unit.f21786a;
                }
                Intrinsics.k("navigator");
                throw null;
            }
            Intrinsics.k("analyticsManager");
            throw null;
        }
    }

    /* compiled from: CartAddedDialog.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function1<o1, Unit> {
        public d() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a.this.s0();
            return Unit.f21786a;
        }
    }

    /* compiled from: CartAddedDialog.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<o1, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            aVar.s0();
            fn.a aVar2 = aVar.f21472w0;
            if (aVar2 != null) {
                aVar2.f14017b.getClass();
                fn.a.S(aVar2, "https://faq.uniqlo.com/articles/FAQ/100008119#checkout_delivery", null, null, null, null, 126);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: CartAddedDialog.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final f f21482a = new f();

        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            a.C0488a c0488a = vt.a.f33658a;
            it.printStackTrace();
            Unit unit = Unit.f21786a;
            c0488a.b("CartAddedDialog " + unit, new Object[0]);
            return unit;
        }
    }

    /* compiled from: CartAddedDialog.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<v0, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Dialog f21484b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public g(Dialog dialog) {
            super(1);
            this.f21484b = dialog;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(v0 v0Var) {
            String defaultTitle;
            gp.e eVar;
            com.google.android.material.bottomsheet.b bVar;
            boolean z10;
            v0 recommendationBusinessModel = v0Var;
            boolean z11 = true;
            if (!recommendationBusinessModel.f36155c.isEmpty()) {
                recommendationBusinessModel.f36156d = Boolean.TRUE;
                C0276a c0276a = a.F0;
                a aVar = a.this;
                xi A0 = aVar.A0();
                v.a aVar2 = v.Companion;
                j jVar = aVar.B0;
                BottomSheetBehavior<FrameLayout> bottomSheetBehavior = null;
                if (jVar != null) {
                    String e10 = jVar.f35795r.e();
                    aVar2.getClass();
                    String imageRatio = v.a.a(e10);
                    RecommendationItemWidget recommendationItemWidget = A0.M;
                    recommendationItemWidget.getClass();
                    Intrinsics.checkNotNullParameter(recommendationBusinessModel, "recommendationBusinessModel");
                    Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
                    recommendationItemWidget.f11131b = recommendationBusinessModel;
                    if (recommendationBusinessModel.f36153a <= 0) {
                        z11 = false;
                    }
                    Boolean valueOf = Boolean.valueOf(z11);
                    nt ntVar = recommendationItemWidget.f11130a;
                    ntVar.r0(valueOf);
                    ntVar.E.setVisibility(0);
                    j jVar2 = recommendationItemWidget.f11132c;
                    if (jVar2 != null) {
                        yk.a aVar3 = jVar2.C;
                        if (aVar3 == null || (defaultTitle = aVar3.f37592b) == null) {
                            yk.b bVar2 = jVar2.A;
                            if (bVar2 != null) {
                                defaultTitle = bVar2.getDefaultTitle();
                            } else {
                                Intrinsics.k("recommendationPageType");
                                throw null;
                            }
                        }
                        ntVar.q0(defaultTitle);
                        Boolean bool = Boolean.FALSE;
                        ntVar.p0(bool);
                        v0 v0Var2 = recommendationItemWidget.f11131b;
                        if (v0Var2 != null) {
                            Boolean bool2 = v0Var2.f36156d;
                            if (bool2 != null) {
                                bool = bool2;
                            }
                            ntVar.n0(bool);
                            v0 v0Var3 = recommendationItemWidget.f11131b;
                            if (v0Var3 != null) {
                                RecyclerView recyclerView = ntVar.D;
                                int i10 = v0Var3.f36153a;
                                recyclerView.setItemViewCacheSize(i10);
                                RecyclerView.f adapter = recyclerView.getAdapter();
                                if (adapter instanceof gp.e) {
                                    eVar = (gp.e) adapter;
                                } else {
                                    eVar = null;
                                }
                                if (eVar != null) {
                                    v0 v0Var4 = recommendationItemWidget.f11131b;
                                    if (v0Var4 != null) {
                                        List<p> I = z.I(v0Var4.f36155c, i10);
                                        ArrayList arrayList = new ArrayList(q.i(I));
                                        for (p pVar : I) {
                                            j jVar3 = recommendationItemWidget.f11132c;
                                            if (jVar3 != null) {
                                                v0 v0Var5 = recommendationItemWidget.f11131b;
                                                if (v0Var5 != null) {
                                                    Boolean bool3 = v0Var5.f36156d;
                                                    if (bool3 != null) {
                                                        z10 = bool3.booleanValue();
                                                    } else {
                                                        z10 = false;
                                                    }
                                                    arrayList.add(new RecommendationItemWidget.a(jVar3, pVar, z10, imageRatio));
                                                } else {
                                                    Intrinsics.k("recommendationItem");
                                                    throw null;
                                                }
                                            } else {
                                                Intrinsics.k("recommendationViewModel");
                                                throw null;
                                            }
                                        }
                                        eVar.L(arrayList);
                                    } else {
                                        Intrinsics.k("recommendationItem");
                                        throw null;
                                    }
                                }
                                Dialog dialog = this.f21484b;
                                if (dialog instanceof com.google.android.material.bottomsheet.b) {
                                    bVar = (com.google.android.material.bottomsheet.b) dialog;
                                } else {
                                    bVar = null;
                                }
                                if (bVar != null) {
                                    bottomSheetBehavior = bVar.f();
                                }
                                if (bottomSheetBehavior != null) {
                                    bottomSheetBehavior.K(3);
                                }
                            } else {
                                Intrinsics.k("recommendationItem");
                                throw null;
                            }
                        } else {
                            Intrinsics.k("recommendationItem");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("recommendationViewModel");
                        throw null;
                    }
                } else {
                    Intrinsics.k("itemRecommendationViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: CartAddedDialog.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<p, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(p pVar) {
            p pVar2 = pVar;
            String str = pVar2.f36022e;
            if (str != null) {
                fn.a aVar = a.this.f21472w0;
                if (aVar != null) {
                    fn.a.z(aVar, str, null, null, null, null, "ProductRecommendation", null, pVar2.f36031o, null, null, false, null, 16062);
                } else {
                    Intrinsics.k("navigator");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    static {
        l lVar = new l(a.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/DialogCartAddedBinding;");
        ms.z.f23717a.getClass();
        G0 = new ts.h[]{lVar};
        F0 = new C0276a();
    }

    public final xi A0() {
        return (xi) this.f21475z0.a(this, G0[0]);
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f21471v0;
        if (bVar != null) {
            this.A0 = (yj.b) new r0(this, bVar).a(yj.b.class);
            r0.b bVar2 = this.f21471v0;
            if (bVar2 != null) {
                this.B0 = (j) new r0(this, bVar2).a(j.class);
                return;
            } else {
                Intrinsics.k("viewModelFactory");
                throw null;
            }
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.C0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.n, android.content.DialogInterface.OnDismissListener
    public final void onDismiss(@NotNull DialogInterface dialog) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        super.onDismiss(dialog);
        DialogInterface.OnDismissListener onDismissListener = this.E0;
        if (onDismissListener != null) {
            onDismissListener.onDismiss(dialog);
        }
    }

    @Override // i.o, androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        Float f10;
        Float f11;
        Integer num;
        String str;
        Boolean bool;
        Float f12;
        float f13;
        float f14;
        int i11;
        yk.a aVar;
        String gender;
        Boolean bool2;
        hr.l a10;
        hr.l a11;
        hr.l a12;
        a.C0518a c0518a;
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(g0());
        int i12 = xi.S;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        DialogInterface.OnDismissListener onDismissListener = null;
        boolean z10 = false;
        xi xiVar = (xi) h1.v.Y(from, R.layout.dialog_cart_added, null, false, null);
        Intrinsics.checkNotNullExpressionValue(xiVar, "inflate(...)");
        this.f21475z0.b(this, G0[0], xiVar);
        xi A0 = A0();
        yj.b bVar = this.A0;
        if (bVar != null) {
            A0.p0(bVar);
            xi A02 = A0();
            j jVar = this.B0;
            if (jVar != null) {
                A02.n0(jVar);
                String str2 = y(R.string.text_item_total) + y(R.string.text_symbol_colon);
                Intrinsics.checkNotNullExpressionValue(str2, "toString(...)");
                A0().o0(str2);
                yj.b bVar2 = this.A0;
                if (bVar2 != null) {
                    Bundle bundle = this.f3302i;
                    if (bundle != null) {
                        f10 = Float.valueOf(bundle.getFloat("subtotal"));
                    } else {
                        f10 = null;
                    }
                    Bundle bundle2 = this.f3302i;
                    if (bundle2 != null) {
                        f11 = Float.valueOf(bundle2.getFloat("total"));
                    } else {
                        f11 = null;
                    }
                    Bundle bundle3 = this.f3302i;
                    if (bundle3 != null) {
                        num = Integer.valueOf(bundle3.getInt("productCount"));
                    } else {
                        num = null;
                    }
                    Bundle bundle4 = this.f3302i;
                    if (bundle4 != null) {
                        str = bundle4.getString("currency");
                    } else {
                        str = null;
                    }
                    Bundle bundle5 = this.f3302i;
                    if (bundle5 != null) {
                        bool = Boolean.valueOf(bundle5.getBoolean("hasAlteration"));
                    } else {
                        bool = null;
                    }
                    Bundle bundle6 = this.f3302i;
                    if (bundle6 != null) {
                        f12 = Float.valueOf(bundle6.getFloat("alterationTotal"));
                    } else {
                        f12 = null;
                    }
                    float f15 = 0.0f;
                    if (f10 != null) {
                        f13 = f10.floatValue();
                    } else {
                        f13 = 0.0f;
                    }
                    bVar2.f37552x.s(f13);
                    if (f11 != null) {
                        f14 = f11.floatValue();
                    } else {
                        f14 = 0.0f;
                    }
                    bVar2.A.s(f14);
                    if (num != null) {
                        i11 = num.intValue();
                    } else {
                        i11 = 0;
                    }
                    bVar2.f37551w.s(i11);
                    bVar2.f37550v.s(str);
                    n nVar = bVar2.f37553y;
                    if (bool != null) {
                        z10 = bool.booleanValue();
                    }
                    nVar.s(z10);
                    if (f12 != null) {
                        f15 = f12.floatValue();
                    }
                    bVar2.f37554z.s(f15);
                    j jVar2 = this.B0;
                    if (jVar2 != null) {
                        Bundle bundle7 = this.f3302i;
                        if (bundle7 != null) {
                            aVar = (yk.a) bundle7.getParcelable("itemRecommendationRequest");
                        } else {
                            aVar = null;
                        }
                        yk.b pageType = yk.b.ADD_TO_CART;
                        Bundle bundle8 = this.f3302i;
                        if (bundle8 != null) {
                            gender = bundle8.getString("gender");
                        } else {
                            gender = null;
                        }
                        if (gender == null) {
                            gender = "";
                        }
                        Intrinsics.checkNotNullParameter(pageType, "pageType");
                        Intrinsics.checkNotNullParameter(gender, "gender");
                        jVar2.B = gender;
                        jVar2.C = aVar;
                        if (aVar != null) {
                            String str3 = aVar.f37597i;
                            if (str3 != null) {
                                Boolean bool3 = aVar.f37600r;
                                String pageType2 = pageType.getPageType();
                                String str4 = jVar2.B;
                                if (str4 != null) {
                                    c0518a = new a.C0518a(bool3, aVar.f37603v, aVar.u, 30, "product", "", str3, "", pageType2, str4, aVar.f37592b);
                                } else {
                                    Intrinsics.k("gender");
                                    throw null;
                                }
                            } else {
                                c0518a = null;
                            }
                            if (c0518a != null) {
                                jVar2.A = pageType;
                                if (pageType != null) {
                                    String pageType3 = pageType.getPageType();
                                    xk.a aVar2 = jVar2.f35798v;
                                    s0 x10 = aVar2.D(pageType3).r(jVar2.f35793p).x(jVar2.f35794q);
                                    Intrinsics.checkNotNullExpressionValue(x10, "subscribeOn(...)");
                                    or.a.a(or.c.h(x10, null, null, new xk.i(jVar2), 3), jVar2.f29715i);
                                    c0518a.f35767e = 30;
                                    aVar2.k1(c0518a);
                                } else {
                                    Intrinsics.k("recommendationPageType");
                                    throw null;
                                }
                            }
                        }
                        Bundle bundle9 = this.f3302i;
                        if (bundle9 != null) {
                            bool2 = Boolean.valueOf(bundle9.getBoolean("isProductTypeFlower"));
                        } else {
                            bool2 = null;
                        }
                        if (Intrinsics.a(bool2, Boolean.TRUE)) {
                            yj.b bVar3 = this.A0;
                            if (bVar3 != null) {
                                s0 x11 = bVar3.f37545p.n().r(bVar3.f37546q).x(bVar3.f37547r);
                                Intrinsics.checkNotNullExpressionValue(x11, "subscribeOn(...)");
                                or.a.a(or.c.h(x11, null, null, new yj.a(bVar3), 3), bVar3.f29715i);
                            } else {
                                Intrinsics.k("viewModel");
                                throw null;
                            }
                        }
                        Context g0 = g0();
                        Intrinsics.checkNotNullExpressionValue(g0, "requireContext(...)");
                        A0().N.setLayoutManager(new LinearLayoutManager(1));
                        gp.i[] iVarArr = new gp.i[3];
                        String string = g0.getString(R.string.text_flower_purchese_restriction_not_return_message_01);
                        Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                        yj.b bVar4 = this.A0;
                        if (bVar4 != null) {
                            iVarArr[0] = new b(string, false, bVar4);
                            String string2 = g0.getString(R.string.text_app_flower_purchese_restriction_delivery_area_message_01);
                            Intrinsics.checkNotNullExpressionValue(string2, "getString(...)");
                            yj.b bVar5 = this.A0;
                            if (bVar5 != null) {
                                iVarArr[1] = new b(string2, true, bVar5);
                                String string3 = g0.getString(R.string.text_flower_purchese_restriction_shipping_fee_message_01);
                                Intrinsics.checkNotNullExpressionValue(string3, "getString(...)");
                                yj.b bVar6 = this.A0;
                                if (bVar6 != null) {
                                    iVarArr[2] = new b(string3, false, bVar6);
                                    List e10 = zr.p.e(iVarArr);
                                    gp.e<gp.h> eVar = this.D0;
                                    eVar.E(e10);
                                    A0().N.setAdapter(eVar);
                                    r rVar = this.f21474y0;
                                    if (rVar != null) {
                                        k a13 = rVar.a();
                                        xq.a aVar3 = this.C0;
                                        or.a.a(a13, aVar3);
                                        long integer = x().getInteger(R.integer.delay_ripple);
                                        yj.b bVar7 = this.A0;
                                        if (bVar7 != null) {
                                            r rVar2 = this.f21474y0;
                                            if (rVar2 != null) {
                                                a10 = an.p.a(bVar7.f37549t, rVar2, s.f1595a);
                                                TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                                or.a.a(or.c.h(a0.a.g(a10.i(integer, timeUnit), "observeOn(...)"), null, null, new c(), 3), aVar3);
                                                yj.b bVar8 = this.A0;
                                                if (bVar8 != null) {
                                                    r rVar3 = this.f21474y0;
                                                    if (rVar3 != null) {
                                                        a11 = an.p.a(bVar8.f37548s, rVar3, s.f1595a);
                                                        or.a.a(or.c.h(a0.a.g(a11.i(integer, timeUnit), "observeOn(...)"), null, null, new d(), 3), aVar3);
                                                        yj.b bVar9 = this.A0;
                                                        if (bVar9 != null) {
                                                            r rVar4 = this.f21474y0;
                                                            if (rVar4 != null) {
                                                                a12 = an.p.a(bVar9.u, rVar4, s.f1595a);
                                                                or.a.a(or.c.h(x.e(a12, "observeOn(...)"), null, null, new e(), 3), aVar3);
                                                                j jVar3 = this.B0;
                                                                if (jVar3 != null) {
                                                                    h0 r10 = jVar3.f35802z.r(vq.b.a());
                                                                    Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                                                                    or.a.a(or.c.h(r10, f.f21482a, null, new g(dialog), 2), aVar3);
                                                                    h0 r11 = jVar3.f35800x.r(vq.b.a());
                                                                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                                                    or.a.a(or.c.h(r11, null, null, new h(), 3), aVar3);
                                                                    androidx.lifecycle.h hVar = this.D;
                                                                    if (hVar instanceof DialogInterface.OnDismissListener) {
                                                                        onDismissListener = (DialogInterface.OnDismissListener) hVar;
                                                                    }
                                                                    this.E0 = onDismissListener;
                                                                    dialog.setContentView(A0().f15082e);
                                                                    return;
                                                                }
                                                                Intrinsics.k("itemRecommendationViewModel");
                                                                throw null;
                                                            }
                                                            Intrinsics.k("doubleClickPreventer");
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
                                            Intrinsics.k("doubleClickPreventer");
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
                    Intrinsics.k("itemRecommendationViewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("itemRecommendationViewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // androidx.fragment.app.n
    public final void z0(@NotNull androidx.fragment.app.h0 manager, String str) {
        Intrinsics.checkNotNullParameter(manager, "manager");
        try {
            super.z0(manager, str);
        } catch (IllegalStateException unused) {
            manager.getClass();
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(manager);
            Intrinsics.checkNotNullExpressionValue(aVar, "beginTransaction(...)");
            aVar.d(0, this, str, 1);
            aVar.h();
        }
    }
}
