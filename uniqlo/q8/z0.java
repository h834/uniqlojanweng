package q8;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OldAccountPreferencesV6Impl.kt */
/* loaded from: classes.dex */
public final class z0 extends t implements y0 {

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f28282b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f28283c;

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public z0(@NotNull SharedPreferences defaultPreferences, @NotNull SharedPreferences barcodeSharedPreferences) {
        super(defaultPreferences);
        Intrinsics.checkNotNullParameter(defaultPreferences, "defaultPreferences");
        Intrinsics.checkNotNullParameter(barcodeSharedPreferences, "barcodeSharedPreferences");
        this.f28282b = defaultPreferences;
        this.f28283c = barcodeSharedPreferences;
    }

    @Override // q8.y0
    public final boolean R() {
        if (this.f28282b.getString("uqapp_version", null) != null) {
            return true;
        }
        return false;
    }

    @Override // q8.y0
    public final void W() {
        this.f28282b.edit().clear().commit();
        this.f28283c.edit().clear().commit();
    }

    @Override // q8.s
    public final String b() {
        return this.f28282b.getString("uqapp_device_hash", null);
    }

    @Override // q8.s
    public final String u() {
        return this.f28282b.getString("uqapp_login_hash", null);
    }
}
