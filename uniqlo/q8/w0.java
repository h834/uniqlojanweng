package q8;

import android.content.SharedPreferences;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EnvironmentPreferencesImpl.kt */
/* loaded from: classes.dex */
public final class w0 implements v0 {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final SharedPreferences f28273a;

    public w0(@NotNull SharedPreferences defaultPreferences) {
        Intrinsics.checkNotNullParameter(defaultPreferences, "defaultPreferences");
        this.f28273a = defaultPreferences;
    }

    @Override // q8.v0
    public final void a(@NotNull String environment) {
        Intrinsics.checkNotNullParameter(environment, "environment");
        a0.a.r(this.f28273a, "environment(1:stgcanary, 2:prd, 3:prdcanary, 4:stg)", environment);
    }

    @Override // q8.v0
    public final String get() {
        return this.f28273a.getString("environment(1:stgcanary, 2:prd, 3:prdcanary, 4:stg)", null);
    }
}
