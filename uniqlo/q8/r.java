package q8;

import android.content.SharedPreferences;
import com.fastretailing.data.account.entity.AccountResult;
import com.fastretailing.data.preferences.entity.Cart;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import okhttp3.Cookie;
import okhttp3.HttpUrl;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountPreferencesImpl.kt */
/* loaded from: classes.dex */
public final class r extends t implements a {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f28258b;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r(@NotNull SharedPreferences defaultPreferences) {
        super(defaultPreferences);
        Intrinsics.checkNotNullParameter(defaultPreferences, "defaultPreferences");
        this.f28258b = defaultPreferences;
    }

    @Override // q8.a
    public final boolean A() {
        return this.f28258b.getBoolean("enable_conditional_app_session_id_saving", true);
    }

    @Override // q8.a
    public final void B(@NotNull String cookies) {
        Intrinsics.checkNotNullParameter(cookies, "cookies");
        a0.a.r(this.f28258b, "key_queue_it_cookies", cookies);
    }

    @Override // q8.a
    public final void C(@NotNull String accessToken) {
        Intrinsics.checkNotNullParameter(accessToken, "accessToken");
        a0.a.r(this.f28258b, "accesstoken->token", accessToken);
    }

    @Override // q8.a
    public final void D(boolean z10) {
        androidx.activity.b.m(this.f28258b, "logged in", z10);
    }

    @Override // q8.a
    @NotNull
    public final String E() {
        String string = this.f28258b.getString("guest.sub", "");
        Intrinsics.c(string);
        return string;
    }

    @Override // q8.a
    public final void G(@NotNull String uuid) {
        Intrinsics.checkNotNullParameter(uuid, "uuid");
        a0.a.r(this.f28258b, "generated_uuid", uuid);
    }

    @Override // q8.a
    public final String H() {
        return this.f28258b.getString("cookie", null);
    }

    @Override // q8.a
    @NotNull
    public final hr.h I() {
        hr.h hVar = new hr.h(new a1.d(this, 5));
        Intrinsics.checkNotNullExpressionValue(hVar, "create(...)");
        return hVar;
    }

    @Override // q8.a
    @NotNull
    public final ArrayList K(HttpUrl httpUrl) {
        return S(this.f28258b.getString("key_queue_it_cookies", null), httpUrl);
    }

    @Override // q8.a
    public final void L(@NotNull String lastProductId) {
        Intrinsics.checkNotNullParameter(lastProductId, "lastProductId");
        a0.a.r(this.f28258b, "key_last_product_id", lastProductId);
    }

    @Override // q8.a
    public final void M(boolean z10) {
        androidx.activity.b.m(this.f28258b, "key_is_logged_in_native", z10);
    }

    @Override // q8.a
    public final boolean P() {
        return this.f28258b.getBoolean("need_startup_consent", false);
    }

    @Override // q8.a
    public final void Q(@NotNull String cookie) {
        Intrinsics.checkNotNullParameter(cookie, "cookie");
        SharedPreferences.Editor edit = this.f28258b.edit();
        edit.putString("cookie", cookie);
        edit.apply();
    }

    @Override // q8.a
    @NotNull
    public final ArrayList S(String str, HttpUrl httpUrl) {
        List<String> list;
        ArrayList arrayList = new ArrayList();
        if (httpUrl != null) {
            if (str != null) {
                list = kotlin.text.r.L(str, new String[]{"key_queue_it_cookies_unique_delimiters_for_native_android_code"});
            } else {
                list = null;
            }
            if (list != null) {
                for (String str2 : list) {
                    Cookie.f25986j.getClass();
                    Cookie b9 = Cookie.Companion.b(str2, httpUrl);
                    if (b9 != null) {
                        arrayList.add(b9);
                    }
                }
            }
        }
        return arrayList;
    }

    @Override // q8.a
    public final void T(@NotNull String eTag) {
        Intrinsics.checkNotNullParameter(eTag, "eTag");
        SharedPreferences.Editor edit = this.f28258b.edit();
        edit.putString("etag_id", eTag);
        edit.apply();
    }

    @Override // q8.a
    public final void U(@NotNull y0 otherAccountPreferences) {
        Intrinsics.checkNotNullParameter(otherAccountPreferences, "otherAccountPreferences");
        i(otherAccountPreferences.c0());
        AccountResult account = otherAccountPreferences.F();
        SharedPreferences sharedPreferences = this.f28258b;
        if (account != null) {
            Intrinsics.checkNotNullParameter(account, "account");
            if (account.getMemberId() != null) {
                sharedPreferences.edit().putLong("linkage.memberid", account.getMemberId().longValue()).putString("linkage.basketId", account.getBasketId()).apply();
            }
            D(true);
            String basketId = account.getBasketId();
            if (basketId == null) {
                basketId = "";
            }
            g(basketId);
        }
        Cart cart = otherAccountPreferences.J();
        if (cart != null) {
            Intrinsics.checkNotNullParameter(cart, "cart");
            sharedPreferences.edit().putInt("cart_no", cart.getCartNumber()).putInt("cart_num", cart.getProductsInCart()).putString("cart_token", cart.getCartToken()).apply();
        }
        String N = otherAccountPreferences.N();
        if (N != null) {
            C(N);
        }
    }

    @Override // q8.a
    public final String V() {
        return this.f28258b.getString("key_last_product_id", "");
    }

