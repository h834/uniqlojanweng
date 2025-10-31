package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentAccountType.kt */
/* loaded from: classes.dex */
public final class v {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("deviceId")
    @NotNull
    private final String f20728a;

    public v(@NotNull String deviceId) {
        Intrinsics.checkNotNullParameter(deviceId, "deviceId");
        this.f20728a = deviceId;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof v) && Intrinsics.a(this.f20728a, ((v) obj).f20728a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f20728a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.h(new StringBuilder("PaymentAccountType(deviceId="), this.f20728a, ')');
    }
}
