package com.uniqlo.ja.catalogue.view.mobile.deeplink;

import ag.x;
import an.a1;
import an.b1;
import an.m;
import an.n;
import android.content.Intent;
import android.content.UriMatcher;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.material.snackbar.SnackbarContentLayout;
import com.uniqlo.sg.catalogue.R;
import dagger.android.DispatchingAndroidInjector;
import fo.g2;
import h1.v;
import hr.h0;
import java.net.URLDecoder;
import java.util.Stack;
import jj.he0;
import jj.ke0;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import lj.d0;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import qf.o;
import sk.r;
import sn.u;
import vt.a;
import wi.a;

/* compiled from: DeepLinkActivity.kt */
@Metadata
/* loaded from: classes2.dex */
public final class DeepLinkActivity extends i.c implements kp.a, he0, a.c {

    /* renamed from: t, reason: collision with root package name */
    public static final /* synthetic */ int f10860t = 0;

    /* renamed from: a, reason: collision with root package name */
    public DispatchingAndroidInjector<Object> f10861a;

    /* renamed from: b, reason: collision with root package name */
    public fn.a f10862b;

    /* renamed from: c, reason: collision with root package name */
    public ke0 f10863c;

    /* renamed from: d, reason: collision with root package name */
    public k7.b f10864d;

    /* renamed from: e, reason: collision with root package name */
    public hj.a f10865e;

    /* renamed from: f, reason: collision with root package name */
    public hj.j f10866f;

    /* renamed from: i, reason: collision with root package name */
    public wi.a f10867i;

    /* renamed from: p, reason: collision with root package name */
    public ij.c f10868p;

    /* renamed from: q, reason: collision with root package name */
    public rk.i f10869q;

    /* renamed from: r, reason: collision with root package name */
    public lk.c f10870r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final xq.a f10871s = new xq.a();

    /* compiled from: DeepLinkActivity.kt */
    /* loaded from: classes2.dex */
    public static final class a extends an.k {

        /* renamed from: d, reason: collision with root package name */
        @NotNull
        public final fn.a f10872d;

        /* renamed from: e, reason: collision with root package name */
        public final boolean f10873e;

        /* renamed from: f, reason: collision with root package name */
        public final boolean f10874f;

        /* renamed from: g, reason: collision with root package name */
        @NotNull
        public final DeepLinkActivity f10875g;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public a(@NotNull fn.a navigator, @NotNull k7.b endpoint, boolean z10, boolean z11, @NotNull DeepLinkActivity activity) {
            super(endpoint, navigator, "");
            Intrinsics.checkNotNullParameter(navigator, "navigator");
            Intrinsics.checkNotNullParameter(endpoint, "endpoint");
            Intrinsics.checkNotNullParameter(activity, "activity");
            this.f10872d = navigator;
            this.f10873e = z10;
            this.f10874f = z11;
            this.f10875g = activity;
        }

        @Override // an.k, an.e2
        public final boolean a(int i10, @NotNull Uri webUri) {
            Intrinsics.checkNotNullParameter(webUri, "uri");
            int id2 = a1.HOME.getId();
            fn.a aVar = this.f10872d;
            if (i10 == id2) {
                fn.a.j(aVar, null, false, null, 7);
            } else if (i10 == a1.PRODUCT_DETAIL.getId()) {
                if (this.f10873e) {
                    return super.a(i10, webUri);
                }
                aVar.getClass();
                Intrinsics.checkNotNullParameter(webUri, "webUri");
                Intent intent = new Intent("android.intent.action.VIEW", webUri);
                intent.addFlags(268435456);
                intent.setPackage("com.android.chrome");
                if (!lj.i.j(aVar.f14016a, intent)) {
                    return super.a(i10, webUri);
                }
            } else if (i10 == a1.MEMBER.getId()) {
                fn.a.j(aVar, b1.f1312c, false, null, 6);
            } else {
                if (i10 == a1.SCAN.getId()) {
                    if (this.f10874f) {
                        super.a(i10, webUri);
                        return false;
                    }
                    aVar.u(sl.a.CAMERA_BARCODE_READER);
                    return false;
                }
                if (i10 == a1.IN_APP_MESSAGE.getId()) {
                    String uri = webUri.toString();
                    Intrinsics.checkNotNullExpressionValue(uri, "toString(...)");
                    String d5 = o0.d(uri, new Regex("https://.*"));
                    if (Intrinsics.a(d5, "")) {
                        vt.a.f33658a.g("The URI " + webUri + " is not supported.", new Object[0]);
                    } else {
                        Uri parse = Uri.parse(d5);
                        Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
                        aVar.U(parse, "");
                    }
                } else if (i10 == a1.WEB_HOME.getId()) {
                    fn.a.j(aVar, null, false, null, 7);
                } else {
                    if (i10 == a1.PAYMENT_STATUS.getId()) {
                        fn.a.T(this.f10872d, URLDecoder.decode(webUri.getQueryParameter("redirectUrl"), "utf-8"), this.f10875g.getString(R.string.text_cart), false, Boolean.TRUE, null, 360);
                        return false;
                    }
                    return super.a(i10, webUri);
                }
            }
            return true;
        }
    }

