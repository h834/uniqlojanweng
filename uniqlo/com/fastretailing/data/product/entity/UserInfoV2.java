package com.fastretailing.data.product.entity;

import a0.a;
import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserInfoV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class UserInfoV2 {

    @b("height")
    private final int height;

    @b("image")
    @NotNull
    private final String image;

    @b("name")
    @NotNull
    private final String name;

    @b("size")
    @NotNull
    private final String size;

    public UserInfoV2(@NotNull String str, @NotNull String str2, int i10, @NotNull String str3) {
        x.l(str, "image", str2, "name", str3, "size");
        this.image = str;
        this.name = str2;
        this.height = i10;
        this.size = str3;
    }

    public static /* synthetic */ UserInfoV2 copy$default(UserInfoV2 userInfoV2, String str, String str2, int i10, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = userInfoV2.image;
        }
        if ((i11 & 2) != 0) {
            str2 = userInfoV2.name;
        }
        if ((i11 & 4) != 0) {
            i10 = userInfoV2.height;
        }
        if ((i11 & 8) != 0) {
            str3 = userInfoV2.size;
        }
        return userInfoV2.copy(str, str2, i10, str3);
    }

    @NotNull
    public final String component1() {
        return this.image;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.height;
    }

    @NotNull
    public final String component4() {
        return this.size;
    }

    @NotNull
    public final UserInfoV2 copy(@NotNull String image, @NotNull String name, int i10, @NotNull String size) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(size, "size");
        return new UserInfoV2(image, name, i10, size);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserInfoV2)) {
            return false;
        }
        UserInfoV2 userInfoV2 = (UserInfoV2) obj;
        if (Intrinsics.a(this.image, userInfoV2.image) && Intrinsics.a(this.name, userInfoV2.name) && this.height == userInfoV2.height && Intrinsics.a(this.size, userInfoV2.size)) {
            return true;
        }
        return false;
    }

    public final int getHeight() {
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

    public int hashCode() {
        return this.size.hashCode() + x.c(this.height, a.d(this.name, this.image.hashCode() * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("UserInfoV2(image=");
        sb2.append(this.image);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", height=");
        sb2.append(this.height);
        sb2.append(", size=");
        return androidx.activity.b.h(sb2, this.size, ')');
    }
}
