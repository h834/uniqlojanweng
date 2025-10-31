package sn;

import an.a0;
import an.a1;
import an.b1;
import an.c1;
import an.d1;
import an.e1;
import an.t0;
import an.z;
import android.app.Activity;
import android.net.Uri;
import android.os.Handler;
import android.os.Looper;
import androidx.fragment.app.h0;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import java.util.List;
import jk.y;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import s9.z;

/* compiled from: HomeUriListener.kt */
/* loaded from: classes2.dex */
public final class n extends an.k {

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final fn.a f31262d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Activity f31263e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final a0 f31264f;

    /* renamed from: g, reason: collision with root package name */
    public final String f31265g;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public n(@NotNull fn.a navigator, @NotNull Activity activity, @NotNull a0 featureFlagsConfiguration, @NotNull k7.b endpoint, String str) {
        super(endpoint, navigator, str);
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f31262d = navigator;
        this.f31263e = activity;
        this.f31264f = featureFlagsConfiguration;
        this.f31265g = str;
    }

    @Override // an.k, an.e2
    public final boolean a(int i10, @NotNull Uri uri) {
        String str;
        String str2;
        Intrinsics.checkNotNullParameter(uri, "uri");
        int id2 = a1.HOME.getId();
        t0 t0Var = t0.f1613c;
        if (i10 == id2) {
            d(t0Var);
            return false;
        }
        if (i10 == a1.FAVORITE_PRODUCTS.getId()) {
            d(z.f1904c);
            return false;
        }
        int id3 = a1.SCAN.getId();
        fn.a aVar = this.f31262d;
        if (i10 == id3) {
            d(t0Var);
            aVar.G();
            return false;
        }
        if (i10 == a1.SCAN_MANUAL.getId()) {
            d(t0Var);
            aVar.c();
            return false;
        }
        a1 a1Var = a1.MESSAGES;
        int id4 = a1Var.getId();
        d1 d1Var = d1.f1423c;
        if (i10 == id4) {
            d(d1Var);
            return false;
        }
        int id5 = a1.MEMBER.getId();
        b1 b1Var = b1.f1312c;
        Activity activity = this.f31263e;
        String str3 = "";
        if (i10 == id5) {
            d(b1Var);
            if (uri.getBooleanQueryParameter("payComplete", false)) {
                int i11 = s9.z.f30635z0;
                String queryParameter = uri.getQueryParameter("body");
                if (queryParameter != null) {
                    str3 = queryParameter;
                }
                s9.z a10 = z.a.a(str3);
                Intrinsics.d(activity, "null cannot be cast to non-null type androidx.appcompat.app.AppCompatActivity");
                h0 supportFragmentManager = ((i.c) activity).getSupportFragmentManager();
                Intrinsics.checkNotNullExpressionValue(supportFragmentManager, "getSupportFragmentManager(...)");
                a10.z0(supportFragmentManager, null);
            }
            return false;
        }
        if (i10 == a1.COUPONS.getId()) {
            d(b1Var);
            fn.a.i(aVar, null, null, 3);
            return false;
        }
        if (i10 == a1.COUPONS_STORE.getId()) {
            d(b1Var);
            fn.a.i(aVar, null, y.STORE, 1);
            return false;
        }
        if (i10 == a1.COUPONS_EC.getId()) {
            d(b1Var);
            fn.a.i(aVar, null, y.EC, 1);
            return false;
        }
        if (i10 == a1.COUPON_DETAIL.getId()) {
            d(b1Var);
            fn.a.i(aVar, uri.getLastPathSegment(), null, 2);
            return false;
        }
        if (i10 == a1.MEMBER_ORDER_HISTORY.getId()) {
            d(b1Var);
            aVar.r();
            return false;
        }
        if (i10 == a1.MEMBER_ORDER_HISTORY_DETAIL.getId()) {
            d(b1Var);
            String uri2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            aVar.s(uri2);
            return false;
        }
        if (i10 == a1.PURCHASE_HISTORY.getId()) {
            d(b1Var);
            aVar.C();
            return false;
        }
        if (i10 == a1.ACCOUNT_SETTINGS.getId()) {
            d(b1Var);
            aVar.b(false, false);
            return false;
        }
        if (i10 == a1.ACCOUNT_LINK.getId()) {
            d(b1Var);
            aVar.b(false, true);
            return false;
        }
        if (i10 == a1.ACCOUNT_UNLINK.getId()) {
            d(b1Var);
            aVar.b(true, false);
            return false;
        }
        if (i10 == a1Var.getId()) {
            d(d1Var);
            return false;
        }
        int id6 = a1.CATALOG_L3_CATEGORY.getId();
        a0 a0Var = this.f31264f;
        if (i10 == id6) {
            if (a0Var.Q()) {
                List<String> pathSegments = uri.getPathSegments();
                if (!Intrinsics.a(pathSegments.get(3), "") && pathSegments.get(3) != null) {
                    String queryParameter2 = uri.getQueryParameter("colorCodes");
                    String queryParameter3 = uri.getQueryParameter("flagCodes");
                    String queryParameter4 = uri.getQueryParameter("sizeCodes");
                    String queryParameter5 = uri.getQueryParameter("sort");
                    String queryParameter6 = uri.getQueryParameter("priceRanges");
                    fn.a aVar2 = this.f31262d;
                    String str4 = pathSegments.get(2);
                    Intrinsics.checkNotNullExpressionValue(str4, "get(...)");
                    String str5 = str4;
                    String str6 = pathSegments.get(3);
                    Intrinsics.checkNotNullExpressionValue(str6, "get(...)");
                    fn.a.g(aVar2, str5, str6, pathSegments.get(4), queryParameter2, queryParameter3, queryParameter4, queryParameter5, queryParameter6, 520);
                    return false;
                }
                if (!(activity instanceof HomeActivity)) {
                    return false;
                }
                ((HomeActivity) activity).D(e1.NAVIGATION);
                return false;
            }
            return super.a(i10, uri);
        }
        if (i10 == a1.CATALOG_L3_CLASS.getId()) {
            if (a0Var.Q()) {
                List<String> pathSegments2 = uri.getPathSegments();
                if (!Intrinsics.a(pathSegments2.get(3), "") && pathSegments2.get(3) != null) {
                    fn.a aVar3 = this.f31262d;
                    String str7 = pathSegments2.get(2);
                    Intrinsics.checkNotNullExpressionValue(str7, "get(...)");
                    String str8 = pathSegments2.get(3);
                    Intrinsics.checkNotNullExpressionValue(str8, "get(...)");
                    fn.a.g(aVar3, str7, str8, null, null, null, null, null, null, 1020);
                    return false;
                }
                if (!(activity instanceof HomeActivity)) {
                    return false;
                }
                ((HomeActivity) activity).D(e1.NAVIGATION);
                return false;
            }
            return super.a(i10, uri);
        }
        if (i10 == a1.CATALOG_L2.getId()) {
            if (a0Var.Q()) {
                String str9 = uri.getPathSegments().get(2);
                Intrinsics.checkNotNullExpressionValue(str9, "get(...)");
                aVar.h(str9);
                return false;
            }
            return super.a(i10, uri);
        }
        if (i10 == a1.UQPAY_REGISTRATION.getId()) {
            d(b1Var);
            if (aVar.f14016a instanceof HomeActivity) {
                new Handler(Looper.getMainLooper()).postDelayed(new androidx.activity.n(aVar, 16), 1000L);
            }
            return false;
        }
        if (i10 == a1.RANKING.getId()) {
            List<String> pathSegments3 = uri.getPathSegments();
            fn.a aVar4 = this.f31262d;
            String pageType = yk.b.RANKING.getPageType();
            String str10 = this.f31265g;
            if (str10 == null) {
                str2 = "";
            } else {
                str2 = str10;
            }
            fn.a.D(aVar4, pathSegments3.get(4), pageType, str2, null, 1);
            return false;
        }
        if (i10 == a1.ITEM_RECOMMENDATION.getId()) {
            List<String> pathSegments4 = uri.getPathSegments();
            fn.a aVar5 = this.f31262d;
            String scheme = yk.b.RECOMMENDED_FOR_YOU.getScheme();
            String str11 = pathSegments4.get(4);
            String str12 = this.f31265g;
            if (str12 == null) {
                str = "";
            } else {
                str = str12;
            }
            fn.a.E(aVar5, "home", "", scheme, "", str11, str12, false, null, str, null, null, null, 4128);
            return false;
        }
        return super.a(i10, uri);
    }

    public final void d(c1 c1Var) {
        Activity activity = this.f31263e;
        if (activity instanceof HomeActivity) {
            ((HomeActivity) activity).C(c1Var);
        } else {
            fn.a.j(this.f31262d, c1Var, false, null, 6);
            activity.finish();
        }
    }
}
