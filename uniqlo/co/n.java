package co;

import an.a0;
import an.f2;
import an.i1;
import an.o1;
import android.app.Dialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.Menu;
import android.view.MenuInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.view.animation.AnimationUtils;
import androidx.appcompat.app.b;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import androidx.lifecycle.k;
import androidx.lifecycle.r0;
import androidx.recyclerview.widget.RecyclerView;
import ar.a;
import co.a;
import co.n;
import co.s;
import com.fastretailing.data.preferences.entity.StoreMode;
import com.fastretailing.design.paging.PagingAdapter;
import com.fastretailing.uqpay.screens.onboarding.OnboardingActivity;
import com.google.android.material.snackbar.Snackbar;
import com.uniqlo.sg.catalogue.R;
import fo.p;
import g9.h;
import gk.o;
import hr.f0;
import ij.ap;
import il.a;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicReference;
import jj.ie0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import lj.k0;
import org.jetbrains.annotations.NotNull;
import p9.j0;
import rk.x0;
import s9.c0;
import tl.j;
import zr.z;

/* compiled from: StoreModeFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class n extends Fragment implements ie0, DialogInterface.OnDismissListener, sn.u {

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public static final a f7598u0;

    /* renamed from: v0, reason: collision with root package name */
    public static final /* synthetic */ ts.h<Object>[] f7599v0;

    /* renamed from: f0, reason: collision with root package name */
    public fn.a f7600f0;
    public hj.j g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f7601h0;

    /* renamed from: i0, reason: collision with root package name */
    public i1 f7602i0;

    /* renamed from: j0, reason: collision with root package name */
    public an.r f7603j0;

    /* renamed from: k0, reason: collision with root package name */
    public g9.h f7604k0;

    /* renamed from: l0, reason: collision with root package name */
    public a0 f7605l0;

    /* renamed from: m0, reason: collision with root package name */
    public tl.j f7606m0;

    /* renamed from: n0, reason: collision with root package name */
    public x0 f7607n0;

    /* renamed from: o0, reason: collision with root package name */
    @NotNull
    public final an.i f7608o0 = an.j.a(this);

    /* renamed from: p0, reason: collision with root package name */
    @NotNull
    public final xq.a f7609p0 = new xq.a();

    /* renamed from: q0, reason: collision with root package name */
    public boolean f7610q0;

    /* renamed from: r0, reason: collision with root package name */
    public co.a f7611r0;

    /* renamed from: s0, reason: collision with root package name */
    public androidx.appcompat.app.b f7612s0;

    /* renamed from: t0, reason: collision with root package name */
    @NotNull
    public AtomicReference f7613t0;

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public final class b extends RecyclerView.m {

        /* renamed from: a, reason: collision with root package name */
        public final int f7614a;

        /* renamed from: b, reason: collision with root package name */
        public final int f7615b;

        /* renamed from: c, reason: collision with root package name */
        @NotNull
        public final PagingAdapter<tl.a> f7616c;

        public b(int i10, int i11, @NotNull PagingAdapter pagingAdapter) {
            Intrinsics.checkNotNullParameter(pagingAdapter, "pagingAdapter");
            this.f7614a = i10;
            this.f7615b = i11;
            this.f7616c = pagingAdapter;
        }

        @Override // androidx.recyclerview.widget.RecyclerView.m
        public final void d(@NotNull Rect outRect, @NotNull View view, @NotNull RecyclerView parent, @NotNull RecyclerView.a0 state) {
            Intrinsics.checkNotNullParameter(outRect, "outRect");
            Intrinsics.checkNotNullParameter(view, "view");
            Intrinsics.checkNotNullParameter(parent, "parent");
            Intrinsics.checkNotNullParameter(state, "state");
            if (this.f7616c.M()) {
                return;
            }
            parent.getClass();
            int K = RecyclerView.K(view);
            int i10 = this.f7615b;
            int i11 = K / i10;
            int i12 = this.f7614a;
            if (i11 < 1) {
                outRect.top = i12;
            }
            if (RecyclerView.K(view) % i10 != i10 - 1) {
                outRect.right = i12;
            }
            outRect.bottom = i12;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            ((Boolean) obj).booleanValue();
            g9.h u02 = n.this.u0();
            u02.f14693a.f15694d = true;
            h.c cVar = u02.f14696d;
            if (cVar != null) {
                cVar.M();
            }
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function0<Boolean> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f7618a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.FALSE;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e implements h.c {
        public e() {
        }

        @Override // g9.h.c
        public final void M() {
            tl.j jVar = n.this.f7606m0;
            if (jVar != null) {
                a.C0237a.a(jVar.f31741q, true, true, false, 4);
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }

        @Override // g9.h.c
        public final void N(boolean z10) {
            fn.a aVar = n.this.f7600f0;
            if (aVar != null) {
                fn.a.T(aVar, "uniqloapp://email_verification_done", null, false, null, null, 494);
            } else {
                Intrinsics.k("navigator");
                throw null;
            }
        }

        @Override // g9.h.c
        public final void O() {
            wi.a b9 = lj.o.b(n.this);
            if (b9 != null) {
                b9.f34280n.d(b9.f34271d);
            }
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<o1, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = n.f7598u0;
            n nVar = n.this;
            b.a aVar2 = new b.a(nVar.g0(), R.style.CustomDialog);
            aVar2.b(R.string.text_app_remove_all_scanned_products);
            aVar2.a(R.string.text_app_remove_all_scanned_item_confirmation);
            b.a negativeButton = aVar2.setPositiveButton(R.string.text_delete, new o9.c(nVar, 4)).setNegativeButton(R.string.text_cancel, new jn.b(3));
            negativeButton.f2134a.f2122n = new co.h(1, nVar);
            androidx.appcompat.app.b create = negativeButton.create();
            create.setOnShowListener(new co.i(1));
            Intrinsics.checkNotNullExpressionValue(create, "apply(...)");
            nVar.f7612s0 = create;
            create.show();
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<o1, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = n.f7598u0;
            final co.o oVar = co.o.f7644a;
            final n nVar = n.this;
            b.a aVar2 = new b.a(nVar.g0(), R.style.CustomDialog);
            aVar2.b(R.string.text_app_in_store_mode_terminated_by_customer01);
            aVar2.a(R.string.text_app_in_store_mode_terminated_by_customer02);
            b.a negativeButton = aVar2.setPositiveButton(R.string.text_ok, new DialogInterface.OnClickListener() { // from class: co.g
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    n.a aVar3 = n.f7598u0;
                    n this$0 = n.this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    Function0 onClickOK = oVar;
                    Intrinsics.checkNotNullParameter(onClickOK, "$onClickOK");
                    tl.j jVar = this$0.f7606m0;
                    if (jVar != null) {
                        jVar.A(false);
                        x0 x0Var = this$0.f7607n0;
                        if (x0Var != null) {
                            x0Var.f29885e.c(o1.f1589a);
                            wi.a b9 = lj.o.b(this$0);
                            if (b9 != null) {
                                b9.f34280n.d(b9.f34271d);
                            }
                            onClickOK.invoke();
                            return;
                        }
                        Intrinsics.k("scanActionMenuViewModel");
                        throw null;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }).setNegativeButton(R.string.text_cancel, new jn.b(2));
            negativeButton.f2134a.f2122n = new co.h(0, nVar);
            androidx.appcompat.app.b create = negativeButton.create();
            create.setOnShowListener(new co.i(0));
            Intrinsics.checkNotNullExpressionValue(create, "apply(...)");
            nVar.f7612s0 = create;
            create.show();
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<j.a, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(j.a aVar) {
            j.a destination = aVar;
            a.C0093a c0093a = co.a.f7568z0;
            Intrinsics.c(destination);
            c0093a.getClass();
            Intrinsics.checkNotNullParameter(destination, "destination");
            co.a aVar2 = new co.a();
            Bundle bundle = new Bundle();
            bundle.putString("destination", destination.name());
            aVar2.k0(bundle);
            n nVar = n.this;
            nVar.f7611r0 = aVar2;
            nVar.f7610q0 = true;
            aVar2.z0(nVar.t(), null);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<o1, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = n.f7598u0;
            n nVar = n.this;
            nVar.x0();
            nVar.f7610q0 = false;
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<ul.a, Unit> {

        /* compiled from: StoreModeFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f7625a;

            static {
                int[] iArr = new int[ul.a.values().length];
                try {
                    iArr[ul.a.REQUIRE_LOGIN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[ul.a.PAYMENT_AMOUNT.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[ul.a.PRODUCT_QUANTITY.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[ul.a.UQ_PAY_STATUS.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f7625a = iArr;
            }
        }

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(ul.a aVar) {
            int i10;
            ul.a aVar2 = aVar;
            vt.a.f33658a.a("storeMode errorForPurchase " + aVar2, new Object[0]);
            if (aVar2 == null) {
                i10 = -1;
            } else {
                i10 = a.f7625a[aVar2.ordinal()];
            }
            n nVar = n.this;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            n.s0(nVar, R.string.text_personal_checkout_failed_to_checkout, R.string.text_error_personal_checkout_failed_to_add_to_cart_general_error_message_01).show();
                        } else {
                            n.s0(nVar, R.string.text_personal_checkout_failed_to_checkout, R.string.text_error_personal_checkout_failed_to_add_to_cart_uq_pay_disabled_or_blocked).show();
                        }
                    } else {
                        n.s0(nVar, R.string.text_personal_checkout_failed_to_checkout, R.string.text_error_personal_checkout_failed_to_add_to_cart_purchase_quantity_limit_message_01).show();
                    }
                } else {
                    n.s0(nVar, R.string.text_personal_checkout_failed_to_checkout, R.string.text_error_personal_checkout_failed_to_add_to_cart_over_uq_pay_maximum_payment_amount_message_01).show();
                }
            } else {
                int i11 = fo.p.A0;
                String y10 = nVar.y(R.string.text_store_inventory_purchase_require_login);
                Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
                p.a.a(y10).z0(nVar.t(), null);
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<o1, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            long j10;
            vt.a.f33658a.a("storeMode openLogin", new Object[0]);
            n nVar = n.this;
            fn.a aVar = nVar.f7600f0;
            if (aVar != null) {
                aVar.m(nVar, 2012);
                hj.j jVar = nVar.g0;
                if (jVar != null) {
                    Long g4 = kotlin.text.m.g(nVar.v0());
                    if (g4 != null) {
                        j10 = g4.longValue();
                    } else {
                        j10 = 0;
                    }
                    hj.j.t(jVar, "personal_check_out", "login", "in_pco_modal_dialog", null, null, null, Long.valueOf(j10), null, null, null, null, null, null, null, null, null, null, null, null, 1048504);
                    return Unit.f21786a;
                }
                Intrinsics.k("firebaseAnalyticsManager");
                throw null;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function1<o1, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            fn.a aVar = n.this.f7600f0;
            if (aVar != null) {
                f2 f2Var = aVar.f14017b;
                String d5 = f2Var.f1489a.d();
                w7.b bVar = f2Var.f1490b;
                fn.a.T(aVar, d5 + "/" + bVar.B0() + "/" + bVar.getLocale() + "/personal/cart", aVar.f14016a.getString(R.string.text_cart), true, null, null, 424);
                return Unit.f21786a;
            }
            Intrinsics.k("navigator");
            throw null;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function1<yr.l<? extends Boolean, ? extends String, ? extends n9.c>, Unit> {
        public m() {
            super(1);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(yr.l<? extends Boolean, ? extends String, ? extends n9.c> lVar) {
            h0 h0Var;
            a1 a1Var;
            yr.l<? extends Boolean, ? extends String, ? extends n9.c> lVar2 = lVar;
            Intrinsics.checkNotNullParameter(lVar2, "<name for destructuring parameter 0>");
            String str = (String) lVar2.f37748b;
            n fragment = n.this;
            Intrinsics.checkNotNullParameter(fragment, "fragment");
            Bundle bundle = new Bundle();
            Object obj = null;
            if (fragment == null || (h0Var = fragment.t()) == null) {
                h0Var = null;
            }
            if (h0Var != null) {
                if (fragment != null) {
                    a1Var = fragment.A();
                } else {
                    a1Var = null;
                }
                if (a1Var != null) {
                    bundle.putInt("title", R.string.text_uqpay_regist_payment_complete_title);
                    bundle.putInt("message", R.string.text_uqpay_regist_payment_complete_description_01);
                    h0Var.c0("positive_listener", a1Var, new a1.d(obj, 7));
                    bundle.putInt("positive_label", R.string.text_ok);
                    h0Var.c0("dismiss_listener", a1Var, new gl.i(new co.p(fragment, str), 2));
                    e9.a aVar = new e9.a();
                    aVar.k0(bundle);
                    h0 t7 = fragment.t();
                    Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
                    l9.e.a(aVar, t7, "");
                    return Unit.f21786a;
                }
                throw new IllegalStateException("Required value was null.");
            }
            throw new IllegalStateException("Required value was null.");
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* renamed from: co.n$n, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0095n extends ms.j implements Function1<gk.n, Unit> {
        public C0095n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(gk.n nVar) {
            gk.n nVar2 = nVar;
            n nVar3 = n.this;
            Intrinsics.c(nVar2);
            a aVar = n.f7598u0;
            n nVar4 = n.this;
            View view = nVar4.t0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            i1 i1Var = nVar4.f7602i0;
            if (i1Var != null) {
                lj.o.h(nVar3, nVar2, view, i1Var, new co.q(nVar4), co.r.f7648a, 0, 224);
                return Unit.f21786a;
            }
            Intrinsics.k("networkStateObserver");
            throw null;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o extends ms.j implements Function1<y9.g, Unit> {
        public o() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            n nVar = n.this;
            androidx.fragment.app.v f02 = nVar.f0();
            int i10 = OnboardingActivity.f8285c;
            Context context = nVar.g0();
            Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intent intent = new Intent(context, (Class<?>) OnboardingActivity.class);
            intent.putExtra("isSmsAuthPage", true);
            f02.startActivity(intent);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p extends ms.j implements Function1<o1, Unit> {
        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = n.f7598u0;
            n nVar = n.this;
            b.a aVar2 = new b.a(nVar.g0(), R.style.CustomDialog);
            aVar2.b(R.string.text_app_instore_mode_terminated);
            aVar2.a(R.string.text_app_in_store_mode_expired);
            androidx.appcompat.app.b create = aVar2.setPositiveButton(R.string.text_ok, new ui.e(nVar, 1)).create();
            create.setOnShowListener(new DialogInterface.OnShowListener() { // from class: co.j
                @Override // android.content.DialogInterface.OnShowListener
                public final void onShow(DialogInterface dialogInterface) {
                    n.a aVar3 = n.f7598u0;
                    Intrinsics.c(dialogInterface);
                    an.p.d(dialogInterface);
                }
            });
            Intrinsics.checkNotNullExpressionValue(create, "apply(...)");
            create.setCancelable(false);
            create.setCanceledOnTouchOutside(false);
            nVar.f7612s0 = create;
            create.show();
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q extends ms.j implements Function1<y9.g, Unit> {
        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            n nVar = n.this;
            nVar.u0().c("UqpayChangeDevice");
            c0 c0Var = new c0(0);
            h0 t7 = nVar.t();
            Intrinsics.checkNotNullExpressionValue(t7, "getChildFragmentManager(...)");
            c0Var.z0(t7, "");
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r extends ms.j implements Function1<o1, Unit> {
        public r() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            n nVar = n.this;
            x0 x0Var = nVar.f7607n0;
            if (x0Var != null) {
                x0Var.f29885e.c(o1.f1589a);
                new co.c().z0(nVar.t(), null);
                return Unit.f21786a;
            }
            Intrinsics.k("scanActionMenuViewModel");
            throw null;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s extends ms.j implements Function1<List<? extends tl.a>, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ PagingAdapter<tl.a> f7634a;

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ n f7635b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        /* JADX WARN: Multi-variable type inference failed */
        public s(PagingAdapter<? super tl.a> pagingAdapter, n nVar) {
            super(1);
            this.f7634a = pagingAdapter;
            this.f7635b = nVar;
        }

        /* JADX WARN: Code restructure failed: missing block: B:24:0x0062, code lost:
        
            if (kotlin.jvm.internal.Intrinsics.a(r5, r9) == false) goto L19;
         */
        @Override // kotlin.jvm.functions.Function1
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final Unit invoke(List<? extends tl.a> list) {
            String string;
            List<? extends tl.a> list2 = list;
            boolean isEmpty = list2.isEmpty();
            PagingAdapter<tl.a> pagingAdapter = this.f7634a;
            n nVar = this.f7635b;
            if (!isEmpty) {
                int m4 = pagingAdapter.m();
                ArrayList arrayList = new ArrayList(m4);
                for (int i10 = 0; i10 < m4; i10++) {
                    arrayList.add(pagingAdapter.I(i10));
                }
                ArrayList arrayList2 = new ArrayList();
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    Object next = it.next();
                    if (next instanceof s.a) {
                        arrayList2.add(next);
                    }
                }
                ArrayList arrayList3 = new ArrayList(zr.q.i(arrayList2));
                Iterator it2 = arrayList2.iterator();
                while (it2.hasNext()) {
                    arrayList3.add(((s.a) it2.next()).f7652d);
                }
            }
            pagingAdapter.S(list2, true);
            a aVar = n.f7598u0;
            nVar.t0().K.e0(0);
            List<? extends tl.a> list3 = list2;
            ArrayList arrayList4 = new ArrayList(zr.q.i(list3));
            Iterator<T> it3 = list3.iterator();
            while (it3.hasNext()) {
                arrayList4.add(Integer.valueOf(((tl.a) it3.next()).f31722i));
            }
            int H = zr.z.H(arrayList4);
            a aVar2 = n.f7598u0;
            ap t02 = nVar.t0();
            if (list2.isEmpty()) {
                string = nVar.w0();
            } else {
                string = nVar.x().getString(R.string.format_pco_store_name, nVar.w0(), Integer.valueOf(H));
            }
            t02.n0(string);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t extends ms.j implements Function1<o1, Unit> {
        public t() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = n.f7598u0;
            RecyclerView scanProductsRecyclerView = n.this.t0().K;
            Intrinsics.checkNotNullExpressionValue(scanProductsRecyclerView, "scanProductsRecyclerView");
            scanProductsRecyclerView.setVisibility(0);
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u<T> implements yq.e {

        /* compiled from: StoreModeFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a, reason: collision with root package name */
            public static final /* synthetic */ int[] f7638a;

            static {
                int[] iArr = new int[o.a.values().length];
                try {
                    iArr[o.a.DUPLICATE_SCAN.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                try {
                    iArr[o.a.OVER_MAX_SCAN.ordinal()] = 2;
                } catch (NoSuchFieldError unused2) {
                }
                try {
                    iArr[o.a.SCAN.ordinal()] = 3;
                } catch (NoSuchFieldError unused3) {
                }
                try {
                    iArr[o.a.OFFLINE.ordinal()] = 4;
                } catch (NoSuchFieldError unused4) {
                }
                f7638a = iArr;
            }
        }

        public u() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10;
            gk.n it = (gk.n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            o.a aVar = it.h;
            if (aVar == null) {
                i10 = -1;
            } else {
                i10 = a.f7638a[aVar.ordinal()];
            }
            n nVar = n.this;
            if (i10 != 1) {
                if (i10 != 2) {
                    if (i10 != 3) {
                        if (i10 != 4) {
                            n.s0(nVar, R.string.text_app_error_failed_scan_qr_code_general, R.string.text_withdraw_from_app_membership_error02).show();
                            return;
                        } else {
                            n.s0(nVar, R.string.text_app_error_failed_scan_qr_code_general, R.string.text_no_network_connection).show();
                            return;
                        }
                    }
                    n.s0(nVar, R.string.text_app_error_failed_scan_qr_code_general, R.string.text_app_error_scan_failed_addcart).show();
                    return;
                }
                n.s0(nVar, R.string.text_app_error_failed_scan_qr_code_general, R.string.text_app_error_scan_over_limit).show();
                return;
            }
            n.s0(nVar, R.string.text_app_error_failed_scan_qr_code_general, R.string.text_app_error_scan_duplication).show();
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class v extends ms.j implements Function1<o1, Unit> {
        public v() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            a aVar = n.f7598u0;
            n.this.x0();
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class w extends ms.j implements Function1<tl.a, Unit> {
        public w() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(tl.a aVar) {
            a aVar2 = n.f7598u0;
            n.this.x0();
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class x extends ms.j implements Function1<tl.a, Unit> {
        public x() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(tl.a aVar) {
            a aVar2 = n.f7598u0;
            Snackbar.h(n.this.t0().f15082e, R.string.text_app_successfully_scanned_item, -1).l();
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class y extends ms.j implements Function1<tl.a, Unit> {
        public y() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(tl.a aVar) {
            final tl.a aVar2 = aVar;
            Intrinsics.c(aVar2);
            a aVar3 = n.f7598u0;
            final n nVar = n.this;
            b.a aVar4 = new b.a(nVar.g0(), R.style.CustomDialog);
            aVar4.b(R.string.text_remove_item_title);
            aVar4.f2134a.f2115f = a0.f.h(nVar.x().getString(R.string.text_app_remove_scanned_item_confirmation), nVar.x().getString(R.string.text_app_remove_multiple_scanned_items));
            b.a negativeButton = aVar4.setPositiveButton(R.string.text_delete, new DialogInterface.OnClickListener() { // from class: co.k
                @Override // android.content.DialogInterface.OnClickListener
                public final void onClick(DialogInterface dialogInterface, int i10) {
                    n.a aVar5 = n.f7598u0;
                    n this$0 = n.this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    tl.a item = aVar2;
                    Intrinsics.checkNotNullParameter(item, "$item");
                    tl.j jVar = this$0.f7606m0;
                    ArrayList arrayList = null;
                    if (jVar != null) {
                        Intrinsics.checkNotNullParameter(item, "item");
                        tr.a<List<tl.a>> aVar6 = jVar.f31747x;
                        List<tl.a> F = aVar6.F();
                        if (F != null) {
                            arrayList = z.O(F);
                        }
                        if (arrayList != null) {
                            arrayList.remove(item);
                        }
                        aVar6.c(arrayList);
                        jVar.f31740p.P2(item);
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
            }).setNegativeButton(R.string.text_cancel, new co.e(1));
            negativeButton.f2134a.f2122n = new co.f(nVar, 1);
            androidx.appcompat.app.b create = negativeButton.create();
            create.setOnShowListener(new o9.b(3));
            Intrinsics.checkNotNullExpressionValue(create, "apply(...)");
            nVar.f7612s0 = create;
            create.show();
            return Unit.f21786a;
        }
    }

    /* compiled from: StoreModeFragment.kt */
    /* loaded from: classes2.dex */
    public static final class z extends ms.j implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Function0<Unit> f7643a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public z(Function0<Unit> function0) {
            super(0);
            this.f7643a = function0;
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            this.f7643a.invoke();
            return Unit.f21786a;
        }
    }

    static {
        ms.l lVar = new ms.l(n.class, "binding", "getBinding()Lcom/uniqlo/ja/catalogue/databinding/FragmentStoremodeBinding;");
        ms.z.f23717a.getClass();
        f7599v0 = new ts.h[]{lVar};
        f7598u0 = new a();
    }

    public n() {
        xq.d empty = xq.b.empty();
        Intrinsics.checkNotNullExpressionValue(empty, "empty(...)");
        this.f7613t0 = empty;
    }

    public static final androidx.appcompat.app.b s0(final n nVar, int i10, int i11) {
        b.a aVar = new b.a(nVar.g0(), R.style.CustomDialog);
        aVar.b(i10);
        aVar.a(i11);
        b.a positiveButton = aVar.setPositiveButton(R.string.text_ok, new DialogInterface.OnClickListener() { // from class: co.l
            @Override // android.content.DialogInterface.OnClickListener
            public final void onClick(DialogInterface dialogInterface, int i12) {
                n.a aVar2 = n.f7598u0;
                dialogInterface.dismiss();
            }
        });
        positiveButton.f2134a.f2122n = new DialogInterface.OnDismissListener() { // from class: co.m
            @Override // android.content.DialogInterface.OnDismissListener
            public final void onDismiss(DialogInterface dialogInterface) {
                n.a aVar2 = n.f7598u0;
                n this$0 = n.this;
                Intrinsics.checkNotNullParameter(this$0, "this$0");
                this$0.x0();
            }
        };
        androidx.appcompat.app.b create = positiveButton.create();
        Intrinsics.checkNotNullExpressionValue(create, "create(...)");
        create.setOnShowListener(new o9.d(1));
        return create;
    }

    /* JADX WARN: Type inference failed for: r2v2, types: [xq.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // androidx.fragment.app.Fragment
    public final void I(int i10, int i11, Intent intent) {
        super.I(i10, i11, intent);
        if (i11 == -1 && i10 == 101) {
            u0().a();
            this.f7613t0.dispose();
            tr.a<Boolean> aVar = u0().f14693a.f15708s;
            if (aVar != null) {
                hr.a0 a0Var = new hr.a0(aVar);
                Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
                Object v4 = a0Var.r(vq.b.a()).v(new c(), ar.a.f6230e, ar.a.f6228c);
                Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                this.f7613t0 = (AtomicReference) v4;
                return;
            }
            Intrinsics.k("loginSubject");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f7601h0;
        if (bVar != null) {
            androidx.fragment.app.v f02 = f0();
            tl.j jVar = (tl.j) a2.p.e(f02, "requireActivity(...)", f02, bVar, tl.j.class);
            this.f7606m0 = jVar;
            androidx.lifecycle.t tVar = this.W;
            if (jVar != null) {
                tVar.a(jVar);
                r0.b bVar2 = this.f7601h0;
                if (bVar2 != null) {
                    androidx.fragment.app.v f03 = f0();
                    this.f7607n0 = (x0) a2.p.e(f03, "requireActivity(...)", f03, bVar2, x0.class);
                    tl.j jVar2 = this.f7606m0;
                    if (jVar2 != null) {
                        String storeId = v0();
                        String storeName = w0();
                        Intrinsics.checkNotNullParameter(storeId, "storeId");
                        Intrinsics.checkNotNullParameter(storeName, "storeName");
                        jVar2.S = storeId;
                        tl.c cVar = jVar2.f31740p;
                        wq.p<StoreMode> m02 = cVar.m0();
                        wq.o oVar = jVar2.f31745v;
                        ir.p g4 = m02.g(oVar);
                        wq.o oVar2 = jVar2.f31746w;
                        ir.t k10 = g4.k(oVar2);
                        Intrinsics.checkNotNullExpressionValue(k10, "subscribeOn(...)");
                        cr.g d5 = or.c.d(k10, or.c.f26909b, new tl.q(jVar2, storeId, storeName));
                        xq.a aVar = jVar2.f29715i;
                        or.a.a(d5, aVar);
                        f0 f0Var = new f0(cVar.E1().r(oVar).x(oVar2), new tl.r(jVar2));
                        Intrinsics.checkNotNullExpressionValue(f0Var, "map(...)");
                        or.a.a(or.c.h(f0Var, new tl.s(jVar2), null, new tl.t(jVar2), 2), aVar);
                        hr.l N2 = cVar.N2();
                        tl.u uVar = new tl.u(jVar2);
                        N2.getClass();
                        hr.h0 r10 = new f0(N2, uVar).x(oVar2).r(oVar);
                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                        or.a.a(or.c.h(r10, null, null, new tl.v(jVar2), 3), aVar);
                        yq.j jVar3 = tl.w.f31768a;
                        tr.a<List<tl.a>> aVar2 = jVar2.f31747x;
                        aVar2.getClass();
                        hr.h0 r11 = new f0(aVar2, jVar3).x(oVar2).r(oVar);
                        tl.x xVar = new tl.x(jVar2);
                        a.m mVar = ar.a.f6230e;
                        a.h hVar = ar.a.f6228c;
                        xq.b v4 = r11.v(xVar, mVar, hVar);
                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                        or.a.a(v4, aVar);
                        hr.k j10 = jVar2.f31741q.j().x(oVar2).r(oVar).j();
                        Intrinsics.checkNotNullExpressionValue(j10, "distinctUntilChanged(...)");
                        or.a.a(or.c.h(j10, null, null, new tl.y(jVar2), 3), aVar);
                        hr.h0 r12 = jVar2.J.x(oVar2).r(oVar);
                        Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                        or.a.a(or.c.h(r12, null, null, new tl.m(jVar2), 3), aVar);
                        h1.n nVar = jVar2.P;
                        h9.q qVar = jVar2.u;
                        nVar.s(qVar.q().isUnregistered());
                        hr.h0 r13 = qVar.k(true).x(oVar2).r(oVar);
                        Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                        or.a.a(or.c.h(r13, null, null, new tl.n(jVar2), 3), aVar);
                        tr.b<Boolean> bVar3 = qVar.K;
                        bVar3.getClass();
                        hr.a0 a0Var = new hr.a0(bVar3);
                        Intrinsics.checkNotNullExpressionValue(a0Var, "hide(...)");
                        xq.b v10 = a0Var.r(oVar).v(new tl.o(jVar2), mVar, hVar);
                        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                        or.a.a(v10, aVar);
                        tr.b<y9.g> bVar4 = qVar.L;
                        bVar4.getClass();
                        hr.a0 a0Var2 = new hr.a0(bVar4);
                        Intrinsics.checkNotNullExpressionValue(a0Var2, "hide(...)");
                        xq.b v11 = a0Var2.r(oVar).v(new tl.p(jVar2), mVar, hVar);
                        Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                        or.a.a(v11, aVar);
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                Intrinsics.k("viewModelFactory");
                throw null;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        super.K(bundle);
        lj.o.g(this, d.f7618a);
    }

    @Override // androidx.fragment.app.Fragment
    public final void L(@NotNull Menu menu, @NotNull MenuInflater inflater) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        inflater.inflate(R.menu.scan, menu);
    }

    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = ap.P;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        ap apVar = (ap) h1.v.Y(inflater, R.layout.fragment_storemode, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(apVar, "inflate(...)");
        this.f7608o0.b(this, f7599v0[0], apVar);
        lj.o.f(this).setSupportActionBar(t0().C);
        t0().C.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
        ap t02 = t0();
        tl.j jVar = this.f7606m0;
        if (jVar != null) {
            t02.o0(jVar);
            a0 a0Var = this.f7605l0;
            if (a0Var != null) {
                if (a0Var.e1()) {
                    g9.h u02 = u0();
                    e memberCallback = new e();
                    Intrinsics.checkNotNullParameter(memberCallback, "memberCallback");
                    u02.f14696d = memberCallback;
                }
                View view = t0().f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                return view;
            }
            Intrinsics.k("featureFlagsConfiguration");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v1, types: [xq.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f7609p0.d();
        this.f7613t0.dispose();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void R(boolean z10) {
        if (!z10) {
            lj.o.f(this).setSupportActionBar(t0().C);
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        int itemId = item.getItemId();
        if (itemId != 16908332) {
            if (itemId != R.id.tutorial) {
                return false;
            }
            fn.a aVar = this.f7600f0;
            if (aVar != null) {
                fn.a.S(aVar, aVar.f14020e.k0(), aVar.f14016a.getString(R.string.text_faq), null, null, null, 124);
            } else {
                Intrinsics.k("navigator");
                throw null;
            }
        } else {
            lj.o.f(this).onBackPressed();
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void T() {
        this.M = true;
        t0().D.f10509a.c();
    }

    /* JADX WARN: Code restructure failed: missing block: B:7:0x0013, code lost:
    
        if (r1 != false) goto L10;
     */
    @Override // androidx.fragment.app.Fragment
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void V() {
        Dialog dialog;
        boolean z10;
        boolean z11 = true;
        this.M = true;
        androidx.appcompat.app.b bVar = this.f7612s0;
        if (bVar != null) {
            if (bVar != null && !bVar.isShowing()) {
                z10 = true;
            } else {
                z10 = false;
            }
        }
        x0();
        co.a aVar = this.f7611r0;
        if (aVar == null || (dialog = aVar.f3505q0) == null || !dialog.isShowing()) {
            z11 = false;
        }
        this.f7610q0 = z11;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        hj.j jVar = this.g0;
        if (jVar != null) {
            hj.j.i(jVar, this, null, v0(), 22);
            tl.j jVar2 = this.f7606m0;
            if (jVar2 != null) {
                Resources x10 = x();
                Intrinsics.checkNotNullExpressionValue(x10, "getResources(...)");
                PagingAdapter pagingAdapter = new PagingAdapter(new co.s(jVar2, x10), false, 20);
                RecyclerView scanProductsRecyclerView = t0().K;
                Intrinsics.checkNotNullExpressionValue(scanProductsRecyclerView, "scanProductsRecyclerView");
                pagingAdapter.P(scanProductsRecyclerView);
                ap t02 = t0();
                t02.K.h(new b(k0.a(1), x().getInteger(R.integer.store_mode_list_column_num), pagingAdapter));
                an.r rVar = this.f7603j0;
                if (rVar != null) {
                    cr.k a10 = rVar.a();
                    xq.a aVar = this.f7609p0;
                    or.a.a(a10, aVar);
                    tl.j jVar3 = this.f7606m0;
                    if (jVar3 != null) {
                        tr.b<o1> bVar = jVar3.E;
                        bVar.getClass();
                        fr.e c10 = new hr.o(bVar).c(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(c10, "observeOn(...)");
                        or.a.a(or.c.i(c10, new p()), aVar);
                        tl.j jVar4 = this.f7606m0;
                        if (jVar4 != null) {
                            hr.h0 r10 = jVar4.D.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                            or.a.a(or.c.h(r10, null, null, new r(), 3), aVar);
                            tl.j jVar5 = this.f7606m0;
                            if (jVar5 != null) {
                                hr.h0 r11 = jVar5.f31747x.r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                                or.a.a(or.c.h(r11, null, null, new s(pagingAdapter, this), 3), aVar);
                                tl.j jVar6 = this.f7606m0;
                                if (jVar6 != null) {
                                    hr.h0 r12 = jVar6.f31748y.r(vq.b.a());
                                    Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                    or.a.a(or.c.h(r12, null, null, new t(), 3), aVar);
                                    tl.j jVar7 = this.f7606m0;
                                    if (jVar7 != null) {
                                        xq.b v4 = jVar7.s().r(vq.b.a()).v(new u(), ar.a.f6230e, ar.a.f6228c);
                                        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
                                        or.a.a(v4, aVar);
                                        tl.j jVar8 = this.f7606m0;
                                        if (jVar8 != null) {
                                            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
                                            or.a.a(or.c.h(a0.a.g(jVar8.L.i(3000L, timeUnit), "observeOn(...)"), null, null, new v(), 3), aVar);
                                            tl.j jVar9 = this.f7606m0;
                                            if (jVar9 != null) {
                                                or.a.a(or.c.h(a0.a.g(jVar9.f31749z.i(3000L, timeUnit), "observeOn(...)"), null, null, new w(), 3), aVar);
                                                tl.j jVar10 = this.f7606m0;
                                                if (jVar10 != null) {
                                                    hr.h0 r13 = jVar10.f31749z.r(vq.b.a());
                                                    Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
                                                    or.a.a(or.c.h(r13, null, null, new x(), 3), aVar);
                                                    tl.j jVar11 = this.f7606m0;
                                                    if (jVar11 != null) {
                                                        hr.h0 r14 = jVar11.A.r(vq.b.a());
                                                        Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
                                                        or.a.a(or.c.h(r14, null, null, new y(), 3), aVar);
                                                        tl.j jVar12 = this.f7606m0;
                                                        if (jVar12 != null) {
                                                            hr.h0 r15 = jVar12.B.r(vq.b.a());
                                                            Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                                                            or.a.a(or.c.h(r15, null, null, new f(), 3), aVar);
                                                            tl.j jVar13 = this.f7606m0;
                                                            if (jVar13 != null) {
                                                                hr.h0 r16 = jVar13.C.r(vq.b.a());
                                                                Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                                                                or.a.a(or.c.h(r16, null, null, new g(), 3), aVar);
                                                                tl.j jVar14 = this.f7606m0;
                                                                if (jVar14 != null) {
                                                                    hr.h0 r17 = jVar14.F.r(vq.b.a());
                                                                    Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                                                                    or.a.a(or.c.h(r17, null, null, new h(), 3), aVar);
                                                                    tl.j jVar15 = this.f7606m0;
                                                                    if (jVar15 != null) {
                                                                        hr.h0 r18 = jVar15.G.r(vq.b.a());
                                                                        Intrinsics.checkNotNullExpressionValue(r18, "observeOn(...)");
                                                                        or.a.a(or.c.h(r18, null, null, new i(), 3), aVar);
                                                                        tl.j jVar16 = this.f7606m0;
                                                                        if (jVar16 != null) {
                                                                            hr.h0 r19 = jVar16.H.r(vq.b.a());
                                                                            Intrinsics.checkNotNullExpressionValue(r19, "observeOn(...)");
                                                                            or.a.a(or.c.h(r19, null, null, new j(), 3), aVar);
                                                                            tl.j jVar17 = this.f7606m0;
                                                                            if (jVar17 != null) {
                                                                                Resources x11 = x();
                                                                                Intrinsics.checkNotNullExpressionValue(x11, "getResources(...)");
                                                                                or.a.a(or.c.h(k0.b(jVar17.J, x11), null, null, new k(), 3), aVar);
                                                                                tl.j jVar18 = this.f7606m0;
                                                                                if (jVar18 != null) {
                                                                                    hr.h0 r20 = jVar18.K.r(vq.b.a());
                                                                                    Intrinsics.checkNotNullExpressionValue(r20, "observeOn(...)");
                                                                                    or.a.a(or.c.h(r20, null, null, new l(), 3), aVar);
                                                                                    tl.j jVar19 = this.f7606m0;
                                                                                    if (jVar19 != null) {
                                                                                        tr.b<yr.l<Boolean, String, n9.c>> bVar2 = jVar19.u.A;
                                                                                        hr.s sVar = new hr.s(androidx.activity.b.b(bVar2, bVar2, "hide(...)").x(jVar19.f31746w).r(jVar19.f31745v), nd.d.f24380v);
                                                                                        Intrinsics.checkNotNullExpressionValue(sVar, "filter(...)");
                                                                                        hr.h0 r21 = sVar.r(vq.b.a());
                                                                                        Intrinsics.checkNotNullExpressionValue(r21, "observeOn(...)");
                                                                                        or.a.a(or.c.h(r21, null, null, new m(), 3), aVar);
                                                                                        tl.j jVar20 = this.f7606m0;
                                                                                        if (jVar20 != null) {
                                                                                            hr.h0 r22 = jVar20.I.r(vq.b.a());
                                                                                            Intrinsics.checkNotNullExpressionValue(r22, "observeOn(...)");
                                                                                            or.a.a(or.c.h(r22, null, null, new C0095n(), 3), aVar);
                                                                                            tl.j jVar21 = this.f7606m0;
                                                                                            if (jVar21 != null) {
                                                                                                hr.h0 r23 = jVar21.M.y(200L, timeUnit).r(vq.b.a());
                                                                                                Intrinsics.checkNotNullExpressionValue(r23, "observeOn(...)");
                                                                                                or.a.a(or.c.h(r23, null, null, new o(), 3), aVar);
                                                                                                tl.j jVar22 = this.f7606m0;
                                                                                                if (jVar22 != null) {
                                                                                                    hr.h0 r24 = jVar22.N.y(200L, timeUnit).r(vq.b.a());
                                                                                                    Intrinsics.checkNotNullExpressionValue(r24, "observeOn(...)");
                                                                                                    or.a.a(or.c.h(r24, null, null, new q(), 3), aVar);
                                                                                                    ap t03 = t0();
                                                                                                    t03.J.startAnimation(AnimationUtils.loadAnimation(g0(), R.anim.scan_grid));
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
        Intrinsics.k("firebaseAnalyticsManager");
        throw null;
    }

    @Override // sn.u
    public final void g(@NotNull Function0<Unit> changeTab) {
        Intrinsics.checkNotNullParameter(changeTab, "changeTab");
        if (this.f7610q0) {
            changeTab.invoke();
            return;
        }
        z zVar = new z(changeTab);
        b.a aVar = new b.a(g0(), R.style.CustomDialog);
        aVar.b(R.string.text_app_alert_leave_scanned_item_list);
        aVar.a(R.string.text_app_alert_transition_from_pco_screen);
        b.a negativeButton = aVar.setPositiveButton(R.string.text_ok, new j0(zVar, 4)).setNegativeButton(R.string.text_cancel, new co.e(0));
        negativeButton.f2134a.f2122n = new co.f(this, 0);
        androidx.appcompat.app.b create = negativeButton.create();
        create.setOnShowListener(new o9.b(2));
        Intrinsics.checkNotNullExpressionValue(create, "apply(...)");
        this.f7612s0 = create;
        create.show();
    }

    @Override // android.content.DialogInterface.OnDismissListener
    public final void onDismiss(DialogInterface dialogInterface) {
        ap t02 = t0();
        tl.j jVar = this.f7606m0;
        if (jVar != null) {
            t02.D.a(new tl.l(jVar));
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    public final ap t0() {
        return (ap) this.f7608o0.a(this, f7599v0[0]);
    }

    @NotNull
    public final g9.h u0() {
        g9.h hVar = this.f7604k0;
        if (hVar != null) {
            return hVar;
        }
        Intrinsics.k("paymentHelper");
        throw null;
    }

    public final String v0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("ARG_STORE_ID");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final String w0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("ARG_STORE_NAME");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }

    public final void x0() {
        if (!this.W.f3764d.isAtLeast(k.b.STARTED)) {
            return;
        }
        t0().D.f10509a.e();
        ap t02 = t0();
        tl.j jVar = this.f7606m0;
        if (jVar != null) {
            t02.D.a(new tl.l(jVar));
        } else {
            Intrinsics.k("viewModel");
            throw null;
        }
    }
}
