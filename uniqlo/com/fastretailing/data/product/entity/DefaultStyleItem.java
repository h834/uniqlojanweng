package com.fastretailing.data.product.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DefaultStyleItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class DefaultStyleItem {

    @b("imageUrl")
    @NotNull
    private final String imageUrl;

    @b("styleId")
    @NotNull
    private final String styleId;

    public DefaultStyleItem(@NotNull String styleId, @NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        this.styleId = styleId;
        this.imageUrl = imageUrl;
    }

    public static /* synthetic */ DefaultStyleItem copy$default(DefaultStyleItem defaultStyleItem, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = defaultStyleItem.styleId;
        }
        if ((i10 & 2) != 0) {
            str2 = defaultStyleItem.imageUrl;
        }
        return defaultStyleItem.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.styleId;
    }

    @NotNull
    public final String component2() {
        return this.imageUrl;
    }

    @NotNull
    public final DefaultStyleItem copy(@NotNull String styleId, @NotNull String imageUrl) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        return new DefaultStyleItem(styleId, imageUrl);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof DefaultStyleItem)) {
            return false;
        }
        DefaultStyleItem defaultStyleItem = (DefaultStyleItem) obj;
        if (Intrinsics.a(this.styleId, defaultStyleItem.styleId) && Intrinsics.a(this.imageUrl, defaultStyleItem.imageUrl)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    @NotNull
    public final String getStyleId() {
        return this.styleId;
    }

    public int hashCode() {
        return this.imageUrl.hashCode() + (this.styleId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("DefaultStyleItem(styleId=");
        sb2.append(this.styleId);
        sb2.append(", imageUrl=");
        return androidx.activity.b.h(sb2, this.imageUrl, ')');
    }
}
