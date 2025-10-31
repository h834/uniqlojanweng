package dp;

import ag.x;
import an.a0;
import an.a1;
import an.c2;
import an.i1;
import an.j1;
import an.m;
import an.o1;
import an.v0;
import an.x1;
import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.ClipData;
import android.content.ClipboardManager;
import android.content.ComponentName;
import android.content.Context;
import android.content.Intent;
import android.content.UriMatcher;
import android.content.pm.PackageManager;
import android.graphics.Bitmap;
import android.net.MailTo;
import android.net.ParseException;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.Parcelable;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.GeolocationPermissions;
import android.webkit.JavascriptInterface;
import android.webkit.PermissionRequest;
import android.webkit.ValueCallback;
import android.webkit.WebBackForwardList;
import android.webkit.WebChromeClient;
import android.webkit.WebHistoryItem;
import android.webkit.WebResourceRequest;
import android.webkit.WebResourceResponse;
import android.webkit.WebSettings;
import android.webkit.WebView;
import android.webkit.WebViewClient;
import androidx.databinding.DataBinderMapperImpl;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.r0;
import bo.a;
import cn.b;
import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.uniqlo.ja.catalogue.view.mobile.deeplink.DeepLinkActivity;
import com.uniqlo.sg.catalogue.R;
import dp.b;
import fo.g2;
import g9.h;
import hr.h0;
import ij.qp;
import java.net.URISyntaxException;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicReference;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import jj.ie0;
import k7.b;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import lj.o0;
import lj.s0;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;
import rj.d;
import vt.a;
import w7.b0;
import xm.m;
import yr.h;
import zr.d0;
import zr.k0;
import zr.l0;
import zr.z;

