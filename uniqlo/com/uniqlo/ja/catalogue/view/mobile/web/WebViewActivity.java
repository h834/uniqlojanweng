package com.uniqlo.ja.catalogue.view.mobile.web;

import android.os.Bundle;
import androidx.fragment.app.h0;
import com.uniqlo.ja.catalogue.view.mobile.web.a;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import h1.g;
import h1.v;
import i.c;
import ij.w;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import ms.j;
import org.jetbrains.annotations.NotNull;
import yr.d;
import yr.e;

/* compiled from: WebViewActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class WebViewActivity extends c implements kp.a {

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f11095a;

    /* renamed from: b, reason: collision with root package name */
    public w f11096b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final d f11097c = e.a(new b());

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final d f11098d = e.a(new a());

    /* compiled from: WebViewActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a extends j implements Function0<String> {
        public a() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return WebViewActivity.this.getIntent().getStringExtra("key_web_view_title");
        }
    }

    /* compiled from: WebViewActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends j implements Function0<String> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            return WebViewActivity.this.getIntent().getStringExtra("key_request_url");
        }
    }

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f11095a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    public final void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        v c10 = g.c(this, R.layout.activity_webview);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        this.f11096b = (w) c10;
        String str = (String) this.f11097c.getValue();
        if (str != null) {
            int i10 = com.uniqlo.ja.catalogue.view.mobile.web.a.T0;
            com.uniqlo.ja.catalogue.view.mobile.web.a a10 = a.C0147a.a(str, (String) this.f11098d.getValue(), "", "", false);
            h0 supportFragmentManager = getSupportFragmentManager();
            androidx.fragment.app.a e10 = a0.a.e(supportFragmentManager, supportFragmentManager);
            w wVar = this.f11096b;
            if (wVar != null) {
                e10.d(wVar.C.getId(), a10, null, 1);
                e10.g();
            } else {
                Intrinsics.k("binding");
                throw null;
            }
        }
    }
}
