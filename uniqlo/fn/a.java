package fn;

import an.a0;
import an.b1;
import an.c1;
import an.e1;
import an.f2;
import android.app.Activity;
import android.content.ComponentCallbacks2;
import android.content.Context;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.view.View;
import androidx.fragment.app.Fragment;
import androidx.fragment.app.h0;
import bo.a;
import com.uniqlo.ja.catalogue.view.mobile.deeplink.DeepLinkActivity;
import com.uniqlo.ja.catalogue.view.mobile.home.HomeActivity;
import com.uniqlo.ja.catalogue.view.mobile.login.AccountRegistrationActivity;
import com.uniqlo.ja.catalogue.view.mobile.login.NewWebLoginActivity;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.NewOnboardingActivity;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.OnboardingActivity;
import com.uniqlo.ja.catalogue.view.mobile.personalization.personalizedstore.PersonalizedStoreActivity;
import com.uniqlo.ja.catalogue.view.mobile.productsearch.a;
import com.uniqlo.ja.catalogue.view.mobile.store.StoreActivity;
import com.uniqlo.ja.catalogue.view.mobile.web.WebViewActivity;
import com.uniqlo.ja.catalogue.view.mobile.web.a;
import com.uniqlo.sg.catalogue.R;
import cp.o;
import dp.m;
import fo.g2;
import g9.h;
import i.c;
import im.e;
import in.l;
import java.util.ArrayList;
import java.util.List;
import jj.he0;
import jk.y;
import ko.f0;
import ko.p0;
import ko.w;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.jvm.internal.Intrinsics;
import lj.d0;
import lj.m0;
import mm.g;
import nn.f;
import org.jetbrains.annotations.NotNull;
import w7.b;
import wi.d;
import xl.g1;
import y4.b0;
import zl.g3;
import zl.n;
import zl.x;
import zl.z1;
import zr.q;
import zr.z;

