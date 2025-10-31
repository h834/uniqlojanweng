package com.fastretailing.data.common.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorResponse.kt */
@Metadata
/* loaded from: classes.dex */
public final class ErrorResponse {

    @b("error")
    @NotNull
    private final Error error;

    @b("status")
    @NotNull
    private final String status;

    public ErrorResponse(@NotNull String status, @NotNull Error error) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(error, "error");
        this.status = status;
        this.error = error;
    }

    public static /* synthetic */ ErrorResponse copy$default(ErrorResponse errorResponse, String str, Error error, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = errorResponse.status;
        }
        if ((i10 & 2) != 0) {
            error = errorResponse.error;
        }
        return errorResponse.copy(str, error);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @NotNull
    public final Error component2() {
        return this.error;
    }

    @NotNull
    public final ErrorResponse copy(@NotNull String status, @NotNull Error error) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(error, "error");
        return new ErrorResponse(status, error);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ErrorResponse)) {
            return false;
        }
        ErrorResponse errorResponse = (ErrorResponse) obj;
        if (Intrinsics.a(this.status, errorResponse.status) && Intrinsics.a(this.error, errorResponse.error)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final Error getError() {
        return this.error;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.error.hashCode() + (this.status.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "ErrorResponse(status=" + this.status + ", error=" + this.error + ')';
    }
}