/* compiled from: BaseWebFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public abstract class b extends Fragment implements ie0 {

    @NotNull
    public static final LinkedHashMap O0 = l0.g(new Pair("f", null), new Pair("FTzyeq12rr", null), new Pair("l_FTzyeq12rr", null));
    public xm.e A0;
    public jl.h B0;

    @NotNull
    public String C0;

    @NotNull
    public String D0;
    public boolean E0;
    public boolean F0;
    public boolean G0;
    public String H0;

    @NotNull
    public final yr.d I0;

    @NotNull
    public final yr.d J0;

    @NotNull
    public final yr.d K0;
    public String L0;
    public ValueCallback<Uri[]> M0;

    @NotNull
    public final androidx.fragment.app.o N0;

    /* renamed from: f0, reason: collision with root package name */
    public hj.a f12158f0;
    public hj.j g0;

    /* renamed from: h0, reason: collision with root package name */
    public hj.b f12159h0;

    /* renamed from: i0, reason: collision with root package name */
    public fn.a f12160i0;

    /* renamed from: j0, reason: collision with root package name */
    public r0.b f12161j0;

    /* renamed from: k0, reason: collision with root package name */
    public k7.b f12162k0;

    /* renamed from: l0, reason: collision with root package name */
    public a0 f12163l0;

    /* renamed from: m0, reason: collision with root package name */
    public v0 f12164m0;

    /* renamed from: n0, reason: collision with root package name */
    public w7.b f12165n0;

    /* renamed from: o0, reason: collision with root package name */
    public i1 f12166o0;

    /* renamed from: p0, reason: collision with root package name */
    public b0 f12167p0;

    /* renamed from: q0, reason: collision with root package name */
    public g9.h f12168q0;

    /* renamed from: r0, reason: collision with root package name */
    public jh.h f12169r0;

    /* renamed from: s0, reason: collision with root package name */
    public v8.a<am.f, jm.c, jm.b, qm.f> f12170s0;

    /* renamed from: t0, reason: collision with root package name */
    public q8.a f12171t0;

    /* renamed from: u0, reason: collision with root package name */
    @NotNull
    public final tr.b<o1> f12172u0 = androidx.activity.b.l("create(...)");

    /* renamed from: v0, reason: collision with root package name */
    @NotNull
    public final xq.a f12173v0 = new xq.a();

    /* renamed from: w0, reason: collision with root package name */
    @NotNull
    public AtomicReference f12174w0;

    /* renamed from: x0, reason: collision with root package name */
    public int f12175x0;

    /* renamed from: y0, reason: collision with root package name */
    public qp f12176y0;

    /* renamed from: z0, reason: collision with root package name */
    public xm.m f12177z0;

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public class a {
        public a() {
        }

        @JavascriptInterface
        public final void logEvent(@NotNull String name, String str) {
            Bundle bundle;
            Iterator<String> it;
            JSONObject jSONObject;
            Iterator<String> it2;
            Intrinsics.checkNotNullParameter(name, "name");
            int i10 = 0;
            vt.a.f33658a.a(a0.a.l("AnalyticsWebInterface (logEvent): ", name, " -> ", str), new Object[0]);
            if (str != null) {
                hj.j F0 = b.this.F0();
                if (kotlin.text.n.k(str)) {
                    bundle = new Bundle();
                } else {
                    Bundle bundle2 = new Bundle();
                    try {
                        JSONObject jSONObject2 = new JSONObject(str);
                        Iterator<String> keys = jSONObject2.keys();
                        while (keys.hasNext()) {
                            String next = keys.next();
                            Object obj = jSONObject2.get(next);
                            if (obj instanceof String) {
                                bundle2.putString(next, (String) obj);
                            } else if (obj instanceof Integer) {
                                bundle2.putInt(next, ((Number) obj).intValue());
                            } else if (obj instanceof Double) {
                                bundle2.putDouble(next, ((Number) obj).doubleValue());
                            } else {
                                if (obj instanceof JSONArray) {
                                    Regex regex = new Regex("^items$");
                                    Intrinsics.c(next);
                                    if (regex.c(next)) {
                                        ArrayList<? extends Parcelable> arrayList = new ArrayList<>();
                                        int length = ((JSONArray) obj).length();
                                        while (i10 < length) {
                                            JSONObject jSONObject3 = ((JSONArray) obj).getJSONObject(i10);
                                            Iterator<String> keys2 = jSONObject3.keys();
                                            Bundle bundle3 = new Bundle();
                                            while (keys2.hasNext()) {
                                                String next2 = keys2.next();
                                                Iterator<String> it3 = keys;
                                                Object obj2 = jSONObject3.get(next2);
                                                if (obj2 instanceof String) {
                                                    bundle3.putString(next2, (String) obj2);
                                                } else if (obj2 instanceof Integer) {
                                                    bundle3.putInt(next2, ((Number) obj2).intValue());
                                                } else {
                                                    if (obj2 instanceof Double) {
                                                        jSONObject = jSONObject3;
                                                        it2 = keys2;
                                                        bundle3.putDouble(next2, ((Number) obj2).doubleValue());
                                                    } else {
                                                        jSONObject = jSONObject3;
                                                        it2 = keys2;
                                                        vt.a.f33658a.g("AnalyticsWebInterface: Value for item key " + next2 + " not one of [String, Integer, Double]", new Object[0]);
                                                    }
                                                    keys = it3;
                                                    jSONObject3 = jSONObject;
                                                    keys2 = it2;
                                                }
                                                keys = it3;
                                            }
                                            arrayList.add(bundle3);
                                            i10++;
                                            keys = keys;
                                        }
                                        it = keys;
                                        bundle2.putParcelableArrayList(next, arrayList);
                                    } else {
                                        it = keys;
                                        vt.a.f33658a.g("AnalyticsWebInterface:Value for key " + next + " not one of [JSONArray(item)]", new Object[0]);
                                    }
                                } else {
                                    it = keys;
                                    vt.a.f33658a.g("AnalyticsWebInterface:Value for key " + next + " not one of [String, Integer, Double, JSONArray(item)]", new Object[0]);
                                }
                                i10 = 0;
                                keys = it;
                            }
                        }
                        bundle = bundle2;
                    } catch (JSONException e10) {
                        vt.a.f33658a.i(e10, "AnalyticsWebInterface:Failed to parse JSON, returning empty Bundle.", new Object[0]);
                        bundle = new Bundle();
                    }
                }
                F0.d(bundle, name);
            }
        }

        @JavascriptInterface
        public final void setUserProperty(@NotNull String name, String str) {
            Intrinsics.checkNotNullParameter(name, "name");
            vt.a.f33658a.a(a0.a.l("AnalyticsWebInterface (setUserProperty): ", name, " -> ", str), new Object[0]);
            b.this.F0().w(name, str);
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* renamed from: dp.b$b, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public class C0165b {
        public C0165b() {
        }

        public static String b(String str) {
            if (str == null) {
                return null;
            }
            StringBuffer stringBuffer = new StringBuffer();
            Matcher matcher = Pattern.compile("-?\\d+(,\\d+)*?\\.?\\d+?").matcher(str);
            while (matcher.find()) {
                stringBuffer.append(matcher.group());
            }
            return stringBuffer.toString();
        }

        public final void a(String str, String text) {
            Context context = b.this.g0();
            Intrinsics.checkNotNullExpressionValue(context, "requireContext(...)");
            Intrinsics.checkNotNullParameter(context, "context");
            Intrinsics.checkNotNullParameter(text, "text");
            Object systemService = context.getSystemService("clipboard");
            Intrinsics.d(systemService, "null cannot be cast to non-null type android.content.ClipboardManager");
            ClipboardManager clipboardManager = (ClipboardManager) systemService;
            if (str == null) {
                str = "text";
            }
            clipboardManager.setPrimaryClip(ClipData.newPlainText(str, text));
        }

        public final void c() {
            DeepLinkActivity deepLinkActivity;
            b bVar = b.this;
            if (bVar.s() instanceof DeepLinkActivity) {
                androidx.fragment.app.v s10 = bVar.s();
                if (s10 instanceof DeepLinkActivity) {
                    deepLinkActivity = (DeepLinkActivity) s10;
                } else {
                    deepLinkActivity = null;
                }
                if (deepLinkActivity != null) {
                    deepLinkActivity.finish();
                    return;
                }
                return;
            }
            wi.a b9 = lj.o.b(bVar);
            if (b9 != null) {
                b9.f34280n.d(b9.f34271d);
            }
        }

        @JavascriptInterface
        public final void continueShoppingPressed() {
            vt.a.f33658a.a("WebView::continueShoppingPressed", new Object[0]);
            try {
                c();
            } catch (Exception e10) {
                te.c.a().c(e10);
            }
        }

        @JavascriptInterface
        public final void copyToClipboard(String str, @NotNull String text) {
            Intrinsics.checkNotNullParameter(text, "text");
            vt.a.f33658a.a(x.i("WebView::copyToClipboard(label = ", str, ", text = ", text, ")"), new Object[0]);
            try {
                a(str, text);
            } catch (Exception e10) {
                te.c.a().c(e10);
            }
        }

        public final void d(String str) {
            e eVar = (e) new jh.h().d(e.class, str);
            b bVar = b.this;
            fn.a H0 = bVar.H0();
            wi.a b9 = lj.o.b(bVar);
            String J0 = bVar.J0();
            WebView webView = bVar.C0().H;
            Intrinsics.checkNotNullExpressionValue(webView, "webView");
            an.m mVar = new an.m(new dp.s(H0, b9, J0, webView, bVar.D0(), bVar.A0()));
            Uri parse = Uri.parse(bVar.D0().d() + eVar.a());
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            mVar.a(parse);
        }

        @JavascriptInterface
        public final void onOpenPdp(@NotNull final String productId, final String str, final String str2, final String str3) {
            Intrinsics.checkNotNullParameter(productId, "productId");
            vt.a.f33658a.a(a0.a.n(a2.p.n("WebView::onOpenPdp(colorDisplayCode = ", str, ", sizeDisplayCode = ", str2, ", pldDisplayCode = "), str3, ")"), new Object[0]);
            try {
                WebView webView = b.this.C0().H;
                final b bVar = b.this;
                webView.post(new Runnable() { // from class: dp.c
                    @Override // java.lang.Runnable
                    public final void run() {
                        g2 g2Var;
                        wi.a aVar;
                        String productId2 = productId;
                        b this$0 = b.this;
                        Intrinsics.checkNotNullParameter(this$0, "this$0");
                        Intrinsics.checkNotNullParameter(productId2, "$productId");
                        b.C0165b this$1 = this;
                        Intrinsics.checkNotNullParameter(this$1, "this$1");
                        this$0.C0().H.goBack();
                        fn.a H0 = this$0.H0();
                        this$1.getClass();
                        String str4 = str;
                        if (Intrinsics.a(str4, "undefined")) {
                            str4 = null;
                        }
                        String b9 = b.C0165b.b(str4);
                        String str5 = str2;
                        if (Intrinsics.a(str5, "undefined")) {
                            str5 = null;
                        }
                        String b10 = b.C0165b.b(str5);
                        String str6 = str3;
                        if (Intrinsics.a(str6, "undefined")) {
                            str6 = null;
                        }
                        String b11 = b.C0165b.b(str6);
                        Fragment fragment = this$0.D;
                        if (fragment instanceof g2) {
                            g2Var = (g2) fragment;
                        } else {
                            g2Var = null;
                        }
                        if (g2Var != null) {
                            aVar = g2Var.f14081f0;
                        } else {
                            aVar = null;
                        }
                        fn.a.z(H0, productId2, b9, b10, b11, null, null, null, null, null, null, false, aVar, 8176);
                    }
                });
            } catch (Exception e10) {
                te.c.a().c(e10);
            }
        }

        @JavascriptInterface
        public final void openMembership() {
            vt.a.f33658a.a("WebView::openMembership", new Object[0]);
            try {
                c();
            } catch (Exception e10) {
                te.c.a().c(e10);
            }
        }

        @JavascriptInterface
        public final void queueItJsMessage(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                vt.a.f33658a.a("WebView::queueItJsMessage(data string = " + data + ")", new Object[0]);
                if (new JSONObject(data).getBoolean("removeQueueItCache")) {
                    q8.a aVar = b.this.f12171t0;
                    if (aVar != null) {
                        aVar.B("");
                        t8.e.f31548b = null;
                    } else {
                        Intrinsics.k("accountPreferences");
                        throw null;
                    }
                }
            } catch (Exception e10) {
                vt.a.f33658a.a("queueItJsMessage " + e10, new Object[0]);
            }
        }

        @JavascriptInterface
        public final void showMessageInNative(@NotNull String data) {
            String str;
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                JSONObject jSONObject = new JSONObject(data);
                String string = jSONObject.getString("type");
                if (string != null) {
                    int hashCode = string.hashCode();
                    b bVar = b.this;
                    try {
                        switch (hashCode) {
                            case -1028636743:
                                if (string.equals("recommendation")) {
                                    hj.j F0 = bVar.F0();
                                    Bundle bundle = bVar.f3302i;
                                    String productId = null;
                                    if (bundle != null) {
                                        str = bundle.getString("l1Id");
                                    } else {
                                        str = null;
                                    }
                                    hj.j.t(F0, "my_size_assist", "complete_my_size_assist", str, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048568);
                                    String size = jSONObject.getString("recommendation");
                                    Bundle bundle2 = bVar.f3302i;
                                    if (bundle2 != null) {
                                        productId = bundle2.getString("productId");
                                    }
                                    if (productId != null) {
                                        xm.m L0 = bVar.L0();
                                        Intrinsics.c(size);
                                        Intrinsics.checkNotNullParameter(productId, "productId");
                                        Intrinsics.checkNotNullParameter(size, "size");
                                        L0.f36246y.g2(productId, size);
                                        return;
                                    }
                                    return;
                                }
                                return;
                            case 94756344:
                                if (string.equals("close")) {
                                    c();
                                    return;
                                }
                                return;
                            case 108404047:
                                if (string.equals("reset")) {
                                    xm.m L02 = bVar.L0();
                                    Intrinsics.checkNotNullParameter("", "token");
                                    xm.i iVar = L02.f36246y;
                                    iVar.o("");
                                    iVar.W();
                                    bVar.L0().f36246y.W();
                                    return;
                                }
                                return;
                            case 110541305:
                                if (string.equals("token")) {
                                    String token = jSONObject.getString("token");
                                    xm.m L03 = bVar.L0();
                                    Intrinsics.c(token);
                                    Intrinsics.checkNotNullParameter(token, "token");
                                    xm.i iVar2 = L03.f36246y;
                                    iVar2.o(token);
                                    iVar2.W();
                                    return;
                                }
                                return;
                            default:
                                return;
                        }
                    } catch (Exception e10) {
                        e = e10;
                        vt.a.f33658a.a("showMessageInNative " + e, new Object[0]);
                    }
                }
            } catch (Exception e11) {
                e = e11;
            }
        }

        @JavascriptInterface
        public final void storeIsSelected(@NotNull String data) {
            Intrinsics.checkNotNullParameter(data, "data");
            try {
                JSONObject jSONObject = new JSONObject(data);
                v8.a<am.f, jm.c, jm.b, qm.f> aVar = b.this.f12170s0;
                if (aVar != null) {
                    String string = jSONObject.getString("storeId");
                    Intrinsics.checkNotNullExpressionValue(string, "getString(...)");
                    aVar.w0(new y8.a(string, jSONObject.getString("storeName"), y8.d.USER_SELECTED, Long.valueOf(new Date().getTime())));
                    return;
                }
                Intrinsics.k("searchDataManager");
                throw null;
            } catch (Exception e10) {
                vt.a.f33658a.a("JavascriptInterface storeIsSelected " + e10, new Object[0]);
            }
        }

        @JavascriptInterface
        public void willOpen(@NotNull String json) {
            Intrinsics.checkNotNullParameter(json, "json");
            vt.a.f33658a.a(a0.f.i("WebView::willOpen(json string = ", json, ")"), new Object[0]);
            try {
                d(json);
            } catch (Exception e10) {
                te.c.a().c(e10);
            }
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e {

        /* renamed from: a, reason: collision with root package name */
        @kh.b("pathname")
        private final String f12189a;

        public final String a() {
            return this.f12189a;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof e) && Intrinsics.a(this.f12189a, ((e) obj).f12189a)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            String str = this.f12189a;
            if (str == null) {
                return 0;
            }
            return str.hashCode();
        }

        @NotNull
        public final String toString() {
            return a0.f.i("WebPath(path=", this.f12189a, ")");
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f extends ms.j implements Function0<Boolean> {
        public f() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            return Boolean.valueOf(lj.o.c(b.this));
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g extends ms.j implements Function0<Boolean> {
        public g() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Boolean invoke() {
            boolean z10;
            xm.m L0 = b.this.L0();
            if (L0.D.f15069b) {
                L0.H.c(o1.f1589a);
                z10 = true;
            } else {
                z10 = false;
            }
            return Boolean.valueOf(z10);
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class h extends ms.j implements Function1<o1, Unit> {
        public h() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            b bVar = b.this;
            fn.a H0 = bVar.H0();
            Uri parse = Uri.parse(bVar.L0().u);
            Intrinsics.checkNotNullExpressionValue(parse, "parse(...)");
            String y10 = bVar.y(R.string.text_iq_chat_inquiry);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            H0.U(parse, y10);
            return Unit.f21786a;
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class i<T> implements yq.e {
        public i() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            gk.n it = (gk.n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            b bVar = b.this;
            View view = bVar.C0().f15082e;
            Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
            xm.m L0 = bVar.L0();
            i1 i1Var = bVar.f12166o0;
            if (i1Var != null) {
                lj.o.i(bVar, it, view, L0, i1Var, 0, false, 48);
            } else {
                Intrinsics.k("networkStateObserver");
                throw null;
            }
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class j extends ms.j implements Function1<o1, Unit> {
        public j() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            LinkedHashMap linkedHashMap = b.O0;
            b.this.C0().H.goBack();
            return Unit.f21786a;
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class k extends ms.j implements Function1<o1, Unit> {
        public k() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            LinkedHashMap linkedHashMap = b.O0;
            b.this.C0().H.goForward();
            return Unit.f21786a;
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class l extends ms.j implements Function1<o1, Unit> {
        public l() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(o1 o1Var) {
            LinkedHashMap linkedHashMap = b.O0;
            b.this.C0().H.reload();
            return Unit.f21786a;
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class m extends ms.j implements Function1<Uri, Unit> {
        public m() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Uri uri) {
            Uri uri2 = uri;
            Intrinsics.c(uri2);
            LinkedHashMap linkedHashMap = b.O0;
            b bVar = b.this;
            bVar.getClass();
            bVar.q0(new Intent("android.intent.action.DIAL", uri2));
            return Unit.f21786a;
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class n extends ms.j implements Function1<String, Unit> {
        public n() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String str2 = str;
            androidx.fragment.app.v f02 = b.this.f0();
            if (str2 == null) {
                str2 = "";
            }
            f02.setTitle(str2);
            return Unit.f21786a;
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class o implements m.a {
        public o() {
        }

        @Override // xm.m.a
        public final void a(Uri uri, @NotNull LinkedHashMap requestParams) {
            boolean z10;
            Object a10;
            Object obj;
            Object a11;
            Object obj2;
            Intrinsics.checkNotNullParameter(requestParams, "queryMap");
            b bVar = b.this;
            if (uri != null && Intrinsics.a(uri.getScheme(), "https")) {
                String authority = uri.getAuthority();
                if (authority != null && !kotlin.text.n.i(authority, "uniqlo.com")) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    v0 v0Var = bVar.f12164m0;
                    if (v0Var != null) {
                        WebView webView = bVar.C0().H;
                        Intrinsics.checkNotNullExpressionValue(webView, "webView");
                        Intrinsics.checkNotNullParameter(webView, "webView");
                        Intrinsics.checkNotNullParameter(requestParams, "requestParams");
                        String str = (String) requestParams.get("apiName");
                        boolean a12 = Intrinsics.a(str, xm.g.GET_ACCOUNT_ACCESS_TOKEN);
                        q8.a aVar = v0Var.f1710b;
                        if (a12) {
                            Object obj3 = requestParams.get("callback");
                            if (obj3 != null) {
                                String str2 = (String) obj3;
                                try {
                                    h.a aVar2 = yr.h.f37737b;
                                    obj2 = requestParams.get("session");
                                } catch (Throwable th2) {
                                    h.a aVar3 = yr.h.f37737b;
                                    a11 = yr.i.a(th2);
                                }
                                if (obj2 != null) {
                                    String str3 = (String) obj2;
                                    String N = aVar.N();
                                    if (N == null) {
                                        N = "";
                                    }
                                    v0Var.a(webView, str2, xm.h.a(str3, N));
                                    a11 = Unit.f21786a;
                                    if (yr.h.a(a11) != null) {
                                        v0Var.a(webView, str2, new xm.f());
                                        return;
                                    }
                                    return;
                                }
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        if (Intrinsics.a(str, xm.g.GET_USER)) {
                            Object obj4 = requestParams.get("callback");
                            if (obj4 != null) {
                                String str4 = (String) obj4;
                                try {
                                    h.a aVar4 = yr.h.f37737b;
                                    obj = requestParams.get("session");
                                } catch (Throwable th3) {
                                    h.a aVar5 = yr.h.f37737b;
                                    a10 = yr.i.a(th3);
                                }
                                if (obj != null) {
                                    String RELEASE = Build.VERSION.RELEASE;
                                    Intrinsics.checkNotNullExpressionValue(RELEASE, "RELEASE");
                                    v0Var.a(webView, str4, xm.h.b((String) obj, RELEASE, zr.m.j(new String[]{Build.BRAND, Build.MODEL, Build.MANUFACTURER}, " ", null, null, 62), aVar.c0(), aVar.j()));
                                    a10 = Unit.f21786a;
                                    if (yr.h.a(a10) != null) {
                                        v0Var.a(webView, str4, new xm.f());
                                        return;
                                    }
                                    return;
                                }
                                throw new IllegalArgumentException("Required value was null.".toString());
                            }
                            throw new IllegalArgumentException("Required value was null.".toString());
                        }
                        return;
                    }
                    Intrinsics.k("jsCallbackBroker");
                    throw null;
                }
            }
            a.C0488a c0488a = vt.a.f33658a;
            LinkedHashMap linkedHashMap = b.O0;
            c0488a.a(((Uri) bVar.J0.getValue()) + " matched but originated URL is suspicious. (" + uri + ")", new Object[0]);
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class p extends ms.j implements Function1<Boolean, Unit> {
        public p() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(Boolean bool) {
            Boolean bool2 = bool;
            b bVar = b.this;
            boolean p02 = bVar.p0("android.permission.CAMERA");
            Intrinsics.c(bool2);
            if (bool2.booleanValue() && p02) {
                xm.e eVar = bVar.A0;
                if (eVar != null) {
                    eVar.f36231p.s(false);
                    b.w0(bVar);
                } else {
                    Intrinsics.k("cameraPermissionDialogViewModel");
                    throw null;
                }
            } else if (bool2.booleanValue()) {
                dp.g openAppSetting = new dp.g(bVar);
                dp.h startImageChooser = new dp.h(bVar);
                Intrinsics.checkNotNullParameter(openAppSetting, "openAppSetting");
                Intrinsics.checkNotNullParameter(startImageChooser, "startImageChooser");
                new xm.a(openAppSetting, startImageChooser).z0(bVar.t(), null);
            } else if (p02) {
                b.w0(bVar);
            } else {
                xm.e eVar2 = bVar.A0;
                if (eVar2 != null) {
                    eVar2.f36231p.s(true);
                    b.w0(bVar);
                } else {
                    Intrinsics.k("cameraPermissionDialogViewModel");
                    throw null;
                }
            }
            return Unit.f21786a;
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class q extends ms.j implements Function1<d.a, Unit> {
        public q() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(d.a aVar) {
            String str;
            d.a aVar2 = aVar;
            b bVar = b.this;
            String url = bVar.D0().i(false);
            xm.m L0 = bVar.L0();
            String value = "fr-app-session-id=" + bVar.L0().f29727v;
            Intrinsics.checkNotNullParameter(url, "url");
            Intrinsics.checkNotNullParameter(value, "value");
            y7.a aVar3 = L0.A;
            if (aVar3 != null) {
                dr.o k10 = aVar3.f(url, value).k(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(k10, "observeOn(...)");
                or.a.a(or.c.j(k10, null, new xm.t(L0), 1), L0.f29715i);
                String str2 = "orderDetail";
                if (Intrinsics.a(aVar2, d.a.b.f29730a)) {
                    hj.j F0 = bVar.F0();
                    String url2 = bVar.D0;
                    Intrinsics.checkNotNullParameter(url2, "url");
                    HashMap<String, String> hashMap = hj.j.f15947e;
                    if (kotlin.text.r.q(url2, "/login", false)) {
                        str = "login";
                    } else if (kotlin.text.r.q(url2, "/member/orders/online-store", false)) {
                        str = "orderDetail";
                    } else {
                        str = "";
                    }
                    F0.b(str);
                }
                if (Intrinsics.a(aVar2, d.a.C0414a.f29729a)) {
                    hj.j F02 = bVar.F0();
                    String url3 = bVar.D0;
                    Intrinsics.checkNotNullParameter(url3, "url");
                    HashMap<String, String> hashMap2 = hj.j.f15947e;
                    if (kotlin.text.r.q(url3, "/login", false)) {
                        str2 = "login";
                    } else if (!kotlin.text.r.q(url3, "/member/orders/online-store", false)) {
                        str2 = "";
                    }
                    F02.a(str2);
                }
                return Unit.f21786a;
            }
            Intrinsics.k("cookieDataManager");
            throw null;
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class r<T> implements yq.e {
        public r() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Boolean bool = (Boolean) obj;
            Intrinsics.c(bool);
            if (bool.booleanValue()) {
                b.this.F0().c();
            }
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class s extends ms.j implements Function1<String, Unit> {
        public s() {
            super(1);
        }

        @Override // kotlin.jvm.functions.Function1
        public final Unit invoke(String str) {
            String it = str;
            Intrinsics.checkNotNullParameter(it, "it");
            b.this.M0(it);
            return Unit.f21786a;
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class t extends ms.j implements Function0<String> {
        public t() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final String invoke() {
            String string;
            boolean z10;
            boolean z11;
            b bVar = b.this;
            Bundle bundle = bVar.f3302i;
            if (bundle != null && (string = bundle.getString("url")) != null) {
                bVar.H0 = string;
                Uri parse = Uri.parse(string);
                Uri.Builder buildUpon = parse.buildUpon();
                boolean z12 = false;
                if (!Intrinsics.a(parse.getHost(), "www.uniqlo.com") && !Intrinsics.a(parse.getHost(), "www.plst.com")) {
                    z10 = false;
                } else {
                    z10 = true;
                }
                if (!(bVar.D0() instanceof b.C0270b) && !(bVar.D0() instanceof b.c) && z10) {
                    String str = bVar.H0;
                    if (str != null && kotlin.text.r.q(str, "cssurvey", false)) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (!z11) {
                        buildUpon.scheme(parse.getScheme()).authority(bVar.D0().i(false)).path(parse.getPath()).query(parse.getQuery());
                    } else {
                        buildUpon.scheme(parse.getScheme()).authority(bVar.D0().i(true)).path(parse.getPath()).query(parse.getQuery());
                    }
                }
                if (z10 || Intrinsics.a(parse.getHost(), bVar.D0().i(false))) {
                    z12 = true;
                }
                if (z12 && !b.u0(bVar, parse)) {
                    buildUpon.appendQueryParameter("_fr", "android");
                }
                Uri build = buildUpon.build();
                if (build != null) {
                    return build.toString();
                }
            }
            return null;
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class u extends ms.j implements Function0<List<? extends String>> {
        public u() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final List<? extends String> invoke() {
            return zr.o.b(b.this.E0().G());
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public static final class v extends ms.j implements Function0<Uri> {
        public v() {
            super(0);
        }

        @Override // kotlin.jvm.functions.Function0
        public final Uri invoke() {
            String y10 = b.this.y(R.string.web_interface_uri);
            Intrinsics.checkNotNullExpressionValue(y10, "getString(...)");
            Uri parse = Uri.parse(y10);
            Intrinsics.checkNotNullExpressionValue(parse, "parse(this)");
            return parse;
        }
    }

    public b() {
        xq.d empty = xq.b.empty();
        Intrinsics.checkNotNullExpressionValue(empty, "empty(...)");
        this.f12174w0 = empty;
        this.f12175x0 = 2;
        this.C0 = "";
        this.D0 = "";
        this.I0 = yr.e.a(new t());
        this.J0 = yr.e.a(new v());
        this.K0 = yr.e.a(new u());
        f.c d02 = d0(new dp.k(new f()), new a1.g(this, 16));
        Intrinsics.checkNotNullExpressionValue(d02, "registerForActivityResult(...)");
        this.N0 = (androidx.fragment.app.o) d02;
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final String I0() {
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            return bundle.getString("title");
        }
        return null;
    }

    public static void s0(b this$0) {
        Intrinsics.checkNotNullParameter(this$0, "this$0");
        this$0.L0().y();
    }

    public static final boolean u0(b bVar, Uri uri) {
        bVar.getClass();
        Set<String> queryParameterNames = uri.getQueryParameterNames();
        if (queryParameterNames == null) {
            queryParameterNames = d0.f39238a;
        }
        return queryParameterNames.contains("_fr");
    }

    public static final void w0(b bVar) {
        bVar.getClass();
        bVar.N0.a(Unit.f21786a);
    }

    public static final boolean x0(b bVar, Uri uri) {
        bVar.getClass();
        boolean z10 = false;
        if (Intrinsics.a(uri.getScheme(), "uniqloapp") && Intrinsics.a(uri.getAuthority(), "email_verification_done")) {
            vt.a.f33658a.a(androidx.activity.b.d("onPageFinished::locationHeaderUrl : ", uri), new Object[0]);
            wi.a b9 = lj.o.b(bVar);
            if (b9 != null) {
                b9.f34280n.d(b9.f34271d);
            }
            g9.h hVar = bVar.f12168q0;
            if (hVar != null) {
                z10 = true;
                hVar.f14693a.f15694d = true;
                h.c cVar = hVar.f14696d;
                if (cVar != null) {
                    cVar.M();
                }
            } else {
                Intrinsics.k("paymentHelper");
                throw null;
            }
        }
        return z10;
    }

    @NotNull
    public final w7.b A0() {
        w7.b bVar = this.f12165n0;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.k("apiParameter");
        throw null;
    }

    @NotNull
    public final hj.b B0() {
        hj.b bVar = this.f12159h0;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.k("appsFlyerManager");
        throw null;
    }

    @NotNull
    public final qp C0() {
        qp qpVar = this.f12176y0;
        if (qpVar != null) {
            return qpVar;
        }
        Intrinsics.k("binding");
        throw null;
    }

    @NotNull
    public final k7.b D0() {
        k7.b bVar = this.f12162k0;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.k("endpoint");
        throw null;
    }

    @NotNull
    public final a0 E0() {
        a0 a0Var = this.f12163l0;
        if (a0Var != null) {
            return a0Var;
        }
        Intrinsics.k("featureFlagsConfiguration");
        throw null;
    }

    @NotNull
    public final hj.j F0() {
        hj.j jVar = this.g0;
        if (jVar != null) {
            return jVar;
        }
        Intrinsics.k("firebaseAnalyticsManager");
        throw null;
    }

    @NotNull
    public C0165b G0() {
        return new C0165b();
    }

    @NotNull
    public final fn.a H0() {
        fn.a aVar = this.f12160i0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("navigator");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public void J(@NotNull Context context) {
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        xm.m y02 = y0();
        Intrinsics.checkNotNullParameter(y02, "<set-?>");
        this.f12177z0 = y02;
        xm.m L0 = L0();
        Bundle bundle = this.f3302i;
        boolean z10 = false;
        if (bundle != null) {
            z10 = bundle.getBoolean("showNavigation", false);
        }
        L0.F.s(z10);
        xm.m L02 = L0();
        xq.b v4 = L02.O.v(new dp.f(this), ar.a.f6230e, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
        or.a.a(v4, this.f12173v0);
        xm.m L03 = L0();
        or.a.a(or.c.h(L03.f36246y.p2(), null, null, new xm.p(L03), 3), L03.f29715i);
        this.A0 = (xm.e) new r0(this, K0()).a(xm.e.class);
        r0.b K0 = K0();
        androidx.fragment.app.v f02 = f0();
        this.B0 = (jl.h) a2.p.e(f02, "requireActivity(...)", f02, K0, jl.h.class);
        L0().f36246y.N();
    }

    public final String J0() {
        return (String) this.I0.getValue();
    }

    @Override // androidx.fragment.app.Fragment
    public void K(Bundle bundle) {
        super.K(bundle);
        lj.o.g(this, new g());
    }

    @NotNull
    public final r0.b K0() {
        r0.b bVar = this.f12161j0;
        if (bVar != null) {
            return bVar;
        }
        Intrinsics.k("viewModelFactory");
        throw null;
    }

    @NotNull
    public final xm.m L0() {
        xm.m mVar = this.f12177z0;
        if (mVar != null) {
            return mVar;
        }
        Intrinsics.k("webViewModel");
        throw null;
    }

    @Override // androidx.fragment.app.Fragment
    public View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        Object obj;
        boolean z10;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        int i10 = qp.J;
        DataBinderMapperImpl dataBinderMapperImpl = h1.g.f15062a;
        qp qpVar = (qp) h1.v.Y(inflater, R.layout.fragment_web, viewGroup, false, null);
        Intrinsics.checkNotNullExpressionValue(qpVar, "inflate(...)");
        Intrinsics.checkNotNullParameter(qpVar, "<set-?>");
        this.f12176y0 = qpVar;
        C0().n0(L0());
        l0();
        lj.o.f(this).setSupportActionBar(C0().G);
        C0().G.setNavigationIcon(R.drawable.ic_navigation_back_arrow);
        Fragment fragment = this.D;
        if (fragment != null && (fragment instanceof g2)) {
            C0().G.setNavigationOnClickListener(new s9.b(this, 10));
        }
        LinkedHashMap linkedHashMap = O0;
        for (Map.Entry entry : linkedHashMap.entrySet()) {
            String key = (String) entry.getKey();
            String str = (String) entry.getValue();
            if (str == null) {
                xm.m L0 = L0();
                Intrinsics.checkNotNullParameter(key, "key");
                str = L0.f36246y.Z4(key);
            }
            linkedHashMap.put(key, str);
        }
        C0().H.setWebViewClient(new d());
        C0().H.setWebChromeClient(new c());
        C0().H.getSettings().setJavaScriptEnabled(true);
        C0().H.getSettings().setDomStorageEnabled(true);
        C0().H.getSettings().setAllowFileAccess(true);
        C0().H.getSettings().setAllowContentAccess(true);
        C0().H.getSettings().setMediaPlaybackRequiresUserGesture(false);
        C0().H.getSettings().setCacheMode(this.f12175x0);
        qp C0 = C0();
        C0165b G0 = G0();
        WebView webView = C0.H;
        webView.addJavascriptInterface(G0, "UQCustomerAppAndroid");
        webView.addJavascriptInterface(new a(), "AnalyticsWebInterface");
        String J0 = J0();
        if (J0 != null) {
            CookieManager cookieManager = CookieManager.getInstance();
            Iterator it = ((List) this.K0.getValue()).iterator();
            while (true) {
                if (it.hasNext()) {
                    obj = it.next();
                    String J02 = J0();
                    Intrinsics.c(J02);
                    if (kotlin.text.r.q(J02, (String) obj, false)) {
                        break;
                    }
                } else {
                    obj = null;
                    break;
                }
            }
            String str2 = (String) obj;
            if (str2 != null) {
                cookieManager.setCookie(str2, "native_app=uqapp;path=/;domain=" + Uri.parse(str2).getHost());
                cookieManager.setAcceptThirdPartyCookies(C0().H, true);
            }
            a0 E0 = E0();
            if (E0 instanceof x1) {
                z10 = true;
            } else {
                z10 = E0 instanceof j1;
            }
            if (z10) {
                b.c cVar = b.c.f7565a;
                if (Intrinsics.a(cVar, b.C0092b.f7564a) || Intrinsics.a(cVar, b.d.f7567a)) {
                    cookieManager.setCookie(J0, "marty_flag=canary;path=/jp/;domain=" + Uri.parse(J0).getHost());
                    vt.a.f33658a.a("***Environment: environment is prodcanary or stgcanary", new Object[0]);
                }
            } else if (E0 instanceof c2) {
                b.c cVar2 = b.c.f7565a;
                if (!Intrinsics.a(cVar2, b.C0092b.f7564a) && !Intrinsics.a(cVar2, b.d.f7567a)) {
                    cookieManager.setCookie(J0(), "stage_flag=stage3; path=/sg;SameSite=None;Secure");
                } else {
                    cookieManager.setCookie(J0(), "marty_flag=canary; path=/sg;SameSite=None;Secure");
                    cookieManager.setCookie(J0(), "stage_flag=stage3; path=/sg;SameSite=None;Secure");
                }
            }
            q8.a aVar = this.f12171t0;
            if (aVar != null) {
                HttpUrl.Companion companion = HttpUrl.f26028k;
                String a10 = D0().a();
                companion.getClass();
                ArrayList K = aVar.K(HttpUrl.Companion.e(a10));
                ArrayList arrayList = new ArrayList(zr.q.i(K));
                Iterator it2 = K.iterator();
                while (it2.hasNext()) {
                    arrayList.add(((Cookie) it2.next()).toString());
                }
                Iterator it3 = arrayList.iterator();
                while (it3.hasNext()) {
                    cookieManager.setCookie(J0, (String) it3.next());
                }
            } else {
                Intrinsics.k("accountPreferences");
                throw null;
            }
        }
        b0 b0Var = this.f12167p0;
        if (b0Var != null) {
            String a11 = b0Var.a();
            WebSettings settings = C0().H.getSettings();
            String userAgentString = C0().H.getSettings().getUserAgentString();
            Intrinsics.checkNotNullExpressionValue(userAgentString, "getUserAgentString(...)");
            settings.setUserAgentString(o0.b(userAgentString, a11));
            xq.b v4 = L0().s().r(vq.b.a()).v(new i(), ar.a.f6230e, ar.a.f6228c);
            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
            xq.a aVar2 = this.f12173v0;
            or.a.a(v4, aVar2);
            h0 r10 = L0().H.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, null, null, new j(), 3), aVar2);
            h0 r11 = L0().I.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
            or.a.a(or.c.h(r11, null, null, new k(), 3), aVar2);
            h0 r12 = L0().J.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r12, "observeOn(...)");
            or.a.a(or.c.h(r12, null, null, new l(), 3), aVar2);
            h0 r13 = L0().M.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r13, "observeOn(...)");
            or.a.a(or.c.h(r13, null, null, new m(), 3), aVar2);
            h0 r14 = L0().R.r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r14, "observeOn(...)");
            or.a.a(or.c.h(r14, null, null, new n(), 3), aVar2);
            L0().G((Uri) this.J0.getValue(), new o());
            xm.e eVar = this.A0;
            if (eVar != null) {
                h0 r15 = eVar.f36232q.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r15, "observeOn(...)");
                or.a.a(or.c.h(r15, null, null, new p(), 3), aVar2);
                View view = C0().f15082e;
                Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                String I0 = I0();
                String str3 = "";
                if (I0 == null) {
                    I0 = "";
                }
                s0.e(view, I0);
                androidx.fragment.app.v f02 = f0();
                String I02 = I0();
                if (I02 != null) {
                    str3 = I02;
                }
                f02.setTitle(str3);
                h0 r16 = L0().f29725s.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r16, "observeOn(...)");
                or.a.a(or.c.h(r16, null, null, new q(), 3), aVar2);
                h0 r17 = L0().f29728w.r(vq.b.a());
                Intrinsics.checkNotNullExpressionValue(r17, "observeOn(...)");
                or.a.a(or.c.h(r17, null, null, new h(), 3), aVar2);
                return C0().f15082e;
            }
            Intrinsics.k("cameraPermissionDialogViewModel");
            throw null;
        }
        Intrinsics.k("userAgentProvider");
        throw null;
    }

    /* JADX WARN: Type inference failed for: r0v6, types: [xq.b, java.util.concurrent.atomic.AtomicReference] */
    @Override // androidx.fragment.app.Fragment
    public void O() {
        if (kotlin.text.n.j(I0(), f0().getString(R.string.text_cart), false) || kotlin.text.n.j(I0(), f0().getString(R.string.login), false)) {
            jl.h hVar = this.B0;
            if (hVar != null) {
                hVar.s(true);
            } else {
                Intrinsics.k("cartBadgeViewModel");
                throw null;
            }
        }
        this.f12173v0.d();
        this.f12174w0.dispose();
        xm.m L0 = L0();
        Uri uri = (Uri) this.J0.getValue();
        Intrinsics.checkNotNullParameter(uri, "uri");
        L0.G.remove(uri);
        C0().H.resumeTimers();
        C0().H.destroy();
        this.M = true;
    }

    @Override // androidx.fragment.app.Fragment
    public boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            f0().onBackPressed();
            return true;
        }
        return false;
    }

    @Override // androidx.fragment.app.Fragment
    public void T() {
        this.M = true;
        if (!kotlin.text.r.q(this.C0, "checkout/complete", false)) {
            C0().H.onPause();
            C0().H.pauseTimers();
        }
        xm.m L0 = L0();
        L0.f29724r.c(Boolean.FALSE);
    }

    /* JADX WARN: Multi-variable type inference failed */
    @Override // androidx.fragment.app.Fragment
    public void V() {
        Pair pair;
        this.M = true;
        J0();
        if (Intrinsics.a(this.H0, "file:///android_asset/licenses.html")) {
            pair = new Pair("/app/membership/oss", "membership");
        } else {
            pair = null;
        }
        if (pair != null) {
            hj.j.j(F0(), (String) pair.f21784a, getClass().getName(), null, null, null, null, (String) pair.f21785b, null, 188);
        }
        if (!kotlin.text.r.q(this.C0, "checkout/complete", false)) {
            C0().H.onResume();
            C0().H.resumeTimers();
        }
        xm.m L0 = L0();
        L0.F(L0.y());
        xm.m L02 = L0();
        L02.f29724r.c(L0().f29723q.f15070b);
    }

    @Override // androidx.fragment.app.Fragment
    public void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        xq.b v4 = L0().f29724r.j().v(new r(), ar.a.f6230e, ar.a.f6228c);
        Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
        xq.a aVar = this.f12173v0;
        or.a.a(v4, aVar);
        or.a.a(or.c.h(a2.p.h(L0().C(), "observeOn(...)"), null, null, new s(), 3), aVar);
        C0().E.C.addOnLayoutChangeListener(new f4.f(this, 1));
    }

    @NotNull
    public abstract xm.m y0();

    @NotNull
    public final hj.a z0() {
        hj.a aVar = this.f12158f0;
        if (aVar != null) {
            return aVar;
        }
        Intrinsics.k("analyticsManager");
        throw null;
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public final class d extends WebViewClient {

        /* renamed from: a, reason: collision with root package name */
        public boolean f12187a;

        public d() {
        }

        /* JADX WARN: Code restructure failed: missing block: B:4:0x000d, code lost:
        
            if (r1 == null) goto L6;
         */
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public static boolean a(String str) {
            Uri uri;
            UriMatcher uriMatcher = an.m.f1580b;
            if (str != null) {
                uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            }
            uri = Uri.EMPTY;
            Intrinsics.c(uri);
            if (m.a.b(uri) == a1.PRODUCT_DETAIL.getId()) {
                return true;
            }
            return false;
        }

        /* JADX WARN: Multi-variable type inference failed */
        public final boolean b(Uri uri, Uri uri2) {
            boolean z10;
            Object[] objArr;
            boolean z11;
            boolean z12;
            boolean z13;
            boolean z14;
            boolean z15;
            List L;
            boolean z16;
            cr.g d5;
            cr.g d10;
            String path;
            String str;
            ComponentName componentName;
            dp.l lVar;
            String path2;
            String host;
            String host2;
            vt.a.f33658a.f(androidx.activity.b.d("shouldOverrideUrlLoading ", uri), new Object[0]);
            if (uri == null) {
                return false;
            }
            boolean isHierarchical = uri.isHierarchical();
            b bVar = b.this;
            if (isHierarchical) {
                Set<String> queryParameterNames = uri.getQueryParameterNames();
                Intrinsics.checkNotNullExpressionValue(queryParameterNames, "getQueryParameterNames(...)");
                ArrayList arrayList = new ArrayList();
                for (Object obj : queryParameterNames) {
                    if (Intrinsics.a((String) obj, "open_target_android")) {
                        arrayList.add(obj);
                    }
                }
                Iterator it = arrayList.iterator();
                while (it.hasNext()) {
                    if (Intrinsics.a(uri.getQueryParameter((String) it.next()), "browser")) {
                        Intent intent = new Intent("android.intent.action.VIEW", uri);
                        if (intent.resolveActivity(bVar.g0().getApplicationContext().getPackageManager()) != null) {
                            bVar.q0(intent);
                        } else {
                            vt.a.f33658a.a("No application that can handle this link found", new Object[0]);
                        }
                        return true;
                    }
                }
            }
            if (b.x0(bVar, uri)) {
                return true;
            }
            String path3 = uri.getPath();
            if (path3 != null && kotlin.text.r.q(path3, "account/withdrawal/complete", false)) {
                bVar.L0().L.c(o1.f1589a);
            }
            boolean z17 = (uri2 != null && (path2 = uri2.getPath()) != null && kotlin.text.r.q(path2, "member/orders/online-store", false) && (host = uri.getHost()) != null && (host2 = uri2.getHost()) != null && !Intrinsics.a(host, "faq.uniqlo.com")) ? !Intrinsics.a(host, host2) : false;
            String str2 = null;
            dp.l lVar2 = null;
            if (z17) {
                Intent intent2 = new Intent("android.intent.action.VIEW");
                if (!intent2.hasExtra("android.support.customtabs.extra.SESSION")) {
                    Bundle bundle = new Bundle();
                    h0.d.b(bundle, "android.support.customtabs.extra.SESSION", null);
                    intent2.putExtras(bundle);
                }
                intent2.putExtra("android.support.customtabs.extra.EXTRA_ENABLE_INSTANT_APPS", true);
                intent2.putExtras(new Bundle());
                intent2.putExtra("androidx.browser.customtabs.extra.SHARE_STATE", 0);
                Intrinsics.checkNotNullExpressionValue(new s.a(intent2), "build(...)");
                Context g0 = bVar.g0();
                intent2.setData(uri);
                j0.a.startActivity(g0, intent2, null);
                return true;
            }
            if (Intrinsics.a(uri.getScheme(), "mailto")) {
                Activity activity = bVar.H0().f14016a;
                Intrinsics.checkNotNullParameter(uri, "uri");
                try {
                    MailTo parse = MailTo.parse(uri.toString());
                    Intent intent3 = new Intent("android.intent.action.SENDTO");
                    intent3.setData(Uri.parse("mailto:"));
                    intent3.putExtra("android.intent.extra.EMAIL", new String[]{parse.getTo()});
                    intent3.putExtra("android.intent.extra.CC", parse.getCc());
                    intent3.putExtra("android.intent.extra.SUBJECT", parse.getSubject());
                    intent3.putExtra("android.intent.extra.TEXT", parse.getBody());
                    if (intent3.resolveActivity(activity.getPackageManager()) != null) {
                        activity.startActivity(intent3);
                    }
                } catch (ParseException unused) {
                    vt.a.f33658a.b("Navigator: exception occurred when parsing uri into MailTo", new Object[0]);
                }
            } else if (Intrinsics.a(uri.getScheme(), "market")) {
                fn.a H0 = bVar.H0();
                Intrinsics.checkNotNullParameter(uri, "playStoreUri");
                lj.i.j(H0.f14016a, new Intent("android.intent.action.VIEW", uri));
            } else if (Intrinsics.a(uri.getScheme(), "tel")) {
                xm.m L0 = bVar.L0();
                Intrinsics.checkNotNullParameter(uri, "phoneNumber");
                L0.M.c(uri);
            } else if (Intrinsics.a(uri.getScheme(), "intent")) {
                PackageManager pm2 = bVar.g0().getPackageManager();
                Intrinsics.checkNotNullExpressionValue(pm2, "getPackageManager(...)");
                Intrinsics.checkNotNullParameter(uri, "<this>");
                Intrinsics.checkNotNullParameter(pm2, "pm");
                try {
                    Intent parseUri = Intent.parseUri(uri.toString(), 1);
                    if (parseUri != null) {
                        parseUri.addCategory("android.intent.category.BROWSABLE");
                        parseUri.setComponent(null);
                        Intent selector = parseUri.getSelector();
                        if (selector != null) {
                            selector.addCategory("android.intent.category.BROWSABLE");
                            selector.setComponent(null);
                        }
                    } else {
                        parseUri = null;
                    }
                    if (parseUri != null) {
                        str = parseUri.getStringExtra("browser_fallback_url");
                    } else {
                        str = null;
                    }
                    if (parseUri != null) {
                        componentName = parseUri.resolveActivity(pm2);
                    } else {
                        componentName = null;
                    }
                    if (componentName != null) {
                        lVar = new dp.l(parseUri, null);
                    } else {
                        lVar = new dp.l(null, str);
                    }
                    lVar2 = lVar;
                } catch (URISyntaxException e10) {
                    vt.a.f33658a.i(e10, androidx.activity.b.d("Failed to parse URI: ", uri), new Object[0]);
                }
                if (lVar2 != null) {
                    Intent intent4 = lVar2.f12227a;
                    if (intent4 != null) {
                        bVar.q0(intent4);
                    } else {
                        String str3 = lVar2.f12228b;
                        if (str3 != null) {
                            if (kotlin.text.n.p(str3, "market")) {
                                fn.a H02 = bVar.H0();
                                Uri playStoreUri = Uri.parse(str3);
                                Intrinsics.checkNotNullExpressionValue(playStoreUri, "parse(...)");
                                Intrinsics.checkNotNullParameter(playStoreUri, "playStoreUri");
                                lj.i.j(H02.f14016a, new Intent("android.intent.action.VIEW", playStoreUri));
                            } else {
                                bVar.L0().H(str3);
                            }
                        } else {
                            vt.a.f33658a.f("Do nothing because there is no valid URI.", new Object[0]);
                        }
                    }
                }
            } else if (an.n.c(uri, a1.PRODUCT_DETAIL)) {
                fn.a H03 = bVar.H0();
                wi.a b9 = lj.o.b(bVar);
                String uri3 = uri.toString();
                WebView webView = bVar.C0().H;
                Intrinsics.checkNotNullExpressionValue(webView, "webView");
                new an.m(new dp.s(H03, b9, uri3, webView, bVar.D0(), bVar.A0())).a(uri);
            } else if (an.n.c(uri, a1.SCAN)) {
                Context g02 = bVar.g0();
                Intrinsics.checkNotNullExpressionValue(g02, "requireContext(...)");
                if (lj.i.f(g02)) {
                    fn.a H04 = bVar.H0();
                    wi.a b10 = lj.o.b(bVar);
                    String uri4 = uri.toString();
                    WebView webView2 = bVar.C0().H;
                    Intrinsics.checkNotNullExpressionValue(webView2, "webView");
                    new an.m(new dp.s(H04, b10, uri4, webView2, bVar.D0(), bVar.A0())).a(uri);
                } else {
                    bVar.H0().u(sl.a.CAMERA_BARCODE_READER);
                }
            } else {
                if (an.n.c(uri, a1.WEB_HOME)) {
                    fn.a H05 = bVar.H0();
                    wi.a b11 = lj.o.b(bVar);
                    String uri5 = uri.toString();
                    WebView webView3 = bVar.C0().H;
                    Intrinsics.checkNotNullExpressionValue(webView3, "webView");
                    return new an.m(new dp.s(H05, b11, uri5, webView3, bVar.D0(), bVar.A0())).a(uri);
                }
                String uri6 = uri.toString();
                Intrinsics.checkNotNullExpressionValue(uri6, "toString(...)");
                if (new Regex("^(?:https://)[\\w.-/]+(?:account/registry)").a(uri6) && !b.u0(bVar, uri)) {
                    String uri7 = uri.toString();
                    Intrinsics.checkNotNullExpressionValue(uri7, "toString(...)");
                    if (!kotlin.text.r.q(uri7, "account/registry/complete", false)) {
                        bVar.L0().H(uri.buildUpon().appendQueryParameter("_fr", "android").build().toString());
                    }
                }
                String path4 = uri.getPath();
                if (path4 != null) {
                    z10 = kotlin.text.r.q(path4, "/connect", false);
                } else {
                    z10 = false;
                }
                if (z10) {
                    if (bVar.E0() instanceof j1) {
                        return false;
                    }
                    if (uri2 != null && (path = uri2.getPath()) != null) {
                        z16 = kotlin.text.n.i(path, "account/registry/complete");
                    } else {
                        z16 = false;
                    }
                    if (z16) {
                        return false;
                    }
                    if (uri2 != null) {
                        str2 = uri2.getQueryParameter("from");
                    }
                    if (str2 == null) {
                        str2 = String.valueOf(uri2);
                    }
                    xm.m L02 = bVar.L0();
                    L02.S = str2;
                    cl.a aVar = L02.f36245x;
                    d5 = or.c.d(aVar.L2(), or.c.f26909b, new xm.q(L02));
                    xq.a aVar2 = L02.f29715i;
                    or.a.a(d5, aVar2);
                    d10 = or.c.d(aVar.e5(), or.c.f26909b, new xm.s(L02));
                    or.a.a(d10, aVar2);
                } else {
                    String lastPathSegment = uri.getLastPathSegment();
                    if (lastPathSegment != null && (L = kotlin.text.r.L(lastPathSegment, new String[]{"."})) != null && L.size() > 1 && Intrinsics.a(z.B(L), "pdf")) {
                        objArr = true;
                    } else {
                        objArr = false;
                    }
                    if (objArr != false) {
                        Activity activity2 = bVar.H0().f14016a;
                        Intrinsics.checkNotNullParameter(uri, "uri");
                        try {
                            Intent intent5 = new Intent("android.intent.action.VIEW");
                            intent5.setDataAndType(uri, "application/pdf");
                            activity2.startActivity(intent5);
                        } catch (ActivityNotFoundException unused2) {
                            Intent parseUri2 = Intent.parseUri(uri.toString(), 1);
                            Intrinsics.c(parseUri2);
                            lj.i.j(activity2, parseUri2);
                        }
                    } else {
                        String path5 = uri.getPath();
                        vt.a.f33658a.a(a0.a.k("isImageUrl: path ", path5), new Object[0]);
                        if (path5 != null && path5.length() != 0) {
                            z11 = false;
                        } else {
                            z11 = true;
                        }
                        if (!z11 && kotlin.text.r.q(path5, "/shoppingiq/img/", false)) {
                            z12 = true;
                        } else {
                            z12 = false;
                        }
                        if (z12) {
                            bVar.H0().U(uri, "");
                        } else {
                            xm.m L03 = bVar.L0();
                            Intrinsics.checkNotNullParameter(uri, "uri");
                            String uri8 = uri.toString();
                            Intrinsics.checkNotNullExpressionValue(uri8, "toString(...)");
                            Iterator<String> it2 = L03.Q.a().iterator();
                            while (true) {
                                if (it2.hasNext()) {
                                    if (kotlin.text.r.q(uri8, it2.next(), false)) {
                                        z13 = true;
                                        break;
                                    }
                                } else {
                                    z13 = false;
                                    break;
                                }
                            }
                            if (z13) {
                                fn.a H06 = bVar.H0();
                                Intrinsics.checkNotNullParameter(uri, "uri");
                                Intent intent6 = new Intent("android.intent.action.VIEW", uri);
                                intent6.addFlags(268435456);
                                lj.i.j(H06.f14016a, intent6);
                            } else {
                                String uri9 = uri.toString();
                                Intrinsics.checkNotNullExpressionValue(uri9, "toString(...)");
                                if (kotlin.text.n.p(uri9, "whatsapp:")) {
                                    fn.a H07 = bVar.H0();
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                    try {
                                        Activity activity3 = H07.f14016a;
                                        Intrinsics.checkNotNullParameter(uri, "uri");
                                        Intent intent7 = new Intent("android.intent.action.VIEW");
                                        intent7.setData(uri);
                                        intent7.setPackage("com.whatsapp");
                                        Intent createChooser = Intent.createChooser(intent7, null);
                                        Intrinsics.checkNotNullExpressionValue(createChooser, "createChooser(...)");
                                        lj.i.j(activity3, createChooser);
                                    } catch (Exception e11) {
                                        vt.a.f33658a.b(a0.a.k("Navigator: exception occurred while opening whatsapp ", e11.getLocalizedMessage()), new Object[0]);
                                    }
                                } else {
                                    xm.m L04 = bVar.L0();
                                    Intrinsics.checkNotNullParameter(uri, "uri");
                                    String uri10 = uri.toString();
                                    Intrinsics.checkNotNullExpressionValue(uri10, "toString(...)");
                                    Iterator<String> it3 = L04.Q.b().iterator();
                                    while (true) {
                                        if (it3.hasNext()) {
                                            if (kotlin.text.r.q(uri10, it3.next(), false)) {
                                                z14 = true;
                                                break;
                                            }
                                        } else {
                                            z14 = false;
                                            break;
                                        }
                                    }
                                    if (z14) {
                                        bVar.H0().U(uri, "");
                                    } else if (bVar.F0 && !Intrinsics.a(uri.getScheme(), "uniqloapp")) {
                                        if (b.u0(bVar, uri)) {
                                            return false;
                                        }
                                        bVar.L0().H(uri.buildUpon().appendQueryParameter("_fr", "android").build().toString());
                                    } else {
                                        xm.m L05 = bVar.L0();
                                        Intrinsics.checkNotNullParameter(uri, "uri");
                                        LinkedHashMap linkedHashMap = L05.G;
                                        LinkedHashMap linkedHashMap2 = new LinkedHashMap();
                                        for (Map.Entry entry : linkedHashMap.entrySet()) {
                                            Uri uri11 = (Uri) entry.getKey();
                                            if (Intrinsics.a(uri.getScheme(), uri11.getScheme()) && Intrinsics.a(uri.getAuthority(), uri11.getAuthority()) && Intrinsics.a(uri.getPath(), uri11.getPath())) {
                                                z15 = true;
                                            } else {
                                                z15 = false;
                                            }
                                            if (z15) {
                                                linkedHashMap2.put(entry.getKey(), entry.getValue());
                                            }
                                        }
                                        boolean z18 = false;
                                        for (Map.Entry entry2 : linkedHashMap2.entrySet()) {
                                            Uri uri12 = (Uri) entry2.getKey();
                                            m.a aVar3 = (m.a) entry2.getValue();
                                            vt.a.f33658a.a("Redirect listener: key:" + uri12 + " matched for " + uri, new Object[0]);
                                            Set<String> queryParameterNames2 = uri.getQueryParameterNames();
                                            Intrinsics.checkNotNullExpressionValue(queryParameterNames2, "getQueryParameterNames(...)");
                                            int a10 = k0.a(zr.q.i(queryParameterNames2));
                                            if (a10 < 16) {
                                                a10 = 16;
                                            }
                                            LinkedHashMap linkedHashMap3 = new LinkedHashMap(a10);
                                            for (Object obj2 : queryParameterNames2) {
                                                linkedHashMap3.put(obj2, uri.getQueryParameter((String) obj2));
                                            }
                                            aVar3.a(uri2, linkedHashMap3);
                                            z18 = true;
                                        }
                                        if (!z18) {
                                            return Intrinsics.a(uri.getScheme(), "uniqloapp");
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
                return true;
            }
            return true;
        }

        /* JADX WARN: Removed duplicated region for block: B:16:0x0048  */
        /* JADX WARN: Removed duplicated region for block: B:19:0x00f7  */
        /* JADX WARN: Removed duplicated region for block: B:25:0x010b  */
        /* JADX WARN: Removed duplicated region for block: B:26:0x005c  */
        /* JADX WARN: Type inference failed for: r0v13, types: [xq.b, java.util.concurrent.atomic.AtomicReference] */
        @Override // android.webkit.WebViewClient
        /*
            Code decompiled incorrectly, please refer to instructions dump.
        */
        public final void doUpdateVisitedHistory(WebView webView, String str, boolean z10) {
            boolean z11;
            String str2;
            boolean z12;
            String page;
            boolean z13;
            boolean z14;
            b bVar = b.this;
            boolean z15 = false;
            if (bVar.D0().f20612c == b.f.V2) {
                bVar.f12174w0.dispose();
                if (str != null) {
                    Intrinsics.checkNotNullParameter(str, "<this>");
                    String path = Uri.parse(str).getPath();
                    if (path == null) {
                        path = "";
                    }
                    if (!kotlin.text.n.i(path, "/auth/v1/login") && !new Regex("member/orders/online-store/[0-9]+-[0-9]+").a(path)) {
                        z14 = false;
                    } else {
                        z14 = true;
                    }
                    if (z14) {
                        z12 = true;
                        if (z12) {
                            bVar.L0().f29723q.s(Boolean.FALSE);
                            bVar.L0().x();
                        } else {
                            Intrinsics.checkNotNullParameter(str, "<this>");
                            String path2 = Uri.parse(str).getPath();
                            if (path2 == null) {
                                path2 = "";
                            }
                            if (kotlin.text.n.i(path2, "/login")) {
                                page = "login";
                            } else if (!new Regex("member/orders/online-store/[0-9]+-[0-9]+").a(path2)) {
                                page = "";
                            } else {
                                page = "orderhistory";
                            }
                            bVar.D0 = str;
                            xm.m L0 = bVar.L0();
                            Intrinsics.checkNotNullParameter(page, "page");
                            wq.j<wk.a> source1 = L0.f36247z.V3(page);
                            wq.j<IqChatSetting> source2 = bVar.L0().f29722p.y();
                            Intrinsics.checkNotNullParameter(source1, "source1");
                            Intrinsics.checkNotNullParameter(source2, "source2");
                            wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
                            Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
                            h0 r10 = f10.j().r(vq.b.a());
                            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                            bVar.f12174w0 = or.c.h(r10, dp.i.f12218a, null, new dp.j(bVar, page, str), 2);
                            if (page.length() > 0) {
                                z13 = true;
                            } else {
                                z13 = false;
                            }
                            if (z13) {
                                xm.m L02 = bVar.L0();
                                Intrinsics.checkNotNullParameter(page, "page");
                                Intrinsics.checkNotNullParameter("app", "appType");
                                L02.f36247z.C1(page);
                            }
                        }
                        if (!a(str)) {
                            if (!a(bVar.L0)) {
                                bVar.C0().H.goBack();
                            }
                            bVar.L0 = str;
                            return;
                        }
                        bVar.L0 = str;
                    }
                }
                z12 = false;
                if (z12) {
                }
                if (!a(str)) {
                }
            }
            try {
                h.a aVar = yr.h.f37737b;
                WebBackForwardList copyBackForwardList = bVar.C0().H.copyBackForwardList();
                int size = copyBackForwardList.getSize();
                ArrayList arrayList = new ArrayList(size);
                for (int i10 = 0; i10 < size; i10++) {
                    WebHistoryItem itemAtIndex = copyBackForwardList.getItemAtIndex(i10);
                    if (itemAtIndex != null) {
                        str2 = itemAtIndex.getUrl();
                    } else {
                        str2 = null;
                    }
                    if (str2 == null) {
                        str2 = "";
                    }
                    arrayList.add(str2);
                }
                boolean a10 = Intrinsics.a(bVar.J0(), str);
                if (arrayList.size() > 1 && bVar.G0 && a10) {
                    bVar.C0().H.clearHistory();
                }
                Unit unit = Unit.f21786a;
                h.a aVar2 = yr.h.f37737b;
            } catch (Throwable th2) {
                h.a aVar3 = yr.h.f37737b;
                yr.i.a(th2);
            }
            xm.m L03 = bVar.L0();
            if (webView != null) {
                z11 = webView.canGoBack();
            } else {
                z11 = false;
            }
            L03.D.s(z11);
            xm.m L04 = bVar.L0();
            if (webView != null) {
                z15 = webView.canGoForward();
            }
            L04.E.s(z15);
        }

        @Override // android.webkit.WebViewClient
        public final void onPageFinished(WebView webView, String str) {
            boolean z10;
            String str2;
            super.onPageFinished(webView, str);
            vt.a.f33658a.f(a0.a.k("onPageFinished ", str), new Object[0]);
            final b bVar = b.this;
            if (str != null) {
                if (!Intrinsics.a(bVar.C0, str)) {
                    if (bVar.D0().f20612c == b.f.V1 && kotlin.text.n.i(str, "account/registry/complete")) {
                        bVar.B0().d();
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        bVar.C0 = str;
                    }
                }
                if (!Intrinsics.a(bVar.C0, str)) {
                    if (bVar.D0().f20612c == b.f.V2 && kotlin.text.n.i(str, "store-checkout/payment")) {
                        hj.a z02 = bVar.z0();
                        HashMap<String, Integer> hashMap = hj.a.f15899e;
                        z02.d("StoreCheckout", null);
                        Intrinsics.checkNotNullParameter(str, "<set-?>");
                        bVar.C0 = str;
                    }
                }
                if (!Intrinsics.a(bVar.C0, str) && kotlin.text.n.i(str, "navigation/bodygram.html?_fr=android")) {
                    Bundle bundle = bVar.f3302i;
                    if (bundle != null) {
                        str2 = bundle.getString("productId");
                    } else {
                        str2 = null;
                    }
                    if (str2 != null) {
                        xm.m L0 = bVar.L0();
                        xm.i iVar = L0.f36246y;
                        wq.j<String> source1 = iVar.h();
                        wq.j<String> source2 = iVar.q();
                        Intrinsics.checkNotNullParameter(source1, "source1");
                        Intrinsics.checkNotNullParameter(source2, "source2");
                        wq.j f10 = wq.j.f(source1, source2, or.b.f26907a);
                        Intrinsics.checkNotNullExpressionValue(f10, "Observable.combineLatest…> { t1, t2 -> t1 to t2 })");
                        h0 r10 = f10.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
                        or.a.a(or.c.h(r10, null, null, new xm.n(L0), 3), L0.f29715i);
                        h0 r11 = bVar.L0().N.r(vq.b.a());
                        Intrinsics.checkNotNullExpressionValue(r11, "observeOn(...)");
                        or.a.a(or.c.h(r11, null, null, new dp.e(bVar, str2), 3), bVar.f12173v0);
                    }
                }
                Intrinsics.checkNotNullParameter(str, "<set-?>");
                bVar.C0 = str;
            }
            Iterator it = b.O0.entrySet().iterator();
            while (true) {
                boolean z11 = true;
                if (!it.hasNext()) {
                    break;
                }
                Map.Entry entry = (Map.Entry) it.next();
                final String str3 = (String) entry.getKey();
                String str4 = (String) entry.getValue();
                if (str4 != null && !kotlin.text.n.k(str4)) {
                    z11 = false;
                }
                if (z11) {
                    bVar.getClass();
                    bVar.C0().H.evaluateJavascript("localStorage.getItem('" + str3 + "')", new ValueCallback() { // from class: dp.a
                        @Override // android.webkit.ValueCallback
                        public final void onReceiveValue(Object obj) {
                            String value = (String) obj;
                            LinkedHashMap linkedHashMap = b.O0;
                            b this$0 = b.this;
                            Intrinsics.checkNotNullParameter(this$0, "this$0");
                            String key = str3;
                            Intrinsics.checkNotNullParameter(key, "$key");
                            if (!Intrinsics.a(value, "null") && o0.f(value)) {
                                xm.m L02 = this$0.L0();
                                Intrinsics.c(value);
                                Intrinsics.checkNotNullParameter(key, "key");
                                Intrinsics.checkNotNullParameter(value, "value");
                                L02.f36246y.z3(key, value);
                                b.O0.put(key, value);
                            }
                        }
                    });
                } else {
                    bVar.getClass();
                    bVar.C0().H.evaluateJavascript("localStorage.setItem('" + str3 + "', '" + str4 + "')", null);
                }
            }
            if (str != null) {
                if (kotlin.text.r.q(str, "_fr", false)) {
                    bVar.getClass();
                    if (!new Regex("^(?:https://)[\\w.-/]+(?:account/registry)").a(str)) {
                        z10 = true;
                        bVar.F0 = z10;
                    }
                }
                z10 = false;
                bVar.F0 = z10;
            }
            if (!this.f12187a) {
                return;
            }
            this.f12187a = false;
            bVar.L0().f29714f.u();
            Uri parse = Uri.parse(str);
            Intrinsics.c(parse);
            b.x0(bVar, parse);
            if (kotlin.text.r.q(bVar.C0, "account/registry/complete", false)) {
                bVar.L0().K.c(o1.f1589a);
            } else if (kotlin.text.r.q(bVar.C0, "checkout/complete", false)) {
                bVar.f12172u0.c(o1.f1589a);
                if (!bVar.E0) {
                    jl.h hVar = bVar.B0;
                    if (hVar != null) {
                        hVar.s(true);
                        bVar.E0 = true;
                    } else {
                        Intrinsics.k("cartBadgeViewModel");
                        throw null;
                    }
                }
            }
        }

        @Override // android.webkit.WebViewClient
        public final void onPageStarted(WebView webView, String str, Bitmap bitmap) {
            String str2;
            super.onPageStarted(webView, str, bitmap);
            boolean z10 = false;
            vt.a.f33658a.f(a0.a.k("onPageStarted ", str), new Object[0]);
            b bVar = b.this;
            if (bVar.E0() instanceof c2) {
                CookieManager cookieManager = CookieManager.getInstance();
                b.c cVar = b.c.f7565a;
                if (!Intrinsics.a(cVar, b.C0092b.f7564a) && !Intrinsics.a(cVar, b.d.f7567a)) {
                    cookieManager.setCookie(str, "stage_flag=stage3; path=/sg;SameSite=None;Secure");
                } else {
                    cookieManager.setCookie(str, "marty_flag=canary; path=/sg;SameSite=None;Secure");
                    cookieManager.setCookie(str, "stage_flag=stage3; path=/sg;SameSite=None;Secure");
                }
            }
            Regex regex = new Regex("^(?:https://)[\\w-.-/]+(?:jp/auth/.*/)");
            String str3 = "";
            if (str == null) {
                str2 = "";
            } else {
                str2 = str;
            }
            if (regex.a(str2)) {
                String path = Uri.parse(str).getPath();
                if (path != null) {
                    str3 = path;
                }
                if (!kotlin.text.r.q(str3, "/logout", false)) {
                    bVar.L0().P.c(o1.f1589a);
                }
            }
            if (this.f12187a) {
                return;
            }
            this.f12187a = true;
            if (str != null) {
                if (kotlin.text.r.q(str, "_fr", false) && !new Regex("^(?:https://)[\\w.-/]+(?:account/registry)").a(str)) {
                    z10 = true;
                }
                bVar.F0 = z10;
            }
            bVar.L0().f29714f.s(true);
        }

        @Override // android.webkit.WebViewClient
        public final WebResourceResponse shouldInterceptRequest(WebView webView, WebResourceRequest webResourceRequest) {
            Uri url;
            boolean z10 = false;
            if (webResourceRequest != null && (url = webResourceRequest.getUrl()) != null && url.isHierarchical()) {
                z10 = true;
            }
            if (z10 && Intrinsics.a(webResourceRequest.getUrl().getQueryParameter("require-camera-permission"), "1")) {
                h0.a.a(b.this.f0(), new String[]{"android.permission.CAMERA"}, 1);
            }
            return super.shouldInterceptRequest(webView, webResourceRequest);
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, WebResourceRequest webResourceRequest) {
            String url;
            Uri uri = null;
            Uri url2 = webResourceRequest != null ? webResourceRequest.getUrl() : null;
            if (webView != null && (url = webView.getUrl()) != null) {
                uri = Uri.parse(url);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            }
            return b(url2, uri);
        }

        @Override // android.webkit.WebViewClient
        public final boolean shouldOverrideUrlLoading(WebView webView, String str) {
            Uri uri;
            String url;
            Uri uri2 = null;
            if (str != null) {
                uri = Uri.parse(str);
                Intrinsics.checkNotNullExpressionValue(uri, "parse(this)");
            } else {
                uri = null;
            }
            if (webView != null && (url = webView.getUrl()) != null) {
                uri2 = Uri.parse(url);
                Intrinsics.checkNotNullExpressionValue(uri2, "parse(this)");
            }
            return b(uri, uri2);
        }
    }

    /* compiled from: BaseWebFragment.kt */
    /* loaded from: classes2.dex */
    public final class c extends WebChromeClient {

        /* renamed from: c, reason: collision with root package name */
        public static final /* synthetic */ int f12180c = 0;

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final androidx.fragment.app.o f12181a;

        public c() {
            f.c d02 = b.this.d0(new g.d(), new a1.b(b.this, 15));
            Intrinsics.checkNotNullExpressionValue(d02, "registerForActivityResult(...)");
            this.f12181a = (androidx.fragment.app.o) d02;
        }

        @Override // android.webkit.WebChromeClient
        public final void onGeolocationPermissionsHidePrompt() {
            vt.a.f33658a.a("onGeolocationPermissionsHidePrompt", new Object[0]);
        }

        @Override // android.webkit.WebChromeClient
        public final void onGeolocationPermissionsShowPrompt(@NotNull String origin, @NotNull GeolocationPermissions.Callback callback) {
            sl.a aVar;
            Intrinsics.checkNotNullParameter(origin, "origin");
            Intrinsics.checkNotNullParameter(callback, "callback");
            a.C0488a c0488a = vt.a.f33658a;
            c0488a.a("onGeolocationPermissionsShowPrompt", new Object[0]);
            b bVar = b.this;
            if (!lj.o.d(bVar)) {
                c0488a.f("GPS is disabled.", new Object[0]);
                bVar.H0().t(sl.a.LOCATION_GPS_OFF, new a(bVar));
            } else {
                if (!lj.o.e(bVar)) {
                    c0488a.f("Location permission is not granted.", new Object[0]);
                    fn.a H0 = bVar.H0();
                    if (bVar.p0("android.permission.ACCESS_COARSE_LOCATION")) {
                        aVar = sl.a.LOCATION_STORE_LIST;
                    } else {
                        aVar = sl.a.LOCATION_DENIED;
                    }
                    H0.t(aVar, new C0166b(callback, origin, bVar));
                    return;
                }
                c0488a.f("Location permission is granted.", new Object[0]);
                callback.invoke(origin, true, false);
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onPermissionRequest(PermissionRequest permissionRequest) {
            if (permissionRequest != null) {
                permissionRequest.grant(permissionRequest.getResources());
            }
        }

        @Override // android.webkit.WebChromeClient
        public final void onProgressChanged(WebView webView, int i10) {
            super.onProgressChanged(webView, i10);
            b bVar = b.this;
            if (i10 == 100 && kotlin.text.r.q(bVar.C0, "account/registry/complete", false)) {
                xm.m L0 = bVar.L0();
                L0.K.c(o1.f1589a);
            } else if (i10 == 100 && kotlin.text.r.q(bVar.C0, "checkout/complete", false)) {
                bVar.f12172u0.c(o1.f1589a);
                if (!bVar.E0) {
                    jl.h hVar = bVar.B0;
                    if (hVar != null) {
                        hVar.s(true);
                        bVar.E0 = true;
                    } else {
                        Intrinsics.k("cartBadgeViewModel");
                        throw null;
                    }
                }
            }
        }

        @Override // android.webkit.WebChromeClient
        public final boolean onShowFileChooser(WebView webView, ValueCallback<Uri[]> valueCallback, WebChromeClient.FileChooserParams fileChooserParams) {
            b bVar = b.this;
            bVar.M0 = valueCallback;
            if (lj.o.c(bVar)) {
                b.w0(bVar);
                return true;
            }
            this.f12181a.a("android.permission.CAMERA");
            return true;
        }

        /* compiled from: BaseWebFragment.kt */
        /* loaded from: classes2.dex */
        public static final class a implements a.b {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ b f12183a;

            public a(b bVar) {
                this.f12183a = bVar;
            }

            @Override // bo.a.b
            public final void a() {
                this.f12183a.r0(new Intent("android.settings.LOCATION_SOURCE_SETTINGS"), 1, null);
            }

            @Override // bo.a.b
            public final void b() {
            }

            @Override // bo.a.b
            public final void onDismiss() {
            }
        }

        /* compiled from: BaseWebFragment.kt */
        /* renamed from: dp.b$c$b, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0166b implements a.b {

            /* renamed from: a, reason: collision with root package name */
            public final /* synthetic */ GeolocationPermissions.Callback f12184a;

            /* renamed from: b, reason: collision with root package name */
            public final /* synthetic */ String f12185b;

            /* renamed from: c, reason: collision with root package name */
            public final /* synthetic */ b f12186c;

            public C0166b(GeolocationPermissions.Callback callback, String str, b bVar) {
                this.f12184a = callback;
                this.f12185b = str;
                this.f12186c = bVar;
            }

            @Override // bo.a.b
            public final void onDismiss() {
                this.f12184a.invoke(this.f12185b, lj.o.e(this.f12186c), false);
            }

            @Override // bo.a.b
            public final void a() {
            }

            @Override // bo.a.b
            public final void b() {
            }
        }
    }

    /* JADX INFO: Access modifiers changed from: private */
    public final void M0(String str) {
    }
}