    @Override // q8.a
    public final void X(@NotNull String deviceHash) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        a0.a.r(this.f28258b, "uqapp_device_hash", deviceHash);
    }

    @Override // q8.a
    public final void Y(@NotNull String sessionId) {
        Intrinsics.checkNotNullParameter(sessionId, "sessionId");
        a0.a.r(this.f28258b, "session_id", sessionId);
    }

    @Override // q8.a
    public final boolean Z() {
        return this.f28258b.getBoolean("startup_consent", false);
    }

    @Override // q8.a
    public final void a() {
        this.f28258b.edit().putString("guest.sub", "").putString("session_id", null).putString("accesstoken->token", null).apply();
    }

    @Override // q8.a
    public final void a0(@NotNull String guestSub) {
        Intrinsics.checkNotNullParameter(guestSub, "guestSub");
        a0.a.r(this.f28258b, "guest.sub", guestSub);
    }

    @Override // q8.s
    public final String b() {
        return this.f28258b.getString("uqapp_device_hash", null);
    }

    @Override // q8.a
    @NotNull
    public final String b0() {
        String string = this.f28258b.getString("registration_status", "");
        if (string == null) {
            return "";
        }
        return string;
    }

    @Override // q8.a
    public final boolean c() {
        return this.f28258b.getBoolean("logged in", false);
    }

    @Override // q8.a
    public final String d() {
        return this.f28258b.getString("session_id", null);
    }

    @Override // q8.a
    public final String d0() {
        return this.f28258b.getString("generated_uuid", null);
    }

    @Override // q8.a
    @NotNull
    public final String e() {
        String string = this.f28258b.getString("linkage.sub", "");
        Intrinsics.c(string);
        return string;
    }

    @Override // q8.a
    public final String f() {
        return this.f28258b.getString("basket_id", null);
    }

    @Override // q8.a
    public final void g(@NotNull String basketId) {
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        SharedPreferences.Editor edit = this.f28258b.edit();
        edit.putString("basket_id", basketId);
        edit.apply();
    }

    @Override // q8.a
    public final void h(@NotNull String sub) {
        Intrinsics.checkNotNullParameter(sub, "sub");
        a0.a.r(this.f28258b, "linkage.sub", sub);
    }

    @Override // q8.a
    public final void i(@NotNull String memberId) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        a0.a.r(this.f28258b, "member_id", memberId);
    }

    @Override // q8.a
    public final boolean j() {
        return this.f28258b.getBoolean("linked", false);
    }

    @Override // q8.a
    public final boolean k() {
        return this.f28258b.getBoolean("withdrawn", false);
    }

    @Override // q8.a
    public final void l(boolean z10) {
        androidx.activity.b.m(this.f28258b, "pref_key_payment_account_changed", z10);
    }

    @Override // q8.a
    public final boolean m() {
        return this.f28258b.getBoolean("pref_key_payment_account_changed", false);
    }

    @Override // q8.a
    public final void n() {
        androidx.activity.b.m(this.f28258b, "startup_consent", true);
    }

    @Override // q8.a
    public final void o(@NotNull String email) {
        Intrinsics.checkNotNullParameter(email, "email");
        a0.a.r(this.f28258b, "email", email);
    }

    @Override // q8.a
    public final void p(boolean z10) {
        androidx.activity.b.m(this.f28258b, "enable_conditional_app_session_id_saving", z10);
    }

    @Override // q8.a
    public final void q(String str) {
        if (str == null) {
            return;
        }
        a0.a.r(this.f28258b, "pay_status", str);
    }

    @Override // q8.a
    public final void r(boolean z10) {
        androidx.activity.b.m(this.f28258b, "linked", z10);
    }

    @Override // q8.a
    public final int s() {
        return this.f28258b.getInt("key_cart_products_count", 0);
    }

    @Override // q8.a
    public final void t(int i10) {
        this.f28258b.edit().putInt("key_cart_products_count", i10).apply();
    }

    @Override // q8.s
    public final String u() {
        return this.f28258b.getString("uqapp_login_hash", null);
    }

    @Override // q8.a
    public final void v() {
        this.f28258b.edit().remove("key_cart_products_count").apply();
    }

    @Override // q8.a
    public final void w(boolean z10, boolean z11) {
        SharedPreferences.Editor edit = this.f28258b.edit();
        edit.putLong("linkage.memberid", -1L);
        edit.putString("linkage.basketId", "");
        edit.putBoolean("logged in", false);
        edit.putBoolean("key_is_logged_in_native", false);
        if (z10) {
            edit.putString("basket_id", "");
        }
        edit.putBoolean("linked", false);
        edit.putString("email", "");
        if (z11) {
            edit.putString("session_id", "");
        }
        edit.putString("linkage.sub", "");
        edit.apply();
    }

    @Override // q8.a
    public final void x() {
        androidx.activity.b.m(this.f28258b, "withdrawn", true);
    }

    @Override // q8.a
    public final void y(boolean z10) {
        androidx.activity.b.m(this.f28258b, "need_startup_consent", z10);
    }

    @Override // q8.a
    public final void z(@NotNull String loginHash) {
        Intrinsics.checkNotNullParameter(loginHash, "loginHash");
        a0.a.r(this.f28258b, "uqapp_login_hash", loginHash);
    }
}
