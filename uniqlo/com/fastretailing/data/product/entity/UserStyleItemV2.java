package com.fastretailing.data.product.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserStyleItemV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class UserStyleItemV2 {

    @b("imageUrl")
    @NotNull
    private final String imageUrl;

    @b("styleId")
    @NotNull
    private final String styleId;

    @b("userInfo")
    @NotNull
    private final UserInfoV2 userInfo;

    public UserStyleItemV2(@NotNull String styleId, @NotNull String imageUrl, @NotNull UserInfoV2 userInfo) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.styleId = styleId;
        this.imageUrl = imageUrl;
        this.userInfo = userInfo;
    }

    public static /* synthetic */ UserStyleItemV2 copy$default(UserStyleItemV2 userStyleItemV2, String str, String str2, UserInfoV2 userInfoV2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userStyleItemV2.styleId;
        }
        if ((i10 & 2) != 0) {
            str2 = userStyleItemV2.imageUrl;
        }
        if ((i10 & 4) != 0) {
            userInfoV2 = userStyleItemV2.userInfo;
        }
        return userStyleItemV2.copy(str, str2, userInfoV2);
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
    public final UserInfoV2 component3() {
        return this.userInfo;
    }

    @NotNull
    public final UserStyleItemV2 copy(@NotNull String styleId, @NotNull String imageUrl, @NotNull UserInfoV2 userInfo) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        return new UserStyleItemV2(styleId, imageUrl, userInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserStyleItemV2)) {
            return false;
        }
        UserStyleItemV2 userStyleItemV2 = (UserStyleItemV2) obj;
        if (Intrinsics.a(this.styleId, userStyleItemV2.styleId) && Intrinsics.a(this.imageUrl, userStyleItemV2.imageUrl) && Intrinsics.a(this.userInfo, userStyleItemV2.userInfo)) {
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

    @NotNull
    public final UserInfoV2 getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        return this.userInfo.hashCode() + a.d(this.imageUrl, this.styleId.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        return "UserStyleItemV2(styleId=" + this.styleId + ", imageUrl=" + this.imageUrl + ", userInfo=" + this.userInfo + ')';
    }
}
