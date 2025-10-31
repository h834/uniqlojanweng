package com.fastretailing.data.login.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoginPost.kt */
@Metadata
/* loaded from: classes.dex */
public final class LoginPost {

    @b("authKey")
    @NotNull
    private final String authKey;

    @b("basketId")
    @NotNull
    private final String basketId;

    public LoginPost(@NotNull String authKey, @NotNull String basketId) {
        Intrinsics.checkNotNullParameter(authKey, "authKey");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        this.authKey = authKey;
        this.basketId = basketId;
    }

    public static /* synthetic */ LoginPost copy$default(LoginPost loginPost, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = loginPost.authKey;
        }
        if ((i10 & 2) != 0) {
            str2 = loginPost.basketId;
        }
        return loginPost.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.authKey;
    }

    @NotNull
    public final String component2() {
        return this.basketId;
    }

    @NotNull
    public final LoginPost copy(@NotNull String authKey, @NotNull String basketId) {
        Intrinsics.checkNotNullParameter(authKey, "authKey");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        return new LoginPost(authKey, basketId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginPost)) {
            return false;
        }
        LoginPost loginPost = (LoginPost) obj;
        if (Intrinsics.a(this.authKey, loginPost.authKey) && Intrinsics.a(this.basketId, loginPost.basketId)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getAuthKey() {
        return this.authKey;
    }

    @NotNull
    public final String getBasketId() {
        return this.basketId;
    }

    public int hashCode() {
        return this.basketId.hashCode() + (this.authKey.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LoginPost(authKey=");
        sb2.append(this.authKey);
        sb2.append(", basketId=");
        return androidx.activity.b.h(sb2, this.basketId, ')');
    }
}
