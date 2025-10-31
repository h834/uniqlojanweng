package com.fastretailing.data.devices.entity;

import a0.a;
import ag.x;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: UpdateLoginHashBody.kt */
@Metadata
/* loaded from: classes.dex */
public final class UpdateLoginHashBody {

    @b("deviceHash")
    @NotNull
    private final String deviceHash;

    @b("loginHash")
    @NotNull
    private final String loginHash;

    @b("oldLoginHash")
    @NotNull
    private final String oldLoginHash;

    public UpdateLoginHashBody(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        x.l(str, "deviceHash", str2, "loginHash", str3, "oldLoginHash");
        this.deviceHash = str;
        this.loginHash = str2;
        this.oldLoginHash = str3;
    }

    public static /* synthetic */ UpdateLoginHashBody copy$default(UpdateLoginHashBody updateLoginHashBody, String str, String str2, String str3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = updateLoginHashBody.deviceHash;
        }
        if ((i10 & 2) != 0) {
            str2 = updateLoginHashBody.loginHash;
        }
        if ((i10 & 4) != 0) {
            str3 = updateLoginHashBody.oldLoginHash;
        }
        return updateLoginHashBody.copy(str, str2, str3);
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
    public final String component3() {
        return this.oldLoginHash;
    }

    @NotNull
    public final UpdateLoginHashBody copy(@NotNull String deviceHash, @NotNull String loginHash, @NotNull String oldLoginHash) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        Intrinsics.checkNotNullParameter(loginHash, "loginHash");
        Intrinsics.checkNotNullParameter(oldLoginHash, "oldLoginHash");
        return new UpdateLoginHashBody(deviceHash, loginHash, oldLoginHash);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof UpdateLoginHashBody)) {
            return false;
        }
        UpdateLoginHashBody updateLoginHashBody = (UpdateLoginHashBody) obj;
        if (Intrinsics.a(this.deviceHash, updateLoginHashBody.deviceHash) && Intrinsics.a(this.loginHash, updateLoginHashBody.loginHash) && Intrinsics.a(this.oldLoginHash, updateLoginHashBody.oldLoginHash)) {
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

    @NotNull
    public final String getOldLoginHash() {
        return this.oldLoginHash;
    }

    public int hashCode() {
        return this.oldLoginHash.hashCode() + a.d(this.loginHash, this.deviceHash.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("UpdateLoginHashBody(deviceHash=");
        sb2.append(this.deviceHash);
        sb2.append(", loginHash=");
        sb2.append(this.loginHash);
        sb2.append(", oldLoginHash=");
        return androidx.activity.b.h(sb2, this.oldLoginHash, ')');
    }
}
