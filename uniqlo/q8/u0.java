package q8;

import android.content.SharedPreferences;
import com.fastretailing.data.preferences.entity.IqChatSetting;
import com.fastretailing.data.preferences.entity.StoreMode;
import com.fastretailing.data.preferences.entity.VideoSetting;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.v;

/* compiled from: CommonPreferencesImpl.kt */
/* loaded from: classes.dex */
public final class u0 extends u implements v {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f28272a;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public u0(@NotNull SharedPreferences defaultPreferences) {
        super(defaultPreferences);
        Intrinsics.checkNotNullParameter(defaultPreferences, "defaultPreferences");
        this.f28272a = defaultPreferences;
    }

    @Override // q8.v
    public final boolean A() {
        return this.f28272a.getBoolean("is_onboarding_completed", false);
    }

    @Override // q8.v
    public final void A0(boolean z10) {
        androidx.activity.b.m(this.f28272a, "pref_key_show_bodygram_size_recommendation_tooltip", z10);
    }

    @Override // q8.v
    public final void B(long j10) {
        this.f28272a.edit().putLong("pref_key_last_check_expire_date", j10).apply();
    }

    @Override // q8.v
    public final boolean B0() {
        return this.f28272a.getBoolean("pref_key_show_bodygram_size_recommendation_tooltip", true);
    }

