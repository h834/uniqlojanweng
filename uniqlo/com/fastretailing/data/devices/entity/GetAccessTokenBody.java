package com.fastretailing.data.devices.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GetAccessTokenBody.kt */
@Metadata
/* loaded from: classes.dex */
public final class GetAccessTokenBody {

    @b("deviceHash")
    @NotNull
    private final String deviceHash;

    @b("loginHash")
    @NotNull
    private final String loginHash;

    public GetAccessTokenBody(@NotNull String deviceHash, @NotNull String loginHash) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        Intrinsics.checkNotNullParameter(loginHash, "loginHash");
        this.deviceHash = deviceHash;
        this.loginHash = loginHash;
    }

    public static /* synthetic */ GetAccessTokenBody copy$default(GetAccessTokenBody getAccessTokenBody, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = getAccessTokenBody.deviceHash;
        }
        if ((i10 & 2) != 0) {
            str2 = getAccessTokenBody.loginHash;
        }
        return getAccessTokenBody.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.deviceHash;
    }

    @NotNull
    public final String component2() {
        return this.loginHash;
    }

    @NotNull
    public final GetAccessTokenBody copy(@NotNull String deviceHash, @NotNull String loginHash) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        Intrinsics.checkNotNullParameter(loginHash, "loginHash");
        return new GetAccessTokenBody(deviceHash, loginHash);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GetAccessTokenBody)) {
            return false;
        }
        GetAccessTokenBody getAccessTokenBody = (GetAccessTokenBody) obj;
        if (Intrinsics.a(this.deviceHash, getAccessTokenBody.deviceHash) && Intrinsics.a(this.loginHash, getAccessTokenBody.loginHash)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getDeviceHash() {
        return this.deviceHash;
    }

    @NotNull
    public final String getLoginHash() {
        return this.loginHash;
    }

    public int hashCode() {
        return this.loginHash.hashCode() + (this.deviceHash.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("GetAccessTokenBody(deviceHash=");
        sb2.append(this.deviceHash);
        sb2.append(", loginHash=");
        return androidx.activity.b.h(sb2, this.loginHash, ')');
    }
}
