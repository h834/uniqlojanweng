package com.fastretailing.data.bodygram.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: EstimationToken.kt */
@Metadata
/* loaded from: classes.dex */
public final class EstimationToken {

    @b("token")
    private final String token;

    public EstimationToken(String str) {
        this.token = str;
    }

    public static /* synthetic */ EstimationToken copy$default(EstimationToken estimationToken, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = estimationToken.token;
        }
        return estimationToken.copy(str);
    }

    public final String component1() {
        return this.token;
    }

    @NotNull
    public final EstimationToken copy(String str) {
        return new EstimationToken(str);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof EstimationToken) && Intrinsics.a(this.token, ((EstimationToken) obj).token)) {
            return true;
        }
        return false;
    }

    public final String getToken() {
        return this.token;
    }

    public int hashCode() {
        String str = this.token;
        if (str == null) {
            return 0;
        }
        return str.hashCode();
    }

    @NotNull
    public String toString() {
        return androidx.activity.b.h(new StringBuilder("EstimationToken(token="), this.token, ')');
    }
}
