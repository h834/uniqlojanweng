package rl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedOrderStatusData.kt */
/* loaded from: classes2.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    public final q f29964a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f29965b;

    public m(q qVar, Long l10) {
        this.f29964a = qVar;
        this.f29965b = l10;
    }

    public final boolean equals(Object obj) {
        boolean equals;
        if (obj == null || !(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        boolean a10 = Intrinsics.a(this.f29965b, mVar.f29965b);
        q qVar = mVar.f29964a;
        q qVar2 = this.f29964a;
        if (qVar2 == null) {
            if (qVar == null) {
                equals = true;
            }
            equals = false;
        } else {
            if (qVar != null) {
                equals = qVar2.equals(qVar);
            }
            equals = false;
        }
        if (!a10 || !equals) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        q qVar = this.f29964a;
        if (qVar == null) {
            hashCode = 0;
        } else {
            hashCode = qVar.hashCode();
        }
        int i11 = hashCode * 31;
        Long l10 = this.f29965b;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public final String toString() {
        return "OrderStatusPayData(store=" + this.f29964a + ", deadline=" + this.f29965b + ")";
    }
}
