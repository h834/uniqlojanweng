package com.fastretailing.data.product.entity;

import a0.a;
import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UserInfo.kt */
@Metadata
/* loaded from: classes.dex */
public final class UserInfo {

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

    public UserInfo(@NotNull String str, @NotNull String str2, int i10, @NotNull String str3) {
        x.l(str, "image", str2, "name", str3, "size");
        this.image = str;
        this.name = str2;
        this.height = i10;
        this.size = str3;
    }

    public static /* synthetic */ UserInfo copy$default(UserInfo userInfo, String str, String str2, int i10, String str3, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = userInfo.image;
        }
        if ((i11 & 2) != 0) {
            str2 = userInfo.name;
        }
        if ((i11 & 4) != 0) {
            i10 = userInfo.height;
        }
        if ((i11 & 8) != 0) {
            str3 = userInfo.size;
        }
        return userInfo.copy(str, str2, i10, str3);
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
    public final UserInfo copy(@NotNull String image, @NotNull String name, int i10, @NotNull String size) {
        Intrinsics.checkNotNullParameter(image, "image");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(size, "size");
        return new UserInfo(image, name, i10, size);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UserInfo)) {
            return false;
        }
        UserInfo userInfo = (UserInfo) obj;
        if (Intrinsics.a(this.image, userInfo.image) && Intrinsics.a(this.name, userInfo.name) && this.height == userInfo.height && Intrinsics.a(this.size, userInfo.size)) {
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
        StringBuilder sb2 = new StringBuilder("UserInfo(image=");
        sb2.append(this.image);
        sb2.append(", name=");
        sb2.append(this.name);
        sb2.append(", height=");
        sb2.append(this.height);
        sb2.append(", size=");
        return androidx.activity.b.h(sb2, this.size, ')');
    }
}
