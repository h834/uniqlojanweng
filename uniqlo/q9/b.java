package q9;

import android.content.Context;
import android.graphics.Bitmap;
import android.net.Uri;
import android.os.Bundle;
import android.util.Base64;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.ValueCallback;
import android.webkit.WebResourceRequest;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.a1;
import androidx.fragment.app.h0;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.facebook.stetho.common.Utf8Charset;
import com.facebook.stetho.server.http.HttpHeaders;
import com.uniqlo.sg.catalogue.R;
import cr.k;
import i9.w1;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URLDecoder;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import js.j;
import k9.n;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import kotlin.text.r;
import l7.q;
import org.jetbrains.annotations.NotNull;
import q8.v0;
import vt.a;
import w7.s;

/* compiled from: DPayRegistrationWebFragment.kt */
@Metadata
/* loaded from: classes.dex */
public final class b extends g9.a implements j9.c {

    /* renamed from: m0, reason: collision with root package name */
    public static final /* synthetic */ int f28284m0 = 0;
    public r0.b g0;

    /* renamed from: h0, reason: collision with root package name */
    public v0 f28285h0;

    /* renamed from: i0, reason: collision with root package name */
    public w1 f28286i0;

    /* renamed from: j0, reason: collision with root package name */
    public g f28287j0;

    /* renamed from: k0, reason: collision with root package name */
    public String f28288k0;

    /* renamed from: l0, reason: collision with root package name */
    @NotNull
    public final xq.a f28289l0 = new xq.a();

