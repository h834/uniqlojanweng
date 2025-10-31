package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FlexibleUpdateModel.kt */
/* loaded from: classes2.dex */
public final class r {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final nd.b f31049a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final nd.a f31050b;

    public r(@NotNull nd.b appUpdateManager, @NotNull nd.a appUpdateInfo) {
        Intrinsics.checkNotNullParameter(appUpdateManager, "appUpdateManager");
        Intrinsics.checkNotNullParameter(appUpdateInfo, "appUpdateInfo");
        this.f31049a = appUpdateManager;
        this.f31050b = appUpdateInfo;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r)) {
            return false;
        }
        r rVar = (r) obj;
        if (Intrinsics.a(this.f31049a, rVar.f31049a) && Intrinsics.a(this.f31050b, rVar.f31050b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f31050b.hashCode() + (this.f31049a.hashCode() * 31);
    }

    @NotNull
    public final String toString() {
        return "FlexibleUpdateModel(appUpdateManager=" + this.f31049a + ", appUpdateInfo=" + this.f31050b + ")";
    }
}
