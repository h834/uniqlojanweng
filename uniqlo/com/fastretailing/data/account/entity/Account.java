package com.fastretailing.data.account.entity;

import com.fastretailing.data.common.entity.SPABFFResponse;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: Account.kt */
@Metadata
/* loaded from: classes.dex */
public final class Account implements SPABFFResponse {

    @b("result")
    @NotNull
    private final AccountResult result;

    @b("status")
    @NotNull
    private final String status;

    public Account(@NotNull String status, @NotNull AccountResult result) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        this.status = status;
        this.result = result;
    }

    public static /* synthetic */ Account copy$default(Account account, String str, AccountResult accountResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = account.status;
        }
        if ((i10 & 2) != 0) {
            accountResult = account.result;
        }
        return account.copy(str, accountResult);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @NotNull
    public final AccountResult component2() {
        return this.result;
    }

    @NotNull
    public final Account copy(@NotNull String status, @NotNull AccountResult result) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        return new Account(status, result);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Account)) {
            return false;
        }
        Account account = (Account) obj;
        if (Intrinsics.a(this.status, account.status) && Intrinsics.a(this.result, account.result)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final AccountResult getResult() {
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
        return "Account(status=" + this.status + ", result=" + this.result + ')';
    }
}
