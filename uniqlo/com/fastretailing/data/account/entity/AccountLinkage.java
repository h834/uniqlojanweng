package com.fastretailing.data.account.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountLinkage.kt */
@Metadata
/* loaded from: classes.dex */
public final class AccountLinkage {

    @b("result")
    @NotNull
    private final AccountLinkageResult result;

    @b("status")
    @NotNull
    private final String status;

    public AccountLinkage(@NotNull String status, @NotNull AccountLinkageResult result) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        this.status = status;
        this.result = result;
    }

    public static /* synthetic */ AccountLinkage copy$default(AccountLinkage accountLinkage, String str, AccountLinkageResult accountLinkageResult, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = accountLinkage.status;
        }
        if ((i10 & 2) != 0) {
            accountLinkageResult = accountLinkage.result;
        }
        return accountLinkage.copy(str, accountLinkageResult);
    }

    @NotNull
    public final String component1() {
        return this.status;
    }

    @NotNull
    public final AccountLinkageResult component2() {
        return this.result;
    }

    @NotNull
    public final AccountLinkage copy(@NotNull String status, @NotNull AccountLinkageResult result) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(result, "result");
        return new AccountLinkage(status, result);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountLinkage)) {
            return false;
        }
        AccountLinkage accountLinkage = (AccountLinkage) obj;
        if (Intrinsics.a(this.status, accountLinkage.status) && Intrinsics.a(this.result, accountLinkage.result)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final AccountLinkageResult getResult() {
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
        return "AccountLinkage(status=" + this.status + ", result=" + this.result + ')';
    }
}
