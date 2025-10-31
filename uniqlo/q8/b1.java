package q8;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RegionPreferencesImpl.kt */
/* loaded from: classes.dex */
public final class b1 implements a1 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f28181a;

    public b1(@NotNull SharedPreferences defaultPreferences) {
        Intrinsics.checkNotNullParameter(defaultPreferences, "defaultPreferences");
        this.f28181a = defaultPreferences;
    }

    @Override // q8.a1
    public final void a(@NotNull String region) {
        Intrinsics.checkNotNullParameter(region, "region");
        this.f28181a.edit().putString("region", region).commit();
    }

    @Override // q8.a1
    @NotNull
    public final String b(@NotNull String defaultRegion) {
        Intrinsics.checkNotNullParameter(defaultRegion, "defaultRegion");
        String string = this.f28181a.getString("region", null);
        if (string != null) {
            return string;
        }
        return defaultRegion;
    }
}
