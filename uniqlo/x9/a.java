package x9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentAccountSettingModel.kt */
/* loaded from: classes.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f35210a;

    public a(@NotNull String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.f35210a = deviceId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && Intrinsics.a(this.f35210a, ((a) obj).f35210a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f35210a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.h(new StringBuilder("PaymentAccountSettingModel(deviceId="), this.f35210a, ')');
    }
}