    /* compiled from: DeepLinkActivity.kt */
    /* loaded from: classes2.dex */
    public static final class b extends ms.j implements Function0<Unit> {
        public b() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Unit invoke() {
            DeepLinkActivity.this.finish();
            return Unit.f21786a;
        }
    }

    /* compiled from: DeepLinkActivity.kt */
    /* loaded from: classes2.dex */
    public static final class c extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final c f10877a = new c();

        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.c(it);
            te.c.a().c(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: DeepLinkActivity.kt */
    /* loaded from: classes2.dex */
    public static final class d extends ms.j implements Function0<Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final d f10878a = new d();

        public d() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final /* bridge */ /* synthetic */ Unit invoke() {
            return Unit.f21786a;
        }
    }

    /* compiled from: DeepLinkActivity.kt */
    /* loaded from: classes2.dex */
    public static final class e extends ms.j implements Function1<r, Unit> {
        public e() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(r rVar) {
            r rVar2 = rVar;
            o.a().b(Boolean.TRUE);
            nd.b bVar = rVar2.f31049a;
            int i10 = DeepLinkActivity.f10860t;
            DeepLinkActivity deepLinkActivity = DeepLinkActivity.this;
            hj.a.b(deepLinkActivity.t(), "Update", "Display", "UpdateDialog", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
            hj.j.t(deepLinkActivity.u(), "update_dialog", "display_dialog", "apk_download_complete_snackbar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
            bVar.a(rVar2.f31050b, deepLinkActivity);
            rk.i iVar = deepLinkActivity.f10869q;
            if (iVar != null) {
                iVar.f29765e.c4();
                return Unit.f21786a;
            }
            Intrinsics.k("flexibleUpdateViewModel");
            throw null;
        }
    }

    /* compiled from: DeepLinkActivity.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function1<Boolean, Unit> {
        public f() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            if (Intrinsics.a(bool, Boolean.TRUE)) {
                DeepLinkActivity deepLinkActivity = DeepLinkActivity.this;
                hj.a.b(deepLinkActivity.t(), "Update", "Display", "APKDownloadCompleteSnackbar", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                hj.j.t(deepLinkActivity.u(), "update_dialog", "display_dialog", "apk_download_complete_snackbar", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                ij.c cVar = deepLinkActivity.f10868p;
                if (cVar != null) {
                    Snackbar h = Snackbar.h(cVar.f15082e, R.string.text_app_update_snackbar_title, -2);
                    ((SnackbarContentLayout) h.f9442i.getChildAt(0)).getActionView().setTextColor(j0.a.getColor(deepLinkActivity, R.color.secondary_teal));
                    h.j(R.string.text_app_update_snackbar_button, new f4.o(deepLinkActivity, 7));
                    h.l();
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: DeepLinkActivity.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function1<Boolean, Unit> {
        public g() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            if (Intrinsics.a(bool, Boolean.TRUE)) {
                ij.c cVar = DeepLinkActivity.this.f10868p;
                if (cVar != null) {
                    Snackbar.h(cVar.f15082e, R.string.text_app_apk_downloading_snackbar_title, -2).l();
                } else {
                    Intrinsics.k("binding");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: DeepLinkActivity.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public final /* synthetic */ Uri f10882a;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public h(Uri uri) {
            super(1);
            this.f10882a = uri;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            vt.a.f33658a.b("The affiliate URI " + this.f10882a + " is not valid.", new Object[0]);
            return Unit.f21786a;
        }
    }

