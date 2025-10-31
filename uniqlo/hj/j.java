package hj;

import an.a0;
import android.app.Activity;
import android.os.Bundle;
import androidx.fragment.app.Fragment;
import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.fastretailing.data.preferences.entity.VideoSetting;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.uniqlo.ja.catalogue.optout.view.mobile.withdrawn.WithdrawnActivity;
import com.uniqlo.ja.catalogue.view.mobile.onboarding.OnboardingActivity;
import com.uniqlo.ja.catalogue.view.mobile.product.styling.StylingDetailActivity;
import fo.o1;
import fo.t0;
import in.l;
import java.util.HashMap;
import java.util.Locale;
import ko.f0;
import ko.o0;
import ko.p0;
import ko.w;
import kotlin.NoWhenBranchMatchedException;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import p9.n;
import p9.q0;
import po.p;
import xl.e1;
import zr.l0;

/* compiled from: FirebaseAnalyticsManager.kt */
/* loaded from: classes2.dex */
public final class j {

    /* renamed from: e */
    @NotNull
    public static final HashMap<String, String> f15947e = l0.e(new Pair(com.uniqlo.ja.catalogue.view.mobile.maintenance.a.class.getName(), "/maintenance"), new Pair(com.uniqlo.ja.catalogue.view.mobile.forceupdate.a.class.getName(), "/forceupdate"), new Pair(OnboardingActivity.class.getName(), "/onboarding"), new Pair(xn.c.class.getName(), "/message"), new Pair(o0.class.getName(), "/recently_viewed"), new Pair(p.class.getName(), "/search/keywords"), new Pair(vo.a.class.getName(), "/search/category"), new Pair(on.d.class.getName(), "/wishlist/products"), new Pair(jn.e.class.getName(), "/productscan"), new Pair(jn.a.class.getName(), "/productscan/input_code"), new Pair(jn.h.class.getName(), "/productscan/manual"), new Pair(vn.b.class.getName(), "/membership"), new Pair(nn.f.class.getName(), "/membership/coupon"), new Pair(hn.e.class.getName(), "/membership/edit"), new Pair(hn.a.class.getName(), "/membership/logout"), new Pair(qj.a.class.getName(), "/membership/app_withdrawal"), new Pair(WithdrawnActivity.class.getName(), "/membership/app_withdrawal/completed"), new Pair(t0.class.getName(), "/products"), new Pair(o1.class.getName(), "/products/image_zoom"), new Pair(xo.c.class.getName(), "/store_detail"), new Pair(yo.j.class.getName(), "/search_in_other_stores"), new Pair(bp.b.class.getName(), "/styling_book"), new Pair(bp.g.class.getName(), "/style_hint"), new Pair(p9.c.class.getName(), "/uqpay/setting/withdrawal"), new Pair(u9.o0.class.getName(), "/uqpay/add_payment/select_bank"), new Pair(n.class.getName(), "/uqpay/payment_list"), new Pair(r9.f.class.getName(), "/uqpay/onboarding"), new Pair(v9.e.class.getName(), "/uqpay/add_payment/credit"), new Pair(q0.class.getName(), "/uqpay/setting"), new Pair(u9.e.class.getName(), "/uqpay/add_payment/bank"), new Pair(u9.b.class.getName(), "/uqpay/add_payment/bank_pay_terms_of_use"), new Pair(co.n.class.getName(), "/productscan/personal_check_out"), new Pair(ap.g.class.getName(), "/store_selector"), new Pair(l.class.getName(), "/membership/push_notification_setting"), new Pair(eo.a.class.getName(), "/store"), new Pair(p003do.a.class.getName(), "/for_you"), new Pair(uo.a.class.getName(), "/products/review"));

