package com.fastretailing.data.optout.account.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DeleteAccountBody.kt */
@Metadata
/* loaded from: classes.dex */
public final class DeleteAccountBody {

    @b("deviceHash")
    @NotNull
    private final String deviceHash;

    public DeleteAccountBody(@NotNull String deviceHash) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        this.deviceHash = deviceHash;
    }

    public static /* synthetic */ DeleteAccountBody copy$default(DeleteAccountBody deleteAccountBody, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = deleteAccountBody.deviceHash;
        }
        return deleteAccountBody.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.deviceHash;
    }

    @NotNull
    public final DeleteAccountBody copy(@NotNull String deviceHash) {
        Intrinsics.checkNotNullParameter(deviceHash, "deviceHash");
        return new DeleteAccountBody(deviceHash);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof DeleteAccountBody) && Intrinsics.a(this.deviceHash, ((DeleteAccountBody) obj).deviceHash)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getDeviceHash() {
        return this.deviceHash;
    }

    public int hashCode() {
        return this.deviceHash.hashCode();
    }

    @NotNull
    public String toString() {
        return androidx.activity.b.h(new StringBuilder("DeleteAccountBody(deviceHash="), this.deviceHash, ')');
    }
}
