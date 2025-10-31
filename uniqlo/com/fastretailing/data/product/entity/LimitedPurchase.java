package com.fastretailing.data.product.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: ProductSku.kt */
@Metadata
/* loaded from: classes.dex */
public final class LimitedPurchase {

    @b("description")
    @NotNull
    private final String description;

    @NotNull
    private final List<String> descriptionArgs;
    private final LimitedPurchaseDescriptionKind descriptionKind;

    @b("quantity")
    private final int quantity;

    public LimitedPurchase(int i10, @NotNull String description, LimitedPurchaseDescriptionKind limitedPurchaseDescriptionKind, @NotNull List<String> descriptionArgs) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(descriptionArgs, "descriptionArgs");
        this.quantity = i10;
        this.description = description;
        this.descriptionKind = limitedPurchaseDescriptionKind;
        this.descriptionArgs = descriptionArgs;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ LimitedPurchase copy$default(LimitedPurchase limitedPurchase, int i10, String str, LimitedPurchaseDescriptionKind limitedPurchaseDescriptionKind, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            i10 = limitedPurchase.quantity;
        }
        if ((i11 & 2) != 0) {
            str = limitedPurchase.description;
        }
        if ((i11 & 4) != 0) {
            limitedPurchaseDescriptionKind = limitedPurchase.descriptionKind;
        }
        if ((i11 & 8) != 0) {
            list = limitedPurchase.descriptionArgs;
        }
        return limitedPurchase.copy(i10, str, limitedPurchaseDescriptionKind, list);
    }

    public final int component1() {
        return this.quantity;
    }

    @NotNull
    public final String component2() {
        return this.description;
    }

    public final LimitedPurchaseDescriptionKind component3() {
        return this.descriptionKind;
    }

    @NotNull
    public final List<String> component4() {
        return this.descriptionArgs;
    }

    @NotNull
    public final LimitedPurchase copy(int i10, @NotNull String description, LimitedPurchaseDescriptionKind limitedPurchaseDescriptionKind, @NotNull List<String> descriptionArgs) {
        Intrinsics.checkNotNullParameter(description, "description");
        Intrinsics.checkNotNullParameter(descriptionArgs, "descriptionArgs");
        return new LimitedPurchase(i10, description, limitedPurchaseDescriptionKind, descriptionArgs);
    }

    public boolean equals(Object obj) {
        Class<?> cls;
        if (this == obj) {
            return true;
        }
        if (obj != null) {
            cls = obj.getClass();
        } else {
            cls = null;
        }
        if (!Intrinsics.a(LimitedPurchase.class, cls)) {
            return false;
        }
        Intrinsics.d(obj, "null cannot be cast to non-null type com.fastretailing.data.product.entity.LimitedPurchase");
        LimitedPurchase limitedPurchase = (LimitedPurchase) obj;
        if (this.quantity == limitedPurchase.quantity && Intrinsics.a(this.description, limitedPurchase.description)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getDescription() {
        return this.description;
    }

    @NotNull
    public final List<String> getDescriptionArgs() {
        return this.descriptionArgs;
    }

    public final LimitedPurchaseDescriptionKind getDescriptionKind() {
        return this.descriptionKind;
    }

    public final int getQuantity() {
        return this.quantity;
    }

    public int hashCode() {
        return this.description.hashCode() + (this.quantity * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LimitedPurchase(quantity=");
        sb2.append(this.quantity);
        sb2.append(", description=");
        sb2.append(this.description);
        sb2.append(", descriptionKind=");
        sb2.append(this.descriptionKind);
        sb2.append(", descriptionArgs=");
        return x.j(sb2, this.descriptionArgs, ')');
    }

    public LimitedPurchase(int i10, String str, LimitedPurchaseDescriptionKind limitedPurchaseDescriptionKind, List list, int i11, DefaultConstructorMarker defaultConstructorMarker) {
        this(i10, str, (i11 & 4) != 0 ? null : limitedPurchaseDescriptionKind, (i11 & 8) != 0 ? b0.f39229a : list);
    }
}
