package com.fastretailing.data.devices.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Devices.kt */
@Metadata
/* loaded from: classes.dex */
public final class Devices {

    @b("result")
    @NotNull
    private final DevicesAuthResult result;

    @b("status")
    private final String status;

    public Devices(String str, @NotNull DevicesAuthResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        this.status = str;
        this.result = result;
    }

    public static /* synthetic */ Devices copy$default(Devices devices, String str, DevicesAuthResult devicesAuthResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = devices.status;
        }
        if ((i10 & 2) != 0) {
            devicesAuthResult = devices.result;
        }
        return devices.copy(str, devicesAuthResult);
    }

    public final String component1() {
        return this.status;
    }

    @NotNull
    public final DevicesAuthResult component2() {
        return this.result;
    }

    @NotNull
    public final Devices copy(String str, @NotNull DevicesAuthResult result) {
        Intrinsics.checkNotNullParameter(result, "result");
        return new Devices(str, result);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Devices)) {
            return false;
        }
        Devices devices = (Devices) obj;
        if (Intrinsics.a(this.status, devices.status) && Intrinsics.a(this.result, devices.result)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final DevicesAuthResult getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return this.result.hashCode() + (hashCode * 31);
    }

    @NotNull
    public String toString() {
        return "Devices(status=" + this.status + ", result=" + this.result + ')';
    }
}
