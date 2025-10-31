package com.uniqlo.ja.catalogue.view.mobile.reviewlist;

import android.os.Bundle;
import androidx.fragment.app.h0;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import h1.g;
import h1.v;
import i.c;
import jj.he0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kp.a;
import org.jetbrains.annotations.NotNull;
import zr.o;

/* compiled from: ReviewListActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class ReviewListActivity extends c implements a, he0 {

    /* renamed from: c, reason: collision with root package name */
    public static final /* synthetic */ int f11058c = 0;

    /* renamed from: a, reason: collision with root package name */
    public wi.a f11059a;

    /* renamed from: b, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f11060b;

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f11060b;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f11059a;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("reviewListFragNavController");
        throw null;
    }

    @Override // androidx.activity.k, android.app.Activity
    public final void onBackPressed() {
        if (getOnBackPressedDispatcher().h) {
            super.onBackPressed();
        } else {
            if (f().l()) {
                super.onBackPressed();
                return;
            }
            wi.a f10 = f();
            f10.f34280n.d(f10.f34271d);
        }
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.activity_review_list);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        wi.a aVar = new wi.a(supportFragmentManager, R.id.fragment_container);
        int i10 = uo.a.f32767f0;
        String productId = getIntent().getStringExtra("product_id");
        String priceGroup = "";
        if (productId == null) {
            productId = "";
        }
        String productName = getIntent().getStringExtra("product_name");
        if (productName == null) {
            productName = "";
        }
        String stringExtra = getIntent().getStringExtra("price_group");
        if (stringExtra != null) {
            priceGroup = stringExtra;
        }
        getIntent().getBooleanExtra("is_flower", false);
        getIntent().getBooleanExtra("write_review_available", false);
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(productName, "productName");
        Intrinsics.checkNotNullParameter(priceGroup, "priceGroup");
        aVar.p(o.b(new uo.a()));
        wi.a.k(aVar, bundle);
        this.f11059a = aVar;
    }

    @Override // androidx.activity.k, h0.e, android.app.Activity
    public final void onSaveInstanceState(@NotNull Bundle outState) {
        Intrinsics.checkNotNullParameter(outState, "outState");
        super.onSaveInstanceState(outState);
        wi.a aVar = this.f11059a;
        if (aVar != null) {
            aVar.m(outState);
        } else {
            Intrinsics.k("reviewListFragNavController");
            throw null;
        }
    }
}
