package com.fastretailing.data.common.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpaResponse.kt */
@Metadata
/* loaded from: classes.dex */
public final class SPAResponseT<T> implements SPABFFResponse {

    @b("result")
    private final T result;

    @b("status")
    private final String status;

    public SPAResponseT(String str, T t7) {
        this.status = str;
        this.result = t7;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ SPAResponseT copy$default(SPAResponseT sPAResponseT, String str, Object obj, int i10, Object obj2) {
        if ((i10 & 1) != 0) {
            str = sPAResponseT.status;
        }
        if ((i10 & 2) != 0) {
            obj = sPAResponseT.result;
        }
        return sPAResponseT.copy(str, obj);
    }

    public final String component1() {
        return this.status;
    }

    public final T component2() {
        return this.result;
    }

    @NotNull
    public final SPAResponseT<T> copy(String str, T t7) {
        return new SPAResponseT<>(str, t7);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SPAResponseT)) {
            return false;
        }
        SPAResponseT sPAResponseT = (SPAResponseT) obj;
        if (Intrinsics.a(this.status, sPAResponseT.status) && Intrinsics.a(this.result, sPAResponseT.result)) {
            return true;
        }
        return false;
    }

    public final T getResult() {
        return this.result;
    }

    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        int hashCode;
        String str = this.status;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        T t7 = this.result;
        if (t7 != null) {
            i10 = t7.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "SPAResponseT(status=" + this.status + ", result=" + this.result + ')';
    }
}
