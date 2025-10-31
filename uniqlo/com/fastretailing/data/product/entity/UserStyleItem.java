package com.fastretailing.data.product.entity;

import a0.a;
import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserStyleItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class UserStyleItem {

    @b("imageUrl")
    @NotNull
    private final String imageUrl;

    @b("modelHeight")
    private final int modelHeight;

    @b("styleId")
    @NotNull
    private final String styleId;

    @b("userInfo")
    @NotNull
    private final UserInfo userInfo;

    public UserStyleItem(@NotNull String styleId, @NotNull String imageUrl, int i10, @NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.styleId = styleId;
        this.imageUrl = imageUrl;
        this.modelHeight = i10;
        this.userInfo = userInfo;
    }

    public static /* synthetic */ UserStyleItem copy$default(UserStyleItem userStyleItem, String str, String str2, int i10, UserInfo userInfo, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = userStyleItem.styleId;
        }
        if ((i11 & 2) != 0) {
            str2 = userStyleItem.imageUrl;
        }
        if ((i11 & 4) != 0) {
            i10 = userStyleItem.modelHeight;
        }
        if ((i11 & 8) != 0) {
            userInfo = userStyleItem.userInfo;
        }
        return userStyleItem.copy(str, str2, i10, userInfo);
    }

    @NotNull
    public final String component1() {
        return this.styleId;
    }

    @NotNull
    public final String component2() {
        return this.imageUrl;
    }

    public final int component3() {
        return this.modelHeight;
    }

    @NotNull
    public final UserInfo component4() {
        return this.userInfo;
    }

    @NotNull
    public final UserStyleItem copy(@NotNull String styleId, @NotNull String imageUrl, int i10, @NotNull UserInfo userInfo) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        return new UserStyleItem(styleId, imageUrl, i10, userInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserStyleItem)) {
            return false;
        }
        UserStyleItem userStyleItem = (UserStyleItem) obj;
        if (Intrinsics.a(this.styleId, userStyleItem.styleId) && Intrinsics.a(this.imageUrl, userStyleItem.imageUrl) && this.modelHeight == userStyleItem.modelHeight && Intrinsics.a(this.userInfo, userStyleItem.userInfo)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getImageUrl() {
        return this.imageUrl;
    }

    public final int getModelHeight() {
        return this.modelHeight;
    }

    @NotNull
    public final String getStyleId() {
        return this.styleId;
    }

    @NotNull
    public final UserInfo getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        return this.userInfo.hashCode() + x.c(this.modelHeight, a.d(this.imageUrl, this.styleId.hashCode() * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        return "UserStyleItem(styleId=" + this.styleId + ", imageUrl=" + this.imageUrl + ", modelHeight=" + this.modelHeight + ", userInfo=" + this.userInfo + ')';
    }
}