    /* compiled from: DeepLinkActivity.kt */
    /* loaded from: classes2.dex */
    public static final class i extends ms.j implements Function1<Uri, Unit> {
        public i() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Uri uri) {
            Uri it = uri;
            Intrinsics.checkNotNullParameter(it, "it");
            DeepLinkActivity.v(DeepLinkActivity.this, it, true);
            return Unit.f21786a;
        }
    }

    /* compiled from: DeepLinkActivity.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<Throwable, Unit> {

        /* renamed from: a, reason: collision with root package name */
        public static final j f10884a = new j();

        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Throwable th2) {
            Throwable it = th2;
            Intrinsics.checkNotNullParameter(it, "it");
            a.C0488a c0488a = vt.a.f33658a;
            it.printStackTrace();
            Unit unit = Unit.f21786a;
            c0488a.b("DeepLinkActivity " + unit, new Object[0]);
            return unit;
        }
    }

    /* compiled from: DeepLinkActivity.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<Boolean, Unit> {

        /* renamed from: b, reason: collision with root package name */
        public final /* synthetic */ Uri f10886b;

        /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
        public k(Uri uri) {
            super(1);
            this.f10886b = uri;
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            Uri uri = this.f10886b;
            Intrinsics.checkNotNullExpressionValue(uri, "$uri");
            Intrinsics.c(bool2);
            DeepLinkActivity.v(DeepLinkActivity.this, uri, bool2.booleanValue());
            return Unit.f21786a;
        }
    }

    public static void v(DeepLinkActivity deepLinkActivity, Uri uri, boolean z10) {
        deepLinkActivity.getClass();
        fn.a aVar = deepLinkActivity.f10862b;
        Boolean bool = null;
        if (aVar != null) {
            k7.b bVar = deepLinkActivity.f10864d;
            if (bVar != null) {
                Boolean valueOf = Boolean.valueOf(new m(new a(aVar, bVar, z10, false, deepLinkActivity)).a(uri));
                if (valueOf.booleanValue()) {
                    bool = valueOf;
                }
                if (bool != null) {
                    bool.booleanValue();
                    deepLinkActivity.finish();
                    return;
                }
                return;
            }
            Intrinsics.k("endpoint");
            throw null;
        }
        Intrinsics.k("navigator");
        throw null;
    }

    @Override // kp.a
    @NotNull
    public final dagger.android.a<Object> a() {
        DispatchingAndroidInjector<Object> dispatchingAndroidInjector = this.f10861a;
        if (dispatchingAndroidInjector != null) {
            return dispatchingAndroidInjector;
        }
        Intrinsics.k("androidInjector");
        throw null;
    }

    @Override // jj.he0
    @NotNull
    public final wi.a f() {
        wi.a aVar = this.f10867i;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("deepLinkFragNavController");
        throw null;
    }

    @Override // wi.a.c
    public final void i(@NotNull a.d transactionType) {
        Intrinsics.checkNotNullParameter(transactionType, "transactionType");
    }

    @Override // androidx.fragment.app.v, androidx.activity.k, android.app.Activity
    public final void onActivityResult(int i10, int i11, Intent intent) {
        super.onActivityResult(i10, i11, intent);
        if (i10 == 1) {
            if (i11 != -1) {
                if (i11 == 0) {
                    hj.a.b(t(), "Update", "Click", "CancelButton", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
                    hj.j.t(u(), "update_dialog", "click_button", "cancel", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                    return;
                }
                return;
            }
            hj.a.b(t(), "Update", "Click", "UpdateButton", 0L, null, null, null, null, null, null, null, null, null, null, 131064);
            hj.j.t(u(), "update_dialog", "click_button", "update", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
        }
    }

    @Override // androidx.activity.k, android.app.Activity
    public final void onBackPressed() {
        int i10;
        u uVar;
        if (getOnBackPressedDispatcher().h) {
            wi.a aVar = this.f10867i;
            if (aVar != null) {
                androidx.lifecycle.h f10 = aVar.f();
                if (f10 instanceof u) {
                    uVar = (u) f10;
                } else {
                    uVar = null;
                }
                if (uVar != null) {
                    uVar.g(new b());
                }
            } else {
                Intrinsics.k("deepLinkFragNavController");
                throw null;
            }
        }
        wi.a aVar2 = this.f10867i;
        if (aVar2 != null) {
            if (aVar2.f() instanceof g2) {
                x();
                return;
            }
            wi.a aVar3 = this.f10867i;
            if (aVar3 != null) {
                if (aVar3.f34277k.size() == 1) {
                    Stack<Fragment> g4 = aVar3.g();
                    if (g4 != null) {
                        i10 = g4.size();
                    } else {
                        i10 = 0;
                    }
                    if (i10 <= 2) {
                        finish();
                        finish();
                        return;
                    }
                }
                Stack<Fragment> g10 = aVar3.g();
                if (g10 != null && g10.size() > 2) {
                    wi.a aVar4 = this.f10867i;
                    if (aVar4 != null) {
                        aVar4.f34280n.d(aVar4.f34271d);
                        return;
                    } else {
                        Intrinsics.k("deepLinkFragNavController");
                        throw null;
                    }
                }
                finish();
                return;
            }
            Intrinsics.k("deepLinkFragNavController");
            throw null;
        }
        Intrinsics.k("deepLinkFragNavController");
        throw null;
    }

    /* JADX WARN: Code restructure failed: missing block: B:88:0x02ac, code lost:
    
        if (an.n.a(r2) == false) goto L132;
     */
    @Override // androidx.fragment.app.v, androidx.activity.k, h0.e, android.app.Activity
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final void onCreate(Bundle bundle) {
        Uri uri;
        String str;
        String str2;
        String str3;
        String str4;
        String str5;
        String str6;
        String str7;
        String str8;
        Uri uri2;
        boolean z10;
        super.onCreate(bundle);
        if ((getIntent().getFlags() & 1073741824) != 0) {
            startActivity(getIntent().cloneFilter());
            finish();
            return;
        }
        v c10 = h1.g.c(this, R.layout.activity_deep_link);
        Intrinsics.checkNotNullExpressionValue(c10, "setContentView(...)");
        this.f10868p = (ij.c) c10;
        ke0 ke0Var = this.f10863c;
        if (ke0Var != null) {
            this.f10869q = (rk.i) new r0(this, ke0Var).a(rk.i.class);
            ke0 ke0Var2 = this.f10863c;
            if (ke0Var2 != null) {
                this.f10870r = (lk.c) new r0(this, ke0Var2).a(lk.c.class);
                androidx.lifecycle.k lifecycle = getLifecycle();
                rk.i iVar = this.f10869q;
                if (iVar != null) {
                    lifecycle.a(iVar);
                    rk.i iVar2 = this.f10869q;
                    if (iVar2 != null) {
                        h0 r10 = iVar2.f29767i.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                        cr.k e10 = or.c.e(r10, c.f10877a, d.f10878a, new e());
                        xq.a aVar = this.f10871s;
                        or.a.a(e10, aVar);
                        rk.i iVar3 = this.f10869q;
                        if (iVar3 != null) {
                            h0 r11 = iVar3.f29768p.r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                            or.a.a(or.c.h(r11, null, null, new f(), 3), aVar);
                            rk.i iVar4 = this.f10869q;
                            if (iVar4 != null) {
                                h0 r12 = iVar4.f29769q.j().r(vq.b.a());
                                Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
                                or.a.a(or.c.h(r12, null, null, new g(), 3), aVar);
                                a.C0488a c0488a = vt.a.f33658a;
                                Intent intent = getIntent();
                                Intrinsics.checkNotNullExpressionValue(intent, "getIntent(...)");
                                c0488a.f(d0.a(intent), new Object[0]);
                                Intent intent2 = getIntent();
                                if (intent2 == null || (uri = intent2.getData()) == null) {
                                    uri = Uri.EMPTY;
                                }
                                Intrinsics.c(uri);
                                Uri referrer = getReferrer();
                                if (lj.k.c(uri)) {
                                    str = "startup_app_by_custom_url";
                                } else {
                                    str = "startup_app_by_universal_links_app_link";
                                }
                                UriMatcher uriMatcher = m.f1580b;
                                int b9 = m.a.b(uri);
                                if (b9 == a1.HOME.getId()) {
                                    str2 = "home";
                                } else if (b9 == a1.PRODUCT_DETAIL.getId()) {
                                    str2 = "pdp";
                                } else if (b9 == a1.FAVORITE_PRODUCTS.getId()) {
                                    str2 = "wishlist";
                                } else if (b9 == a1.SCAN.getId()) {
                                    str2 = "scan";
                                } else if (b9 == a1.PRODUCT_SEARCH.getId()) {
                                    str2 = "search_result";
                                } else if (b9 == a1.MESSAGES.getId()) {
                                    str2 = "message";
                                } else if (b9 == a1.COUPONS.getId()) {
                                    str2 = "coupon";
                                } else if (b9 == a1.MEMBER.getId()) {
                                    str2 = "membership";
                                } else if (n.a(uri)) {
                                    str2 = "affilate";
                                } else {
                                    str2 = "others";
                                }
                                String str9 = str2;
                                String queryParameter = uri.getQueryParameter("utm_source");
                                String str10 = "";
                                if (queryParameter == null) {
                                    str3 = "";
                                } else {
                                    str3 = queryParameter;
                                }
                                String queryParameter2 = uri.getQueryParameter("utm_medium");
                                if (queryParameter2 == null) {
                                    str4 = "";
                                } else {
                                    str4 = queryParameter2;
                                }
                                String queryParameter3 = uri.getQueryParameter("utm_campaign");
                                if (queryParameter3 == null) {
                                    str5 = "";
                                } else {
                                    str5 = queryParameter3;
                                }
                                String queryParameter4 = uri.getQueryParameter("utm_term");
                                if (queryParameter4 == null) {
                                    queryParameter4 = "";
                                }
                                String queryParameter5 = uri.getQueryParameter("utm_content");
                                if (queryParameter5 == null) {
                                    str6 = "";
                                } else {
                                    str6 = queryParameter5;
                                }
                                boolean z11 = true;
                                if (lj.k.c(uri)) {
                                    String host = uri.getHost();
                                    if (host != null) {
                                        str10 = host;
                                    }
                                    str7 = queryParameter4;
                                    String path = uri.getPath();
                                    if (path != null && path.length() != 0) {
                                        z10 = false;
                                    } else {
                                        z10 = true;
                                    }
                                    if (!z10) {
                                        str10 = a0.f.h(str10, path);
                                    }
                                } else {
                                    str7 = queryParameter4;
                                    String path2 = uri.getPath();
                                    if (path2 != null) {
                                        str10 = path2;
                                    }
                                }
                                hj.j u = u();
                                if (referrer != null) {
                                    str8 = referrer.getHost();
                                } else {
                                    str8 = null;
                                }
                                String str11 = str10;
                                String str12 = str5;
                                Uri uri3 = uri;
                                String str13 = str4;
                                x.l(str, "action", str9, "label", str11, "urlPath");
                                Bundle a10 = r0.d.a(new Pair("ua_event_category", "deep_link"), new Pair("ua_event_action", str), new Pair("ua_event_label", str9), new Pair("url_path", str11));
                                if (o0.f(str3)) {
                                    a10.putString("utm_source", str3);
                                }
                                if (o0.f(str13)) {
                                    a10.putString("utm_medium", str13);
                                }
                                if (o0.f(str12)) {
                                    a10.putString("utm_campaign", str12);
                                }
                                if (o0.f(str7)) {
                                    a10.putString("utm_term", str7);
                                }
                                if (o0.f(str6)) {
                                    a10.putString("utm_content", str6);
                                }
                                if (o0.f(str8)) {
                                    a10.putString("referrer_domain", str8);
                                }
                                u.d(a10, "ua_event");
                                if (!lj.k.c(uri3)) {
                                    uri2 = uri3;
                                    if (!n.c(uri2, a1.PRODUCT_DETAIL)) {
                                        if (!n.c(uri2, a1.PAYMENT_STATUS)) {
                                            if (!n.c(uri2, a1.MEMBER)) {
                                                if (!n.c(uri2, a1.IN_APP_MESSAGE)) {
                                                }
                                            }
                                        }
                                    }
                                } else {
                                    uri2 = uri3;
                                }
                                z11 = false;
                                if (z11) {
                                    c0488a.g("The URI " + uri2 + " is not supported.", new Object[0]);
                                    finish();
                                    return;
                                }
                                if (n.a(uri2)) {
                                    lk.c cVar = this.f10870r;
                                    if (cVar != null) {
                                        Intrinsics.checkNotNullParameter(uri2, "uri");
                                        cVar.f22557p.Z(uri2);
                                        w(bundle);
                                        lk.c cVar2 = this.f10870r;
                                        if (cVar2 != null) {
                                            or.a.a(or.c.h(cVar2.f22557p.I2(), new h(uri2), null, new i(), 2), aVar);
                                            return;
                                        } else {
                                            Intrinsics.k("deeplinkViewModel");
                                            throw null;
                                        }
                                    }
                                    Intrinsics.k("deeplinkViewModel");
                                    throw null;
                                }
                                w(bundle);
                                lk.c cVar3 = this.f10870r;
                                if (cVar3 != null) {
                                    cVar3.f22557p.S1();
                                    lk.c cVar4 = this.f10870r;
                                    if (cVar4 != null) {
                                        or.a.a(or.c.h(cVar4.f22558q, j.f10884a, null, new k(uri2), 2), aVar);
                                        return;
                                    } else {
                                        Intrinsics.k("deeplinkViewModel");
                                        throw null;
                                    }
                                }
                                Intrinsics.k("deeplinkViewModel");
                                throw null;
                            }
                            Intrinsics.k("flexibleUpdateViewModel");
                            throw null;
                        }
                        Intrinsics.k("flexibleUpdateViewModel");
                        throw null;
                    }
                    Intrinsics.k("flexibleUpdateViewModel");
                    throw null;
                }
                Intrinsics.k("flexibleUpdateViewModel");
                throw null;
            }
            Intrinsics.k("viewModelFactory");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // i.c, androidx.fragment.app.v, android.app.Activity
    public final void onDestroy() {
        this.f10871s.d();
        super.onDestroy();
    }

    @NotNull
    public final hj.a t() {
        hj.a aVar = this.f10865e;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("analyticsManager");
        throw null;
    }

    @NotNull
    public final hj.j u() {
        hj.j jVar = this.f10866f;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.k("firebaseAnalyticsManager");
        throw null;
    }

    public final void w(Bundle bundle) {
        androidx.fragment.app.h0 supportFragmentManager = getSupportFragmentManager();
        Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
        ij.c cVar = this.f10868p;
        if (cVar != null) {
            wi.a aVar = new wi.a(supportFragmentManager, cVar.C.getId());
            aVar.f34274g = this;
            aVar.p(zr.o.b(new ep.b()));
            wi.a.k(aVar, bundle);
            this.f10867i = aVar;
            return;
        }
        Intrinsics.k("binding");
        throw null;
    }

    public final void x() {
        wi.a aVar = this.f10867i;
        if (aVar != null) {
            if (aVar.f() instanceof g2) {
                wi.a aVar2 = this.f10867i;
                if (aVar2 != null) {
                    Fragment f10 = aVar2.f();
                    Intrinsics.d(f10, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.view.mobile.product.ProductParentFragment");
                    wi.a aVar3 = ((g2) f10).f14081f0;
                    if (aVar3 != null) {
                        try {
                            aVar3.f34280n.d(aVar3.f34271d);
                            return;
                        } catch (Exception unused) {
                            wi.a aVar4 = this.f10867i;
                            if (aVar4 != null) {
                                if (!aVar4.l()) {
                                    wi.a aVar5 = this.f10867i;
                                    if (aVar5 != null) {
                                        aVar5.f34280n.d(aVar5.f34271d);
                                        return;
                                    } else {
                                        Intrinsics.k("deepLinkFragNavController");
                                        throw null;
                                    }
                                }
                                return;
                            }
                            Intrinsics.k("deepLinkFragNavController");
                            throw null;
                        }
                    }
                    return;
                }
                Intrinsics.k("deepLinkFragNavController");
                throw null;
            }
            return;
        }
        Intrinsics.k("deepLinkFragNavController");
        throw null;
    }

    @Override // wi.a.c
    public final void c() {
    }
}
