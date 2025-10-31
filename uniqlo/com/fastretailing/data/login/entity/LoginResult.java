package com.fastretailing.data.login.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: LoginResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class LoginResult {

    @b("basketId")
    @NotNull
    private final String basketId;

    @b("memberId")
    @NotNull
    private final String memberId;

    public LoginResult(@NotNull String memberId, @NotNull String basketId) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        this.memberId = memberId;
        this.basketId = basketId;
    }

    public static /* synthetic */ LoginResult copy$default(LoginResult loginResult, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = loginResult.memberId;
        }
        if ((i10 & 2) != 0) {
            str2 = loginResult.basketId;
        }
        return loginResult.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.memberId;
    }

    @NotNull
    public final String component2() {
        return this.basketId;
    }

    @NotNull
    public final LoginResult copy(@NotNull String memberId, @NotNull String basketId) {
        Intrinsics.checkNotNullParameter(memberId, "memberId");
        Intrinsics.checkNotNullParameter(basketId, "basketId");
        return new LoginResult(memberId, basketId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof LoginResult)) {
            return false;
        }
        LoginResult loginResult = (LoginResult) obj;
        if (Intrinsics.a(this.memberId, loginResult.memberId) && Intrinsics.a(this.basketId, loginResult.basketId)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getBasketId() {
        return this.basketId;
    }

    @NotNull
    public final String getMemberId() {
        return this.memberId;
    }

    public int hashCode() {
        return this.basketId.hashCode() + (this.memberId.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("LoginResult(memberId=");
        sb2.append(this.memberId);
        sb2.append(", basketId=");
        return androidx.activity.b.h(sb2, this.basketId, ')');
    }
}
