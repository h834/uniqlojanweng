package dp;

import an.o1;
import an.s1;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.util.Log;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.CookieManager;
import android.webkit.JavascriptInterface;
import android.webkit.WebView;
import android.widget.TextView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import androidx.lifecycle.t;
import ar.a;
import cl.a0;
import cl.b0;
import cl.y;
import cl.z;
import com.google.android.gms.tasks.Task;
import com.google.android.gms.tasks.TaskCompletionSource;
import com.google.android.gms.tasks.Tasks;
import com.google.android.material.snackbar.Snackbar;
import com.google.android.play.core.review.ReviewException;
import com.uniqlo.ja.catalogue.view.mobile.deeplink.DeepLinkActivity;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;
import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;
import com.uniqlo.sg.catalogue.R;
import dp.b;
import fo.g2;
import gk.o;
import hj.a;
import hr.h0;
import hr.u0;
import hr.x;
import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import jj.je0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import lj.l0;
import lj.o0;
import org.jetbrains.annotations.NotNull;
import q8.a1;

/* compiled from: NewWebLoginFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class m extends dp.b implements je0 {
    public static final /* synthetic */ int X0 = 0;
    public b0 P0;
    public sj.f Q0;
    public rk.d R0;
    public sd.e S0;
    public sd.a T0;
    public boolean U0;
    public boolean V0;
    public boolean W0;

    /* compiled from: NewWebLoginFragment.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        @NotNull
        public static m a(String str, String str2, boolean z10, boolean z11, Boolean bool, boolean z12, Boolean bool2, Boolean bool3) {
            boolean z13;
            boolean z14;
            m mVar = new m();
            Bundle bundle = new Bundle();
            bundle.putString("url", str);
            bundle.putString("title", str2);
            bundle.putBoolean("showNavigation", z10);
            bundle.putBoolean("checkLogin", z11);
            boolean z15 = false;
            if (bool != null) {
                z13 = bool.booleanValue();
            } else {
                z13 = false;
            }
            bundle.putBoolean("isAuthOptional", z13);
            bundle.putBoolean("newAccountRegistered", false);
            bundle.putBoolean("forPersonalCheckOut", z12);
            if (bool2 != null) {
                z14 = bool2.booleanValue();
            } else {
                z14 = false;
            }
            bundle.putBoolean("fromDeepLink", z14);
            if (bool3 != null) {
                z15 = bool3.booleanValue();
            }
            bundle.putBoolean("loadUrlWithoutLogin", z15);
            mVar.k0(bundle);
            return mVar;
        }

        public static /* synthetic */ m b(String str, String str2) {
            Boolean bool = Boolean.FALSE;
            return a(str, str2, false, false, bool, false, bool, bool);
        }
    }

    /* compiled from: NewWebLoginFragment.kt */
    /* loaded from: classes2.dex */
    public final class b extends b.C0165b {

        /* compiled from: NewWebLoginFragment.kt */
        /* loaded from: classes2.dex */
        public /* synthetic */ class a {

            /* renamed from: a */
            public static final /* synthetic */ int[] f12230a;

            static {
                int[] iArr = new int[s1.values().length];
                try {
                    iArr[s1.JP.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                f12230a = iArr;
            }
        }

        public b() {
            super();
        }

        @JavascriptInterface
        public final void closeWebView() {
            vt.a.f33658a.a("storeMode closeWebView", new Object[0]);
            wi.a b9 = lj.o.b(m.this);
            if (b9 != null) {
                b9.f34280n.d(b9.f34271d);
            }
        }

        @JavascriptInterface
        public final void deleteScannedProducts() {
            vt.a.f33658a.a("storeMode deleteScannedProducts", new Object[0]);
            b0 b0Var = m.this.P0;
            if (b0Var != null) {
                xq.b m4 = b0Var.T.F3().m();
                Intrinsics.checkNotNullExpressionValue(m4, "subscribe(...)");
                or.a.a(m4, b0Var.f29715i);
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }

        @JavascriptInterface
        public final void receiveAnalyticsData(@NotNull String json) {
            m mVar;
            Intrinsics.checkNotNullParameter(json, "json");
            vt.a.f33658a.a(a0.a.k("WebView::receiveAnalyticsData : ", json), new Object[0]);
            try {
                a.C0211a c0211a = (a.C0211a) new jh.h().d(a.C0211a.class, json);
                if (c0211a.b() == null) {
                    te.c.a().c(new Exception(c0211a.toString()));
                    return;
                }
                boolean a10 = Intrinsics.a(c0211a.c(), "Delivery option");
                m mVar2 = m.this;
                if (a10) {
                    xm.m L0 = mVar2.L0();
                    String title = mVar2.y(R.string.text_checkout_title);
                    Intrinsics.checkNotNullExpressionValue(title, "getString(...)");
                    Intrinsics.checkNotNullParameter(title, "title");
                    L0.R.c(title);
                } else if (Intrinsics.a(c0211a.c(), "Cart")) {
                    xm.m L02 = mVar2.L0();
                    String title2 = mVar2.y(R.string.text_cart);
                    Intrinsics.checkNotNullExpressionValue(title2, "getString(...)");
                    Intrinsics.checkNotNullParameter(title2, "title");
                    L02.R.c(title2);
                }
                a1 a1Var = ac.g.f451b;
                if (a1Var != null) {
                    if (a.f12230a[l0.a(a1Var).ordinal()] == 1) {
                        String d5 = c0211a.d();
                        if (d5 != null) {
                            if (kotlin.text.r.q(d5, "store-checkout/complete", false)) {
                                mVar2.B0().k(c0211a);
                                hj.a z02 = mVar2.z0();
                                HashMap<String, Integer> hashMap = hj.a.f15899e;
                                z02.d("StoreCheckoutCompletion", null);
                                mVar = mVar2;
                                hj.a.b(mVar2.z0(), "Ecommerce", "Purchase", null, 0L, null, null, null, null, c0211a, null, null, null, null, "purchase-store_inventory", 64508);
                            } else {
                                mVar = mVar2;
                                if (kotlin.text.r.q(d5, "checkout/complete", false)) {
                                    m.N0(c0211a, mVar);
                                }
                            }
                        } else {
                            mVar = mVar2;
                        }
                        if (c0211a.f()) {
                            hj.a.b(mVar.z0(), "Cart", "1click_uniqlopay", null, 0L, null, null, null, null, null, null, null, null, null, null, 131068);
                            return;
                        }
                        return;
                    }
                    if (Intrinsics.a(c0211a.b(), "purchase")) {
                        m.N0(c0211a, mVar2);
                    }
                    String d10 = c0211a.d();
                    if (d10 != null) {
                        if (kotlin.text.r.q(d10, "store-checkout/complete", false)) {
                            mVar2.B0().k(c0211a);
                            hj.a z03 = mVar2.z0();
                            HashMap<String, Integer> hashMap2 = hj.a.f15899e;
                            z03.d("StoreCheckoutCompletion", null);
                            hj.a.b(mVar2.z0(), "Ecommerce", "Purchase", null, 0L, null, null, null, null, c0211a, null, null, null, null, "purchase-store_inventory", 64508);
                        } else if (kotlin.text.r.q(d10, "checkout/complete", false)) {
                            m.N0(c0211a, mVar2);
                        }
                    }
                    if (c0211a.f()) {
                        hj.a.b(mVar2.z0(), "Cart", "1click_uniqlopay", null, 0L, null, null, null, null, null, null, null, null, null, null, 131068);
                        return;
                    }
                    return;
                }
                Intrinsics.k("regionPreferences");
                throw null;
            } catch (Exception e10) {
                te.c.a().c(e10);
            }
        }

        @Override // dp.b.C0165b
        @JavascriptInterface
        public void willOpen(@NotNull String json) {
            Boolean bool;
            Intrinsics.checkNotNullParameter(json, "json");
            super.willOpen(json);
            try {
                String a10 = ((b.e) new jh.h().d(b.e.class, json)).a();
                if (a10 != null) {
                    bool = Boolean.valueOf(kotlin.text.r.q(a10, "/member/email/complete", false));
                } else {
                    bool = null;
                }
                Intrinsics.c(bool);
                if (bool.booleanValue()) {
                    sj.f fVar = m.this.Q0;
                    if (fVar != null) {
                        sj.f.x(fVar, false, false, 3);
                    } else {
                        Intrinsics.k("accountSettingViewModel");
                        throw null;
                    }
                }
            } catch (Exception e10) {
                te.c.a().c(e10);
            }
        }
    }

    /* compiled from: NewWebLoginFragment.kt */
    /* loaded from: classes2.dex */
    public static final class c<T> implements yq.e {
        public c() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            gk.n it = (gk.n) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            if (it.h == o.a.EC_TOKEN_EXPIRED) {
                m mVar = m.this;
                if (mVar.W0) {
                    b0 b0Var = mVar.P0;
                    if (b0Var != null) {
                        b0Var.H(mVar.J0());
                        return;
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                mVar.O0(false);
            }
        }
    }

    /* compiled from: NewWebLoginFragment.kt */
    /* loaded from: classes2.dex */
    public static final class d<T> implements yq.e {
        public d() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            m mVar = m.this;
            b0 b0Var = mVar.P0;
            if (b0Var != null) {
                b0Var.T.k0();
                wi.a b9 = lj.o.b(mVar);
                if (b9 != null) {
                    b9.f34280n.d(b9.f34271d);
                    return;
                }
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
    }

    /* compiled from: NewWebLoginFragment.kt */
    /* loaded from: classes2.dex */
    public static final class e<T> implements yq.e {
        public e() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            Fragment fragment;
            boolean z10;
            String path;
            o1 it = (o1) obj;
            Intrinsics.checkNotNullParameter(it, "it");
            m mVar = m.this;
            mVar.G0 = true;
            mVar.f0().setResult(-1);
            if (mVar.U0) {
                b0 b0Var = mVar.P0;
                if (b0Var != null) {
                    or.a.a(or.c.h(b0Var.f7497a0, null, null, new o(mVar), 3), mVar.f12173v0);
                    sj.f fVar = mVar.Q0;
                    if (fVar != null) {
                        sj.f.x(fVar, false, true, 1);
                        View view = mVar.C0().f15082e;
                        Intrinsics.checkNotNullExpressionValue(view, "getRoot(...)");
                        String text = mVar.y(R.string.text_login_complete);
                        Intrinsics.checkNotNullExpressionValue(text, "getString(...)");
                        Intrinsics.checkNotNullParameter(view, "view");
                        Intrinsics.checkNotNullParameter(text, "text");
                        Snackbar i10 = Snackbar.i(view, text, -1);
                        Intrinsics.checkNotNullExpressionValue(i10, "make(...)");
                        Intrinsics.checkNotNullParameter(i10, "<this>");
                        ((TextView) i10.f9442i.findViewById(R.id.snackbar_action)).setAllCaps(false);
                        i10.l();
                        return;
                    }
                    Intrinsics.k("accountSettingViewModel");
                    throw null;
                }
                Intrinsics.k("viewModel");
                throw null;
            }
            wi.a b9 = lj.o.b(mVar);
            if (b9 != null) {
                fragment = b9.f();
            } else {
                fragment = null;
            }
            if (fragment instanceof g2) {
                if (o0.f(mVar.J0()) && (path = Uri.parse(mVar.J0()).getPath()) != null && new Regex(".+/products/.+/[0-9]{2}/size").c(path)) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (z10) {
                    sj.f fVar2 = mVar.Q0;
                    if (fVar2 != null) {
                        sj.f.x(fVar2, false, false, 3);
                        String J0 = mVar.J0();
                        if (J0 != null) {
                            mVar.C0().H.clearHistory();
                            mVar.C0().H.loadUrl(J0);
                            return;
                        }
                        return;
                    }
                    Intrinsics.k("accountSettingViewModel");
                    throw null;
                }
            }
            if (mVar.s() instanceof HomeActivity) {
                sj.f fVar3 = mVar.Q0;
                if (fVar3 != null) {
                    sj.f.x(fVar3, false, false, 3);
                    wi.a b10 = lj.o.b(mVar);
                    if (b10 != null) {
                        b10.f34280n.d(b10.f34271d);
                        return;
                    }
                    return;
                }
                Intrinsics.k("accountSettingViewModel");
                throw null;
            }
            if (mVar.s() instanceof AccountRegistrationActivity) {
                sj.f fVar4 = mVar.Q0;
                if (fVar4 != null) {
                    sj.f.x(fVar4, false, false, 3);
                    mVar.f0().finish();
                    return;
                } else {
                    Intrinsics.k("accountSettingViewModel");
                    throw null;
                }
            }
            if (mVar.s() instanceof NewWebLoginActivity) {
                sj.f fVar5 = mVar.Q0;
                if (fVar5 != null) {
                    sj.f.x(fVar5, false, true, 1);
                    mVar.f0().finish();
                    return;
                } else {
                    Intrinsics.k("accountSettingViewModel");
                    throw null;
                }
            }
            mVar.f0().finish();
        }
    }

    /* compiled from: NewWebLoginFragment.kt */
    /* loaded from: classes2.dex */
    public static final class f<T> implements yq.e {
        public f() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            boolean z10;
            int i10 = m.X0;
            m mVar = m.this;
            Bundle bundle = mVar.f3302i;
            if (bundle != null) {
                z10 = bundle.getBoolean("newAccountRegistered", false);
            } else {
                z10 = false;
            }
            if (z10) {
                Snackbar.i(mVar.C0().f15082e, mVar.y(R.string.text_new_account_registration_complete), 0).l();
            }
            mVar.B0().d();
            mVar.O0(false);
        }
    }

    /* compiled from: NewWebLoginFragment.kt */
    /* loaded from: classes2.dex */
    public static final class g<T> implements yq.e {
        public g() {
        }

        @Override // yq.e
        public final void accept(Object obj) {
            int i10 = m.X0;
            m.this.P0();
        }
    }

    static {
        new a();
    }

    public static final void N0(a.C0211a c0211a, m mVar) {
        tr.b<o1> bVar = mVar.f12172u0;
        bVar.getClass();
        h0 r10 = new u0(bVar).r(vq.b.a());
        Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
        or.a.a(or.c.h(r10, null, null, new n(c0211a, mVar), 3), mVar.f12173v0);
        hj.a.b(mVar.z0(), "Ecommerce", "Purchase", null, 0L, null, null, null, null, c0211a, null, null, null, null, null, 130044);
        mVar.B0().k(c0211a);
    }

    @Override // dp.b
    public final b.C0165b G0() {
        return new b();
    }

    @Override // dp.b, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        boolean z10;
        boolean z11;
        boolean z12;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            z10 = bundle.getBoolean("checkLogin", false);
        } else {
            z10 = false;
        }
        this.U0 = z10;
        Bundle bundle2 = this.f3302i;
        if (bundle2 != null) {
            z11 = bundle2.getBoolean("loadUrlWithoutLogin", false);
        } else {
            z11 = false;
        }
        this.W0 = z11;
        this.V0 = this.U0;
        CookieManager.getInstance().setAcceptCookie(true);
        String J0 = J0();
        if (J0 != null && J0.length() != 0) {
            z12 = false;
        } else {
            z12 = true;
        }
        if (z12) {
            O0(false);
        } else {
            Regex regex = new Regex("^(?:https://)[\\w.-/]+(?:account/registry)");
            String J02 = J0();
            Intrinsics.c(J02);
            if (regex.a(J02)) {
                O0(true);
            } else {
                P0();
            }
        }
        b0 b0Var = this.P0;
        if (b0Var != null) {
            cl.l lVar = new cl.l(b0Var);
            tr.b<o1> bVar = b0Var.P;
            bVar.getClass();
            x xVar = new x(bVar, lVar);
            cl.m mVar = new cl.m(b0Var);
            a.m mVar2 = ar.a.f6230e;
            a.h hVar = ar.a.f6228c;
            xq.b v4 = xVar.v(mVar, mVar2, hVar);
            Intrinsics.checkNotNullExpressionValue(v4, "subscribe(...)");
            or.a.a(v4, b0Var.f29715i);
            b0 b0Var2 = this.P0;
            if (b0Var2 != null) {
                String d5 = b0Var2.f36246y.d();
                Intrinsics.checkNotNullParameter(d5, "<set-?>");
                b0Var2.f29727v = d5;
                Bundle bundle3 = this.f3302i;
                if (bundle3 != null) {
                    boolean z13 = bundle3.getBoolean("fromDeepLink", false);
                    b0 b0Var3 = this.P0;
                    if (b0Var3 != null) {
                        b0Var3.T.r(z13);
                    } else {
                        Intrinsics.k("viewModel");
                        throw null;
                    }
                }
                t tVar = this.W;
                b0 b0Var4 = this.P0;
                if (b0Var4 != null) {
                    tVar.a(b0Var4);
                    b0 b0Var5 = this.P0;
                    if (b0Var5 != null) {
                        xq.b v10 = b0Var5.s().r(vq.b.a()).v(new c(), mVar2, hVar);
                        Intrinsics.checkNotNullExpressionValue(v10, "subscribe(...)");
                        xq.a aVar = this.f12173v0;
                        or.a.a(v10, aVar);
                        b0 b0Var6 = this.P0;
                        if (b0Var6 != null) {
                            xq.b v11 = b0Var6.L.i(3000L, TimeUnit.MILLISECONDS).r(vq.b.a()).v(new d(), mVar2, hVar);
                            Intrinsics.checkNotNullExpressionValue(v11, "subscribe(...)");
                            or.a.a(v11, aVar);
                            b0 b0Var7 = this.P0;
                            if (b0Var7 != null) {
                                xq.b v12 = b0Var7.f36245x.d5().v(new e(), mVar2, hVar);
                                Intrinsics.checkNotNullExpressionValue(v12, "subscribe(...)");
                                or.a.a(v12, aVar);
                                b0 b0Var8 = this.P0;
                                if (b0Var8 != null) {
                                    xq.b v13 = b0Var8.K.j().i(5L, TimeUnit.SECONDS).v(new f(), mVar2, hVar);
                                    Intrinsics.checkNotNullExpressionValue(v13, "subscribe(...)");
                                    or.a.a(v13, aVar);
                                    b0 b0Var9 = this.P0;
                                    if (b0Var9 != null) {
                                        xq.b v14 = b0Var9.Y.v(new g(), mVar2, hVar);
                                        Intrinsics.checkNotNullExpressionValue(v14, "subscribe(...)");
                                        or.a.a(v14, aVar);
                                        r0.b K0 = K0();
                                        v f02 = f0();
                                        this.R0 = (rk.d) a2.p.e(f02, "requireActivity(...)", f02, K0, rk.d.class);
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

    @Override // dp.b, androidx.fragment.app.Fragment
    public final void K(Bundle bundle) {
        Task task;
        super.K(bundle);
        Context g0 = g0();
        Context applicationContext = g0.getApplicationContext();
        if (applicationContext != null) {
            g0 = applicationContext;
        }
        sd.e eVar = new sd.e(new sd.h(g0));
        Intrinsics.checkNotNullExpressionValue(eVar, "create(...)");
        this.S0 = eVar;
        sd.h hVar = eVar.f30706a;
        td.g gVar = sd.h.f30713c;
        gVar.a("requestInAppReview (%s)", hVar.f30715b);
        if (hVar.f30714a == null) {
            Object[] objArr = new Object[0];
            if (Log.isLoggable("PlayCore", 6)) {
                Log.e("PlayCore", td.g.b(gVar.f31653a, "Play Store app is either not installed or not the official version", objArr));
            }
            task = Tasks.forException(new ReviewException());
        } else {
            TaskCompletionSource taskCompletionSource = new TaskCompletionSource();
            td.q qVar = hVar.f30714a;
            sd.f fVar = new sd.f(hVar, taskCompletionSource, taskCompletionSource);
            synchronized (qVar.f31673f) {
                qVar.f31672e.add(taskCompletionSource);
                taskCompletionSource.getTask().addOnCompleteListener(new td.i(0, qVar, taskCompletionSource));
            }
            synchronized (qVar.f31673f) {
                if (qVar.f31677k.getAndIncrement() > 0) {
                    td.g gVar2 = qVar.f31669b;
                    Object[] objArr2 = new Object[0];
                    gVar2.getClass();
                    if (Log.isLoggable("PlayCore", 3)) {
                        Log.d("PlayCore", td.g.b(gVar2.f31653a, "Already connected to the service.", objArr2));
                    }
                }
            }
            qVar.a().post(new td.k(qVar, taskCompletionSource, fVar));
            task = taskCompletionSource.getTask();
        }
        task.addOnCompleteListener(new gl.i(this, 1));
    }

    @Override // dp.b, androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        WebView webView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View M = super.M(inflater, viewGroup, bundle);
        if (M != null && (webView = (WebView) M.findViewById(R.id.webView)) != null) {
            webView.getSettings().setLoadWithOverviewMode(true);
            webView.getSettings().setUseWideViewPort(true);
            webView.getSettings().setSupportZoom(true);
            webView.getSettings().setBuiltInZoomControls(true);
            webView.getSettings().setDisplayZoomControls(false);
        }
        return M;
    }

    public final void O0(boolean z10) {
        cr.g d5;
        cr.g d10;
        b0 b0Var = this.P0;
        if (b0Var != null) {
            an.l bffVersion = E0().x();
            Intrinsics.checkNotNullParameter(bffVersion, "bffVersion");
            xq.a aVar = b0Var.f29715i;
            cl.a aVar2 = b0Var.T;
            if (z10) {
                ir.p q22 = aVar2.q2();
                cl.n nVar = new cl.n(b0Var);
                q22.getClass();
                ir.e eVar = new ir.e(q22, nVar);
                Intrinsics.checkNotNullExpressionValue(eVar, "doOnSubscribe(...)");
                or.a.a(or.c.d(eVar, or.c.f26909b, new cl.o(b0Var)), aVar);
            } else {
                ir.p L2 = aVar2.L2();
                cl.p pVar = new cl.p(b0Var);
                L2.getClass();
                ir.e eVar2 = new ir.e(L2, pVar);
                Intrinsics.checkNotNullExpressionValue(eVar2, "doOnSubscribe(...)");
                or.a.a(or.c.d(eVar2, or.c.f26909b, new cl.q(b0Var)), aVar);
            }
            d5 = or.c.d(aVar2.e5(), or.c.f26909b, new cl.s(b0Var));
            or.a.a(d5, aVar);
            or.a.a(or.c.h(aVar2.K2(), null, null, new cl.v(b0Var), 3), aVar);
            if (bffVersion == an.l.V1) {
                d10 = or.c.d(aVar2.v2(), or.c.f26909b, new cl.x(b0Var));
                or.a.a(d10, aVar);
                return;
            }
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    public final void P0() {
        Boolean bool;
        boolean z10;
        Bundle bundle = this.f3302i;
        if (bundle != null) {
            bool = Boolean.valueOf(bundle.getBoolean("forPersonalCheckOut"));
        } else {
            bool = null;
        }
        Bundle bundle2 = this.f3302i;
        boolean z11 = false;
        if (bundle2 != null) {
            z10 = bundle2.getBoolean("isAuthOptional", false);
        } else {
            z10 = false;
        }
        b0 b0Var = this.P0;
        if (b0Var != null) {
            String J0 = J0();
            if (bool != null) {
                z11 = bool.booleanValue();
            }
            if (J0 != null) {
                b0Var.f29714f.s(true);
                b0Var.T.t1(J0, z11, z10);
                return;
            }
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // dp.b, androidx.fragment.app.Fragment
    public final boolean S(@NotNull MenuItem item) {
        Intrinsics.checkNotNullParameter(item, "item");
        if (item.getItemId() == 16908332) {
            if (f0() instanceof DeepLinkActivity) {
                f0().onBackPressed();
                return true;
            }
            if (this.V0) {
                super.S(item);
                return true;
            }
            lj.o.f(this).finish();
            return true;
        }
        return super.S(item);
    }

    @Override // dp.b, androidx.fragment.app.Fragment
    public final void T() {
        super.T();
        rk.d dVar = this.R0;
        if (dVar != null) {
            dVar.t(-1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // dp.b, androidx.fragment.app.Fragment
    public final void V() {
        super.V();
        rk.d dVar = this.R0;
        if (dVar != null) {
            dVar.t(1);
            b0 b0Var = this.P0;
            if (b0Var != null) {
                if (b0Var.T.w() && !(s() instanceof DeepLinkActivity)) {
                    b0 b0Var2 = this.P0;
                    if (b0Var2 != null) {
                        b0Var2.T.r(false);
                        wi.a b9 = lj.o.b(this);
                        if (b9 != null) {
                            b9.f34280n.d(b9.f34271d);
                            return;
                        }
                        return;
                    }
                    Intrinsics.k("viewModel");
                    throw null;
                }
                return;
            }
            Intrinsics.k("viewModel");
            throw null;
        }
        Intrinsics.k("bottomNavigationViewModel");
        throw null;
    }

    @Override // dp.b, androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        Intrinsics.checkNotNullParameter(view, "view");
        super.Z(view, bundle);
        b0 b0Var = this.P0;
        if (b0Var != null) {
            cl.a aVar = b0Var.T;
            ir.h j22 = aVar.j2();
            kr.g gVar = sr.a.f31338d;
            ir.p g4 = j22.k(gVar).g(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(g4, "observeOn(...)");
            cr.g d5 = or.c.d(g4, or.c.f26909b, new y(b0Var));
            xq.a aVar2 = b0Var.f29715i;
            or.a.a(d5, aVar2);
            h0 r10 = aVar.j().x(gVar).r(vq.b.a());
            Intrinsics.checkNotNullExpressionValue(r10, "observeOn(...)");
            or.a.a(or.c.h(r10, z.f7539a, null, new a0(b0Var), 2), aVar2);
            return;
        }
        Intrinsics.k("viewModel");
        throw null;
    }

    @Override // jj.je0
    public final boolean b() {
        return false;
    }

    @Override // jj.je0
    public final boolean e() {
        return true;
    }

    @Override // jj.je0
    public final String m() {
        return null;
    }

    @Override // jj.je0
    public final String n() {
        return null;
    }

    @Override // dp.b
    @NotNull
    public final xm.m y0() {
        this.P0 = (b0) new r0(this, K0()).a(b0.class);
        this.Q0 = (sj.f) new r0(this, K0()).a(sj.f.class);
        b0 b0Var = this.P0;
        if (b0Var != null) {
            return b0Var;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