/* compiled from: Navigator.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Activity f14016a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final f2 f14017b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final hj.a f14018c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final q8.a f14019d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final a0 f14020e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final h f14021f;

    public a(@NotNull c activity, @NotNull f2 urls, @NotNull hj.a analyticsManager, @NotNull q8.a accountPreferences, @NotNull a0 featureFlagsConfiguration, @NotNull h paymentHelper) {
        Intrinsics.checkNotNullParameter(activity, "activity");
        Intrinsics.checkNotNullParameter(urls, "urls");
        Intrinsics.checkNotNullParameter(analyticsManager, "analyticsManager");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(featureFlagsConfiguration, "featureFlagsConfiguration");
        Intrinsics.checkNotNullParameter(paymentHelper, "paymentHelper");
        this.f14016a = activity;
        this.f14017b = urls;
        this.f14018c = analyticsManager;
        this.f14019d = accountPreferences;
        this.f14020e = featureFlagsConfiguration;
        this.f14021f = paymentHelper;
    }

    public static void D(a aVar, String str, String screenType, String title, Boolean bool, int i10) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 32) != 0) {
            bool = null;
        }
        aVar.getClass();
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(title, "title");
        f0.E0.getClass();
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        Intrinsics.checkNotNullParameter(title, "title");
        f0 f0Var = new f0();
        Bundle bundle = new Bundle();
        bundle.putString("arg_store_id", null);
        bundle.putString("arg_gender", str);
        bundle.putBoolean("isDiscountFiler", false);
        bundle.putString("screenType", screenType);
        bundle.putString("screenTitle", title);
        if (bool != null) {
            bundle.putBoolean("isLimitedOffer", bool.booleanValue());
        }
        f0Var.k0(bundle);
        wi.a a10 = aVar.a();
        if (a10 != null) {
            a10.n(f0Var, a10.f34271d);
        }
    }

    public static void E(a aVar, String str, String str2, String scheme, String str3, String str4, String str5, boolean z10, Boolean bool, String screenType, Boolean bool2, Boolean bool3, wi.a aVar2, int i10) {
        String str6;
        String str7;
        boolean z11;
        wi.a aVar3 = null;
        if ((i10 & 16) != 0) {
            str6 = null;
        } else {
            str6 = str4;
        }
        if ((i10 & 64) != 0) {
            str7 = null;
        } else {
            str7 = str5;
        }
        if ((i10 & 128) != 0) {
            z11 = false;
        } else {
            z11 = z10;
        }
        if ((i10 & 4096) == 0) {
            aVar3 = aVar2;
        }
        aVar.getClass();
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        p0.f21704w0.getClass();
        Intrinsics.checkNotNullParameter(scheme, "scheme");
        Intrinsics.checkNotNullParameter(screenType, "screenType");
        p0 p0Var = new p0();
        Bundle bundle = new Bundle();
        bundle.putString("screen", str);
        bundle.putString("eventId", str2);
        bundle.putString("scheme", scheme);
        if (str3 != null) {
            bundle.putString("itemIds", str3);
        }
        if (str6 != null) {
            bundle.putString("gender", str6);
        }
        if (str7 != null) {
            bundle.putString("title", str7);
        }
        bundle.putBoolean("fromPdp", z11);
        if (bool != null) {
            bundle.putBoolean("isDiscountFiler", bool.booleanValue());
        }
        bundle.putString("screenType", screenType);
        if (bool2 != null) {
            bundle.putBoolean("isNewFilter", bool2.booleanValue());
        }
        if (bool3 != null) {
            bundle.putBoolean("isLimitedOffer", bool3.booleanValue());
        }
        p0Var.k0(bundle);
        if (aVar3 == null) {
            aVar3 = aVar.a();
        }
        if (aVar3 != null) {
            aVar3.n(p0Var, aVar3.f34271d);
        }
    }

    public static void J(a aVar, String storeId) {
        wi.a a10;
        aVar.getClass();
        if (storeId != null && (a10 = aVar.a()) != null) {
            xo.c.f36323p0.getClass();
            Intrinsics.checkNotNullParameter(storeId, "storeId");
            xo.c cVar = new xo.c();
            Bundle bundle = new Bundle(1);
            bundle.putString("storeId", storeId);
            cVar.k0(bundle);
            a10.n(cVar, a10.f34271d);
        }
    }

    public static void R(a aVar) {
        String packageName = aVar.f14016a.getPackageName();
        Intrinsics.checkNotNullExpressionValue(packageName, "getPackageName(...)");
        aVar.getClass();
        Intrinsics.checkNotNullParameter(packageName, "packageName");
        aVar.f14016a.startActivity(new Intent("android.settings.APPLICATION_DETAILS_SETTINGS", Uri.fromParts("package", packageName, null)));
    }

    public static void S(a aVar, String url, String str, String str2, String str3, wi.a aVar2, int i10) {
        if ((i10 & 2) != 0) {
            str = "";
        }
        if ((i10 & 16) != 0) {
            str2 = "";
        }
        if ((i10 & 32) != 0) {
            str3 = "";
        }
        if ((i10 & 64) != 0) {
            aVar2 = null;
        }
        aVar.getClass();
        Intrinsics.checkNotNullParameter(url, "url");
        Uri parse = Uri.parse(url);
        Intrinsics.checkNotNullExpressionValue(parse, "parse(this)");
        Intrinsics.checkNotNullParameter(parse, "<this>");
        if (Intrinsics.a(parse.getScheme(), "http")) {
            vt.a.f33658a.g(a0.a.k("Ignore http url: ", url), new Object[0]);
            return;
        }
        int i11 = com.uniqlo.ja.catalogue.view.mobile.web.a.T0;
        com.uniqlo.ja.catalogue.view.mobile.web.a a10 = a.C0147a.a(url, str, str2, str3, false);
        if (aVar2 == null) {
            aVar2 = aVar.a();
        }
        if (aVar2 != null) {
            aVar2.n(a10, aVar2.f34271d);
            Unit unit = Unit.f21786a;
        }
    }

    /* JADX WARN: Removed duplicated region for block: B:27:0x0055  */
    /* JADX WARN: Removed duplicated region for block: B:30:0x0063  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public static void T(a aVar, String str, String str2, boolean z10, Boolean bool, Boolean bool2, int i10) {
        boolean z11;
        Boolean bool3;
        boolean z12;
        boolean z13;
        if ((i10 & 2) != 0) {
            str2 = "";
        }
        String str3 = str2;
        if ((i10 & 16) != 0) {
            z11 = false;
        } else {
            z11 = true;
        }
        if ((i10 & 32) != 0) {
            bool3 = Boolean.FALSE;
        } else {
            bool3 = null;
        }
        Boolean bool4 = bool3;
        if ((i10 & 64) != 0) {
            z12 = false;
        } else {
            z12 = z10;
        }
        if ((i10 & 128) != 0) {
            bool = Boolean.FALSE;
        }
        Boolean bool5 = bool;
        if ((i10 & 256) != 0) {
            bool2 = Boolean.FALSE;
        }
        Boolean bool6 = bool2;
        aVar.getClass();
        if (str != null) {
            Uri parse = Uri.parse(str);
            Intrinsics.checkNotNullExpressionValue(parse, "parse(this)");
            if (parse != null) {
                Intrinsics.checkNotNullParameter(parse, "<this>");
                if (Intrinsics.a(parse.getScheme(), "http")) {
                    z13 = true;
                    if (!z13) {
                        vt.a.f33658a.g(a0.a.k("Ignore http url: ", str), new Object[0]);
                        return;
                    }
                    int i11 = m.X0;
                    m a10 = m.a.a(str, str3, false, z11, bool4, z12, bool5, bool6);
                    wi.a a11 = aVar.a();
                    if (a11 != null) {
                        d.a aVar2 = new d.a();
                        aVar2.f34287b = true;
                        a11.n(a10, new d(aVar2));
                        Unit unit = Unit.f21786a;
                        return;
                    }
                    return;
                }
            }
        }
        z13 = false;
        if (!z13) {
        }
    }

    public static d V(View view, String str) {
        d.a aVar = new d.a();
        if (view != null && str != null) {
            Pair element = new Pair(view, str);
            Intrinsics.checkNotNullParameter(element, "element");
            aVar.f34286a.add(element);
        }
        return new d(aVar);
    }

    public static void g(a aVar, String genderName, String className, String str, String str2, String str3, String str4, String str5, String str6, int i10) {
        String str7;
        String str8;
        String str9;
        String str10;
        String str11;
        String str12;
        if ((i10 & 4) != 0) {
            str7 = null;
        } else {
            str7 = str;
        }
        if ((i10 & 16) != 0) {
            str8 = null;
        } else {
            str8 = str2;
        }
        if ((i10 & 32) != 0) {
            str9 = null;
        } else {
            str9 = str3;
        }
        if ((i10 & 64) != 0) {
            str10 = null;
        } else {
            str10 = str4;
        }
        if ((i10 & 128) != 0) {
            str11 = null;
        } else {
            str11 = str5;
        }
        if ((i10 & 256) != 0) {
            str12 = null;
        } else {
            str12 = str6;
        }
        aVar.getClass();
        Intrinsics.checkNotNullParameter(genderName, "genderName");
        Intrinsics.checkNotNullParameter(className, "className");
        w.a aVar2 = w.O0;
        y8.c storeSelectionScenario = y8.c.O2O;
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(genderName, "genderName");
        Intrinsics.checkNotNullParameter(className, "className");
        Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
        w wVar = new w();
        Bundle bundle = new Bundle(1);
        bundle.putSerializable("productCatalogL3", new x(genderName, className, str7, str8, str9, str10, str11, str12, null));
        bundle.putParcelable("store_selection_scenario", storeSelectionScenario);
        bundle.putBoolean("is_live_station_available", true);
        wVar.k0(bundle);
        wi.a a10 = aVar.a();
        if (a10 != null) {
            a10.n(wVar, a10.f34271d);
        }
    }

    public static void i(a aVar, String str, y yVar, int i10) {
        if ((i10 & 1) != 0) {
            str = null;
        }
        if ((i10 & 2) != 0) {
            yVar = null;
        }
        wi.a a10 = aVar.a();
        if (a10 != null) {
            f.f24549p0.getClass();
            f fVar = new f();
            Bundle bundle = new Bundle();
            bundle.putString("couponId", str);
            bundle.putSerializable("section", yVar);
            fVar.k0(bundle);
            a10.n(fVar, a10.f34271d);
        }
    }

    public static void j(a aVar, c1 c1Var, boolean z10, Intent intent, int i10) {
        DeepLinkActivity deepLinkActivity = null;
        if ((i10 & 1) != 0) {
            c1Var = null;
        }
        if ((i10 & 2) != 0) {
            z10 = false;
        }
        if ((i10 & 4) != 0) {
            intent = null;
        }
        aVar.getClass();
        int i11 = HomeActivity.O;
        Activity context = aVar.f14016a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent2 = new Intent(context, (Class<?>) HomeActivity.class);
        intent2.setFlags(0);
        if (z10) {
            intent2.setFlags(268468224);
        }
        if (c1Var != null) {
            intent2.putExtra("bottomNavigationPosition", c1Var.f1370a);
        }
        intent2.putExtra("fromOnboarding", z10);
        if (intent != null) {
            intent2.putExtra("isDeeplink", d0.b(intent));
            intent2.putExtra("DeeplinkData", String.valueOf(intent.getData()));
            intent2.putExtra("DeeplinkMessageId", intent.getStringExtra("messageId"));
            intent2.putExtra("DeeplinkMessageDeliveryId", intent.getStringExtra("messageDeliveryId"));
            intent2.putExtra("DeeplinkDeliveryIdType", intent.getStringExtra("delivery_id_type"));
        }
        context.startActivity(intent2);
        if (context instanceof DeepLinkActivity) {
            deepLinkActivity = (DeepLinkActivity) context;
        }
        if (deepLinkActivity != null) {
            deepLinkActivity.finish();
        }
    }

    public static void w(a aVar, String targetKey, String str, String str2, int i10) {
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        aVar.getClass();
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        w.a aVar2 = w.O0;
        if (Intrinsics.a(targetKey, "preOrder")) {
            str2 = aVar.f14016a.getString(R.string.text_pre_order_label);
        }
        y8.c storeSelectionScenario = y8.c.O2O;
        aVar2.getClass();
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
        w wVar = new w();
        Bundle bundle = new Bundle(1);
        bundle.putSerializable("productPickupList", new z1(targetKey, str, str2));
        bundle.putParcelable("store_selection_scenario", storeSelectionScenario);
        bundle.putBoolean("is_live_station_available", false);
        wVar.k0(bundle);
        wi.a a10 = aVar.a();
        if (a10 != null) {
            a10.n(wVar, a10.f34271d);
        }
    }

    public static void z(a aVar, String productId, String str, String str2, String str3, String str4, String str5, m0 m0Var, String str6, String str7, String str8, boolean z10, wi.a aVar2, int i10) {
        String str9;
        String str10;
        String str11;
        String str12;
        String str13;
        m0 sharedElementImageSize;
        String str14;
        String str15;
        String str16;
        boolean z11;
        wi.a aVar3;
        String str17;
        if ((i10 & 2) != 0) {
            str9 = null;
        } else {
            str9 = str;
        }
        if ((i10 & 4) != 0) {
            str10 = null;
        } else {
            str10 = str2;
        }
        if ((i10 & 8) != 0) {
            str11 = null;
        } else {
            str11 = str3;
        }
        if ((i10 & 16) != 0) {
            str12 = null;
        } else {
            str12 = str4;
        }
        if ((i10 & 64) != 0) {
            str13 = null;
        } else {
            str13 = str5;
        }
        if ((i10 & 128) != 0) {
            sharedElementImageSize = m0.THUMBNAIL;
        } else {
            sharedElementImageSize = m0Var;
        }
        if ((i10 & 256) != 0) {
            str14 = null;
        } else {
            str14 = str6;
        }
        if ((i10 & 1024) != 0) {
            str15 = null;
        } else {
            str15 = str7;
        }
        if ((i10 & 2048) != 0) {
            str16 = null;
        } else {
            str16 = str8;
        }
        if ((i10 & 4096) != 0) {
            z11 = false;
        } else {
            z11 = z10;
        }
        if ((i10 & 8192) != 0) {
            aVar3 = null;
        } else {
            aVar3 = aVar2;
        }
        aVar.getClass();
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(sharedElementImageSize, "requestSize");
        Activity activity = aVar.f14016a;
        if (activity instanceof HomeActivity) {
            HomeActivity homeActivity = (HomeActivity) activity;
            if (homeActivity.y().f29747s.f15070b == e1.NAVIGATION) {
                homeActivity.v().x0(e1.PDP_NAVIGATION.getIndex());
            }
        }
        int i11 = g2.g0;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(sharedElementImageSize, "sharedElementImageSize");
        g2 g2Var = new g2();
        Bundle bundle = new Bundle();
        bundle.putString("productId", productId);
        bundle.putString("colorDisplayCode", str9);
        bundle.putString("sizeDisplayCode", str10);
        bundle.putString("pldDisplayCode", str11);
        bundle.putString("category", str13);
        bundle.putString("sharedElementImageUrl", str12);
        bundle.putSerializable("sharedElementImageSize", sharedElementImageSize);
        bundle.putString("priceGroupSequence", str14);
        Bundle bundle2 = g2Var.f3302i;
        if (bundle2 != null) {
            str17 = bundle2.getString("semiOrderMode");
        } else {
            str17 = null;
        }
        bundle.putString("semiOrderMode", str17);
        bundle.putString("alternationType", str15);
        bundle.putString("alternationLength", str16);
        bundle.putBoolean("fromScan", z11);
        g2Var.k0(bundle);
        if (aVar3 == null) {
            aVar3 = aVar.a();
        }
        if (aVar3 != null) {
            aVar3.n(g2Var, aVar3.f34271d);
        }
    }

    public final void A(@NotNull xl.y product, @NotNull g1 selectedIStoreItem) {
        boolean z10;
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(selectedIStoreItem, "selectedIStoreItem");
        int i10 = StoreActivity.f11091d;
        Activity context = this.f14016a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(product, "product");
        Intrinsics.checkNotNullParameter(selectedIStoreItem, "selectedIStoreItem");
        Intent intent = new Intent(context, (Class<?>) StoreActivity.class);
        String str = product.f36182k;
        if (str != null && str.length() != 0) {
            z10 = false;
        } else {
            z10 = true;
        }
        Intent putExtra = intent.putExtra("finish activity", z10).putExtra("product_id", product.f36182k).putExtra("product_name", product.h).putExtra("color_name", selectedIStoreItem.f35890b).putExtra("size_name", selectedIStoreItem.f35891c).putExtra("pld_name", selectedIStoreItem.f35892d).putExtra("color_code", selectedIStoreItem.f35893e).putExtra("size_code", selectedIStoreItem.f35894f).putExtra("pld_code", selectedIStoreItem.f35895g).putExtra("color_display_code", selectedIStoreItem.h).putExtra("size_display_code", selectedIStoreItem.f35896i).putExtra("pld_display_code", selectedIStoreItem.f35897j).putStringArrayListExtra("sku_filters", selectedIStoreItem.f35898k).putExtra("item_name", selectedIStoreItem.f35899l).putExtra("product_price", selectedIStoreItem.f35889a).putExtra("l2id", selectedIStoreItem.f35901n).putExtra("l1id", product.f36174b).putExtra("product_selected_skuCode", selectedIStoreItem.f35900m).putExtra("priceGroupSequence", selectedIStoreItem.f35902o);
        Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
        context.startActivity(putExtra);
    }

    public final void B(int i10, int i11, @NotNull e searchKind, Integer num, @NotNull String parentName, String str, String str2, String str3, @NotNull List categories) {
        String str4;
        Intrinsics.checkNotNullParameter(searchKind, "searchKind");
        Intrinsics.checkNotNullParameter(parentName, "className");
        Intrinsics.checkNotNullParameter(categories, "nextCategories");
        w.O0.getClass();
        Intrinsics.checkNotNullParameter(searchKind, "searchKind");
        Intrinsics.checkNotNullParameter(categories, "categories");
        Intrinsics.checkNotNullParameter(parentName, "parentName");
        w wVar = new w();
        Bundle bundle = new Bundle(2);
        List<em.a> list = categories;
        ArrayList arrayList = new ArrayList(q.i(list));
        for (em.a aVar : list) {
            arrayList.add(new g3.a(aVar.f13284a, aVar.f13285b, Integer.valueOf(i10), Integer.valueOf(i11), Integer.valueOf(aVar.f13284a), null, null, str, str2, aVar.f13286c, null, null, null, null, null, 31840));
        }
        if (str3 == null) {
            str4 = "";
        } else {
            str4 = str3;
        }
        g3.a aVar2 = new g3.a(0, str4, Integer.valueOf(i10), Integer.valueOf(i11), 0, null, null, str, str2, "", null, null, null, null, null, 31840);
        ArrayList O = z.O(arrayList);
        O.add(0, aVar2);
        bundle.putSerializable("productTabList", new g3(parentName, new ArrayList(z.M(O)), num, 2));
        bundle.putSerializable("search_kind", searchKind);
        bundle.putBoolean("is_live_station_available", false);
        wVar.k0(bundle);
        wi.a a10 = a();
        if (a10 != null) {
            a10.n(wVar, a10.f34271d);
        }
    }

    public final void C() {
        T(this, this.f14020e.n(), this.f14016a.getString(R.string.text_purchase_history), false, null, null, 492);
    }

    public final void F(Fragment fragment, Integer num) {
        Activity context = this.f14016a;
        if (fragment != null && num != null) {
            int i10 = AccountRegistrationActivity.f10954d;
            Intrinsics.checkNotNullParameter(context, "context");
            fragment.r0(new Intent(context, (Class<?>) AccountRegistrationActivity.class), num.intValue(), null);
        } else {
            int i11 = AccountRegistrationActivity.f10954d;
            Intrinsics.checkNotNullParameter(context, "context");
            context.startActivity(new Intent(context, (Class<?>) AccountRegistrationActivity.class));
        }
    }

    public final void G() {
        wi.a a10 = a();
        if (a10 != null) {
            a10.n(new jn.e(), a10.f34271d);
        }
    }

    public final void H(boolean z10, n.a aVar, View view, View view2) {
        int i10 = com.uniqlo.ja.catalogue.view.mobile.productsearch.a.D0;
        com.uniqlo.ja.catalogue.view.mobile.productsearch.a a10 = a.C0144a.a(z10, aVar, null);
        b0 b0Var = new b0();
        b0Var.L(new y4.c());
        b0Var.L(new y4.d());
        b0Var.L(new y4.e());
        a10.r().f3326l = b0Var;
        y4.h hVar = new y4.h(1);
        hVar.f36629b = 100L;
        if (view != null) {
            hVar.f36634i = y4.w.p(hVar.f36634i, view);
        }
        if (view2 != null) {
            hVar.f36635p = y4.w.p(hVar.f36635p, view2);
        }
        a10.r().f3323i = hVar;
        d.a aVar2 = new d.a();
        if (view != null && view2 != null) {
            Pair element = new Pair(view, "search_bar");
            Intrinsics.checkNotNullParameter(element, "element");
            ArrayList arrayList = aVar2.f34286a;
            arrayList.add(element);
            Pair element2 = new Pair(view2, "search_hint");
            Intrinsics.checkNotNullParameter(element2, "element");
            arrayList.add(element2);
        }
        wi.a a11 = a();
        if (a11 != null) {
            a11.n(a10, new d(aVar2));
        }
    }

    public final void I() {
        f2 f2Var = this.f14017b;
        String d5 = f2Var.f1489a.d();
        b bVar = f2Var.f1490b;
        T(this, d5 + "/" + bVar.B0() + "/" + bVar.getLocale() + "/store-checkout/orderreview", null, false, null, null, 488);
    }

    public final void K(Long l10, String sixDigitsL1Id, String twoDigitsColorCode) {
        String M0 = this.f14020e.M0();
        Intrinsics.c(l10);
        long longValue = l10.longValue();
        Intrinsics.c(sixDigitsL1Id);
        Intrinsics.c(twoDigitsColorCode);
        f2 f2Var = this.f14017b;
        f2Var.getClass();
        Intrinsics.checkNotNullParameter(sixDigitsL1Id, "sixDigitsL1Id");
        Intrinsics.checkNotNullParameter(twoDigitsColorCode, "twoDigitsColorCode");
        S(this, a0.f.h(M0, "store_id=" + longValue + "&l1_color=" + sixDigitsL1Id + "-" + twoDigitsColorCode + "&lang=" + f2Var.f1490b.getLocale()), null, null, null, null, 124);
    }

    public final void L() {
        h0 i10;
        wi.a a10 = a();
        if (a10 != null && (i10 = a10.i()) != null) {
            l9.e.a(new yo.h(), i10, "");
        }
    }

    public final void M() {
        S(this, this.f14020e.N0(), this.f14016a.getString(R.string.text_storesearch), null, null, null, 124);
    }

    public final void N(Fragment fragment, @NotNull y8.c storeSelectionScenario) {
        Intrinsics.checkNotNullParameter(storeSelectionScenario, "storeSelectionScenario");
        Activity activity = this.f14016a;
        if (fragment != null) {
            int i10 = StoreActivity.f11091d;
            fragment.r0(StoreActivity.a.a(activity, null, null, storeSelectionScenario), 1, null);
        } else {
            int i11 = StoreActivity.f11091d;
            activity.startActivityForResult(StoreActivity.a.a(activity, null, null, storeSelectionScenario), 1);
        }
    }

    public final void O(@NotNull String productId, @NotNull wm.f filterType, @NotNull String requestFrom) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
        wi.a a10 = a();
        if (a10 != null) {
            int i10 = o.f11221l0;
            Intrinsics.checkNotNullParameter(productId, "productId");
            Intrinsics.checkNotNullParameter(filterType, "filterType");
            Intrinsics.checkNotNullParameter(requestFrom, "requestFrom");
            o oVar = new o();
            Bundle bundle = new Bundle();
            bundle.putString("product_id", productId);
            bundle.putSerializable("filter_type", filterType);
            bundle.putString("request_from", requestFrom);
            oVar.k0(bundle);
            a10.n(oVar, a10.f34271d);
        }
    }

    public final void P(@NotNull String styleId, @NotNull xl.e1 type, wi.a aVar) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(type, "type");
        S(this, this.f14017b.a(type, styleId), null, null, null, aVar, 62);
    }

    public final void Q(@NotNull List<String> styleIds, @NotNull xl.e1 type, int i10) {
        Intrinsics.checkNotNullParameter(styleIds, "styleIds");
        Intrinsics.checkNotNullParameter(type, "type");
        S(this, this.f14017b.a(type, styleIds.get(i10)), null, null, null, null, 126);
    }

    public final void U(@NotNull Uri uri, @NotNull String title) {
        Intrinsics.checkNotNullParameter(uri, "uri");
        Intrinsics.checkNotNullParameter(title, "title");
        Activity activity = this.f14016a;
        Intent intent = new Intent(activity, (Class<?>) WebViewActivity.class);
        intent.putExtra("key_request_url", uri.toString());
        intent.putExtra("key_web_view_title", title);
        activity.startActivity(intent);
    }

    public final wi.a a() {
        Fragment f10;
        ComponentCallbacks2 componentCallbacks2 = this.f14016a;
        try {
            Intrinsics.d(componentCallbacks2, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.di.FragNavProvider");
            wi.a f11 = ((he0) componentCallbacks2).f();
            boolean z10 = false;
            if (f11 != null && (f10 = f11.f()) != null && f10.w().H) {
                z10 = true;
            }
            if (z10) {
                return null;
            }
            Intrinsics.d(componentCallbacks2, "null cannot be cast to non-null type com.uniqlo.ja.catalogue.di.FragNavProvider");
            return ((he0) componentCallbacks2).f();
        } catch (Exception e10) {
            te.c.a().c(new IllegalStateException(a0.f.i("activity class is ", componentCallbacks2.getClass().getSimpleName(), ", "), e10));
            throw e10;
        }
    }

    public final void b(boolean z10, boolean z11) {
        wi.a a10 = a();
        if (a10 != null) {
            hn.e.f16047o0.getClass();
            hn.e eVar = new hn.e();
            Bundle bundle = new Bundle();
            bundle.putBoolean("showLogout", z10);
            bundle.putBoolean("showLogin", z11);
            eVar.k0(bundle);
            a10.n(eVar, a10.f34271d);
        }
    }

    public final void c() {
        wi.a a10 = a();
        if (a10 != null) {
            jn.a.f20449n0.getClass();
            a10.n(new jn.a(), a10.f34271d);
        }
    }

    public final void d(String str) {
        if (str != null) {
            hj.a.b(this.f14018c, "Cart", "Click_CartIcon", str, 0L, null, null, null, null, null, null, null, null, null, null, 131064);
        }
        f2 f2Var = this.f14017b;
        String d5 = f2Var.f1489a.d();
        b bVar = f2Var.f1490b;
        T(this, d5 + "/" + bVar.B0() + "/" + bVar.getLocale() + "/cart", this.f14016a.getString(R.string.text_cart), false, null, null, 488);
    }

    public final void e(@NotNull String limitPurchaseDescription, @NotNull String storeName, @NotNull String productColor, @NotNull String productSize, @NotNull String pldName, boolean z10) {
        h0 i10;
        Intrinsics.checkNotNullParameter(limitPurchaseDescription, "limitPurchaseDescription");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        Intrinsics.checkNotNullParameter(productColor, "productColor");
        Intrinsics.checkNotNullParameter(productSize, "productSize");
        Intrinsics.checkNotNullParameter(pldName, "pldName");
        wi.a a10 = a();
        if (a10 != null && (i10 = a10.i()) != null) {
            ho.c.F0.getClass();
            Intrinsics.checkNotNullParameter(limitPurchaseDescription, "limitPurchaseDescription");
            Intrinsics.checkNotNullParameter(storeName, "storeName");
            Intrinsics.checkNotNullParameter(productColor, "productColor");
            Intrinsics.checkNotNullParameter(productSize, "productSize");
            Intrinsics.checkNotNullParameter(pldName, "pldName");
            ho.c cVar = new ho.c();
            Bundle bundle = new Bundle();
            bundle.putString("limitPurchaseDescription", limitPurchaseDescription);
            bundle.putString("storeName", storeName);
            bundle.putString("productColor", productColor);
            bundle.putString("productSize", productSize);
            bundle.putString("pldName", pldName);
            bundle.putBoolean("pldHidden", z10);
            cVar.k0(bundle);
            l9.e.a(cVar, i10, "");
        }
    }

    public final void f(@NotNull mm.e l2StoreBasket, String str) {
        h0 i10;
        float f10;
        String str2;
        int i11;
        mm.d dVar;
        g gVar;
        mm.b bVar;
        mm.d dVar2;
        g gVar2;
        Intrinsics.checkNotNullParameter(l2StoreBasket, "l2StoreBasket");
        wi.a a10 = a();
        if (a10 != null && (i10 = a10.i()) != null) {
            ho.d.C0.getClass();
            Intrinsics.checkNotNullParameter(l2StoreBasket, "l2StoreBasket");
            ho.d dVar3 = new ho.d();
            Bundle bundle = new Bundle();
            mm.c cVar = l2StoreBasket.f23337c;
            if (cVar != null && (dVar2 = cVar.f23329b) != null && (gVar2 = dVar2.f23333a) != null) {
                f10 = gVar2.f23343b;
            } else {
                f10 = 0.0f;
            }
            bundle.putFloat("subtotal", f10);
            mm.c cVar2 = l2StoreBasket.f23337c;
            if (cVar2 == null || (dVar = cVar2.f23329b) == null || (gVar = dVar.f23333a) == null || (bVar = gVar.f23342a) == null || (str2 = bVar.f23326a) == null) {
                str2 = "";
            }
            bundle.putString("currency", str2);
            if (cVar2 != null) {
                i11 = cVar2.f23328a;
            } else {
                i11 = 0;
            }
            bundle.putInt("productCount", i11);
            bundle.putString("storeName", str);
            dVar3.k0(bundle);
            l9.e.a(dVar3, i10, "");
        }
    }

    public final void h(@NotNull String initialGenderKey) {
        Intrinsics.checkNotNullParameter(initialGenderKey, "genderKey");
        ln.a.f22578u0.getClass();
        Intrinsics.checkNotNullParameter(initialGenderKey, "initialGenderKey");
        ln.a aVar = new ln.a();
        Bundle bundle = new Bundle();
        bundle.putString("arg_gender_key", initialGenderKey);
        aVar.k0(bundle);
        wi.a a10 = a();
        if (a10 != null) {
            a10.n(aVar, a10.f34271d);
        }
    }

    public final void k() {
        S(this, this.f14020e.f0(), null, null, null, null, 126);
    }

    public final void l(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        S(this, url, this.f14016a.getString(R.string.text_iq_chat_inquiry), null, null, null, 124);
    }

    public final void m(Fragment fragment, Integer num) {
        int i10 = NewWebLoginActivity.f10958c;
        Activity context = this.f14016a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intent intent = new Intent(context, (Class<?>) NewWebLoginActivity.class);
        intent.putExtra("showNavigation", false);
        intent.putExtra("checkLogin", false);
        if (fragment != null && num != null) {
            fragment.r0(intent, num.intValue(), null);
        } else if (num != null) {
            context.startActivityForResult(intent, num.intValue());
        } else {
            context.startActivity(intent);
        }
    }

    public final void n(int i10) {
        HomeActivity homeActivity;
        Activity activity = this.f14016a;
        if (activity instanceof HomeActivity) {
            homeActivity = (HomeActivity) activity;
        } else {
            homeActivity = null;
        }
        if (homeActivity != null && homeActivity.getSupportFragmentManager() != null) {
            int i11 = vo.a.A0;
            Integer valueOf = Integer.valueOf(i10);
            vo.a aVar = new vo.a();
            Bundle bundle = new Bundle();
            if (valueOf != null) {
                bundle.putInt("arg_gender_position", valueOf.intValue());
            }
            aVar.k0(bundle);
            wi.a a10 = a();
            if (a10 != null) {
                a10.n(aVar, a10.f34271d);
            }
        }
    }

    public final void o(boolean z10) {
        int i10 = NewOnboardingActivity.f10989r;
        Activity context = this.f14016a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intent putExtra = new Intent(context, (Class<?>) NewOnboardingActivity.class).putExtra("is_onboarding_completed", false).putExtra("is_skipped_onboarding", z10);
        Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
        context.startActivity(putExtra);
    }

    public final void p() {
        Activity activity = this.f14016a;
        if (activity instanceof HomeActivity) {
            ((HomeActivity) activity).C(b1.f1312c);
            wi.a a10 = a();
            if (a10 != null) {
                l.f17127l0.getClass();
                a10.n(new l(), a10.f34271d);
                return;
            }
            return;
        }
        wi.a a11 = a();
        if (a11 != null) {
            l.f17127l0.getClass();
            a11.n(new l(), a11.f34271d);
        }
    }

    public final void q(int i10, boolean z10) {
        int i11 = OnboardingActivity.f11002t;
        Activity context = this.f14016a;
        Intrinsics.checkNotNullParameter(context, "context");
        Intent putExtra = new Intent(context, (Class<?>) OnboardingActivity.class).putExtra("is_onboarding_completed", z10).putExtra("page_number", i10);
        Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
        context.startActivity(putExtra);
    }

    public final void r() {
        T(this, this.f14020e.j(), this.f14016a.getString(R.string.text_orderhistory_title), false, null, null, 492);
    }

    public final void s(@NotNull String url) {
        Intrinsics.checkNotNullParameter(url, "url");
        T(this, url, this.f14016a.getString(R.string.text_orderhistory_title), false, null, null, 492);
    }

    public final void t(@NotNull sl.a type, a.b listener) {
        h0 i10;
        Intrinsics.checkNotNullParameter(type, "type");
        wi.a a10 = a();
        if (a10 != null && (i10 = a10.i()) != null) {
            bo.a.L0.getClass();
            bo.a a11 = a.C0077a.a(type, "display_type_dialog", false);
            a11.f3507s0 = false;
            a11.f3508t0 = true;
            androidx.fragment.app.a aVar = new androidx.fragment.app.a(i10);
            aVar.f3569p = true;
            aVar.d(0, a11, "", 1);
            aVar.j();
            if (listener != null) {
                Intrinsics.checkNotNullParameter(listener, "listener");
                a11.I0 = listener;
            }
        }
    }

    public final void u(@NotNull sl.a type) {
        Intrinsics.checkNotNullParameter(type, "type");
        bo.a.L0.getClass();
        bo.a a10 = a.C0077a.a(type, "display_type_screen", true);
        wi.a a11 = a();
        if (a11 != null) {
            a11.n(a10, a11.f34271d);
        }
    }

    public final void v(@NotNull vl.a initialData) {
        Intrinsics.checkNotNullParameter(initialData, "initialData");
        int i10 = PersonalizedStoreActivity.f11017d;
        Activity activity = this.f14016a;
        Context context = activity.getBaseContext();
        Intrinsics.checkNotNullExpressionValue(context, "getBaseContext(...)");
        Intrinsics.checkNotNullParameter(context, "context");
        Intrinsics.checkNotNullParameter(initialData, "initialData");
        Intent putExtra = new Intent(context, (Class<?>) PersonalizedStoreActivity.class).putExtra("store_id", initialData.f33500a).putExtra("floor_map_enabled", initialData.f33501b).putStringArrayListExtra("floor_map_enabled_stores", new ArrayList<>(initialData.f33502c)).putExtra("selected_gender", initialData.f33503d);
        Intrinsics.checkNotNullExpressionValue(putExtra, "putExtra(...)");
        activity.startActivity(putExtra);
    }

    public final void x(@NotNull String previousStoreName, @NotNull String storeName) {
        h0 i10;
        Intrinsics.checkNotNullParameter(previousStoreName, "previousStoreName");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        wi.a a10 = a();
        if (a10 != null && (i10 = a10.i()) != null) {
            ho.e.B0.getClass();
            Intrinsics.checkNotNullParameter(previousStoreName, "previousStoreName");
            Intrinsics.checkNotNullParameter(storeName, "storeName");
            ho.e eVar = new ho.e();
            Bundle bundle = new Bundle(1);
            bundle.putString("arg_prev_store_name", previousStoreName);
            bundle.putString("arg_store_name", storeName);
            eVar.k0(bundle);
            l9.e.a(eVar, i10, "");
        }
    }

    public final void y() {
        S(this, this.f14020e.l(), this.f14016a.getString(R.string.text_privacy_policy), null, null, null, 124);
    }
}
