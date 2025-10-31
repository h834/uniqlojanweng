package uk;

import a0.f;
import gk.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InventoryStoreItem.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final boolean f32668a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final x f32669b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f32670c;

    public c(boolean z10, @NotNull x stockStatus, boolean z11) {
        Intrinsics.checkNotNullParameter(stockStatus, "stockStatus");
        this.f32668a = z10;
        this.f32669b = stockStatus;
        this.f32670c = z11;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (this.f32668a == cVar.f32668a && this.f32669b == cVar.f32669b && this.f32670c == cVar.f32670c) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return Boolean.hashCode(this.f32670c) + ((this.f32669b.hashCode() + (Boolean.hashCode(this.f32668a) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("InventoryStoreItem(storeInvPurchaseAvailable=");
        sb2.append(this.f32668a);
        sb2.append(", stockStatus=");
        sb2.append(this.f32669b);
        sb2.append(", disableSizeChip=");
        return f.m(sb2, this.f32670c, ")");
    }
}
