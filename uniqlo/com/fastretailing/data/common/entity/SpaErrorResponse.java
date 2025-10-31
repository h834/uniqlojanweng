package com.fastretailing.data.common.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SpaResponse.kt */
@Metadata
/* loaded from: classes.dex */
public final class SpaErrorResponse {

    @b("error")
    @NotNull
    private final SpaError error;

    @b("status")
    @NotNull
    private final String status;

    /* compiled from: SpaResponse.kt */
    @Metadata
    /* loaded from: classes.dex */
    public static final class SpaError {

        @b("code")
        private final int code;

        public SpaError(int i10) {
            this.code = i10;
        }

        public static /* synthetic */ SpaError copy$default(SpaError spaError, int i10, int i11, Object obj) {
            if ((i11 & 1) != 0) {
                i10 = spaError.code;
            }
            return spaError.copy(i10);
        }

        public final int component1() {
            return this.code;
        }

        @NotNull
        public final SpaError copy(int i10) {
            return new SpaError(i10);
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if ((obj instanceof SpaError) && this.code == ((SpaError) obj).code) {
                return true;
            }
            return false;
        }

        public final int getCode() {
            return this.code;
        }

        public int hashCode() {
            return Integer.hashCode(this.code);
        }

        @NotNull
        public String toString() {
            return androidx.activity.b.g(new StringBuilder("SpaError(code="), this.code, ')');
        }
    }

    public SpaErrorResponse(@NotNull String status, @NotNull SpaError error) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(error, "error");
        this.status = status;
        this.error = error;
    }

    public static /* synthetic */ SpaErrorResponse copy$default(SpaErrorResponse spaErrorResponse, String str, SpaError spaError, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = spaErrorResponse.status;
        }
        if ((i10 & 2) != 0) {
            spaError = spaErrorResponse.error;
        }
        return spaErrorResponse.copy(str, spaError);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @NotNull
    public final SpaError component2() {
        return this.error;
    }

    @NotNull
    public final SpaErrorResponse copy(@NotNull String status, @NotNull SpaError error) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(error, "error");
        return new SpaErrorResponse(status, error);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof SpaErrorResponse)) {
            return false;
        }
        SpaErrorResponse spaErrorResponse = (SpaErrorResponse) obj;
        if (Intrinsics.a(this.status, spaErrorResponse.status) && Intrinsics.a(this.error, spaErrorResponse.error)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final SpaError getError() {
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
        return "SpaErrorResponse(status=" + this.status + ", error=" + this.error + ')';
    }
}
