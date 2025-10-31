package h9;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentLocal.kt */
/* loaded from: classes.dex */
public final class s0 {

    /* renamed from: b, reason: collision with root package name */
    public static s0 f15729b;

    /* renamed from: a, reason: collision with root package name */
    public SharedPreferences f15730a;

    @NotNull
    public final String a() {
        SharedPreferences sharedPreferences = this.f15730a;
        if (sharedPreferences != null) {
            n9.j jVar = n9.j.UNREGISTERED;
            String string = sharedPreferences.getString("payment_status", jVar.getText());
            if (string == null) {
                return jVar.getText();
            }
            return string;
        }
        Intrinsics.k("sharedPreferences");
        throw null;
    }

    public final int b() {
        SharedPreferences sharedPreferences = this.f15730a;
        if (sharedPreferences != null) {
            return sharedPreferences.getInt("sms_authentication_remaining_count", 5);
        }
        Intrinsics.k("sharedPreferences");
        throw null;
    }

    public final void c(@NotNull String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        SharedPreferences sharedPreferences = this.f15730a;
        if (sharedPreferences != null) {
            a0.a.r(sharedPreferences, "uuid", deviceId);
        } else {
            Intrinsics.k("sharedPreferences");
            throw null;
        }
    }

    public final void d(@NotNull String payStatus) {
        Intrinsics.checkNotNullParameter(payStatus, "payStatus");
        SharedPreferences sharedPreferences = this.f15730a;
        if (sharedPreferences != null) {
            a0.a.r(sharedPreferences, "payment_status", payStatus);
        } else {
            Intrinsics.k("sharedPreferences");
            throw null;
        }
    }

    public final void e(boolean z10) {
        SharedPreferences sharedPreferences = this.f15730a;
        if (sharedPreferences != null) {
            androidx.activity.b.m(sharedPreferences, "registration_promotion_coupon_issued", z10);
        } else {
            Intrinsics.k("sharedPreferences");
            throw null;
        }
    }
}
