package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PayRemoteConfigEntity.kt */
/* loaded from: classes.dex */
public final class u {

    /* renamed from: a, reason: collision with root package name */
    public final t f20725a;

    /* renamed from: b, reason: collision with root package name */
    public final boolean f20726b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f20727c;

    public u(t tVar, boolean z10, boolean z11) {
        this.f20725a = tVar;
        this.f20726b = z10;
        this.f20727c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (Intrinsics.a(this.f20725a, uVar.f20725a) && this.f20726b == uVar.f20726b && this.f20727c == uVar.f20727c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        t tVar = this.f20725a;
        if (tVar == null) {
            hashCode = 0;
        } else {
            hashCode = tVar.hashCode();
        }
        return Boolean.hashCode(this.f20727c) + a0.f.d(this.f20726b, hashCode * 31, 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PayRemoteConfigEntity(payPromotionState=");
        sb2.append(this.f20725a);
        sb2.append(", payMaintenanceState=");
        sb2.append(this.f20726b);
        sb2.append(", dPayEnabled=");
        return a0.f.l(sb2, this.f20727c, ')');
    }
}