    /* renamed from: f */
    @NotNull
    public static final HashMap<String, String> f15948f = l0.e(new Pair(OnboardingActivity.class.getName(), "uniqlo_app_onboarding"), new Pair(com.uniqlo.ja.catalogue.view.mobile.maintenance.a.class.getName(), "maintenance"), new Pair(com.uniqlo.ja.catalogue.view.mobile.forceupdate.a.class.getName(), "force_update"), new Pair(xn.c.class.getName(), "message"), new Pair(p0.class.getName(), "recommendation"), new Pair(o0.class.getName(), "recommendation"), new Pair(ln.a.class.getName(), "search_category"), new Pair(vo.a.class.getName(), "search"), new Pair(p.class.getName(), "search"), new Pair(on.d.class.getName(), "wishlist"), new Pair(jn.e.class.getName(), "product_scan"), new Pair(jn.a.class.getName(), "product_scan"), new Pair(jn.h.class.getName(), "product_scan"), new Pair(co.n.class.getName(), "product_scan"), new Pair(vn.b.class.getName(), "membership"), new Pair(nn.f.class.getName(), "membership"), new Pair(hn.e.class.getName(), "membership"), new Pair(hn.a.class.getName(), "membership"), new Pair(qj.a.class.getName(), "membership"), new Pair(WithdrawnActivity.class.getName(), "membership"), new Pair(l.class.getName(), "membership"), new Pair(t0.class.getName(), "l4"), new Pair(o1.class.getName(), "l4"), new Pair(bp.g.class.getName(), "style_hint"), new Pair(bp.b.class.getName(), "styling_book"), new Pair(xo.c.class.getName(), "find_in_store"), new Pair(yo.j.class.getName(), "find_in_store"), new Pair(ap.g.class.getName(), "store_selector"), new Pair(p9.c.class.getName(), "uniqlo_pay"), new Pair(u9.o0.class.getName(), "uniqlo_pay"), new Pair(n.class.getName(), "uniqlo_pay"), new Pair(q0.class.getName(), "uniqlo_pay"), new Pair(r9.f.class.getName(), "uniqlo_pay"), new Pair(v9.e.class.getName(), "uniqlo_pay"), new Pair(u9.e.class.getName(), "uniqlo_pay"), new Pair(u9.b.class.getName(), "uniqlo_pay"), new Pair(eo.a.class.getName(), "store_page"), new Pair(p003do.a.class.getName(), "for_you"), new Pair(uo.a.class.getName(), "review"));

    /* renamed from: a */
    @NotNull
    public final FirebaseAnalytics f15949a;

    /* renamed from: b */
    @NotNull
    public final q8.a f15950b;

    /* renamed from: c */
    @NotNull
    public final a0 f15951c;

    /* renamed from: d */
    public g f15952d;

    /* compiled from: FirebaseAnalyticsManager.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a */
        @NotNull
        public final String f15953a;

        /* renamed from: b */
        @NotNull
        public final String f15954b;

        /* renamed from: c */
        public final double f15955c;

        /* renamed from: d */
        public final int f15956d;

