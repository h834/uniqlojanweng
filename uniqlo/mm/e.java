package mm;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: L2StoreBasketResultBusinessModel.kt */
/* loaded from: classes2.dex */
public final class e {

    /* renamed from: a, reason: collision with root package name */
    public final String f23335a;

    /* renamed from: b, reason: collision with root package name */
    public final String f23336b;

    /* renamed from: c, reason: collision with root package name */
    public final c f23337c;

    /* renamed from: d, reason: collision with root package name */
    public final String f23338d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f23339e;

    /* renamed from: f, reason: collision with root package name */
    public final h f23340f;

    public e(String str, String str2, c cVar, String str3, @NotNull String purchasePriorityStock, h hVar) {
        Intrinsics.checkNotNullParameter(purchasePriorityStock, "purchasePriorityStock");
        this.f23335a = str;
        this.f23336b = str2;
        this.f23337c = cVar;
        this.f23338d = str3;
        this.f23339e = purchasePriorityStock;
        this.f23340f = hVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof e)) {
            return false;
        }
        e eVar = (e) obj;
        if (Intrinsics.a(this.f23335a, eVar.f23335a) && Intrinsics.a(this.f23336b, eVar.f23336b) && Intrinsics.a(this.f23337c, eVar.f23337c) && Intrinsics.a(this.f23338d, eVar.f23338d) && Intrinsics.a(this.f23339e, eVar.f23339e) && Intrinsics.a(this.f23340f, eVar.f23340f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i10 = 0;
        String str = this.f23335a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f23336b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        c cVar = this.f23337c;
        if (cVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = cVar.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.f23338d;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int d5 = a0.a.d(this.f23339e, (i13 + hashCode4) * 31, 31);
        h hVar = this.f23340f;
        if (hVar != null) {
            i10 = hVar.hashCode();
        }
        return d5 + i10;
    }

    @NotNull
    public final String toString() {
        return "L2StoreBasketResultBusinessModel(id=" + this.f23335a + ", etag=" + this.f23336b + ", orderSummary=" + this.f23337c + ", taxPolicy=" + this.f23338d + ", purchasePriorityStock=" + this.f23339e + ", pickUpStore=" + this.f23340f + ")";
    }
}
