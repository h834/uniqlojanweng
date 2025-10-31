package com.fastretailing.data.favorites.entity;

import java.util.Map;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: FavoriteAllResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class FavoriteAllResult {

    @b("favorites")
    @NotNull
    private final Map<String, Object> favorites;

    public FavoriteAllResult(@NotNull Map<String, ? extends Object> favorites) {
        Intrinsics.checkNotNullParameter(favorites, "favorites");
        this.favorites = favorites;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ FavoriteAllResult copy$default(FavoriteAllResult favoriteAllResult, Map map, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            map = favoriteAllResult.favorites;
        }
        return favoriteAllResult.copy(map);
    }

    @NotNull
    public final Map<String, Object> component1() {
        return this.favorites;
    }

    @NotNull
    public final FavoriteAllResult copy(@NotNull Map<String, ? extends Object> favorites) {
        Intrinsics.checkNotNullParameter(favorites, "favorites");
        return new FavoriteAllResult(favorites);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof FavoriteAllResult) && Intrinsics.a(this.favorites, ((FavoriteAllResult) obj).favorites)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final Map<String, Object> getFavorites() {
        return this.favorites;
    }

    public int hashCode() {
        return this.favorites.hashCode();
    }

    @NotNull
    public String toString() {
        return "FavoriteAllResult(favorites=" + this.favorites + ')';
    }
}
