package com.fastretailing.data.common.entity;

import a0.a;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ErrorResponse.kt */
@Metadata
/* loaded from: classes.dex */
public final class Error {

    @b("code")
    private final int code;

    @b("details")
    @NotNull
    private final List<String> details;

    /* renamed from: id, reason: collision with root package name */
    @b("id")
    @NotNull
    private final String f7984id;

    @b("message")
    @NotNull
    private final String message;

    public Error(@NotNull String id2, int i10, @NotNull String message, @NotNull List<String> details) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(details, "details");
        this.f7984id = id2;
        this.code = i10;
        this.message = message;
        this.details = details;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ Error copy$default(Error error, String str, int i10, String str2, List list, int i11, Object obj) {
        if ((i11 & 1) != 0) {
            str = error.f7984id;
        }
        if ((i11 & 2) != 0) {
            i10 = error.code;
        }
        if ((i11 & 4) != 0) {
            str2 = error.message;
        }
        if ((i11 & 8) != 0) {
            list = error.details;
        }
        return error.copy(str, i10, str2, list);
    }

    @NotNull
    public final String component1() {
        return this.f7984id;
    }

    public final int component2() {
        return this.code;
    }

    @NotNull
    public final String component3() {
        return this.message;
    }

    @NotNull
    public final List<String> component4() {
        return this.details;
    }

    @NotNull
    public final Error copy(@NotNull String id2, int i10, @NotNull String message, @NotNull List<String> details) {
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(message, "message");
        Intrinsics.checkNotNullParameter(details, "details");
        return new Error(id2, i10, message, details);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Error)) {
            return false;
        }
        Error error = (Error) obj;
        if (Intrinsics.a(this.f7984id, error.f7984id) && this.code == error.code && Intrinsics.a(this.message, error.message) && Intrinsics.a(this.details, error.details)) {
            return true;
        }
        return false;
    }

    public final int getCode() {
        return this.code;
    }

    @NotNull
    public final List<String> getDetails() {
        return this.details;
    }

    @NotNull
    public final String getId() {
        return this.f7984id;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    public int hashCode() {
        return this.details.hashCode() + a.d(this.message, x.c(this.code, this.f7984id.hashCode() * 31, 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("Error(id=");
        sb2.append(this.f7984id);
        sb2.append(", code=");
        sb2.append(this.code);
        sb2.append(", message=");
        sb2.append(this.message);
        sb2.append(", details=");
        return x.j(sb2, this.details, ')');
    }
}