    @Override // q8.v
    @NotNull
    public final String C() {
        String string = this.f28272a.getString("uqapp_fcm_token", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // q8.v
    public final boolean C0() {
        return this.f28272a.getBoolean("pref_key_show_size_chart_tooltip", true);
    }

    @Override // q8.v
    public final void D(boolean z10) {
        androidx.activity.b.m(this.f28272a, "pref_key_hide_wishlist_price_info", z10);
    }

    @Override // q8.v
    public final void D0(boolean z10) {
        androidx.activity.b.m(this.f28272a, "pref_key_flower_cart_dialog_message_never_show_again", z10);
    }

    @Override // q8.v
    public final boolean E() {
        return this.f28272a.getBoolean("pref_key_show_store_floormap_tooltip", true);
    }

    @Override // q8.v
    @NotNull
    public final String F(@NotNull String key) {
        Intrinsics.checkNotNullParameter(key, "key");
        String string = this.f28272a.getString(key, "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // q8.v
    public final void G(@NotNull String selectedData) {
        Intrinsics.checkNotNullParameter(selectedData, "selectedData");
        a0.a.r(this.f28272a, "pref_key_onboarding_selected_data", selectedData);
    }

    @Override // q8.v
    public final boolean H() {
        return this.f28272a.getBoolean("pref_key_hsa_new_received_push_notification", false);
    }

    @Override // q8.v
    public final void I(@NotNull String campaignNames) {
        Intrinsics.checkNotNullParameter(campaignNames, "campaignNames");
        a0.a.r(this.f28272a, "store_infomation_promotion_banner_on_pdp_campaign_name", campaignNames);
    }

    @Override // q8.v
    @NotNull
    public final String J() {
        String string = this.f28272a.getString("gcm.last_message_id", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // q8.v
    public final long K() {
        return this.f28272a.getLong("pref_key_floating_ticker_next_open_time", 0L);
    }

    @Override // q8.v
    public final void L(boolean z10) {
        androidx.activity.b.m(this.f28272a, "pref_key_hsa_new_received_push_notification", z10);
    }

    @Override // q8.v
    public final boolean M() {
        return this.f28272a.getBoolean("pref_key_show_camera_permission_dialog", false);
    }

    @Override // q8.v
    public final void N(long j10) {
        this.f28272a.edit().putLong("pref_key_last_showed_flexible_update_dialog_time", j10).apply();
    }

    @Override // q8.v
    public final boolean P() {
        return this.f28272a.getBoolean("pref_key_show_store_inventory_purchase_information", false);
    }

    @Override // q8.v
    public final void R(@NotNull VideoSetting value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f28272a.edit().putInt("video_auto_play_setting", value.getId()).apply();
    }

    @Override // q8.v
    public final void S(@NotNull IqChatSetting value) {
        Intrinsics.checkNotNullParameter(value, "value");
        this.f28272a.edit().putInt("show_iq_chat_setting", value.getId()).apply();
    }

    @Override // q8.v
    public final void T(long j10) {
        this.f28272a.edit().putLong("pref_key_last_coupon_api_called_date", j10).apply();
    }

    @Override // q8.v
    @NotNull
    public final String U() {
        String string = this.f28272a.getString("pref_key_old_plst_member_id", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // q8.v
    public final void W(long j10) {
        this.f28272a.edit().putLong("pref_key_last_updated_messages_time", j10).apply();
    }

    @Override // q8.v
    public final void X(@NotNull String message) {
        Intrinsics.checkNotNullParameter(message, "message");
        a0.a.r(this.f28272a, "pref_vp_room_restriction_message", message);
    }

    @Override // q8.v
    public final void Y(long j10) {
        this.f28272a.edit().putLong("pref_key_date_completed_review_flow", j10).apply();
    }

    @Override // q8.v
    public final void Z(long j10) {
        this.f28272a.edit().putLong("pref_key_floating_ticker_next_open_time", j10).apply();
    }

    @Override // q8.v
    @NotNull
    public final String a() {
        String string = this.f28272a.getString("pref_vp_room_restriction_message", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // q8.v
    public final void a0(@NotNull x0 status) {
        Intrinsics.checkNotNullParameter(status, "status");
        this.f28272a.edit().putInt("launch_status", status.ordinal()).apply();
    }

    @Override // q8.v
    public final int b() {
        return this.f28272a.getInt("selected_home_gender_tab", -1);
    }

    @Override // q8.v
    public final void b0(@NotNull String key, @NotNull String value) {
        Intrinsics.checkNotNullParameter(key, "key");
        Intrinsics.checkNotNullParameter(value, "value");
        a0.a.r(this.f28272a, key, value);
    }

    @Override // q8.v
    public final void c0(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        a0.a.r(this.f28272a, "pref_key_bodygram_session_id", sessionId);
    }

    @Override // q8.v
    public final void d0(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        a0.a.r(this.f28272a, "gcm.last_message_id", id2);
    }

    @Override // q8.v
    @NotNull
    public final String e() {
        w7.v.Companion.getClass();
        String string = this.f28272a.getString("pref_key_product_image_ratio", v.a.b());
        if (string == null) {
            return v.a.b();
        }
        return string;
    }

    @Override // q8.v
    public final long e0() {
        return this.f28272a.getLong("pref_key_last_showed_flexible_update_dialog_time", 0L);
    }

    @Override // q8.v
    public final void f0(@NotNull String imageRatio) {
        Intrinsics.checkNotNullParameter(imageRatio, "imageRatio");
        a0.a.r(this.f28272a, "pref_key_product_image_ratio", imageRatio);
    }

    @Override // q8.v
    public final void g(int i10) {
        this.f28272a.edit().putInt("selected_home_gender_tab", i10).apply();
    }

    @Override // q8.v
    public final void g0(int i10) {
        this.f28272a.edit().putInt("unread_message_count", i10).apply();
    }

    @Override // q8.v
    @NotNull
    public final String h() {
        String string = this.f28272a.getString("pref_key_bodygram_estimation_token", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // q8.v
    public final void h0(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        a0.a.r(this.f28272a, "pref_key_old_plst_member_id", id2);
    }

    @Override // q8.v
    @NotNull
    public final VideoSetting i() {
        VideoSetting.Companion companion = VideoSetting.Companion;
        return companion.fromId(this.f28272a.getInt("video_auto_play_setting", companion.getDEFAULT().getId()));
    }

    @Override // q8.v
    public final void j0(@NotNull String id2) {
        Intrinsics.checkNotNullParameter(id2, "id");
        a0.a.r(this.f28272a, "uqapp_fcm_token", id2);
    }

    @Override // q8.v
    public final void k(boolean z10) {
        androidx.activity.b.m(this.f28272a, "pref_key_show_store_inventory_purchase_information", z10);
    }

    @Override // q8.v
    public final long k0() {
        return this.f28272a.getLong("pref_key_date_completed_review_flow", 0L);
    }

    @Override // q8.v
    @NotNull
    public final x0 l0() {
        return x0.values()[this.f28272a.getInt("launch_status", x0.DEFAULT.ordinal())];
    }

    @Override // q8.v
    public final boolean n() {
        return this.f28272a.getBoolean("pref_key_flower_cart_dialog_message_never_show_again", false);
    }

    @Override // q8.v
    public final int n0() {
        return this.f28272a.getInt("unread_message_count", 0);
    }

    @Override // q8.v
    public final void o(@NotNull String token) {
        Intrinsics.checkNotNullParameter(token, "token");
        a0.a.r(this.f28272a, "pref_key_bodygram_estimation_token", token);
    }

    @Override // q8.v
    @NotNull
    public final String o0() {
        String string = this.f28272a.getString("store_infomation_promotion_banner_on_pdp_campaign_name", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // q8.v
    public final long p0() {
        return this.f28272a.getLong("pref_key_last_updated_messages_time", 0L);
    }

    @Override // q8.v
    @NotNull
    public final String q() {
        String string = this.f28272a.getString("pref_key_bodygram_session_id", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // q8.v
    public final long q0() {
        return this.f28272a.getLong("pref_key_last_check_expire_date", 0L);
    }

    @Override // q8.v
    public final void r(boolean z10) {
        androidx.activity.b.m(this.f28272a, "pref_key_from_deep_link", z10);
    }

    @Override // q8.v
    public final void r0(boolean z10) {
        androidx.activity.b.m(this.f28272a, "is_onboarding_completed", z10);
    }

    @Override // q8.v
    public final void s(boolean z10) {
        androidx.activity.b.m(this.f28272a, "pref_key_show_camera_permission_dialog", z10);
    }

    @Override // q8.v
    public final boolean s0() {
        return this.f28272a.getBoolean("uqapp_fcm_registration", false);
    }

    @Override // q8.v
    public final boolean t() {
        return this.f28272a.getBoolean("pref_key_hide_wishlist_price_info", false);
    }

    @Override // q8.v
    public final int t0() {
        return this.f28272a.getInt("pref_key_selected_menu_tab", 0);
    }

    @Override // q8.v
    public final void u0(long j10, @NotNull String storeId, @NotNull String storeName) {
        Intrinsics.checkNotNullParameter(storeId, "storeId");
        Intrinsics.checkNotNullParameter(storeName, "storeName");
        this.f28272a.edit().putString("pref_key_store_mode_store_id", storeId).putString("pref_key_store_mode_store_name", storeName).putLong("pref_key_store_mode_start_time", j10).apply();
    }

    @Override // q8.v
    public final void v0(boolean z10) {
        androidx.activity.b.m(this.f28272a, "pref_key_show_size_chart_tooltip", z10);
    }

    @Override // q8.v
    public final boolean w() {
        return this.f28272a.getBoolean("pref_key_from_deep_link", false);
    }

    @Override // q8.v
    @NotNull
    public final StoreMode w0() {
        SharedPreferences sharedPreferences = this.f28272a;
        long j10 = sharedPreferences.getLong("pref_key_store_mode_start_time", 0L);
        String str = "";
        String string = sharedPreferences.getString("pref_key_store_mode_store_id", "");
        if (string == null) {
            string = "";
        }
        String string2 = sharedPreferences.getString("pref_key_store_mode_store_name", "");
        if (string2 != null) {
            str = string2;
        }
        return new StoreMode(string, str, j10);
    }

    @Override // q8.v
    public final void x0(int i10) {
        this.f28272a.edit().putInt("pref_key_selected_menu_tab", i10).apply();
    }

    @Override // q8.v
    @NotNull
    public final IqChatSetting y() {
        IqChatSetting.Companion companion = IqChatSetting.Companion;
        return companion.fromId(this.f28272a.getInt("show_iq_chat_setting", companion.getDEFAULT().getId()));
    }

    @Override // q8.v
    public final void y0(boolean z10) {
        androidx.activity.b.m(this.f28272a, "uqapp_fcm_registration", z10);
    }

    @Override // q8.v
    public final long z() {
        return this.f28272a.getLong("pref_key_last_coupon_api_called_date", 0L);
    }

    @Override // q8.v
    public final void z0(boolean z10) {
        androidx.activity.b.m(this.f28272a, "pref_key_show_store_floormap_tooltip", z10);
    }
}
