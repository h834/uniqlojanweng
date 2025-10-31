package com.fastretailing.data.product.entity;

import a0.a;
import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserInfoV1.kt */
@Metadata
/* loaded from: classes.dex */
public final class UserInfoV1 {

    @b("height")
    @NotNull
    private final String height;

    @b("image")
    @NotNull
    private final String image;

    @b("isFromInstagram")
    private final boolean isFromInstagram;

    @b("name")
    @NotNull
    private final String name;

    @b("size")
    @NotNull
    private final String size;

    @b("userType")
    @NotNull
    private final String userType;

    public UserInfoV1(@NotNull String image, @NotNull String name, @NotNull String height, boolean z10, @NotNull String userType, @NotNull String size) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(height, "height");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(size, "size");
        this.image = image;
        this.name = name;
        this.height = height;
        this.isFromInstagram = z10;
        this.userType = userType;
        this.size = size;
    }

    public static /* synthetic */ UserInfoV1 copy$default(UserInfoV1 userInfoV1, String str, String str2, String str3, boolean z10, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = userInfoV1.image;
        }
        if ((i10 & 2) != 0) {
            str2 = userInfoV1.name;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = userInfoV1.height;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            z10 = userInfoV1.isFromInstagram;
        }
        boolean z11 = z10;
        if ((i10 & 16) != 0) {
            str4 = userInfoV1.userType;
        }
        String str8 = str4;
        if ((i10 & 32) != 0) {
            str5 = userInfoV1.size;
        }
        return userInfoV1.copy(str, str6, str7, z11, str8, str5);
    }

    @NotNull
    public final String component1() {
        return this.image;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final String component3() {
        return this.height;
    }

    public final boolean component4() {
        return this.isFromInstagram;
    }

    @NotNull
    public final String component5() {
        return this.userType;
    }

    @NotNull
    public final String component6() {
        return this.size;
    }

    @NotNull
    public final UserInfoV1 copy(@NotNull String image, @NotNull String name, @NotNull String height, boolean z10, @NotNull String userType, @NotNull String size) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(height, "height");
        Intrinsics.checkNotNullParameter(userType, "userType");
        Intrinsics.checkNotNullParameter(size, "size");
        return new UserInfoV1(image, name, height, z10, userType, size);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserInfoV1)) {
            return false;
        }
        UserInfoV1 userInfoV1 = (UserInfoV1) obj;
        if (Intrinsics.a(this.image, userInfoV1.image) && Intrinsics.a(this.name, userInfoV1.name) && Intrinsics.a(this.height, userInfoV1.height) && this.isFromInstagram == userInfoV1.isFromInstagram && Intrinsics.a(this.userType, userInfoV1.userType) && Intrinsics.a(this.size, userInfoV1.size)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getHeight() {
        return this.height;
    }

    @NotNull
    public final String getImage() {
        return this.image;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final String getSize() {
        return this.size;
    }

    @NotNull
    public final String getUserType() {
        return this.userType;
    }

    public int hashCode() {
        return this.size.hashCode() + a.d(this.userType, f.d(this.isFromInstagram, a.d(this.height, a.d(this.name, this.image.hashCode() * 31, 31), 31), 31), 31);
    }

    public final boolean isFromInstagram() {
        return this.isFromInstagram;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("UserInfoV1(image=");
        sb2.append(this.image);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", height=");
        sb2.append(this.height);
        sb2.append(", isFromInstagram=");
        sb2.append(this.isFromInstagram);
        sb2.append(", userType=");
        sb2.append(this.userType);
        sb2.append(", size=");
        return androidx.activity.b.h(sb2, this.size, ')');
    }
}
