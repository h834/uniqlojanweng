package com.fastretailing.data.product.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserStyleItemV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class UserStyleItemV1 {

    @b("imageUrl")
    @NotNull
    private final String imageUrl;

    @b("styleId")
    @NotNull
    private final String styleId;

    @b("userInfo")
    @NotNull
    private final UserInfoV1 userInfo;

    public UserStyleItemV1(@NotNull String styleId, @NotNull String imageUrl, @NotNull UserInfoV1 userInfo) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        this.styleId = styleId;
        this.imageUrl = imageUrl;
        this.userInfo = userInfo;
    }

    public static /* synthetic */ UserStyleItemV1 copy$default(UserStyleItemV1 userStyleItemV1, String str, String str2, UserInfoV1 userInfoV1, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userStyleItemV1.styleId;
        }
        if ((i10 & 2) != 0) {
            str2 = userStyleItemV1.imageUrl;
        }
        if ((i10 & 4) != 0) {
            userInfoV1 = userStyleItemV1.userInfo;
        }
        return userStyleItemV1.copy(str, str2, userInfoV1);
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
    public final UserInfoV1 component3() {
        return this.userInfo;
    }

    @NotNull
    public final UserStyleItemV1 copy(@NotNull String styleId, @NotNull String imageUrl, @NotNull UserInfoV1 userInfo) {
        Intrinsics.checkNotNullParameter(styleId, "styleId");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(userInfo, "userInfo");
        return new UserStyleItemV1(styleId, imageUrl, userInfo);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserStyleItemV1)) {
            return false;
        }
        UserStyleItemV1 userStyleItemV1 = (UserStyleItemV1) obj;
        if (Intrinsics.a(this.styleId, userStyleItemV1.styleId) && Intrinsics.a(this.imageUrl, userStyleItemV1.imageUrl) && Intrinsics.a(this.userInfo, userStyleItemV1.userInfo)) {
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
    public final UserInfoV1 getUserInfo() {
        return this.userInfo;
    }

    public int hashCode() {
        return this.userInfo.hashCode() + a.d(this.imageUrl, this.styleId.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        return "UserStyleItemV1(styleId=" + this.styleId + ", imageUrl=" + this.imageUrl + ", userInfo=" + this.userInfo + ')';
    }
}
