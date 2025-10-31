package com.uniqlo.ja.catalogue.view.mobile.web;

import a2.p;
import an.g2;
import android.content.Context;
import android.net.Uri;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.webkit.WebView;
import androidx.activity.n;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import androidx.lifecycle.r0;
import com.uniqlo.sg.catalogue.R;
import fo.q0;
import java.util.List;
import jj.je0;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import rk.d;
import xl.e1;
import xm.l;
import xm.m;
import y4.w;
import y4.z;

/* compiled from: WebBrowserFragment.kt */
@Metadata
/* loaded from: classes2.dex */
public final class a extends dp.b implements je0 {
    public static final /* synthetic */ int T0 = 0;
    public d P0;
    public WebView Q0;
    public int R0;
    public int S0;

    /* compiled from: WebBrowserFragment.kt */
    /* renamed from: com.uniqlo.ja.catalogue.view.mobile.web.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0147a {
        @NotNull
        public static a a(String str, String str2, String str3, String str4, boolean z10) {
            a aVar = new a();
            Bundle bundle = new Bundle(3);
            bundle.putString("url", str);
            bundle.putString("title", str2);
            bundle.putBoolean("showNavigation", z10);
            bundle.putString("productId", str3);
            bundle.putString("l1Id", str4);
            aVar.k0(bundle);
            return aVar;
        }
    }

    /* compiled from: WebBrowserFragment.kt */
    /* loaded from: classes2.dex */
    public static final class b extends z {
        public b() {
        }

        @Override // y4.w.d
        public final void c(@NotNull w transition) {
            Intrinsics.checkNotNullParameter(transition, "transition");
            a aVar = a.this;
            aVar.L0().H(aVar.J0());
        }
    }

    @Override // dp.b, androidx.fragment.app.Fragment
    public final void J(@NotNull Context context) {
        Object obj;
        Intrinsics.checkNotNullParameter(context, "context");
        super.J(context);
        this.f12175x0 = -1;
        Fragment.d dVar = this.R;
        w wVar = null;
        if (dVar == null) {
            obj = null;
        } else {
            obj = dVar.f3326l;
        }
        if (obj instanceof w) {
            wVar = (w) obj;
        }
        if (wVar != null) {
            wVar.b(new b());
        } else {
            L0().H(J0());
        }
        r0.b K0 = K0();
        v f02 = f0();
        this.P0 = (d) p.e(f02, "requireActivity(...)", f02, K0, d.class);
    }

    @Override // dp.b, androidx.fragment.app.Fragment
    public final View M(@NotNull LayoutInflater inflater, ViewGroup viewGroup, Bundle bundle) {
        WebView webView;
        Intrinsics.checkNotNullParameter(inflater, "inflater");
        View M = super.M(inflater, viewGroup, bundle);
        if (M != null) {
            webView = (WebView) M.findViewById(R.id.webView);
        } else {
            webView = null;
        }
        this.Q0 = webView;
        if (webView != null) {
            webView.getSettings().setLoadWithOverviewMode(true);
            webView.getSettings().setUseWideViewPort(true);
            webView.getSettings().setSupportZoom(true);
            webView.getSettings().setBuiltInZoomControls(true);
            webView.getSettings().setDisplayZoomControls(false);
            webView.setOnScrollChangeListener(new q0(1, this));
        }
        return M;
    }

    @Override // dp.b, androidx.fragment.app.Fragment
    public final void O() {
        super.O();
        d dVar = this.P0;
        if (dVar != null) {
            dVar.t(-1);
        } else {
            Intrinsics.k("bottomNavigationViewModel");
            throw null;
        }
    }

    @Override // dp.b, androidx.fragment.app.Fragment
    public final void Z(@NotNull View view, Bundle bundle) {
        WebView webView;
        Intrinsics.checkNotNullParameter(view, "view");
        super.Z(view, bundle);
        d dVar = this.P0;
        if (dVar != null) {
            dVar.t(1);
            C0().D.addOnLayoutChangeListener(new View.OnLayoutChangeListener() { // from class: dp.r
                @Override // android.view.View.OnLayoutChangeListener
                public final void onLayoutChange(View view2, int i10, int i11, int i12, int i13, int i14, int i15, int i16, int i17) {
                    int i18 = com.uniqlo.ja.catalogue.view.mobile.web.a.T0;
                    com.uniqlo.ja.catalogue.view.mobile.web.a this$0 = com.uniqlo.ja.catalogue.view.mobile.web.a.this;
                    Intrinsics.checkNotNullParameter(this$0, "this$0");
                    if (i13 > i17) {
                        rk.d dVar2 = this$0.P0;
                        if (dVar2 != null) {
                            dVar2.t(1);
                        } else {
                            Intrinsics.k("bottomNavigationViewModel");
                            throw null;
                        }
                    }
                }
            });
            if (this.S0 != 0 && (webView = this.Q0) != null) {
                webView.post(new n(this, 19));
                return;
            }
            return;
        }
        Intrinsics.k("bottomNavigationViewModel");
        throw null;
    }

    @Override // jj.je0
    public final boolean b() {
        return false;
    }

    @Override // jj.je0
    public final boolean e() {
        List<String> list;
        String version = E0().x().name();
        String J0 = J0();
        Intrinsics.checkNotNullParameter(version, "version");
        e1 e1Var = null;
        if (J0 != null) {
            Uri parse = Uri.parse(J0);
            if (parse != null) {
                list = parse.getPathSegments();
            } else {
                list = null;
            }
            if (list != null) {
                e1[] values = e1.values();
                int length = values.length;
                int i10 = 0;
                while (true) {
                    if (i10 >= length) {
                        break;
                    }
                    e1 e1Var2 = values[i10];
                    if (list.contains(g2.a(e1Var2, version))) {
                        e1Var = e1Var2;
                        break;
                    }
                    i10++;
                }
            }
        }
        if (e1Var == null) {
            return false;
        }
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
    public final m y0() {
        l lVar = (l) new r0(this, K0()).a(l.class);
        if (lVar != null) {
            return lVar;
        }
        Intrinsics.k("viewModel");
        throw null;
    }
}
