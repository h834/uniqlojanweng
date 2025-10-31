package com.uniqlo.ja.catalogue.view.mobile.productsearch;

import android.os.Bundle;
import androidx.fragment.app.h0;
import androidx.lifecycle.h;
import com.uniqlo.ja.catalogue.view.mobile.productsearch.a;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import h1.g;
import h1.v;
import i.c;
import ij.o;
import jj.he0;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import sn.u;
import zl.n;

/* compiled from: ProductSearchActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ProductSearchActivity extends c implements kp.a, he0 {

    /* renamed from: d, reason: collision with root package name */
    public static final /* synthetic */ int f11031d = 0;

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f11032a;

    /* renamed from: b, reason: collision with root package name */
    public wi.a f11033b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final xq.a f11034c = new xq.a();

    /* compiled from: ProductSearchActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function0<Unit> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            wi.a f10 = ProductSearchActivity.this.f();
            f10.b(f10.f34271d);
            return Unit.f21786a;
        }
    }

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f11032a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f11033b;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("productSearchFragNavController");
        throw null;
    }

    @Override // androidx.activity.k, android.app.Activity
    public final void onBackPressed() {
        u uVar;
        if (getOnBackPressedDispatcher().h) {
            h f10 = f().f();
            Unit unit = null;
            if (f10 instanceof u) {
                uVar = (u) f10;
            } else {
                uVar = null;
            }
            if (uVar != null) {
                uVar.g(new a());
                unit = Unit.f21786a;
            }
            if (unit == null) {
                super.onBackPressed();
                return;
            }
            return;
        }
        if (f().l()) {
            super.onBackPressed();
            return;
        }
        wi.a f11 = f();
        f11.f34280n.d(f11.f34271d);
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.activity_product_search);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        Intrinsics.checkNotNullParameter((o) c10, "<set-?>");
        h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        wi.a aVar = new wi.a(supportFragmentManager, R.id.fragment_container);
        int i10 = com.uniqlo.ja.catalogue.view.mobile.productsearch.a.D0;
        aVar.p(zr.o.b(a.C0144a.a(getIntent().getBooleanExtra("from_deep_link", false), (n.a) getIntent().getSerializableExtra("preset_aggregations"), String.valueOf(Math.random()))));
        wi.a.k(aVar, bundle);
        this.f11033b = aVar;
    }

    @Override // i.c, androidx.fragment.app.v, android.app.Activity
    public final void onDestroy() {
        this.f11034c.d();
        super.onDestroy();
    }

    @Override // androidx.activity.k, h0.e, android.app.Activity
    public final void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        wi.a aVar = this.f11033b;
        if (aVar != null) {
            aVar.m(outState);
        } else {
            Intrinsics.k("productSearchFragNavController");
            throw null;
        }
    }
}
