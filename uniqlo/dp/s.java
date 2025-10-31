package dp;

import an.a1;
import an.b1;
import android.content.Context;
import android.net.Uri;
import android.webkit.WebView;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.v;
import com.uniqlo.ja.catalogue.view.mobile.reviewlist.ReviewListActivity;
import java.util.Stack;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import yr.h;

/* compiled from: WebUriListener.kt */
/* loaded from: classes2.dex */
public final class s extends an.k {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final fn.a f12241d;

    /* renamed from: e, reason: collision with root package name */
    public final wi.a f12242e;

    /* renamed from: f, reason: collision with root package name */
    public final String f12243f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final WebView f12244g;

    @NotNull
    public final k7.b h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final w7.b f12245i;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public s(@NotNull fn.a navigator, wi.a aVar, String str, @NotNull WebView webView, @NotNull k7.b endpoint, @NotNull w7.b apiParameter) {
        super(endpoint, navigator, "");
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(webView, "webView");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        Intrinsics.checkNotNullParameter(apiParameter, "apiParameter");
        this.f12241d = navigator;
        this.f12242e = aVar;
        this.f12243f = str;
        this.f12244g = webView;
        this.h = endpoint;
        this.f12245i = apiParameter;
    }

    /* JADX WARN: Code restructure failed: missing block: B:32:0x00a2, code lost:
    
        if (kotlin.jvm.internal.Intrinsics.a(r7, ep.b.class.getSimpleName()) != false) goto L37;
     */
    @Override // an.k, an.e2
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public final boolean a(int i10, @NotNull Uri uri) {
        Context context;
        Fragment f10;
        boolean z10;
        Fragment f11;
        v s10;
        boolean z11;
        Stack<Fragment> g4;
        Fragment f12;
        v s11;
        Intrinsics.checkNotNullParameter(uri, "uri");
        int id2 = a1.MEMBER.getId();
        fn.a aVar = this.f12241d;
        ReviewListActivity reviewListActivity = null;
        wi.a aVar2 = this.f12242e;
        if (i10 == id2) {
            fn.a.j(aVar, b1.f1312c, false, null, 6);
            if (aVar2 != null && (f12 = aVar2.f()) != null && (s11 = f12.s()) != null) {
                s11.finishAffinity();
            }
            return false;
        }
        if (i10 == a1.WEB_HOME.getId()) {
            String uri2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            w7.b bVar = this.f12245i;
            if (kotlin.text.r.q(uri2, a0.a.l("/", bVar.B0(), "/", bVar.getLocale()), false) && !uri.getQueryParameterNames().contains("nointercept")) {
                boolean z12 = true;
                if (aVar2 != null && aVar2.l()) {
                    z10 = true;
                } else {
                    z10 = false;
                }
                if (!z10) {
                    if (aVar2 != null && (g4 = aVar2.g()) != null && g4.size() == 2) {
                        z11 = true;
                    } else {
                        z11 = false;
                    }
                    if (z11) {
                        Stack<Fragment> g10 = aVar2.g();
                        Intrinsics.c(g10);
                        String simpleName = g10.get(0).getClass().getSimpleName();
                        new ep.b();
                    }
                    z12 = false;
                    if (!z12) {
                        try {
                            h.a aVar3 = yr.h.f37737b;
                            if (aVar2 != null) {
                                aVar2.f34280n.d(aVar2.f34271d);
                            }
                        } catch (Throwable th2) {
                            h.a aVar4 = yr.h.f37737b;
                            yr.i.a(th2);
                        }
                    }
                }
                if (aVar2 != null && (f11 = aVar2.f()) != null && (s10 = f11.s()) != null) {
                    s10.onBackPressed();
                }
            }
            return false;
        }
        if (i10 == a1.PRODUCT_DETAIL.getId()) {
            String str = this.f12243f;
            if (str != null) {
                if (kotlin.text.r.q(str, "reviews", false)) {
                    try {
                        h.a aVar5 = yr.h.f37737b;
                        if (aVar2 != null && (f10 = aVar2.f()) != null) {
                            context = f10.s();
                        } else {
                            context = null;
                        }
                        if (context instanceof ReviewListActivity) {
                            reviewListActivity = (ReviewListActivity) context;
                        }
                        if (reviewListActivity != null) {
                            ((ReviewListActivity) context).finish();
                            Unit unit = Unit.f21786a;
                        } else if (aVar2 != null) {
                            aVar2.f34280n.d(aVar2.f34271d);
                        }
                    } catch (Throwable th3) {
                        h.a aVar6 = yr.h.f37737b;
                        yr.i.a(th3);
                    }
                } else {
                    this.f12244g.post(new i.q(18, uri, this));
                }
            }
            return false;
        }
        if (i10 == a1.SCAN.getId()) {
            aVar.G();
        }
        return false;
    }
}
