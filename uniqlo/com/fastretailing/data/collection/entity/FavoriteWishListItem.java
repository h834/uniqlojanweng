package com.fastretailing.data.collection.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteWishList.kt */
@Metadata
/* loaded from: classes.dex */
public final class FavoriteWishListItem {

    @b("display")
    private final boolean display;

    @b("isAlterable")
    private final boolean isAlterable;

    @b("isRepresentative")
    private final boolean isRepresentative;

    @b("l2Id")
    @NotNull
    private final String l2Id;

    public FavoriteWishListItem(@NotNull String l2Id, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        this.l2Id = l2Id;
        this.isRepresentative = z10;
        this.isAlterable = z11;
        this.display = z12;
    }

    public static /* synthetic */ FavoriteWishListItem copy$default(FavoriteWishListItem favoriteWishListItem, String str, boolean z10, boolean z11, boolean z12, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = favoriteWishListItem.l2Id;
        }
        if ((i10 & 2) != 0) {
            z10 = favoriteWishListItem.isRepresentative;
        }
        if ((i10 & 4) != 0) {
            z11 = favoriteWishListItem.isAlterable;
        }
        if ((i10 & 8) != 0) {
            z12 = favoriteWishListItem.display;
        }
        return favoriteWishListItem.copy(str, z10, z11, z12);
    }

    @NotNull
    public final String component1() {
        return this.l2Id;
    }

    public final boolean component2() {
        return this.isRepresentative;
    }

    public final boolean component3() {
        return this.isAlterable;
    }

    public final boolean component4() {
        return this.display;
    }

    @NotNull
    public final FavoriteWishListItem copy(@NotNull String l2Id, boolean z10, boolean z11, boolean z12) {
        Intrinsics.checkNotNullParameter(l2Id, "l2Id");
        return new FavoriteWishListItem(l2Id, z10, z11, z12);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FavoriteWishListItem)) {
            return false;
        }
        FavoriteWishListItem favoriteWishListItem = (FavoriteWishListItem) obj;
        if (Intrinsics.a(this.l2Id, favoriteWishListItem.l2Id) && this.isRepresentative == favoriteWishListItem.isRepresentative && this.isAlterable == favoriteWishListItem.isAlterable && this.display == favoriteWishListItem.display) {
            return true;
        }
        return false;
    }

    public final boolean getDisplay() {
        return this.display;
    }

    @NotNull
    public final String getL2Id() {
        return this.l2Id;
    }

    public int hashCode() {
        return Boolean.hashCode(this.display) + f.d(this.isAlterable, f.d(this.isRepresentative, this.l2Id.hashCode() * 31, 31), 31);
    }

    public final boolean isAlterable() {
        return this.isAlterable;
    }

    public final boolean isRepresentative() {
        return this.isRepresentative;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("FavoriteWishListItem(l2Id=");
        sb2.append(this.l2Id);
        sb2.append(", isRepresentative=");
        sb2.append(this.isRepresentative);
        sb2.append(", isAlterable=");
        sb2.append(this.isAlterable);
        sb2.append(", display=");
        return f.l(sb2, this.display, ')');
    }
}
