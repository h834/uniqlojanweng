package an;

import android.net.Uri;
import android.text.TextUtils;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.ListIterator;
import java.util.RandomAccess;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import k7.b;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import org.jetbrains.annotations.NotNull;
import zl.n;

/* compiled from: BaseUriListener.kt */
/* loaded from: classes2.dex */
public class k implements e2 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final fn.a f1567a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final k7.b f1568b;

    /* renamed from: c, reason: collision with root package name */
    public final String f1569c;

    /* JADX WARN: Failed to restore enum class, 'enum' modifier and super class removed */
    /* JADX WARN: Unknown enum class pattern. Please report as an issue! */
    /* compiled from: BaseUriListener.kt */
    /* loaded from: classes2.dex */
    public static final class a {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ a[] $VALUES;

        @NotNull
        public static final C0021a Companion;

        @NotNull
        private final String original;

        @NotNull
        private final String targetKey;
        public static final a NEW_ARRIVALS = new a("NEW_ARRIVALS", 0, "new", "newArrivals");
        public static final a DISCOUNT = new a("DISCOUNT", 1, "sale", "discount");
        public static final a VALUEBUY = new a("VALUEBUY", 2, "value-buy", "discount");
        public static final a LIMITED_OFFER = new a("LIMITED_OFFER", 3, "limited-offers", "limitedOffer");
        public static final a COMING_SOON = new a("COMING_SOON", 4, "coming-soon", "comingSoon");
        public static final a ONLINE_EXCLUSIVE = new a("ONLINE_EXCLUSIVE", 5, "online-exclusive", "onlineExclusive");
        public static final a ONLINE_EARLY_ACCESS = new a("ONLINE_EARLY_ACCESS", 6, "online-early-access", "onlineEarlyAccess");
        public static final a LIMITED_STORE = new a("LIMITED_STORE", 7, "select-stores", "storeLimited");

        /* compiled from: BaseUriListener.kt */
        /* renamed from: an.k$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0021a {
            @NotNull
            public static String a(@NotNull String origin) {
                Intrinsics.checkNotNullParameter(origin, "origin");
                a aVar = a.NEW_ARRIVALS;
                if (Intrinsics.a(origin, aVar.getOriginal())) {
                    return aVar.getTargetKey();
                }
                a aVar2 = a.DISCOUNT;
                if (Intrinsics.a(origin, aVar2.getOriginal())) {
                    return aVar2.getTargetKey();
                }
                a aVar3 = a.VALUEBUY;
                if (Intrinsics.a(origin, aVar3.getOriginal())) {
                    return aVar3.getTargetKey();
                }
                a aVar4 = a.LIMITED_OFFER;
                if (Intrinsics.a(origin, aVar4.getOriginal())) {
                    return aVar4.getTargetKey();
                }
                a aVar5 = a.COMING_SOON;
                if (Intrinsics.a(origin, aVar5.getOriginal())) {
                    return aVar5.getTargetKey();
                }
                a aVar6 = a.ONLINE_EXCLUSIVE;
                if (Intrinsics.a(origin, aVar6.getOriginal())) {
                    return aVar6.getTargetKey();
                }
                a aVar7 = a.ONLINE_EARLY_ACCESS;
                if (Intrinsics.a(origin, aVar7.getOriginal())) {
                    return aVar7.getTargetKey();
                }
                a aVar8 = a.LIMITED_STORE;
                if (Intrinsics.a(origin, aVar8.getOriginal())) {
                    return aVar8.getTargetKey();
                }
                return origin;
            }
        }

        private static final /* synthetic */ a[] $values() {
            return new a[]{NEW_ARRIVALS, DISCOUNT, VALUEBUY, LIMITED_OFFER, COMING_SOON, ONLINE_EXCLUSIVE, ONLINE_EARLY_ACCESS, LIMITED_STORE};
        }

        static {
            a[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
            Companion = new C0021a();
        }

        private a(String str, int i10, String str2, String str3) {
            this.original = str2;
            this.targetKey = str3;
        }

        @NotNull
        public static fs.a<a> getEntries() {
            return $ENTRIES;
        }

        public static a valueOf(String str) {
            return (a) Enum.valueOf(a.class, str);
        }

        public static a[] values() {
            return (a[]) $VALUES.clone();
        }

        @NotNull
        public final String getOriginal() {
            return this.original;
        }

        @NotNull
        public final String getTargetKey() {
            return this.targetKey;
        }
    }

    public k(@NotNull k7.b endpoint, @NotNull fn.a navigator, String str) {
        Intrinsics.checkNotNullParameter(navigator, "navigator");
        Intrinsics.checkNotNullParameter(endpoint, "endpoint");
        this.f1567a = navigator;
        this.f1568b = endpoint;
        this.f1569c = str;
    }

    public static String b(String str) {
        boolean z10;
        if (str == null) {
            return null;
        }
        boolean z11 = true;
        if (new Regex("^[a-zA-Z]+\\d+$").c(str)) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (z10) {
            str = c(str);
        } else {
            if (!TextUtils.isDigitsOnly(str)) {
                z11 = false;
            }
            if (!z11) {
                str = null;
            }
        }
        return str;
    }

    public static String c(String str) {
        if (str != null) {
            Matcher matcher = Pattern.compile("(\\D+)(\\d+)").matcher(str);
            if (matcher.find()) {
                return matcher.group(2);
            }
        }
        return null;
    }

    @Override // an.e2
    public boolean a(int i10, @NotNull Uri uri) {
        List list;
        String str;
        ArrayList arrayList;
        Integer num;
        Integer num2;
        Integer num3;
        Integer num4;
        List L;
        String lastPathSegment;
        Intrinsics.checkNotNullParameter(uri, "uri");
        fn.a aVar = this.f1567a;
        Integer num5 = null;
        String str2 = null;
        if (aVar.f14019d.P()) {
            fn.a.j(aVar, null, false, null, 7);
            return false;
        }
        if (i10 == a1.HOME.getId()) {
            fn.a.j(aVar, null, false, null, 7);
            return false;
        }
        if (i10 == a1.FAVORITE_PRODUCTS.getId()) {
            fn.a.j(aVar, z.f1904c, false, null, 6);
            return false;
        }
        if (i10 == a1.MEMBER.getId()) {
            wi.a a10 = aVar.a();
            if (a10 != null) {
                a10.n(new vn.b(), a10.f34271d);
            }
            return false;
        }
        if (i10 == a1.COUPONS.getId()) {
            fn.a.i(aVar, null, null, 3);
            return false;
        }
        if (i10 == a1.COUPONS_STORE.getId()) {
            fn.a.i(aVar, null, jk.y.STORE, 1);
            return false;
        }
        if (i10 == a1.COUPONS_EC.getId()) {
            fn.a.i(aVar, null, jk.y.EC, 1);
            return false;
        }
        if (i10 == a1.COUPON_DETAIL.getId()) {
            fn.a.i(aVar, uri.getLastPathSegment(), null, 2);
            return false;
        }
        if (i10 == a1.MEMBER_ORDER_HISTORY.getId()) {
            aVar.r();
            return false;
        }
        if (i10 == a1.PURCHASE_HISTORY.getId()) {
            aVar.C();
            return false;
        }
        if (i10 == a1.SCAN.getId()) {
            aVar.G();
            return false;
        }
        if (i10 == a1.SCAN_MANUAL.getId()) {
            aVar.c();
            return false;
        }
        if (i10 == a1.PRODUCT_LIST_CATEGORY.getId()) {
            List<String> pathSegments = uri.getPathSegments();
            pathSegments.get(pathSegments.size() - 3);
            pathSegments.get(pathSegments.size() - 2);
            pathSegments.get(pathSegments.size() - 1);
            return false;
        }
        if (i10 == a1.PRODUCT_DETAIL.getId()) {
            if (uri.getPathSegments().size() > 4) {
                String str3 = uri.getPathSegments().get(3);
                Intrinsics.checkNotNullExpressionValue(str3, "get(...)");
                lastPathSegment = str3;
                str2 = uri.getLastPathSegment();
            } else {
                lastPathSegment = uri.getLastPathSegment();
                if (lastPathSegment != null) {
                    if (this.f1568b.f20612c == b.f.V2) {
                        str2 = "00";
                    }
                } else {
                    throw new IllegalArgumentException("Required value was null.".toString());
                }
            }
            String str4 = lastPathSegment;
            String str5 = str2;
            String queryParameter = uri.getQueryParameter("colorCode");
            if (queryParameter == null) {
                queryParameter = uri.getQueryParameter("colorDisplayCode");
            }
            String queryParameter2 = uri.getQueryParameter("sizeCode");
            if (queryParameter2 == null) {
                queryParameter2 = uri.getQueryParameter("sizeDisplayCode");
            }
            String queryParameter3 = uri.getQueryParameter("pldCode");
            if (queryParameter3 == null) {
                queryParameter3 = uri.getQueryParameter("pldDisplayCode");
            }
            fn.a.z(this.f1567a, str4, b(queryParameter), b(queryParameter2), b(queryParameter3), null, null, null, str5, null, null, false, null, 16112);
            return true;
        }
        if (i10 == a1.STORES.getId()) {
            aVar.M();
            return false;
        }
        if (i10 == a1.STORE_DETAIL.getId()) {
            String lastPathSegment2 = uri.getLastPathSegment();
            if (lastPathSegment2 == null) {
                lastPathSegment2 = uri.getQueryParameter("store_no");
            }
            fn.a.J(aVar, lastPathSegment2);
            return false;
        }
        if (i10 == a1.PRODUCT_SEARCH.getId()) {
            String queryParameter4 = uri.getQueryParameter("q");
            String queryParameter5 = uri.getQueryParameter("path");
            if (queryParameter5 != null && (L = kotlin.text.r.L(queryParameter5, new String[]{","})) != null) {
                List list2 = L;
                arrayList = new ArrayList(zr.q.i(list2));
                Iterator it = list2.iterator();
                while (it.hasNext()) {
                    arrayList.add(kotlin.text.m.f((String) it.next()));
                }
            } else {
                arrayList = null;
            }
            if (queryParameter4 == null) {
                queryParameter4 = "";
            }
            String str6 = queryParameter4;
            String queryParameter6 = uri.getQueryParameter("priceRanges");
            String queryParameter7 = uri.getQueryParameter("sizeCodes");
            String queryParameter8 = uri.getQueryParameter("colorCodes");
            String queryParameter9 = uri.getQueryParameter("flagCodes");
            String queryParameter10 = uri.getQueryParameter("sort");
            if (queryParameter10 != null) {
                num = kotlin.text.m.f(queryParameter10);
            } else {
                num = null;
            }
            if (arrayList != null) {
                num2 = (Integer) zr.z.w(0, arrayList);
            } else {
                num2 = null;
            }
            if (arrayList != null) {
                num3 = (Integer) zr.z.w(1, arrayList);
            } else {
                num3 = null;
            }
            if (arrayList != null) {
                num4 = (Integer) zr.z.w(2, arrayList);
            } else {
                num4 = null;
            }
            aVar.H(true, new n.a(str6, queryParameter6, queryParameter7, queryParameter8, queryParameter9, num, num2, num3, num4, 512), null, null);
            return false;
        }
        if (i10 == a1.CART.getId()) {
            aVar.d(null);
            return false;
        }
        if (i10 == a1.MESSAGES.getId()) {
            fn.a.j(aVar, d1.f1423c, false, null, 6);
            return false;
        }
        if (i10 == a1.APP_SETTINGS.getId()) {
            fn.a.R(aVar);
            return true;
        }
        if (i10 == a1.ACCOUNT_SETTINGS.getId()) {
            aVar.b(false, false);
            return false;
        }
        if (i10 == a1.ACCOUNT_LINK.getId()) {
            aVar.b(false, true);
            return false;
        }
        if (i10 == a1.ACCOUNT_UNLINK.getId()) {
            aVar.b(true, false);
            return false;
        }
        if (i10 == a1.ONBOARDING.getId()) {
            String lastPathSegment3 = uri.getLastPathSegment();
            if (lastPathSegment3 != null) {
                num5 = kotlin.text.m.f(lastPathSegment3);
            }
            if (num5 != null) {
                aVar.q(num5.intValue(), true);
            } else {
                aVar.q(1, true);
            }
            return true;
        }
        if (i10 == a1.PRODUCT_MULTI_BY.getId()) {
            fn.a aVar2 = this.f1567a;
            String uri2 = uri.toString();
            Intrinsics.checkNotNullExpressionValue(uri2, "toString(...)");
            fn.a.S(aVar2, uri2, this.f1569c, null, null, null, 124);
            return false;
        }
        if (i10 == a1.PRODUCT_PICKUP.getId()) {
            List<String> pathSegments2 = uri.getPathSegments();
            Intrinsics.checkNotNullExpressionValue(pathSegments2, "getPathSegments(...)");
            Intrinsics.checkNotNullParameter(pathSegments2, "<this>");
            int size = pathSegments2.size();
            if (2 >= size) {
                list = zr.z.M(pathSegments2);
            } else {
                ArrayList arrayList2 = new ArrayList(2);
                if (pathSegments2 instanceof RandomAccess) {
                    for (int i11 = size - 2; i11 < size; i11++) {
                        arrayList2.add(pathSegments2.get(i11));
                    }
                } else {
                    ListIterator<String> listIterator = pathSegments2.listIterator(size - 2);
                    while (listIterator.hasNext()) {
                        arrayList2.add(listIterator.next());
                    }
                }
                list = arrayList2;
            }
            if (kotlin.text.n.j((String) list.get(0), "pre-order", true)) {
                str = "preOrder";
            } else {
                str = (String) list.get(0);
            }
            String str7 = (String) list.get(1);
            Intrinsics.c(str);
            fn.a.w(aVar, str, str7, null, 12);
            return false;
        }
        if (i10 == a1.NOTIFICATION_SETTING.getId()) {
            aVar.p();
            return false;
        }
        fn.a aVar3 = this.f1567a;
        String uri3 = uri.toString();
        Intrinsics.checkNotNullExpressionValue(uri3, "toString(...)");
        fn.a.S(aVar3, uri3, this.f1569c, null, null, null, 124);
        return false;
    }
}
