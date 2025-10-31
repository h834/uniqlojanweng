package mm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketResultBusinessModel.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final int f23328a;

    /* renamed from: b, reason: collision with root package name */
    public final d f23329b;

    /* renamed from: c, reason: collision with root package name */
    public final d f23330c;

    /* renamed from: d, reason: collision with root package name */
    public final d f23331d;

    /* renamed from: e, reason: collision with root package name */
    public final d f23332e;

    public c(int i10, d dVar, d dVar2, d dVar3, d dVar4) {
        this.f23328a = i10;
        this.f23329b = dVar;
        this.f23330c = dVar2;
        this.f23331d = dVar3;
        this.f23332e = dVar4;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f23328a == cVar.f23328a && Intrinsics.a(this.f23329b, cVar.f23329b) && Intrinsics.a(this.f23330c, cVar.f23330c) && Intrinsics.a(this.f23331d, cVar.f23331d) && Intrinsics.a(this.f23332e, cVar.f23332e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = Integer.hashCode(this.f23328a) * 31;
        int i10 = 0;
        d dVar = this.f23329b;
        if (dVar == null) {
            hashCode = 0;
        } else {
            hashCode = dVar.hashCode();
        }
        int i11 = (hashCode4 + hashCode) * 31;
        d dVar2 = this.f23330c;
        if (dVar2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = dVar2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        d dVar3 = this.f23331d;
        if (dVar3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = dVar3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        d dVar4 = this.f23332e;
        if (dVar4 != null) {
            i10 = dVar4.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        return "L2StoreBasketOrderSummary(productsCount=" + this.f23328a + ", itemsSubtotal=" + this.f23329b + ", subtotal=" + this.f23330c + ", tax=" + this.f23331d + ", total=" + this.f23332e + ")";
    }
}
