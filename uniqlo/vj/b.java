package vj;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeliverySegment.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final List<a> f33498a;

    public b(@NotNull List<a> deliverySegment) {
        Intrinsics.checkNotNullParameter(deliverySegment, "deliverySegment");
        this.f33498a = deliverySegment;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof b) && Intrinsics.a(this.f33498a, ((b) obj).f33498a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f33498a.hashCode();
    }

    @NotNull
    public final String toString() {
        return androidx.activity.b.i(new StringBuilder("NotificationSettingsBusinessModel(deliverySegment="), this.f33498a, ")");
    }
}
