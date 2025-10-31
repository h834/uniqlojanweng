package hj;

import a2.p;
import ag.x;
import an.a0;
import an.g2;
import android.net.Uri;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import cn.b;
import com.appsflyer.AppsFlyerProperties;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.OnboardingActivity;
import com.uniqlo.sg.catalogue.R;
import dp.m;
import fo.o1;
import fo.t0;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import ko.d0;
import ko.o0;
import ko.p0;
import ko.w;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import mt.k;
import org.jetbrains.annotations.NotNull;
import p9.n;
import p9.q0;
import r9.s;
import vt.a;
import xl.e1;
import zr.l0;

/* compiled from: AnalyticsManager.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public static final HashMap<String, Integer> f15899e = l0.e(new Pair(on.a.class.getName(), Integer.valueOf(R.string.FavoriteFragment)), new Pair(vn.b.class.getName(), Integer.valueOf(R.string.MemberFragment)), new Pair(jn.e.class.getName(), Integer.valueOf(R.string.BarcodeReaderFragment)), new Pair(t0.class.getName(), Integer.valueOf(R.string.ProductFragment)), new Pair(com.uniqlo.ja.catalogue.view.mobile.productsearch.a.class.getName(), Integer.valueOf(R.string.ProductSearchFragment)), new Pair(vo.a.class.getName(), Integer.valueOf(R.string.SearchFragment)), new Pair(xn.b.class.getName(), Integer.valueOf(R.string.MessageHistoryFragment)), new Pair(o0.class.getName(), Integer.valueOf(R.string.RecentlyViewedListFragment)), new Pair(OnboardingActivity.class.getName(), Integer.valueOf(R.string.OnboardingActivity)), new Pair(yo.j.class.getName(), Integer.valueOf(R.string.StoreListFragment)), new Pair(xo.c.class.getName(), Integer.valueOf(R.string.StoreDetailFragment)), new Pair(w.class.getName(), Integer.valueOf(R.string.ProductListTabFragment)), new Pair(bp.b.class.getName(), Integer.valueOf(R.string.StylingBookList)), new Pair(bp.g.class.getName(), Integer.valueOf(R.string.StyleHintList)), new Pair(nn.f.class.getName(), Integer.valueOf(R.string.CouponListFragment)), new Pair(jn.a.class.getName(), Integer.valueOf(R.string.BarcodeInputFragment)), new Pair(o1.class.getName(), Integer.valueOf(R.string.ProductImageFragment)), new Pair(ln.a.class.getName(), Integer.valueOf(R.string.CategoryFragment)), new Pair(p0.class.getName(), Integer.valueOf(R.string.RecommendationListFragment)), new Pair(com.uniqlo.ja.catalogue.view.mobile.maintenance.a.class.getName(), Integer.valueOf(R.string.MaintenanceModeFragment)), new Pair(r9.f.class.getName(), Integer.valueOf(R.string.PaymentOnboardingFragment)), new Pair(s.class.getName(), Integer.valueOf(R.string.SMSAuthFragment)), new Pair(n.class.getName(), Integer.valueOf(R.string.CardListFragment)), new Pair(v9.e.class.getName(), Integer.valueOf(R.string.CardRegistrationFragment)), new Pair(u9.o0.class.getName(), Integer.valueOf(R.string.BankSelectionFragment)), new Pair(q0.class.getName(), Integer.valueOf(R.string.CardSettingFragment)), new Pair(p9.c.class.getName(), Integer.valueOf(R.string.CardDeactivateFragment)));

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final sa.f f15900a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final q8.a f15901b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final a0 f15902c;

    /* renamed from: d, reason: collision with root package name */
    public g f15903d;

    /* compiled from: AnalyticsManager.kt */
    /* renamed from: hj.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0211a implements Serializable {

        /* renamed from: a, reason: collision with root package name */
        @kh.b("event")
        private final String f15904a;

        /* renamed from: b, reason: collision with root package name */
        @kh.b("pageType")
        private final String f15905b;

        /* renamed from: c, reason: collision with root package name */
        @kh.b("pageTitle")
        private final String f15906c;

        /* renamed from: d, reason: collision with root package name */
        @kh.b("pageUrlPath")
        private final String f15907d;

        /* renamed from: e, reason: collision with root package name */
        @kh.b("ecommerce")
        private final b f15908e;

        /* renamed from: f, reason: collision with root package name */
        @kh.b("useId")
        private final String f15909f;

        /* renamed from: i, reason: collision with root package name */
        @kh.b("billingZipCode")
        private final String f15910i;

        /* renamed from: p, reason: collision with root package name */
        @kh.b("paymentMethod")
        private final String f15911p;

        /* renamed from: q, reason: collision with root package name */
        @kh.b("paymentType")
        private final String f15912q;

        /* renamed from: r, reason: collision with root package name */
        @kh.b("shippingMethod")
        private final String f15913r;

        /* renamed from: s, reason: collision with root package name */
        @kh.b("shippingSpeed")
        private final String f15914s;

        /* renamed from: t, reason: collision with root package name */
        @kh.b("shippingZipCode")
        private final String f15915t;

        @kh.b("visitorLoginState")
        private final String u;

        /* renamed from: v, reason: collision with root package name */
        @kh.b("previousPageExists")
        private final String f15916v;

        /* renamed from: w, reason: collision with root package name */
        @kh.b("eventAction")
        private String f15917w;

        /* renamed from: x, reason: collision with root package name */
        @kh.b("eventCategory")
        private String f15918x;

        /* renamed from: y, reason: collision with root package name */
        @kh.b("eventLabel")
        private String f15919y;

        /* compiled from: AnalyticsManager.kt */
        /* renamed from: hj.a$a$a, reason: collision with other inner class name */
        /* loaded from: classes2.dex */
        public static final class C0212a {

            /* renamed from: a, reason: collision with root package name */
            @kh.b("disCount")
            private final String f15920a;

            /* renamed from: b, reason: collision with root package name */
            @kh.b("id")
            private final String f15921b;

            /* renamed from: c, reason: collision with root package name */
            @kh.b("revenue")
            private final String f15922c;

            /* renamed from: d, reason: collision with root package name */
            @kh.b("revenue_without_discount")
            private final String f15923d;

            /* renamed from: e, reason: collision with root package name */
            @kh.b("revenue_without_tax")
            private final String f15924e;

            /* renamed from: f, reason: collision with root package name */
            @kh.b("shipping")
            private final String f15925f;

            /* renamed from: g, reason: collision with root package name */
            @kh.b("tax")
            private final String f15926g;

            @kh.b("coupon")
            private final String h;

            public final String a() {
                return this.h;
            }

            public final String b() {
                return this.f15921b;
            }

            public final String c() {
                return this.f15922c;
            }

            public final String d() {
                return this.f15925f;
            }

            public final String e() {
                return this.f15926g;
            }
        }

        /* compiled from: AnalyticsManager.kt */
        /* renamed from: hj.a$a$b */
        /* loaded from: classes2.dex */
        public static final class b {

            /* renamed from: a, reason: collision with root package name */
            @kh.b("purchase")
            private final d f15927a;

            /* renamed from: b, reason: collision with root package name */
            @kh.b(AppsFlyerProperties.CURRENCY_CODE)
            private final String f15928b;

            public final String a() {
                return this.f15928b;
            }

            public final d b() {
                return this.f15927a;
            }
        }

        /* compiled from: AnalyticsManager.kt */
        /* renamed from: hj.a$a$c */
        /* loaded from: classes2.dex */
        public static final class c {

            /* renamed from: a, reason: collision with root package name */
            @kh.b("id")
            private final String f15929a;

            /* renamed from: b, reason: collision with root package name */
            @kh.b("name")
            private final String f15930b;

            /* renamed from: c, reason: collision with root package name */
            @kh.b("dimension1")
            private final String f15931c;

            /* renamed from: d, reason: collision with root package name */
            @kh.b("dimension2")
            private final String f15932d;

            /* renamed from: e, reason: collision with root package name */
            @kh.b("dimension3")
            private final String f15933e;

            /* renamed from: f, reason: collision with root package name */
            @kh.b("metric1")
            private final String f15934f;

            /* renamed from: g, reason: collision with root package name */
            @kh.b("metric2")
            private final String f15935g;

            @kh.b("metric3")
            private final String h;

            /* renamed from: i, reason: collision with root package name */
            @kh.b("quantity")
            private final Integer f15936i;

            /* renamed from: j, reason: collision with root package name */
            @kh.b("price")
            private final Float f15937j;

            /* renamed from: k, reason: collision with root package name */
            @kh.b("category")
            private final String f15938k;

            public final String a() {
                return this.f15938k;
            }

            public final String b() {
                return this.f15929a;
            }

            public final String c() {
                return this.f15930b;
            }

            public final Float d() {
                return this.f15937j;
            }

            public final Integer e() {
                return this.f15936i;
            }
        }

        /* compiled from: AnalyticsManager.kt */
        /* renamed from: hj.a$a$d */
        /* loaded from: classes2.dex */
        public static final class d {

            /* renamed from: a, reason: collision with root package name */
            @kh.b("actionField")
            private final C0212a f15939a;

            /* renamed from: b, reason: collision with root package name */
            @kh.b("products")
            private final c[] f15940b;

            public final C0212a a() {
                return this.f15939a;
            }

            public final c[] b() {
                return this.f15940b;
            }
        }

        public final b a() {
            return this.f15908e;
        }

        public final String b() {
            return this.f15904a;
        }

        public final String c() {
            return this.f15906c;
        }

        public final String d() {
            return this.f15907d;
        }

        public final String e() {
            return this.f15911p;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof C0211a)) {
                return false;
            }
            C0211a c0211a = (C0211a) obj;
            if (Intrinsics.a(this.f15904a, c0211a.f15904a) && Intrinsics.a(this.f15905b, c0211a.f15905b) && Intrinsics.a(this.f15906c, c0211a.f15906c) && Intrinsics.a(this.f15907d, c0211a.f15907d) && Intrinsics.a(this.f15908e, c0211a.f15908e) && Intrinsics.a(this.f15909f, c0211a.f15909f) && Intrinsics.a(this.f15910i, c0211a.f15910i) && Intrinsics.a(this.f15911p, c0211a.f15911p) && Intrinsics.a(this.f15912q, c0211a.f15912q) && Intrinsics.a(this.f15913r, c0211a.f15913r) && Intrinsics.a(this.f15914s, c0211a.f15914s) && Intrinsics.a(this.f15915t, c0211a.f15915t) && Intrinsics.a(this.u, c0211a.u) && Intrinsics.a(this.f15916v, c0211a.f15916v) && Intrinsics.a(this.f15917w, c0211a.f15917w) && Intrinsics.a(this.f15918x, c0211a.f15918x) && Intrinsics.a(this.f15919y, c0211a.f15919y)) {
                return true;
            }
            return false;
        }

        public final boolean f() {
            return Intrinsics.a(this.f15917w, "1click_uniqlopay");
        }

        public final int hashCode() {
            int hashCode;
            int hashCode2;
            int hashCode3;
            int hashCode4;
            int hashCode5;
            int hashCode6;
            int hashCode7;
            int hashCode8;
            int hashCode9;
            int hashCode10;
            int hashCode11;
            int hashCode12;
            int hashCode13;
            int hashCode14;
            int hashCode15;
            int hashCode16;
            String str = this.f15904a;
            int i10 = 0;
            if (str == null) {
                hashCode = 0;
            } else {
                hashCode = str.hashCode();
            }
            int i11 = hashCode * 31;
            String str2 = this.f15905b;
            if (str2 == null) {
                hashCode2 = 0;
            } else {
                hashCode2 = str2.hashCode();
            }
            int i12 = (i11 + hashCode2) * 31;
            String str3 = this.f15906c;
            if (str3 == null) {
                hashCode3 = 0;
            } else {
                hashCode3 = str3.hashCode();
            }
            int i13 = (i12 + hashCode3) * 31;
            String str4 = this.f15907d;
            if (str4 == null) {
                hashCode4 = 0;
            } else {
                hashCode4 = str4.hashCode();
            }
            int i14 = (i13 + hashCode4) * 31;
            b bVar = this.f15908e;
            if (bVar == null) {
                hashCode5 = 0;
            } else {
                hashCode5 = bVar.hashCode();
            }
            int i15 = (i14 + hashCode5) * 31;
            String str5 = this.f15909f;
            if (str5 == null) {
                hashCode6 = 0;
            } else {
                hashCode6 = str5.hashCode();
            }
            int i16 = (i15 + hashCode6) * 31;
            String str6 = this.f15910i;
            if (str6 == null) {
                hashCode7 = 0;
            } else {
                hashCode7 = str6.hashCode();
            }
            int i17 = (i16 + hashCode7) * 31;
            String str7 = this.f15911p;
            if (str7 == null) {
                hashCode8 = 0;
            } else {
                hashCode8 = str7.hashCode();
            }
            int i18 = (i17 + hashCode8) * 31;
            String str8 = this.f15912q;
            if (str8 == null) {
                hashCode9 = 0;
            } else {
                hashCode9 = str8.hashCode();
            }
            int i19 = (i18 + hashCode9) * 31;
            String str9 = this.f15913r;
            if (str9 == null) {
                hashCode10 = 0;
            } else {
                hashCode10 = str9.hashCode();
            }
            int i20 = (i19 + hashCode10) * 31;
            String str10 = this.f15914s;
            if (str10 == null) {
                hashCode11 = 0;
            } else {
                hashCode11 = str10.hashCode();
            }
            int i21 = (i20 + hashCode11) * 31;
            String str11 = this.f15915t;
            if (str11 == null) {
                hashCode12 = 0;
            } else {
                hashCode12 = str11.hashCode();
            }
            int i22 = (i21 + hashCode12) * 31;
            String str12 = this.u;
            if (str12 == null) {
                hashCode13 = 0;
            } else {
                hashCode13 = str12.hashCode();
            }
            int i23 = (i22 + hashCode13) * 31;
            String str13 = this.f15916v;
            if (str13 == null) {
                hashCode14 = 0;
            } else {
                hashCode14 = str13.hashCode();
            }
            int i24 = (i23 + hashCode14) * 31;
            String str14 = this.f15917w;
            if (str14 == null) {
                hashCode15 = 0;
            } else {
                hashCode15 = str14.hashCode();
            }
            int i25 = (i24 + hashCode15) * 31;
            String str15 = this.f15918x;
            if (str15 == null) {
                hashCode16 = 0;
            } else {
                hashCode16 = str15.hashCode();
            }
            int i26 = (i25 + hashCode16) * 31;
            String str16 = this.f15919y;
            if (str16 != null) {
                i10 = str16.hashCode();
            }
            return i26 + i10;
        }

        @NotNull
        public final String toString() {
            String str = this.f15904a;
            String str2 = this.f15905b;
            String str3 = this.f15906c;
            String str4 = this.f15907d;
            b bVar = this.f15908e;
            String str5 = this.f15909f;
            String str6 = this.f15910i;
            String str7 = this.f15911p;
            String str8 = this.f15912q;
            String str9 = this.f15913r;
            String str10 = this.f15914s;
            String str11 = this.f15915t;
            String str12 = this.u;
            String str13 = this.f15916v;
            String str14 = this.f15917w;
            String str15 = this.f15918x;
            String str16 = this.f15919y;
            StringBuilder n10 = p.n("AnalyticsWebData(event=", str, ", pageType=", str2, ", pageTitle=");
            x.m(n10, str3, ", pageUrlPath=", str4, ", ecommerce=");
            n10.append(bVar);
            n10.append(", useId=");
            n10.append(str5);
            n10.append(", billingZipCode=");
            x.m(n10, str6, ", paymentMethod=", str7, ", paymentType=");
            x.m(n10, str8, ", shippingMethod=", str9, ", shippingSpeed=");
            x.m(n10, str10, ", shippingZipCode=", str11, ", visitorLoginState=");
            x.m(n10, str12, ", previousPageExists=", str13, ", eventAction=");
            x.m(n10, str14, ", eventCategory=", str15, ", eventLabel=");
            return a0.a.n(n10, str16, ")");
        }
    }

    /* compiled from: AnalyticsManager.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class b {

        /* renamed from: a, reason: collision with root package name */
        public static final /* synthetic */ int[] f15941a;

        static {
            int[] iArr = new int[e1.values().length];
            try {
                iArr[e1.BOOK.ordinal()] = 1;
            } catch (NoSuchFieldError unused) {
            }
            try {
                iArr[e1.HINT.ordinal()] = 2;
            } catch (NoSuchFieldError unused2) {
            }
            f15941a = iArr;
        }
    }

    public a(@NotNull sa.f tracker, @NotNull q8.a accountPreferences, @NotNull ah.d remoteConfig, @NotNull a0 featureFlagsConfig) {
        Intrinsics.checkNotNullParameter(tracker, "tracker");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        Intrinsics.checkNotNullParameter(featureFlagsConfig, "featureFlagsConfig");
        this.f15900a = tracker;
        this.f15901b = accountPreferences;
        this.f15902c = featureFlagsConfig;
    }

    public static String a(Fragment fragment) {
        String str;
        String name = fragment.getClass().getName();
        Integer num = f15899e.get(name);
        if (num != null) {
            str = fragment.y(num.intValue());
        } else {
            str = null;
        }
        if (str != null) {
            return str;
        }
        return name;
    }

    public static void b(a aVar, String category, String action, String str, long j10, String str2, String str3, String str4, String str5, C0211a c0211a, String str6, String str7, String str8, String str9, String str10, int i10) {
        C0211a.d b9;
        String str11 = (i10 & 4) != 0 ? null : str;
        long j11 = (i10 & 8) != 0 ? 1L : j10;
        String str12 = (i10 & 64) != 0 ? null : str2;
        String str13 = (i10 & 128) != 0 ? null : str3;
        String str14 = (i10 & 256) != 0 ? null : str4;
        String str15 = (i10 & 512) != 0 ? null : str5;
        C0211a c0211a2 = (i10 & 1024) != 0 ? null : c0211a;
        String str16 = (i10 & 2048) != 0 ? null : str6;
        String str17 = (i10 & 4096) != 0 ? null : str7;
        String str18 = (i10 & 8192) != 0 ? null : str8;
        String str19 = (i10 & 32768) != 0 ? null : str9;
        String str20 = (i10 & 65536) != 0 ? null : str10;
        aVar.getClass();
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        sa.b bVar = new sa.b();
        String str21 = str20;
        bVar.b("&ec", category);
        bVar.b("&ea", action);
        bVar.b("&ev", Long.toString(j11));
        Intrinsics.checkNotNullExpressionValue(bVar, "setValue(...)");
        if (str11 != null) {
            bVar.b("&el", str11);
        }
        q8.a aVar2 = aVar.f15901b;
        String c02 = aVar2.c0();
        k kVar = k.f23745d;
        String j12 = k.a.c(c02).h("SHA-256").j();
        if (lj.o0.g(j12)) {
            g gVar = aVar.f15903d;
            if (gVar == null) {
                Intrinsics.k("crashlyticsListener");
                throw null;
            }
            gVar.a(j12.length() + "-digit member ID detected", new Exception());
        } else {
            bVar.c(1, j12);
        }
        b.c cVar = b.c.f7565a;
        String str22 = (Intrinsics.a(cVar, cVar) || Intrinsics.a(cVar, b.C0092b.f7564a)) ? "production" : "staging";
        vt.a.f33658a.a("***Environment: value is ".concat(str22), new Object[0]);
        bVar.c(4, str22);
        bVar.c(6, aVar2.j() ? "linkage" : "unlinkage");
        bVar.c(11, aVar2.b0());
        if (str12 != null) {
            bVar.c(7, str12);
        }
        if (str13 != null) {
            bVar.c(8, str13);
        }
        if (str14 != null) {
            bVar.c(9, str14);
        }
        if (str15 != null) {
            bVar.c(10, str15);
        }
        if (c0211a2 != null) {
            C0211a.b a10 = c0211a2.a();
            if (a10 != null && (b9 = a10.b()) != null) {
                if (b9.b() != null) {
                    C0211a.c[] b10 = b9.b();
                    ArrayList arrayList = new ArrayList();
                    for (C0211a.c cVar2 : b10) {
                        if (cVar2.b() != null) {
                            arrayList.add(cVar2);
                        }
                    }
                    Iterator it = arrayList.iterator();
                    while (it.hasNext()) {
                        C0211a.c cVar3 = (C0211a.c) it.next();
                        ta.a aVar3 = new ta.a();
                        String b11 = cVar3.b();
                        Intrinsics.c(b11);
                        aVar3.b("id", b11);
                        String c10 = cVar3.c();
                        if (c10 == null) {
                            c10 = "";
                        }
                        aVar3.b("nm", c10);
                        String a11 = cVar3.a();
                        if (a11 == null) {
                            a11 = "";
                        }
                        aVar3.b("ca", a11);
                        Intrinsics.checkNotNullExpressionValue(aVar3, "setCategory(...)");
                        Integer e10 = cVar3.e();
                        if (e10 != null) {
                            aVar3.b("qt", Integer.toString(e10.intValue()));
                        }
                        if (cVar3.d() != null) {
                            aVar3.b("pr", Double.toString(r6.floatValue()));
                        }
                        bVar.f30647e.add(aVar3);
                    }
                }
                C0211a.C0212a a12 = b9.a();
                if ((a12 != null ? a12.b() : null) != null) {
                    C0211a.C0212a a13 = b9.a();
                    ta.b bVar2 = new ta.b();
                    String b12 = a13.b();
                    Intrinsics.c(b12);
                    bVar2.a("&ti", b12);
                    String c11 = a13.c();
                    if (c11 != null) {
                        bVar2.a("&tr", Double.toString(Double.parseDouble(c11)));
                    }
                    String e11 = a13.e();
                    if (e11 != null) {
                        bVar2.a("&tt", Double.toString(Double.parseDouble(e11)));
                    }
                    String d5 = a13.d();
                    if (d5 != null) {
                        bVar2.a("&ts", Double.toString(Double.parseDouble(d5)));
                    }
                    String a14 = a13.a();
                    if (a14 != null) {
                        bVar2.a("&tcc", a14);
                    }
                    bVar.f30644b = bVar2;
                }
            }
            String e12 = c0211a2.e();
            bVar.c(19, e12 != null ? e12 : "");
        }
        if (str16 != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String upperCase = str16.toUpperCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            bVar.c(13, upperCase);
        }
        if (str17 != null) {
            bVar.c(17, str17);
        }
        if (str18 != null) {
            bVar.c(18, str18);
        }
        String str23 = str19;
        if (str23 != null) {
            bVar.c(15, str23);
        }
        if (str21 != null) {
            bVar.c(16, str21);
        }
        HashMap a15 = bVar.a();
        Intrinsics.checkNotNullExpressionValue(a15, "build(...)");
        vt.a.f33658a.a("sendEvent : " + a15, new Object[0]);
        aVar.f15900a.h(a15);
    }

    public final void c(@NotNull Fragment fragment) {
        String a10;
        String str;
        e1 e1Var;
        int i10;
        List<String> list;
        String str2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        boolean z10 = fragment instanceof m;
        boolean z11 = true;
        a0 a0Var = this.f15902c;
        if (z10) {
            dp.b bVar = (dp.b) fragment;
            Bundle bundle = bVar.f3302i;
            if (bundle != null) {
                str2 = bundle.getString("url");
            } else {
                str2 = null;
            }
            if (str2 == null || !kotlin.text.n.i(str2, "/cart")) {
                z11 = false;
            }
            if (z11) {
                a10 = bVar.y(R.string.LoginWebFragment_Cart);
                Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
            } else if (Intrinsics.a(str2, a0Var.j())) {
                a10 = bVar.y(R.string.LoginWebFragment_OrderHistory);
                Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
            } else if (Intrinsics.a(str2, a0Var.n())) {
                a10 = bVar.y(R.string.LoginWebFragment_PurchaseHistory);
                Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
            } else {
                a10 = a(bVar);
            }
        } else if (fragment instanceof w) {
            w wVar = (w) fragment;
            if (wVar.A0()) {
                a10 = wVar.y(R.string.ProductListTabFragment_ProductPickUp);
                Intrinsics.c(a10);
            } else {
                a10 = a(wVar);
            }
        } else if (fragment instanceof com.uniqlo.ja.catalogue.view.mobile.web.a) {
            com.uniqlo.ja.catalogue.view.mobile.web.a aVar = (com.uniqlo.ja.catalogue.view.mobile.web.a) fragment;
            Bundle bundle2 = aVar.f3302i;
            if (bundle2 != null) {
                str = bundle2.getString("url");
            } else {
                str = null;
            }
            String version = a0Var.x().name();
            Intrinsics.checkNotNullParameter(version, "version");
            if (str != null) {
                Uri parse = Uri.parse(str);
                if (parse != null) {
                    list = parse.getPathSegments();
                } else {
                    list = null;
                }
                if (list != null) {
                    e1[] values = e1.values();
                    int length = values.length;
                    for (int i11 = 0; i11 < length; i11++) {
                        e1Var = values[i11];
                        if (list.contains(g2.a(e1Var, version))) {
                            break;
                        }
                    }
                }
            }
            e1Var = null;
            if (e1Var == null) {
                i10 = -1;
            } else {
                i10 = b.f15941a[e1Var.ordinal()];
            }
            if (i10 != 1) {
                if (i10 != 2) {
                    a10 = a(aVar);
                } else {
                    a10 = aVar.y(R.string.StyleHintDetail);
                    Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
                }
            } else {
                a10 = aVar.y(R.string.StylingBookDetail);
                Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
            }
        } else if (fragment instanceof d0) {
            d0 d0Var = (d0) fragment;
            String t02 = d0Var.t0();
            Locale locale = Locale.ROOT;
            String lowerCase = "WOMEN".toLowerCase(locale);
            Intrinsics.checkNotNullExpressionValue(lowerCase, "toLowerCase(...)");
            if (Intrinsics.a(t02, lowerCase)) {
                a10 = d0Var.y(R.string.RankingListFragment_women);
                Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
            } else {
                String lowerCase2 = "MEN".toLowerCase(locale);
                Intrinsics.checkNotNullExpressionValue(lowerCase2, "toLowerCase(...)");
                if (Intrinsics.a(t02, lowerCase2)) {
                    a10 = d0Var.y(R.string.RankingListFragment_men);
                    Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
                } else {
                    String lowerCase3 = "KIDS".toLowerCase(locale);
                    Intrinsics.checkNotNullExpressionValue(lowerCase3, "toLowerCase(...)");
                    if (Intrinsics.a(t02, lowerCase3)) {
                        a10 = d0Var.y(R.string.RankingListFragment_kids);
                        Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
                    } else {
                        String lowerCase4 = "BABY".toLowerCase(locale);
                        Intrinsics.checkNotNullExpressionValue(lowerCase4, "toLowerCase(...)");
                        if (Intrinsics.a(t02, lowerCase4)) {
                            a10 = d0Var.y(R.string.RankingListFragment_baby);
                            Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
                        } else {
                            a10 = d0Var.y(R.string.RankingListFragment_women);
                            Intrinsics.checkNotNullExpressionValue(a10, "getString(...)");
                        }
                    }
                }
            }
        } else {
            a10 = a(fragment);
        }
        d(a10, null);
    }

    public final void d(@NotNull String screenName, String str) {
        String str2;
        String str3;
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        sa.f fVar = this.f15900a;
        fVar.C("&cd", screenName);
        sa.d dVar = new sa.d();
        q8.a aVar = this.f15901b;
        String c02 = aVar.c0();
        k kVar = k.f23745d;
        dVar.c(1, k.a.c(c02).h("SHA-256").j());
        b.c cVar = b.c.f7565a;
        if (!Intrinsics.a(cVar, cVar) && !Intrinsics.a(cVar, b.C0092b.f7564a)) {
            str2 = "staging";
        } else {
            str2 = "production";
        }
        a.C0488a c0488a = vt.a.f33658a;
        c0488a.a("***Environment: value is ".concat(str2), new Object[0]);
        dVar.c(4, str2);
        if (aVar.j()) {
            str3 = "linkage";
        } else {
            str3 = "unlinkage";
        }
        dVar.c(6, str3);
        dVar.c(11, aVar.b0());
        if (str != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String upperCase = str.toUpperCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            dVar.c(13, upperCase);
        }
        HashMap a10 = dVar.a();
        Intrinsics.checkNotNullExpressionValue(a10, "build(...)");
        c0488a.a("sendScreen : " + a10 + " : " + screenName, new Object[0]);
        fVar.h(a10);
    }
}
