package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeStylingListResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class HomeStylingItem {

    @b(alternate = {"styleId"}, value = "outfitId")
    @NotNull
    private final String styleId;

    @b(alternate = {"imageUrl"}, value = "styleImageUrl")
    @NotNull
    private final String styleImageUrl;

    public HomeStylingItem(@NotNull String styleId, @NotNull String styleImageUrl) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(styleImageUrl, "styleImageUrl");
        this.styleId = styleId;
        this.styleImageUrl = styleImageUrl;
    }

    public static /* synthetic */ HomeStylingItem copy$default(HomeStylingItem homeStylingItem, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = homeStylingItem.styleId;
        }
        if ((i10 & 2) != 0) {
            str2 = homeStylingItem.styleImageUrl;
        }
        return homeStylingItem.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.styleId;
    }

    @NotNull
    public final String component2() {
        return this.styleImageUrl;
    }

    @NotNull
    public final HomeStylingItem copy(@NotNull String styleId, @NotNull String styleImageUrl) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(styleImageUrl, "styleImageUrl");
        return new HomeStylingItem(styleId, styleImageUrl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof HomeStylingItem)) {
            return false;
        }
        HomeStylingItem homeStylingItem = (HomeStylingItem) obj;
        if (Intrinsics.a(this.styleId, homeStylingItem.styleId) && Intrinsics.a(this.styleImageUrl, homeStylingItem.styleImageUrl)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getStyleId() {
        return this.styleId;
    }

    @NotNull
    public final String getStyleImageUrl() {
        return this.styleImageUrl;
    }

    public int hashCode() {
        return this.styleImageUrl.hashCode() + (this.styleId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("HomeStylingItem(styleId=");
        sb2.append(this.styleId);
        sb2.append(", styleImageUrl=");
        return androidx.activity.b.h(sb2, this.styleImageUrl, ')');
    }
}
