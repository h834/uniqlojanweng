package o8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusCache.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final h f25655a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f25656b;

    public d(h hVar, Long l10) {
        this.f25655a = hVar;
        this.f25656b = l10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f25655a, dVar.f25655a) && Intrinsics.a(this.f25656b, dVar.f25656b)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        h hVar = this.f25655a;
        if (hVar == null) {
            hashCode = 0;
        } else {
            hashCode = hVar.hashCode();
        }
        int i11 = hashCode * 31;
        Long l10 = this.f25656b;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "OrderStatusPayCache(store=" + this.f25655a + ", deadline=" + this.f25656b + ')';
    }
}
