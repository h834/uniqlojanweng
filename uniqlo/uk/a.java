package uk;

import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: InventoryL2sBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final Map<String, b> f32663a;

    public a(@NotNull Map<String, b> inventoryItems) {
        Intrinsics.checkNotNullParameter(inventoryItems, "inventoryItems");
        this.f32663a = inventoryItems;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof a) && Intrinsics.a(this.f32663a, ((a) obj).f32663a)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return this.f32663a.hashCode();
    }

    @NotNull
    public final String toString() {
        return "InventoryL2sBusinessModel(inventoryItems=" + this.f32663a + ")";
    }
}