    /* compiled from: DPayRegistrationWebFragment.kt */
    /* loaded from: classes.dex */
    public final class a extends WebViewClient {
        public a() {
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            boolean z10;
            Object obj;
            String str2;
            super.onPageFinished(webView, str);
            vt.a.f33658a.f(a0.a.k("onPageFinished ", str), new Object[0]);
            if (str != null && str.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return;
            }
            b bVar = b.this;
            g gVar = bVar.f28287j0;
            if (gVar != null) {
                gVar.f14665e.u();
                if (r.q(str, "/reception_completion", false)) {
                    Iterator it = r.L(str, new String[]{"#"}).iterator();
                    while (true) {
                        if (it.hasNext()) {
                            obj = it.next();
                            if (r.q((String) obj, "sStkn", false)) {
                                break;
                            }
                        } else {
                            obj = null;
                            break;
                        }
                    }
                    String str3 = (String) obj;
                    if (str3 != null) {
                        str2 = r.O(str3, "=", str3);
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        g gVar2 = bVar.f28287j0;
                        if (gVar2 != null) {
                            String docomoSpecifiedParameter = URLDecoder.decode(str2, "utf-8");
                            Intrinsics.checkNotNullExpressionValue(docomoSpecifiedParameter, "decode(...)");
                            Intrinsics.checkNotNullParameter(docomoSpecifiedParameter, "docomoSpecifiedParameter");
                            xq.b m4 = gVar2.f28298q.a(new k9.d("D_PAY", null, null, null, new n(docomoSpecifiedParameter), 14), true).g(new d(gVar2)).f(new q(gVar2, 6)).l().m();
                            Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                            or.a.a(m4, gVar2.f14664d);
                            return;
                        }
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                    return;
                }
                if (r.q(str, "/authentication_cancellation", false) || r.q(str, "/payment_cancellation", false) || r.q(str, "/abnormality", false)) {
                    b.t0(bVar);
                    return;
                }
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            super.onPageStarted(webView, str, bitmap);
            vt.a.f33658a.f(a0.a.k("onPageStarted ", str), new Object[0]);
            b bVar = b.this;
            if (webView != null) {
                InputStream open = bVar.x().getAssets().open("intercept_param.js");
                Intrinsics.checkNotNullExpressionValue(open, "open(...)");
                webView.evaluateJavascript(j.b(new InputStreamReader(open, Charsets.UTF_8)), null);
            }
            g gVar = bVar.f28287j0;
            if (gVar != null) {
                gVar.f14665e.s(true);
            } else {
                Intrinsics.k("viewModel");
                throw null;
            }
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            Uri uri;
            Uri uri2;
            String str;
            boolean z10;
            String url;
            if (webView != null && (url = webView.getUrl()) != null) {
                Intrinsics.checkNotNullExpressionValue(Uri.parse(url), "parse(this)");
            }
            a.C0488a c0488a = vt.a.f33658a;
            StringBuilder sb2 = new StringBuilder("shouldOverrideUrlLoading ");
            if (webResourceRequest != null) {
                uri = webResourceRequest.getUrl();
            } else {
                uri = null;
            }
            sb2.append(uri);
            c0488a.f(sb2.toString(), new Object[0]);
            if (webResourceRequest != null) {
                uri2 = webResourceRequest.getUrl();
            } else {
                uri2 = null;
            }
            if (uri2 == null) {
                return false;
            }
            String uri3 = uri2.toString();
            Intrinsics.checkNotNullExpressionValue(uri3, "toString(...)");
            if (!r.q(uri3, "https://www.uniqlo.com/jp/ja/uqpay/dpay/interface/authentication_result_acquisition", false)) {
                return false;
            }
            String code = uri2.getQueryParameter("code");
            if (code == null) {
                str = "";
            } else {
                str = code;
            }
            c0488a.f("shouldOverrideUrlLoading ".concat(str), new Object[0]);
            if (code != null && code.length() != 0) {
                z10 = false;
            } else {
                z10 = true;
            }
            if (z10) {
                return false;
            }
            g gVar = b.this.f28287j0;
            if (gVar != null) {
                Intrinsics.checkNotNullParameter(code, "code");
                gVar.f14665e.s(true);
                h9.b bVar = gVar.f28297p;
                bVar.getClass();
                Intrinsics.checkNotNullParameter(code, "code");
                LinkedHashMap headers = new LinkedHashMap();
                StringBuilder sb3 = new StringBuilder("Basic ");
                byte[] bytes = "6483rgvh001:J6C5ejpSnjWNjSBbVPafHEEEKAa6avvD".getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                sb3.append(Base64.encodeToString(bytes, 2));
                headers.put("Authorization", sb3.toString());
                headers.put(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");
                headers.put("Host", "conf.uw.docomo.ne.jp");
                headers.put("Cookie", "chkck=docomo");
                headers.put(HttpHeaders.CONTENT_LENGTH, "0");
                h9.c cVar = bVar.f15633a;
                cVar.getClass();
                Intrinsics.checkNotNullParameter(headers, "headers");
                Intrinsics.checkNotNullParameter("authorization_code", "grantType");
                Intrinsics.checkNotNullParameter(code, "code");
                Intrinsics.checkNotNullParameter("https://www.uniqlo.com/jp/ja/uqpay/dpay/interface/authentication_result_acquisition", "redirectUrl");
                ir.n nVar = new ir.n(new ir.d(s.d(cVar.f15636a.a(headers, "authorization_code", code, "https://www.uniqlo.com/jp/ja/uqpay/dpay/interface/authentication_result_acquisition"), cVar.f15637b), h9.a.f15631a), b8.a.f6663b);
                Intrinsics.checkNotNullExpressionValue(nVar, "map(...)");
                xq.b i10 = new ir.f(new ir.h(nVar, new e(gVar)), new f(gVar)).i();
                Intrinsics.checkNotNullExpressionValue(i10, "subscribe(...)");
                or.a.a(i10, gVar.f14664d);
                return true;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: DPayRegistrationWebFragment.kt */
    /* renamed from: q9.b$b, reason: collision with other inner class name */
    /* loaded from: classes.dex */
    public static final class C0383b extends ms.j implements Function1<String, Unit> {
        public C0383b() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            Intrinsics.c(str2);
            int i10 = b.f28284m0;
            b bVar = b.this;
            bVar.getClass();
            StringBuilder sb2 = new StringBuilder("sTerkn=");
            sb2.append(URLEncoder.encode("01", Utf8Charset.NAME));
            sb2.append("&sSpcd=");
            String str3 = bVar.f28288k0;
            if (str3 != null) {
                sb2.append(URLEncoder.encode(str3, Utf8Charset.NAME));
                sb2.append("&sCptok=");
                sb2.append(URLEncoder.encode(str2, Utf8Charset.NAME));
                String sb3 = sb2.toString();
                w1 w1Var = bVar.f28286i0;
                if (w1Var != null) {
                    byte[] bytes = sb3.getBytes(Charsets.UTF_8);
                    Intrinsics.checkNotNullExpressionValue(bytes, "getBytes(...)");
                    w1Var.F.postUrl("https://payment1.smt.docomo.ne.jp/smph/trade/s/gabepad1.srv", bytes);
                    return Unit.f21786a;
                }
                Intrinsics.k("binding");
                throw null;
            }
            Intrinsics.k("docomoSiteId");
            throw null;
        }
    }

    /* compiled from: DPayRegistrationWebFragment.kt */
    /* loaded from: classes.dex */
    public static final class c extends ms.j implements Function1<Boolean, Unit> {
        public c() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            Intrinsics.c(bool2);
            boolean booleanValue = bool2.booleanValue();
            b bVar = b.this;
            if (booleanValue) {
                v s10 = bVar.s();
                if (s10 != null) {
                    s10.setResult(-1);
                }
                v s11 = bVar.s();
                if (s11 != null) {
                    s11.finish();
                }
            } else {
                v s12 = bVar.s();
                if (s12 != null) {
                    s12.finish();
                }
                b.t0(bVar);
            }
            return Unit.f21786a;
        }
    }

    public static final void t0(b fragment) {
        fragment.getClass();
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Bundle bundle = new Bundle();
        h0 t7 = fragment.t();
        if (t7 == null) {
            t7 = null;
        }
        if (t7 != null) {
            a1 A = fragment.A();
            bundle.putInt("title", R.string.text_uqpay_error_title);
            bundle.putInt("message", R.string.text_uqpay_payment_d_pay_registration_error);
            t7.c0("positive_listener", A, new a1.d(new q9.c(fragment), 7));
            bundle.putInt("positive_label", R.string.text_ok);
            e9.a aVar = new e9.a();
            aVar.k0(bundle);
            h0 t10 = fragment.t();
            Intrinsics.checkNotNullExpressionValue(t10, "getChildFragmentManager(...)");
            l9.e.a(aVar, t10, "");
            return;
        }
        throw new IllegalStateException("Required value was null.");
    }

    @Override // androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        l0();
        r0.b bVar = this.g0;
        if (bVar != null) {
            this.f28287j0 = (g) new r0(this, bVar).a(g.class);
        } else {
            Intrinsics.k("viewModelFactory");
            throw null;
        }
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    @NotNull
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        String str;
        String url;
        String title;
        String str2;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = w1.H;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        w1 w1Var = (w1) h1.v.Y(inflater, R.layout.lib_payment_fragment_dpay_registration_web, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(w1Var, "inflate(...)");
        g gVar = this.f28287j0;
        if (gVar != null) {
            w1Var.n0(gVar);
            this.f28286i0 = w1Var;
            i.c cVar = (i.c) f0();
            w1 w1Var2 = this.f28286i0;
            if (w1Var2 != null) {
                cVar.setSupportActionBar(w1Var2.E);
                i.a supportActionBar = cVar.getSupportActionBar();
                if (supportActionBar != null) {
                    supportActionBar.m(true);
                }
                v0 v0Var = this.f28285h0;
                if (v0Var != null) {
                    String str3 = v0Var.get();
                    if (!Intrinsics.a(str3, "4") && Intrinsics.a(str3, "2")) {
                        str = "00073712602";
                    } else {
                        str = "00073712601";
                    }
                    this.f28288k0 = str;
                    w1 w1Var3 = this.f28286i0;
                    if (w1Var3 != null) {
                        WebView webView = w1Var3.F;
                        Intrinsics.checkNotNullExpressionValue(webView, "webView");
                        webView.setWebViewClient(new a());
                        webView.getSettings().setDomStorageEnabled(true);
                        webView.getSettings().setJavaScriptEnabled(true);
                        webView.getSettings().setLoadWithOverviewMode(true);
                        webView.getSettings().setUseWideViewPort(true);
                        webView.getSettings().setSupportZoom(true);
                        webView.getSettings().setBuiltInZoomControls(true);
                        webView.getSettings().setDisplayZoomControls(false);
                        g gVar2 = this.f28287j0;
                        if (gVar2 != null) {
                            Bundle bundle2 = this.f3302i;
                            if (bundle2 != null) {
                                url = bundle2.getString("url");
                            } else {
                                url = null;
                            }
                            String str4 = "";
                            if (url == null) {
                                url = "";
                            }
                            Bundle bundle3 = this.f3302i;
                            if (bundle3 != null) {
                                title = bundle3.getString("title");
                            } else {
                                title = null;
                            }
                            if (title == null) {
                                title = "";
                            }
                            Intrinsics.checkNotNullParameter(url, "url");
                            Intrinsics.checkNotNullParameter(title, "title");
                            gVar2.f28299r.s(url);
                            gVar2.f28300s.s(title);
                            Bundle bundle4 = this.f3302i;
                            if (bundle4 != null) {
                                str2 = bundle4.getString("url");
                            } else {
                                str2 = null;
                            }
                            if (str2 != null) {
                                str4 = str2;
                            }
                            if (r.q(str4, "/authorize", false)) {
                                LinkedHashMap headers = new LinkedHashMap();
                                headers.put(HttpHeaders.CONTENT_TYPE, "application/x-www-form-urlencoded");
                                headers.put("Cookie", "chkck=docomo");
                                g gVar3 = this.f28287j0;
                                if (gVar3 != null) {
                                    Intrinsics.checkNotNullParameter(headers, "headers");
                                    ArrayList arrayList = new ArrayList(headers.size());
                                    for (Map.Entry entry : headers.entrySet()) {
                                        Object key = entry.getKey();
                                        Object value = entry.getValue();
                                        gVar3.f28301t.put(key, value);
                                        arrayList.add((String) value);
                                    }
                                } else {
                                    Intrinsics.k("viewModel");
                                    throw null;
                                }
                            }
                            g gVar4 = this.f28287j0;
                            if (gVar4 != null) {
                                gVar4.f14665e.s(true);
                                w1 w1Var4 = this.f28286i0;
                                if (w1Var4 != null) {
                                    View view = w1Var4.f15082e;
                                    Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                                    return view;
                                }
                                Intrinsics.k("binding");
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
                Intrinsics.k("environmentPreferences");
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
        this.f28289l0.d();
        CookieManager.getInstance().removeAllCookies(new ValueCallback() { // from class: q9.a
            @Override // android.webkit.ValueCallback
            public final void onReceiveValue(Object obj) {
                int i10 = b.f28284m0;
                vt.a.f33658a.a("removeAllCookies " + ((Boolean) obj), new Object[0]);
            }
        });
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            f0().onBackPressed();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        g gVar = this.f28287j0;
        if (gVar != null) {
            hr.h0 r10 = gVar.f28302v.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            k h = or.c.h(r10, null, null, new C0383b(), 3);
            xq.a aVar = this.f28289l0;
            or.a.a(h, aVar);
            g gVar2 = this.f28287j0;
            if (gVar2 != null) {
                hr.h0 r11 = gVar2.f28303w.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                or.a.a(or.c.h(r11, null, null, new c(), 3), aVar);
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
