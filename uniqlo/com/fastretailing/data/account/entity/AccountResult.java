package com.fastretailing.data.account.entity;

import a0.f;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class AccountResult {

    @b("basketId")
    private final String basketId;

    @b(alternate = {"memberId"}, value = "guestMemberId")
    private final Long memberId;

    @b("mergeNotifyFlag")
    private final String mergeNotifyFlag;

    @b("uqPayInvalidated")
    private final boolean uqPayInvalidated;

    public AccountResult(Long l10, String str, boolean z10, String str2) {
        this.memberId = l10;
        this.basketId = str;
        this.uqPayInvalidated = z10;
        this.mergeNotifyFlag = str2;
    }

    public static /* synthetic */ AccountResult copy$default(AccountResult accountResult, Long l10, String str, boolean z10, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            l10 = accountResult.memberId;
        }
        if ((i10 & 2) != 0) {
            str = accountResult.basketId;
        }
        if ((i10 & 4) != 0) {
            z10 = accountResult.uqPayInvalidated;
        }
        if ((i10 & 8) != 0) {
            str2 = accountResult.mergeNotifyFlag;
        }
        return accountResult.copy(l10, str, z10, str2);
    }

    public final Long component1() {
        return this.memberId;
    }

    public final String component2() {
        return this.basketId;
    }

    public final boolean component3() {
        return this.uqPayInvalidated;
    }

    public final String component4() {
        return this.mergeNotifyFlag;
    }

    @NotNull
    public final AccountResult copy(Long l10, String str, boolean z10, String str2) {
        return new AccountResult(l10, str, z10, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountResult)) {
            return false;
        }
        AccountResult accountResult = (AccountResult) obj;
        if (Intrinsics.a(this.memberId, accountResult.memberId) && Intrinsics.a(this.basketId, accountResult.basketId) && this.uqPayInvalidated == accountResult.uqPayInvalidated && Intrinsics.a(this.mergeNotifyFlag, accountResult.mergeNotifyFlag)) {
            return true;
        }
        return false;
    }

    public final String getBasketId() {
        return this.basketId;
    }

    public final Long getMemberId() {
        return this.memberId;
    }

    public final String getMergeNotifyFlag() {
        return this.mergeNotifyFlag;
    }

    public final boolean getUqPayInvalidated() {
        return this.uqPayInvalidated;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        Long l10 = this.memberId;
        int i10 = 0;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.basketId;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int d5 = f.d(this.uqPayInvalidated, (i11 + hashCode2) * 31, 31);
        String str2 = this.mergeNotifyFlag;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return d5 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("AccountResult(memberId=");
        sb2.append(this.memberId);
        sb2.append(", basketId=");
        sb2.append(this.basketId);
        sb2.append(", uqPayInvalidated=");
        sb2.append(this.uqPayInvalidated);
        sb2.append(", mergeNotifyFlag=");
        return androidx.activity.b.h(sb2, this.mergeNotifyFlag, ')');
    }

    public /* synthetic */ AccountResult(Long l10, String str, boolean z10, String str2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(l10, str, (i10 & 4) != 0 ? false : z10, (i10 & 8) != 0 ? null : str2);
    }
}
