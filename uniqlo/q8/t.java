package q8;

import android.content.SharedPreferences;
import com.fastretailing.data.account.entity.AccountResult;
import com.fastretailing.data.preferences.entity.Cart;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BaseAccountPreferencesImpl.kt */
/* loaded from: classes.dex */
public abstract class t implements s {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f28266a;

    public t(@NotNull SharedPreferences defaultPreferences) {
        Intrinsics.checkNotNullParameter(defaultPreferences, "defaultPreferences");
        this.f28266a = defaultPreferences;
    }

    @Override // q8.s
    public final AccountResult F() {
        SharedPreferences sharedPreferences = this.f28266a;
        long j10 = sharedPreferences.getLong("linkage.memberid", -1L);
        String string = sharedPreferences.getString("linkage.basketId", null);
        if (j10 == -1) {
            return null;
        }
        return new AccountResult(Long.valueOf(j10), string, false, null, 12, null);
    }

    @Override // q8.s
    public final Cart J() {
        SharedPreferences sharedPreferences = this.f28266a;
        int i10 = sharedPreferences.getInt("cart_no", -1);
        int i11 = sharedPreferences.getInt("cart_num", -1);
        String string = sharedPreferences.getString("cart_token", null);
        if (i10 == -1 || i11 == -1 || string == null) {
            return null;
        }
        return new Cart(i10, i11, string);
    }

    @Override // q8.s
    public final String N() {
        return this.f28266a.getString("accesstoken->token", null);
    }

    @Override // q8.s
    public final boolean O() {
        String b9 = b();
        String u = u();
        if (b9 == null && u == null) {
            return true;
        }
        return false;
    }

    @Override // q8.s
    @NotNull
    public final String c0() {
        String string = this.f28266a.getString("member_id", "");
        if (string == null) {
            return "";
        }
        return string;
    }
}
