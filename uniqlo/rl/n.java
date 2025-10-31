package rl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedOrderStatusData.kt */
/* loaded from: classes2.dex */
public final class n {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f29966a;

    /* renamed from: b, reason: collision with root package name */
    public final o f29967b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f29968c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f29969d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f29970e;

    public n(@NotNull String type, o oVar, Boolean bool, Boolean bool2, Long l10) {
        Intrinsics.checkNotNullParameter(type, "type");
        this.f29966a = type;
        this.f29967b = oVar;
        this.f29968c = bool;
        this.f29969d = bool2;
        this.f29970e = l10;
    }

    public final boolean equals(Object obj) {
        boolean z10;
        boolean equals;
        if (obj == null || !(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (Intrinsics.a(this.f29966a, nVar.f29966a) && Intrinsics.a(this.f29968c, nVar.f29968c) && Intrinsics.a(this.f29969d, nVar.f29969d) && Intrinsics.a(this.f29970e, nVar.f29970e)) {
            z10 = true;
        } else {
            z10 = false;
        }
        o oVar = nVar.f29967b;
        o oVar2 = this.f29967b;
        if (oVar2 == null) {
            if (oVar == null) {
                equals = true;
            }
            equals = false;
        } else {
            if (oVar != null) {
                equals = oVar2.equals(oVar);
            }
            equals = false;
        }
        if (!z10 || !equals) {
            return false;
        }
        return true;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = this.f29966a.hashCode() * 31;
        int i10 = 0;
        o oVar = this.f29967b;
        if (oVar == null) {
            hashCode = 0;
        } else {
            hashCode = oVar.hashCode();
        }
        int i11 = (hashCode4 + hashCode) * 31;
        Boolean bool = this.f29968c;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool2 = this.f29969d;
        if (bool2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Long l10 = this.f29970e;
        if (l10 != null) {
            i10 = l10.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        return "OrderStatusPaymentData(type=" + this.f29966a + ", authorizationPrice=" + this.f29967b + ", paidFlag=" + this.f29968c + ", receiptFlag=" + this.f29969d + ", expiryDatetime=" + this.f29970e + ")";
    }
}
