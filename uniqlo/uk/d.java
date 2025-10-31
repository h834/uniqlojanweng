package uk;

import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InventoryStoresBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<String, c> f32671a;

    public d(@NotNull LinkedHashMap storesStockItems) {
        Intrinsics.checkNotNullParameter(storesStockItems, "storesStockItems");
        this.f32671a = storesStockItems;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof d) && Intrinsics.a(this.f32671a, ((d) obj).f32671a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f32671a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "InventoryStoresBusinessModel(storesStockItems=" + this.f32671a + ")";
    }
}
