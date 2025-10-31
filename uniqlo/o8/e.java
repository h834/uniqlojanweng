package o8;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusCache.kt */
/* loaded from: classes.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f25657a;

    /* renamed from: b, reason: collision with root package name */
    public final f f25658b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f25659c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f25660d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f25661e;

    public e(@NotNull String type, f fVar, Boolean bool, Boolean bool2, Long l10) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f25657a = type;
        this.f25658b = fVar;
        this.f25659c = bool;
        this.f25660d = bool2;
        this.f25661e = l10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Intrinsics.a(this.f25657a, eVar.f25657a) && Intrinsics.a(this.f25658b, eVar.f25658b) && Intrinsics.a(this.f25659c, eVar.f25659c) && Intrinsics.a(this.f25660d, eVar.f25660d) && Intrinsics.a(this.f25661e, eVar.f25661e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = this.f25657a.hashCode() * 31;
        int i10 = 0;
        f fVar = this.f25658b;
        if (fVar == null) {
            hashCode = 0;
        } else {
            hashCode = fVar.hashCode();
        }
        int i11 = (hashCode4 + hashCode) * 31;
        Boolean bool = this.f25659c;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool2 = this.f25660d;
        if (bool2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Long l10 = this.f25661e;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        return "OrderStatusPaymentCache(type=" + this.f25657a + ", authorizationPrice=" + this.f25658b + ", paidFlag=" + this.f25659c + ", receiptFlag=" + this.f25660d + ", expiryDatetime=" + this.f25661e + ')';
    }
}
