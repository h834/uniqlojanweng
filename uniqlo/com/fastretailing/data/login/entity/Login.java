package com.fastretailing.data.login.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Login.kt */
@Metadata
/* loaded from: classes.dex */
public final class Login {

    @b("result")
    @NotNull
    private final LoginResult result;

    @b("status")
    @NotNull
    private final String status;

    public Login(@NotNull String status, @NotNull LoginResult result) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        this.status = status;
        this.result = result;
    }

    public static /* synthetic */ Login copy$default(Login login, String str, LoginResult loginResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = login.status;
        }
        if ((i10 & 2) != 0) {
            loginResult = login.result;
        }
        return login.copy(str, loginResult);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @NotNull
    public final LoginResult component2() {
        return this.result;
    }

    @NotNull
    public final Login copy(@NotNull String status, @NotNull LoginResult result) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        return new Login(status, result);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Login)) {
            return false;
        }
        Login login = (Login) obj;
        if (Intrinsics.a(this.status, login.status) && Intrinsics.a(this.result, login.result)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final LoginResult getResult() {
        return this.result;
    }

    @NotNull
    public final String getStatus() {
        return this.status;
    }

    public int hashCode() {
        return this.result.hashCode() + (this.status.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        return "Login(status=" + this.status + ", result=" + this.result + ')';
    }
}
