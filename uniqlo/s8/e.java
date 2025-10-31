package s8;

import com.fastretailing.data.remoteconfig.entity.RemoteConfigEntity;
import java.util.Map;
import java.util.TreeSet;
import kotlin.Pair;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.m;
import org.jetbrains.annotations.NotNull;
import w7.v;
import zr.l0;
import zr.z;

/* compiled from: RemoteConfigRemote.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final ah.d f30574a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final Map<String, Object> f30575b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final tr.b<Exception> f30576c;

    public e(@NotNull String defaulPlaystoreUrl, @NotNull String defaultForceUpdateText, @NotNull String defaultVPRoomRestrictionMessageText, @NotNull ah.d remoteConfig) {
        Intrinsics.checkNotNullParameter(defaulPlaystoreUrl, "defaulPlaystoreUrl");
        Intrinsics.checkNotNullParameter(defaultForceUpdateText, "defaultForceUpdateText");
        Intrinsics.checkNotNullParameter(defaultVPRoomRestrictionMessageText, "defaultVPRoomRestrictionMessageText");
        Intrinsics.checkNotNullParameter(remoteConfig, "remoteConfig");
        this.f30574a = remoteConfig;
        Boolean bool = Boolean.FALSE;
        Boolean bool2 = Boolean.TRUE;
        v.Companion.getClass();
        Map<String, Object> f10 = l0.f(new Pair("forceupdate_app_version", Integer.MIN_VALUE), new Pair("forceupdate_url", defaulPlaystoreUrl), new Pair("forceupdate_text", defaultForceUpdateText), new Pair("new_account_complete_url", ""), new Pair("maintenance_url", ""), new Pair("maintenance_enabled", bool), new Pair("maintenance_disabled_app_version", Integer.MIN_VALUE), new Pair("state_of_abtest", "Local Default"), new Pair("android_client_version_staleness_days", "4"), new Pair("pdp_video_enabled", bool), new Pair("pdp_show_product_id_at_bottom_on_image", bool), new Pair("recommend_store_max_number", 0), new Pair("fis_recommend_store_enabled", bool), new Pair("personal_check_out_enabled", bool), new Pair("personal_check_out_maintenance_text", ""), new Pair("tooltip_mysize_assist", bool), new Pair("l3_banner_enabled", bool), new Pair("pdp_ulal_enabled", bool2), new Pair("typeahead_keywords_limit", 4L), new Pair("typeahead_categories_limit", 4L), new Pair("typeahead_features_limit", 4L), new Pair("pdp_op_enabled", bool2), new Pair("extend_session", bool2), new Pair("l2_iq_bubble_text", ""), new Pair("l3_iq_bubble_text", ""), new Pair("l4_iq_bubble_text", ""), new Pair("cart_iq_bubble_text", ""), new Pair("login_iq_bubble_text", ""), new Pair("checkout_iq_bubble_text", ""), new Pair("order_detail_iq_bubble_text", ""), new Pair("iq_icon_enabled", bool2), new Pair("iq_chat_bubble_enabled", bool2), new Pair("cart_badge_enabled", bool), new Pair("floormap_enabled", bool), new Pair("floormap_enabled_stores", ""), new Pair("next_model_enabled", bool), new Pair("categorymenu_enable", bool), new Pair("personalized_storepage_enabled", bool), new Pair("personalized_forusers_enabled", bool), new Pair("external_app_links", "{appLinks\":[\"//wsa.wallet.airpay.co.id\",\"shopeeid://\",\"//gojek.link\",\"gojek://\",\"//tmrwbyuobid.page.link\",\"//gopay.co.id\",\"gopay://\"]}"), new Pair("enable_conditional_app_session_id_saving", bool2), new Pair("pdp_sizechart_enabled", bool), new Pair("external_bank_urls", "{\"bankLinks\":[\"https://www.doku.com/how-to-pay/bank-permata.php\",\"https://www.doku.com/how-to-pay/bank-bni.php\",\"https://www.doku.com/how-to-pay/bank-bri.php\",\"https://www.doku.com/how-to-pay/bank-cimb-niaga.php\",\"https://www.doku.com/how-to-pay/bank-danamon.php\",\"https://www.doku.com/how-to-pay/bank-bca.php\",\"https://www.doku.com/how-to-pay/bank-mandiri.php\"]}"), new Pair("pdp_mysizeassist_enabled", bool), new Pair("wishlist_price_info_disabled", bool), new Pair("vp_room_restriction_message_text", defaultVPRoomRestrictionMessageText), new Pair("product_image_ratio", v.a.b()), new Pair("pdp_backinstock_enabled", bool), new Pair("hide_coupon_redeem_button", bool2), new Pair("balloontip_home", bool), new Pair("balloontip_navigation", bool2), new Pair("balloontip_membership", bool), new Pair("balloontip_wishlist", bool));
        this.f30575b = f10;
        this.f30576c = androidx.activity.b.l("create(...)");
        remoteConfig.i(f10);
    }

    public final RemoteConfigEntity a() {
        boolean z10;
        String str;
        boolean z11;
        String str2;
        int parseInt;
        ah.d dVar = this.f30574a;
        int f10 = (int) dVar.f("forceupdate_app_version");
        String g4 = dVar.g("forceupdate_url");
        boolean z12 = true;
        if (g4.length() == 0) {
            z10 = true;
        } else {
            z10 = false;
        }
        Map<String, Object> map = this.f30575b;
        if (z10) {
            str = String.valueOf(map.get("forceupdate_url"));
        } else {
            str = g4;
        }
        String g10 = dVar.g("forceupdate_text");
        if (g10.length() == 0) {
            z11 = true;
        } else {
            z11 = false;
        }
        if (z11) {
            str2 = String.valueOf(map.get("forceupdate_text"));
        } else {
            str2 = g10;
        }
        String g11 = dVar.g("maintenance_url");
        String g12 = dVar.g("maintenance_text");
        boolean c10 = dVar.c("maintenance_enabled");
        String g13 = dVar.g("new_account_complete_url");
        int f11 = (int) dVar.f("maintenance_disabled_app_version");
        int f12 = (int) dVar.f("storereview_enable_app_version");
        boolean b9 = b(dVar, "pdp_video_enabled");
        boolean b10 = b(dVar, "pdp_show_product_id_at_bottom_on_image");
        int f13 = (int) dVar.f("recommend_store_max_number");
        String g14 = dVar.g("android_client_version_staleness_days");
        if (g14.length() != 0) {
            z12 = false;
        }
        if (z12) {
            g14 = "4";
        }
        Intrinsics.checkNotNullExpressionValue(g14, "ifEmpty(...)");
        Integer f14 = m.f(g14);
        if (f14 != null) {
            parseInt = f14.intValue();
        } else {
            parseInt = Integer.parseInt("4");
        }
        int i10 = parseInt;
        boolean c11 = dVar.c("fis_recommend_store_enabled");
        boolean c12 = dVar.c("personal_check_out_enabled");
        String g15 = dVar.g("personal_check_out_maintenance_text");
        boolean c13 = dVar.c("tooltip_mysize_assist");
        boolean c14 = dVar.c("l3_banner_enabled");
        boolean b11 = b(dVar, "pdp_ulal_enabled");
        int c15 = (int) c(dVar, "typeahead_keywords_limit");
        int c16 = (int) c(dVar, "typeahead_categories_limit");
        int c17 = (int) c(dVar, "typeahead_features_limit");
        boolean b12 = b(dVar, "pdp_op_enabled");
        boolean b13 = b(dVar, "extend_session");
        String d5 = d(dVar, "l2_iq_bubble_text");
        String d10 = d(dVar, "l3_iq_bubble_text");
        String d11 = d(dVar, "l4_iq_bubble_text");
        String d12 = d(dVar, "cart_iq_bubble_text");
        String d13 = d(dVar, "login_iq_bubble_text");
        String d14 = d(dVar, "checkout_iq_bubble_text");
        String d15 = d(dVar, "order_detail_iq_bubble_text");
        boolean b14 = b(dVar, "iq_icon_enabled");
        boolean b15 = b(dVar, "iq_chat_bubble_enabled");
        boolean c18 = dVar.c("floormap_enabled");
        String g16 = dVar.g("floormap_enabled_stores");
        String g17 = dVar.g("store_infomation_promotion_banner_on_pdp_enabled_stores");
        String g18 = dVar.g("store_infomation_promotion_banner_on_pdp_campaign_name");
        String g19 = dVar.g("store_infomation_promotion_banner_on_pdp_image_url");
        return new RemoteConfigEntity(f10, str, str2, c10, g11, g12, g13, f11, f12, b9, b10, f13, i10, c11, c12, g15, c13, c14, b11, c15, c16, c17, b12, b13, d5, d10, d11, d12, d13, d14, d15, b14, b15, c18, g16, g17, dVar.c("store_infomation_promotion_banner_on_pdp"), g18, g19, dVar.g("store_infomation_promotion_banner_on_pdp_campaign_url"), b(dVar, "cart_badge_enabled"), dVar.c("coupon_promotion_enabled"), b(dVar, "next_model_enabled"), dVar.c("categorymenu_enable"), dVar.c("personalized_storepage_enabled"), dVar.c("personalized_forusers_enabled"), d(dVar, "external_app_links"), b(dVar, "enable_conditional_app_session_id_saving"), b(dVar, "pdp_sizechart_enabled"), d(dVar, "external_bank_urls"), b(dVar, "pdp_mysizeassist_enabled"), d(dVar, "vp_room_restriction_message_text"), b(dVar, "wishlist_price_info_disabled"), d(dVar, "product_image_ratio"), b(dVar, "pdp_backinstock_enabled"), b(dVar, "hide_coupon_redeem_button"), b(dVar, "balloontip_home"), b(dVar, "balloontip_navigation"), b(dVar, "balloontip_membership"), b(dVar, "balloontip_wishlist"));
    }

    public final boolean b(ah.d dVar, String str) {
        TreeSet e10 = dVar.e(str);
        Intrinsics.checkNotNullExpressionValue(e10, "getKeysByPrefix(...)");
        if (((String) z.u(e10)) != null) {
            return dVar.c(str);
        }
        Object obj = this.f30575b.get(str);
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Boolean");
        return ((Boolean) obj).booleanValue();
    }

    public final long c(ah.d dVar, String str) {
        TreeSet e10 = dVar.e(str);
        Intrinsics.checkNotNullExpressionValue(e10, "getKeysByPrefix(...)");
        if (((String) z.u(e10)) != null) {
            return dVar.f(str);
        }
        Object obj = this.f30575b.get(str);
        Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.Long");
        return ((Long) obj).longValue();
    }

    public final String d(ah.d dVar, String str) {
        String str2;
        TreeSet e10 = dVar.e(str);
        Intrinsics.checkNotNullExpressionValue(e10, "getKeysByPrefix(...)");
        if (((String) z.u(e10)) != null) {
            str2 = dVar.g(str);
        } else {
            str2 = null;
        }
        if (str2 == null) {
            Object obj = this.f30575b.get(str);
            Intrinsics.d(obj, "null cannot be cast to non-null type kotlin.String");
            return (String) obj;
        }
        return str2;
    }
}