        public a(@NotNull String l2Id, @NotNull String name, double d5, int i10) {
            Intrinsics.checkNotNullParameter(l2Id, "l2Id");
            Intrinsics.checkNotNullParameter(name, "name");
            this.f15953a = l2Id;
            this.f15954b = name;
            this.f15955c = d5;
            this.f15956d = i10;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f15953a, aVar.f15953a) && Intrinsics.a(this.f15954b, aVar.f15954b) && Double.compare(this.f15955c, aVar.f15955c) == 0 && this.f15956d == aVar.f15956d) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return Integer.hashCode(this.f15956d) + ((Double.hashCode(this.f15955c) + a0.a.d(this.f15954b, this.f15953a.hashCode() * 31, 31)) * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("ScannedItem(l2Id=");
            sb2.append(this.f15953a);
            sb2.append(", name=");
            sb2.append(this.f15954b);
            sb2.append(", price=");
            sb2.append(this.f15955c);
            sb2.append(", quantity=");
            return a0.f.k(sb2, this.f15956d, ")");
        }
    }

    /* compiled from: FirebaseAnalyticsManager.kt */
    /* loaded from: classes2.dex */
    public static final class b extends Enum<b> {
        private static final /* synthetic */ fs.a $ENTRIES;
        private static final /* synthetic */ b[] $VALUES;
        public static final b ADD = new b("ADD", 0);
        public static final b DELETE_ITEM = new b("DELETE_ITEM", 1);
        public static final b DELETE_ALL = new b("DELETE_ALL", 2);

        private static final /* synthetic */ b[] $values() {
            return new b[]{ADD, DELETE_ITEM, DELETE_ALL};
        }

        static {
            b[] $values = $values();
            $VALUES = $values;
            $ENTRIES = fs.b.a($values);
        }

        private b(String str, int i10) {
            super(str, i10);
        }

        @NotNull
        public static fs.a<b> getEntries() {
            return $ENTRIES;
        }

        public static b valueOf(String str) {
            return (b) Enum.valueOf(b.class, str);
        }

        public static b[] values() {
            return (b[]) $VALUES.clone();
        }
    }

    /* compiled from: FirebaseAnalyticsManager.kt */
    /* loaded from: classes2.dex */
    public /* synthetic */ class c {

        /* renamed from: a */
        public static final /* synthetic */ int[] f15957a;

        /* renamed from: b */
        public static final /* synthetic */ int[] f15958b;

        /* renamed from: c */
        public static final /* synthetic */ int[] f15959c;

        /* renamed from: d */
        public static final /* synthetic */ int[] f15960d;

        /* renamed from: e */
        public static final /* synthetic */ int[] f15961e;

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
            f15957a = iArr;
            int[] iArr2 = new int[uj.f.values().length];
            try {
                iArr2[uj.f.NEWS.ordinal()] = 1;
            } catch (NoSuchFieldError unused3) {
            }
            try {
                iArr2[uj.f.MESSAGE.ordinal()] = 2;
            } catch (NoSuchFieldError unused4) {
            }
            try {
                iArr2[uj.f.ORDER_STATUS.ordinal()] = 3;
            } catch (NoSuchFieldError unused5) {
            }
            f15958b = iArr2;
            int[] iArr3 = new int[IqChatSetting.values().length];
            try {
                iArr3[IqChatSetting.SHOW_ICON_AND_MESSAGE.ordinal()] = 1;
            } catch (NoSuchFieldError unused6) {
            }
            try {
                iArr3[IqChatSetting.SHOW_ICON_ONLY.ordinal()] = 2;
            } catch (NoSuchFieldError unused7) {
            }
            try {
                iArr3[IqChatSetting.OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused8) {
            }
            f15959c = iArr3;
            int[] iArr4 = new int[VideoSetting.values().length];
            try {
                iArr4[VideoSetting.PLAY_AUTO.ordinal()] = 1;
            } catch (NoSuchFieldError unused9) {
            }
            try {
                iArr4[VideoSetting.PLAY_WIFI.ordinal()] = 2;
            } catch (NoSuchFieldError unused10) {
            }
            try {
                iArr4[VideoSetting.PLAY_OFF.ordinal()] = 3;
            } catch (NoSuchFieldError unused11) {
            }
            f15960d = iArr4;
            int[] iArr5 = new int[b.values().length];
            try {
                iArr5[b.ADD.ordinal()] = 1;
            } catch (NoSuchFieldError unused12) {
            }
            try {
                iArr5[b.DELETE_ITEM.ordinal()] = 2;
            } catch (NoSuchFieldError unused13) {
            }
            try {
                iArr5[b.DELETE_ALL.ordinal()] = 3;
            } catch (NoSuchFieldError unused14) {
            }
            f15961e = iArr5;
        }
    }

    public j(@NotNull FirebaseAnalytics firebaseAnalytics, @NotNull q8.a accountPreferences, @NotNull a0 featureFlagsConfig) {
        Intrinsics.checkNotNullParameter(firebaseAnalytics, "firebaseAnalytics");
        Intrinsics.checkNotNullParameter(accountPreferences, "accountPreferences");
        Intrinsics.checkNotNullParameter(featureFlagsConfig, "featureFlagsConfig");
        this.f15949a = firebaseAnalytics;
        this.f15950b = accountPreferences;
        this.f15951c = featureFlagsConfig;
    }

    public static void h(j jVar, Activity activity) {
        String str;
        String str2;
        String name;
        Intrinsics.checkNotNullParameter(activity, "activity");
        if (activity instanceof StylingDetailActivity) {
            int i10 = c.f15957a[((StylingDetailActivity) activity).f11030c.ordinal()];
            if (i10 != 1) {
                if (i10 == 2) {
                    str = "/app/style_hint/detail";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "/app/styling_book/detail";
            }
        } else {
            String str3 = f15947e.get(activity.getClass().getName());
            if (str3 == null || (str = "/app".concat(str3)) == null) {
                str = "";
            }
        }
        String str4 = str;
        String name2 = activity.getClass().getName();
        boolean z10 = activity instanceof StylingDetailActivity;
        if (z10) {
            str2 = ((StylingDetailActivity) activity).f11029b;
        } else {
            str2 = null;
        }
        if (z10) {
            int i11 = c.f15957a[((StylingDetailActivity) activity).f11030c.ordinal()];
            if (i11 != 1) {
                if (i11 == 2) {
                    name = "style_hint";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                name = "styling_book";
            }
        } else {
            name = activity.getClass().getName();
            String str5 = f15948f.get(name);
            if (str5 != null) {
                name = str5;
            }
        }
        j(jVar, str4, name2, null, null, str2, null, name, null, 128);
    }

    public static void i(j jVar, Fragment fragment, String str, String str2, int i10) {
        String str3;
        String str4;
        String str5;
        String str6;
        if ((i10 & 4) != 0) {
            str3 = null;
        } else {
            str3 = str;
        }
        if ((i10 & 8) != 0) {
            str4 = null;
        } else {
            str4 = str2;
        }
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        String str7 = f15947e.get(fragment.getClass().getName());
        if (str7 == null || (str5 = "/app".concat(str7)) == null) {
            str5 = "";
        }
        String str8 = str5;
        String name = fragment.getClass().getName();
        String name2 = fragment.getClass().getName();
        String str9 = f15948f.get(name2);
        if (str9 == null) {
            str6 = name2;
        } else {
            str6 = str9;
        }
        j(jVar, str8, name, null, str3, null, str4, str6, null, 16);
    }

    public static void j(j jVar, String screenName, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10) {
        boolean z10;
        if ((i10 & 2) != 0) {
            str = null;
        }
        if ((i10 & 4) != 0) {
            str2 = null;
        }
        if ((i10 & 8) != 0) {
            str3 = null;
        }
        if ((i10 & 16) != 0) {
            str4 = null;
        }
        if ((i10 & 32) != 0) {
            str5 = null;
        }
        if ((i10 & 64) != 0) {
            str6 = null;
        }
        if ((i10 & 128) != 0) {
            str7 = null;
        }
        jVar.getClass();
        Intrinsics.checkNotNullParameter(screenName, "screenName");
        if (screenName.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        if (!z10) {
            le.a aVar = new le.a();
            aVar.a("screen_name", screenName);
            if (str == null) {
                str = "undefined.class";
            }
            aVar.a("screen_class", str);
            if (str6 != null) {
                aVar.a("page_group", str6);
            }
            if (str2 != null) {
                aVar.a("gender", str2);
            }
            if (str3 != null) {
                aVar.a("product_id", str3);
            }
            if (str4 != null) {
                aVar.a("content_id", str4);
            }
            if (str5 != null) {
                aVar.a("store_id", str5);
            }
            if (str7 != null) {
                aVar.a("search_query", str7);
            }
            jVar.f15949a.f9829a.zza("screen_view", aVar.f22410a);
        }
    }

    public static /* synthetic */ void m(j jVar, String str, String str2, double d5, double d10, int i10, String str3, boolean z10, String str4, String str5, int i11) {
        int i12;
        String str6;
        boolean z11;
        if ((i11 & 16) != 0) {
            i12 = 1;
        } else {
            i12 = i10;
        }
        if ((i11 & 32) != 0) {
            str6 = null;
        } else {
            str6 = str3;
        }
        if ((i11 & 64) != 0) {
            z11 = false;
        } else {
            z11 = z10;
        }
        jVar.l(str, str2, d5, d10, i12, str6, z11, str4, str5);
    }

    public static /* synthetic */ void o(j jVar, String str, String str2, Double d5, Double d10, String str3, String str4, String str5) {
        jVar.n(str, str2, d5, d10, null, str3, str4, str5);
    }

    public static void t(j jVar, String category, String action, String str, Integer num, String str2, String str3, Long l10, String str4, Integer num2, Long l11, Integer num3, String str5, String str6, String str7, Integer num4, String str8, String str9, String str10, String str11, int i10) {
        String str12 = (i10 & 4) != 0 ? null : str;
        Integer num5 = (i10 & 8) != 0 ? null : num;
        String str13 = (i10 & 16) != 0 ? null : str2;
        String str14 = (i10 & 32) != 0 ? null : str3;
        Long l12 = (i10 & 64) != 0 ? null : l10;
        String str15 = (i10 & 256) != 0 ? null : str4;
        Integer num6 = (i10 & 512) != 0 ? null : num2;
        Long l13 = (i10 & 1024) != 0 ? null : l11;
        Integer num7 = (i10 & 2048) != 0 ? null : num3;
        String str16 = (i10 & 4096) != 0 ? null : str5;
        String str17 = (i10 & 8192) != 0 ? null : str6;
        String str18 = (i10 & 16384) != 0 ? null : str7;
        Integer num8 = (i10 & 32768) != 0 ? null : num4;
        String str19 = (i10 & 65536) != 0 ? null : str8;
        String str20 = (i10 & 131072) != 0 ? null : str9;
        String str21 = (i10 & 262144) != 0 ? null : str10;
        String str22 = (i10 & 524288) != 0 ? null : str11;
        jVar.getClass();
        String str23 = str19;
        Intrinsics.checkNotNullParameter(category, "category");
        Intrinsics.checkNotNullParameter(action, "action");
        String str24 = str18;
        String str25 = str22;
        Bundle a10 = r0.d.a(new Pair("ua_event_category", category), new Pair("ua_event_action", action));
        if (str12 != null) {
            a10.putString("ua_event_label", str12);
        }
        if (num5 != null) {
            a10.putInt("inventory_filter", num5.intValue());
        }
        if (str13 != null) {
            a10.putString("gender", str13);
        }
        if (str14 != null) {
            a10.putString("product_id", str14);
        }
        if (l12 != null) {
            a10.putLong("store_id", l12.longValue());
        }
        if (str15 != null) {
            a10.putString("l2id", str15);
        }
        if (num6 != null) {
            a10.putInt("quantity", num6.intValue());
        }
        if (l13 != null) {
            a10.putLong("inventory_status", l13.longValue());
        }
        if (num7 != null) {
            a10.putInt("registration_status", num7.intValue());
        }
        if (str16 != null) {
            a10.putString("search_term", str16);
        }
        if (str17 != null) {
            a10.putString("page_group", str17);
        }
        if (str25 != null) {
            a10.putString("screen_name", str25);
        }
        if (str24 != null) {
            a10.putString("click_row", str24);
        }
        if (num8 != null) {
            a10.putInt("carousel_number", num8.intValue());
        }
        if (str23 != null) {
            a10.putString("research_term", str23);
        }
        String str26 = str20;
        if (str26 != null) {
            a10.putString("delivery_id_type", str26);
        }
        if (str21 == null) {
            str21 = "ua_event";
        }
        jVar.d(a10, str21);
    }

    public final void a(String str) {
        t(this, "iq", "click_iq", "iq_chat_bubble", null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, 1040376);
    }

    public final void b(String str) {
        t(this, "iq", "click_iq", "iq_icon", null, null, null, null, null, null, null, null, null, str, null, null, null, null, null, null, 1040376);
    }

    public final void c() {
        t(this, "iq", "display_iq", null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 1048572);
    }

    public final void d(@NotNull Bundle data, @NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(data, "data");
        this.f15949a.f9829a.zza(name, data);
    }

    public final void e(@NotNull sn.j fragment, String str) {
        String k10;
        String str2;
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        if (kotlin.text.n.j(str, "top", true)) {
            k10 = "/app/home";
            str2 = "l1";
        } else {
            k10 = a0.a.k("/app/", str);
            str2 = "l2";
        }
        j(this, k10, fragment.getClass().getName(), null, null, null, null, str2, null, 188);
    }

    public final void f(@NotNull w fragment, @NotNull String targetKey, @NotNull String tabName) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(targetKey, "targetKey");
        Intrinsics.checkNotNullParameter(tabName, "tabName");
        Locale locale = Locale.ROOT;
        j(this, a0.a.l("/app/feature/", targetKey, "/", a2.p.k(locale, "ROOT", tabName, locale, "toLowerCase(...)")), w.class.getName(), null, null, null, null, "l3", null, 188);
    }

    public final void g(@NotNull f0 frag, @NotNull String gender) {
        Intrinsics.checkNotNullParameter(frag, "frag");
        Intrinsics.checkNotNullParameter(gender, "gender");
        j(this, "/app/ranking/" + gender, frag.getClass().getName(), null, null, null, null, "recommendation", null, 188);
    }

    public final void k(@NotNull p fragment, @NotNull String query) {
        Intrinsics.checkNotNullParameter(fragment, "fragment");
        Intrinsics.checkNotNullParameter(query, "query");
        j(this, "/app/search/result", fragment.getClass().getName(), null, null, null, null, "l3", query, 60);
    }

    public final void l(@NotNull String str, @NotNull String str2, double d5, double d10, int i10, String str3, boolean z10, @NotNull String str4, @NotNull String str5) {
        a0.a.t(str, "skuL2Id", str2, "productName", str4, "productId", str5, "l1Id");
        Bundle a10 = r0.d.a(new Pair("currency", this.f15951c.D()), new Pair("value", Double.valueOf(d10)), new Pair("items", r0.d.a(new Pair("item_id", str), new Pair("item_name", str2), new Pair("price", Double.valueOf(d5)), new Pair("quantity", Integer.valueOf(i10)), new Pair("item_category3", str4), new Pair("item_category4", str5))));
        if (str3 != null) {
            a10.putString("ua_event_category", str3);
        }
        if (z10) {
            a10.putInt("is_store_inventory", 1);
        }
        d(a10, "add_to_cart");
    }

    public final void n(@NotNull String str, @NotNull String str2, Double d5, Double d10, String str3, String str4, @NotNull String str5, @NotNull String str6) {
        a0.a.t(str, "skuL2Id", str2, "productName", str5, "productId", str6, "l1Id");
        Bundle a10 = r0.d.a(new Pair("currency", this.f15951c.D()), new Pair("value", d10), new Pair("items", r0.d.a(new Pair("item_id", str), new Pair("item_name", str2), new Pair("price", d5), new Pair("quantity", 1), new Pair("item_category3", str5), new Pair("item_category4", str6))));
        if (str3 != null) {
            Locale ROOT = Locale.ROOT;
            Intrinsics.checkNotNullExpressionValue(ROOT, "ROOT");
            String upperCase = str3.toUpperCase(ROOT);
            Intrinsics.checkNotNullExpressionValue(upperCase, "toUpperCase(...)");
            a10.putString("gender", upperCase);
        }
        if (str4 != null) {
            a10.putString("ua_event_category", str4);
        }
        d(a10, "add_to_wishlist");
    }

    public final void p(@NotNull String contentType, @NotNull String filterType, int i10, int i11, int i12, int i13, int i14, int i15, int i16) {
        Intrinsics.checkNotNullParameter(contentType, "contentType");
        Intrinsics.checkNotNullParameter(filterType, "filterType");
        Pair[] pairArr = new Pair[12];
        pairArr[0] = new Pair("ua_event_category", "search_filter_setting");
        int i17 = 1;
        pairArr[1] = new Pair("ua_event_action", "set_filter");
        if (i10 <= 0) {
            i17 = i11 | 0 | i12 | i13 | i14 | i15 | i16;
        }
        pairArr[2] = new Pair("ua_event_label", Integer.valueOf(i17));
        pairArr[3] = new Pair("content_type", contentType);
        pairArr[4] = new Pair("filter_type", filterType);
        pairArr[5] = new Pair("inventory_filter", Integer.valueOf(i10));
        pairArr[6] = new Pair("gender_filter", Integer.valueOf(i11));
        pairArr[7] = new Pair("category_filter", Integer.valueOf(i12));
        pairArr[8] = new Pair("color_filter", Integer.valueOf(i13));
        pairArr[9] = new Pair("size_filter", Integer.valueOf(i14));
        pairArr[10] = new Pair("price_filter", Integer.valueOf(i15));
        pairArr[11] = new Pair("other_filter", Integer.valueOf(i16));
        d(r0.d.a(pairArr), "ua_event");
    }

    public final void q(int i10, @NotNull String query, @NotNull String action) {
        Intrinsics.checkNotNullParameter(query, "query");
        Intrinsics.checkNotNullParameter(action, "action");
        d(r0.d.a(new Pair("search_term", query), new Pair("ua_event_category", "search_by_query"), new Pair("ua_event_action", action), new Pair("ua_event_label", String.valueOf(i10))), "search");
    }

    public final void r(@NotNull String itemId) {
        Intrinsics.checkNotNullParameter("on_boarding", "contentType");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        d(r0.d.a(new Pair("content_type", "on_boarding"), new Pair("item_id", itemId)), "tutorial_begin");
    }

    public final void s(@NotNull String itemId) {
        Intrinsics.checkNotNullParameter("on_boarding", "contentType");
        Intrinsics.checkNotNullParameter(itemId, "itemId");
        d(r0.d.a(new Pair("content_type", "on_boarding"), new Pair("item_id", itemId)), "tutorial_complete");
    }

    public final void u(@NotNull IqChatSetting value) {
        String str;
        Intrinsics.checkNotNullParameter(value, "value");
        int i10 = c.f15959c[value.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    str = "disabled";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "iq_chat_bubble";
            }
        } else {
            str = "iq_icon_and_chat_bubble";
        }
        w("iq_setting_status", str);
    }

    public final void v(@NotNull uj.f menu, boolean z10) {
        Intrinsics.checkNotNullParameter(menu, "menu");
        int i10 = c.f15958b[menu.ordinal()];
        String str = "enabled";
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    if (!z10) {
                        str = "disabled";
                    }
                    w("push_setting_orders", str);
                    return;
                }
                return;
            }
            if (!z10) {
                str = "disabled";
            }
            w("push_setting_messages", str);
            return;
        }
        if (!z10) {
            str = "disabled";
        }
        w("push_setting_news", str);
    }

    public final void w(@NotNull String name, String str) {
        Intrinsics.checkNotNullParameter(name, "name");
        if (str != null) {
            this.f15949a.f9829a.zzb(name, str);
        }
    }

    public final void x(@NotNull VideoSetting value) {
        String str;
        Intrinsics.checkNotNullParameter(value, "value");
        int i10 = c.f15960d[value.ordinal()];
        if (i10 != 1) {
            if (i10 != 2) {
                if (i10 == 3) {
                    str = "disabled";
                } else {
                    throw new NoWhenBranchMatchedException();
                }
            } else {
                str = "enabled_wifionly";
            }
        } else {
            str = "enabled";
        }
        w("video_autoplay_setting", str);
    }
}
