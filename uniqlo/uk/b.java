package uk;

import gk.r;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InventoryL2sItem.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    public final int f32664a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final r f32665b;

    /* renamed from: c, reason: collision with root package name */
    public final String f32666c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f32667d;

    public b(int i10, @NotNull r stockStatus, String str, boolean z10) {
        Intrinsics.checkNotNullParameter(stockStatus, "stockStatus");
        this.f32664a = i10;
        this.f32665b = stockStatus;
        this.f32666c = str;
        this.f32667d = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f32664a == bVar.f32664a && this.f32665b == bVar.f32665b && Intrinsics.a(this.f32666c, bVar.f32666c) && this.f32667d == bVar.f32667d) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (this.f32665b.hashCode() + (Integer.hashCode(this.f32664a) * 31)) * 31;
        String str = this.f32666c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return Boolean.hashCode(this.f32667d) + ((hashCode2 + hashCode) * 31);
    }

    @NotNull
    public final String toString() {
        return "InventoryL2sItem(stockQuantity=" + this.f32664a + ", stockStatus=" + this.f32665b + ", arrivalDescription=" + this.f32666c + ", backInStockAvailable=" + this.f32667d + ")";
    }
}
