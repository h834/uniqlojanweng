package qn;

import an.i1;
import an.o1;
import android.R;
import android.app.Dialog;
import android.content.Context;
import android.content.res.Resources;
import android.os.Bundle;
import android.view.LayoutInflater;
import androidx.coordinatorlayout.widget.CoordinatorLayout;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.n;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.fastretailing.design.paging.PagingAdapter;
import h1.g;
import h1.v;
import hr.h0;
import ij.jj;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.o;
import ms.j;
import org.jetbrains.annotations.NotNull;
import pk.k;

/* compiled from: FavoriteSelectionDialog.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends n implements ie0 {
    public static final /* synthetic */ int D0 = 0;

    /* renamed from: v0, reason: collision with root package name */
    public r0.b f28597v0;

    /* renamed from: w0, reason: collision with root package name */
    public i1 f28598w0;

    /* renamed from: x0, reason: collision with root package name */
    public k f28599x0;

    /* renamed from: y0, reason: collision with root package name */
    public jj f28600y0;

    /* renamed from: z0, reason: collision with root package name */
    @NotNull
    public final xq.a f28601z0 = new xq.a();

    @NotNull
    public final yr.d A0 = yr.e.a(new c());

    @NotNull
    public final yr.d B0 = yr.e.a(new b());

    @NotNull
    public final tr.b<o1> C0 = androidx.activity.b.l("create(...)");

    /* compiled from: FavoriteSelectionDialog.kt */
    /* renamed from: qn.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0390a {
        @NotNull
        public static a a(@NotNull String productId, @NotNull String priceGroup) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
            a aVar = new a();
            Bundle bundle = new Bundle();
            bundle.putString("product_id", productId);
            bundle.putString("price_group", priceGroup);
            aVar.k0(bundle);
            return aVar;
        }
    }

    /* compiled from: FavoriteSelectionDialog.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string;
            Bundle bundle = a.this.f3302i;
            if (bundle == null || (string = bundle.getString("price_group")) == null) {
                return "00";
            }
            return string;
        }
    }

    /* compiled from: FavoriteSelectionDialog.kt */
    /* loaded from: classes2.dex */
    public static final class c extends j implements Function0<String> {
        public c() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            Bundle bundle = a.this.f3302i;
            if (bundle != null) {
                return bundle.getString("product_id");
            }
            return null;
        }
    }

    /* compiled from: FavoriteSelectionDialog.kt */
    /* loaded from: classes2.dex */
    public static final class d extends j implements Function1<o1, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<pk.c> f28605b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public d(PagingAdapter<? super pk.c> pagingAdapter) {
            super(1);
            this.f28605b = pagingAdapter;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            if (aVar.f28599x0 != null) {
                if (!r0.f27570t.isEmpty()) {
                    k kVar = aVar.f28599x0;
                    if (kVar != null) {
                        this.f28605b.S(kVar.f27570t, true);
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                return Unit.f21786a;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: FavoriteSelectionDialog.kt */
    /* loaded from: classes2.dex */
    public static final class e extends j implements Function1<o1, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = a.this;
            aVar.C0.c(o1.f1589a);
            aVar.u0(false, false);
            return Unit.f21786a;
        }
    }

    /* compiled from: FavoriteSelectionDialog.kt */
    /* loaded from: classes2.dex */
    public static final class f extends j implements Function1<gk.n, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            gk.n it = nVar;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.a("networkError : " + it, new Object[0]);
            a aVar = a.this;
            jj jjVar = aVar.f28600y0;
            if (jjVar != null) {
                CoordinatorLayout snackbarView = jjVar.H;
                Intrinsics.checkNotNullExpressionValue(snackbarView, "snackbarView");
                k kVar = aVar.f28599x0;
                if (kVar != null) {
                    i1 i1Var = aVar.f28598w0;
                    if (i1Var != null) {
                        o.i(aVar, it, snackbarView, kVar, i1Var, 0, false, 48);
                        return Unit.f21786a;
                    }
                    Intrinsics.k("networkStateObserver");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            Intrinsics.k("binding");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        r0.b bVar = this.f28597v0;
        if (bVar != null) {
            this.f28599x0 = (k) new r0(this, bVar).a(k.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    @Override // androidx.fragment.app.n, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        x0(0, R.style.Theme.Black.NoTitleBar.Fullscreen);
        this.f3500l0 = false;
        Dialog dialog = this.f3505q0;
        if (dialog != null) {
            dialog.setCancelable(false);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void N() {
        this.f28601z0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.n
    public final void y0(@NotNull Dialog dialog, int i10) {
        Intrinsics.checkNotNullParameter(dialog, "dialog");
        LayoutInflater from = LayoutInflater.from(u());
        int i11 = jj.J;
        DataBinderMapperImpl dataBinderMapperImpl = g.f15062a;
        jj jjVar = (jj) v.Y(from, com.uniqlo.sg.catalogue.R.layout.dialog_favorite_selection, null, false, null);
        Intrinsics.checkNotNullExpressionValue(jjVar, "inflate(...)");
        this.f28600y0 = jjVar;
        if (jjVar != null) {
            k kVar = this.f28599x0;
            if (kVar != null) {
                jjVar.n0(kVar);
                String productId = (String) this.A0.getValue();
                if (productId != null) {
                    k kVar2 = this.f28599x0;
                    if (kVar2 != null) {
                        String priceGroup = (String) this.B0.getValue();
                        Intrinsics.checkNotNullExpressionValue(priceGroup, "<get-priceGroup>(...)");
                        Intrinsics.checkNotNullParameter(productId, "productId");
                        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
                        kVar2.f27566p.J1(productId, priceGroup);
                        k kVar3 = this.f28599x0;
                        if (kVar3 != null) {
                            Intrinsics.checkNotNullParameter(productId, "productId");
                            h0 r10 = kVar3.f27566p.I1().x(kVar3.f27569s).r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                            or.a.a(or.c.h(r10, null, null, new pk.f(kVar3, productId), 3), kVar3.f29715i);
                        } else {
                            Intrinsics.k("viewModel");
                            throw null;
                        }
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                jj jjVar2 = this.f28600y0;
                if (jjVar2 != null) {
                    g0();
                    jjVar2.E.setLayoutManager(new LinearLayoutManager(1));
                    k kVar4 = this.f28599x0;
                    if (kVar4 != null) {
                        Resources x10 = x();
                        Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                        PagingAdapter pagingAdapter = new PagingAdapter(new qn.c(kVar4, x10), false, 20);
                        jj jjVar3 = this.f28600y0;
                        if (jjVar3 != null) {
                            RecyclerView favoriteColorList = jjVar3.E;
                            Intrinsics.checkNotNullExpressionValue(favoriteColorList, "favoriteColorList");
                            pagingAdapter.P(favoriteColorList);
                            jj jjVar4 = this.f28600y0;
                            if (jjVar4 != null) {
                                jjVar4.E.setFocusable(false);
                                k kVar5 = this.f28599x0;
                                if (kVar5 != null) {
                                    h0 r11 = kVar5.u.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                    cr.k h = or.c.h(r11, null, null, new d(pagingAdapter), 3);
                                    xq.a aVar = this.f28601z0;
                                    or.a.a(h, aVar);
                                    k kVar6 = this.f28599x0;
                                    if (kVar6 != null) {
                                        or.a.a(or.c.h(kVar6.f27571v, null, null, new e(), 3), aVar);
                                        k kVar7 = this.f28599x0;
                                        if (kVar7 != null) {
                                            or.a.a(or.c.h(a0.a.h(kVar7.s(), "observeOn(...)"), null, null, new f(), 3), aVar);
                                            jj jjVar5 = this.f28600y0;
                                            if (jjVar5 != null) {
                                                dialog.setContentView(jjVar5.f15082e);
                                                return;
                                            } else {
                                                Intrinsics.k("binding");
                                                throw null;
                                            }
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
                            Intrinsics.k("binding");
                            throw null;
                        }
                        Intrinsics.k("binding");
                        throw null;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("binding");
        throw null;
    }
}
