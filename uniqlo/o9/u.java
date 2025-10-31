package o9;

import android.content.Context;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.h0;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import g9.h;
import i9.c2;
import java.util.concurrent.TimeUnit;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PayWebFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class u extends g9.a implements j9.c {

    /* renamed from: l0, reason: collision with root package name */
    public static final /* synthetic */ int f25751l0 = 0;
    public g9.h g0;

    /* renamed from: h0, reason: collision with root package name */
    public r0.b f25752h0;

    /* renamed from: i0, reason: collision with root package name */
    public c2 f25753i0;

    /* renamed from: j0, reason: collision with root package name */
    public v f25754j0;

    /* renamed from: k0, reason: collision with root package name */
    @NotNull
    public final xq.a f25755k0 = new xq.a();

    /* compiled from: PayWebFragment.kt */
    /* loaded from: classes.dex */
    public static final class a {
        @NotNull
        public static u a(@NotNull String url, @NotNull String title, boolean z10) {
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(title, "title");
            u uVar = new u();
            Bundle bundle = new Bundle(3);
            bundle.putString("url", url);
            bundle.putString("title", title);
            bundle.putBoolean("show_onboarding_start_button", z10);
            uVar.k0(bundle);
            return uVar;
        }
    }

    /* compiled from: PayWebFragment.kt */
    /* loaded from: classes.dex */
    public static final class b extends ms.j implements Function1<y9.g, Unit> {
        public b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(y9.g gVar) {
            s sVar;
            u uVar = u.this;
            g9.h hVar = uVar.g0;
            if (hVar != null) {
                h.a aVar = hVar.f14694b;
                if (aVar != null) {
                    aVar.a("uniqlo_pay", "uniqlo_pay_registration", "registration_start_button");
                }
                g9.h hVar2 = uVar.g0;
                if (hVar2 != null) {
                    hVar2.c("UqpayStartRegistaration");
                    v0.h f02 = uVar.f0();
                    if (f02 instanceof s) {
                        sVar = (s) f02;
                    } else {
                        sVar = null;
                    }
                    if (sVar != null) {
                        int j10 = sVar.j();
                        h0 supportFragmentManager = uVar.f0().getSupportFragmentManager();
                        supportFragmentManager.getClass();
                        androidx.fragment.app.a aVar2 = new androidx.fragment.app.a(supportFragmentManager);
                        aVar2.e(j10, new r9.f(), null);
                        aVar2.g();
                    }
                    return Unit.f21786a;
                }
                Intrinsics.k("paymentHelper");
                throw null;
            }
            Intrinsics.k("paymentHelper");
            throw null;
        }
    }

    static {
        new a();
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        String title;
        boolean z10;
        String screenName;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.f25752h0;
        if (bVar != null) {
            v vVar = (v) new r0(this, bVar).a(v.class);
            this.f25754j0 = vVar;
            if (vVar != null) {
                String url = t0();
                Bundle bundle = this.f3302i;
                if (bundle != null) {
                    title = bundle.getString("title");
                } else {
                    title = null;
                }
                if (title == null) {
                    title = "";
                }
                Bundle bundle2 = this.f3302i;
                boolean z11 = false;
                if (bundle2 != null) {
                    z10 = bundle2.getBoolean("show_onboarding_start_button");
                } else {
                    z10 = false;
                }
                Intrinsics.checkNotNullParameter(url, "url");
                Intrinsics.checkNotNullParameter(title, "title");
                vVar.f25758q.s(url);
                vVar.f25759r.s(title);
                h1.n nVar = vVar.f25760s;
                if (vVar.f25757p.s()) {
                    z10 = false;
                }
                nVar.s(z10);
                String t02 = t0();
                if (Intrinsics.a(t02, y(R.string.lib_payment_membership_payment_tutorial_details_web_url))) {
                    Bundle bundle3 = this.f3302i;
                    if (bundle3 != null) {
                        z11 = bundle3.getBoolean("show_onboarding_start_button");
                    }
                    if (z11) {
                        screenName = "UqpayLandingpage (webview)";
                    } else {
                        screenName = "UqpayHowtouse (webview)";
                    }
                } else if (Intrinsics.a(t02, y(R.string.lib_payment_onboarding_terms_of_use_web_url))) {
                    screenName = "UqpayTermsofuse (webview)";
                } else if (Intrinsics.a(t02, y(R.string.lib_payment_setting_contact_us_web_url))) {
                    screenName = "UqpayFaq (webview)";
                } else {
                    screenName = null;
                }
                if (screenName != null) {
                    g9.h hVar = this.g0;
                    if (hVar != null) {
                        Intrinsics.checkNotNullParameter(screenName, "screenName");
                        h.a aVar = hVar.f14694b;
                        if (aVar != null) {
                            aVar.d(screenName);
                            return;
                        }
                        return;
                    }
                    Intrinsics.k("paymentHelper");
                    throw null;
                }
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = c2.G;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        c2 c2Var = (c2) h1.v.Y(inflater, R.layout.lib_payment_fragment_pay_web, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(c2Var, "inflate(...)");
        v vVar = this.f25754j0;
        if (vVar != null) {
            c2Var.n0(vVar);
            this.f25753i0 = c2Var;
            i.c cVar = (i.c) f0();
            c2 c2Var2 = this.f25753i0;
            if (c2Var2 != null) {
                cVar.setSupportActionBar(c2Var2.D);
                i.a supportActionBar = cVar.getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.m(true);
                }
                c2 c2Var3 = this.f25753i0;
                if (c2Var3 != null) {
                    WebView webView = c2Var3.E;
                    Intrinsics.checkNotNullExpressionValue(webView, "webView");
                    webView.setWebViewClient(new WebViewClient());
                    webView.getSettings().setCacheMode(-1);
                    webView.getSettings().setDomStorageEnabled(true);
                    webView.getSettings().setJavaScriptEnabled(true);
                    webView.getSettings().setLoadWithOverviewMode(true);
                    webView.getSettings().setUseWideViewPort(true);
                    webView.getSettings().setSupportZoom(true);
                    webView.getSettings().setBuiltInZoomControls(true);
                    webView.getSettings().setDisplayZoomControls(false);
                    c2 c2Var4 = this.f25753i0;
                    if (c2Var4 != null) {
                        return c2Var4.f15082e;
                    }
                    Intrinsics.k("binding");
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

    @Override // androidx.fragment.app.Fragment
    public final void O() {
        this.f25755k0.d();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        boolean z10;
        h0 supportFragmentManager;
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() != 16908332) {
            return false;
        }
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            z10 = bundle.getBoolean("show_onboarding_start_button");
        } else {
            z10 = false;
        }
        if (z10) {
            androidx.fragment.app.v s10 = s();
            if (s10 != null) {
                s10.setResult(0);
            }
            androidx.fragment.app.v s11 = s();
            if (s11 != null) {
                s11.finish();
            }
        } else {
            androidx.fragment.app.v s12 = s();
            if (s12 != null && (supportFragmentManager = s12.getSupportFragmentManager()) != null) {
                supportFragmentManager.P();
            }
        }
        return true;
    }

    @Override // androidx.fragment.app.Fragment
    public final void V() {
        this.M = true;
        if (Intrinsics.a(t0(), y(R.string.lib_payment_membership_payment_tutorial_details_web_url))) {
            g9.h hVar = this.g0;
            if (hVar != null) {
                Intrinsics.checkNotNullParameter("uqpay/about", "screenName");
                h.a aVar = hVar.f14694b;
                if (aVar != null) {
                    aVar.d("uqpay/about");
                    return;
                }
                return;
            }
            Intrinsics.k("paymentHelper");
            throw null;
        }
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        v vVar = this.f25754j0;
        if (vVar != null) {
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            hr.h0 r10 = vVar.f25761t.h(200L, timeUnit).y(200L, timeUnit).r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, new b(), 3), this.f25755k0);
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    public final String t0() {
        String str;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            str = bundle.getString("url");
        } else {
            str = null;
        }
        if (str == null) {
            return "";
        }
        return str;
    }
}
