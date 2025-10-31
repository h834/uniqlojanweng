package com.fastretailing.data.collection.entity;

import a2.p;
import com.fastretailing.data.product.entity.FavoriteItem;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import w7.z;

/* compiled from: FavoritesResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class FavoritesResult {

    @b("items")
    @NotNull
    private final List<FavoriteItem> items;

    @b("pagination")
    @NotNull
    private final z pagination;

    @b("wishlist")
    @NotNull
    private final List<FavoriteWishListItem> wishlist;

    public FavoritesResult(@NotNull List<FavoriteItem> items, @NotNull List<FavoriteWishListItem> wishlist, @NotNull z pagination) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(wishlist, "wishlist");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        this.items = items;
        this.wishlist = wishlist;
        this.pagination = pagination;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FavoritesResult copy$default(FavoritesResult favoritesResult, List list, List list2, z zVar, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = favoritesResult.items;
        }
        if ((i10 & 2) != 0) {
            list2 = favoritesResult.wishlist;
        }
        if ((i10 & 4) != 0) {
            zVar = favoritesResult.pagination;
        }
        return favoritesResult.copy(list, list2, zVar);
    }

    @NotNull
    public final List<FavoriteItem> component1() {
        return this.items;
    }

    @NotNull
    public final List<FavoriteWishListItem> component2() {
        return this.wishlist;
    }

    @NotNull
    public final z component3() {
        return this.pagination;
    }

    @NotNull
    public final FavoritesResult copy(@NotNull List<FavoriteItem> items, @NotNull List<FavoriteWishListItem> wishlist, @NotNull z pagination) {
        Intrinsics.checkNotNullParameter(items, "items");
        Intrinsics.checkNotNullParameter(wishlist, "wishlist");
        Intrinsics.checkNotNullParameter(pagination, "pagination");
        return new FavoritesResult(items, wishlist, pagination);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof FavoritesResult)) {
            return false;
        }
        FavoritesResult favoritesResult = (FavoritesResult) obj;
        if (Intrinsics.a(this.items, favoritesResult.items) && Intrinsics.a(this.wishlist, favoritesResult.wishlist) && Intrinsics.a(this.pagination, favoritesResult.pagination)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<FavoriteItem> getItems() {
        return this.items;
    }

    @NotNull
    public final z getPagination() {
        return this.pagination;
    }

    @NotNull
    public final List<FavoriteWishListItem> getWishlist() {
        return this.wishlist;
    }

    public int hashCode() {
        return this.pagination.hashCode() + p.c(this.wishlist, this.items.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        return "FavoritesResult(items=" + this.items + ", wishlist=" + this.wishlist + ", pagination=" + this.pagination + ')';
    }
}
