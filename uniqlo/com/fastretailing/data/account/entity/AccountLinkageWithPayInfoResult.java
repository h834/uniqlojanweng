package com.fastretailing.data.account.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountLinkageWithPayInfoResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class AccountLinkageWithPayInfoResult {

    @b("deviceId")
    private final String deviceId;

    @b("ecMemberId")
    private final String ecMemberId;

    @b("payStatus")
    private final PayStatus payStatus;

    @b("sub")
    private final String sub;

    public AccountLinkageWithPayInfoResult(String str, String str2, String str3, PayStatus payStatus) {
        this.sub = str;
        this.ecMemberId = str2;
        this.deviceId = str3;
        this.payStatus = payStatus;
    }

    public static /* synthetic */ AccountLinkageWithPayInfoResult copy$default(AccountLinkageWithPayInfoResult accountLinkageWithPayInfoResult, String str, String str2, String str3, PayStatus payStatus, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = accountLinkageWithPayInfoResult.sub;
        }
        if ((i10 & 2) != 0) {
            str2 = accountLinkageWithPayInfoResult.ecMemberId;
        }
        if ((i10 & 4) != 0) {
            str3 = accountLinkageWithPayInfoResult.deviceId;
        }
        if ((i10 & 8) != 0) {
            payStatus = accountLinkageWithPayInfoResult.payStatus;
        }
        return accountLinkageWithPayInfoResult.copy(str, str2, str3, payStatus);
    }

    public final String component1() {
        return this.sub;
    }

    public final String component2() {
        return this.ecMemberId;
    }

    public final String component3() {
        return this.deviceId;
    }

    public final PayStatus component4() {
        return this.payStatus;
    }

    @NotNull
    public final AccountLinkageWithPayInfoResult copy(String str, String str2, String str3, PayStatus payStatus) {
        return new AccountLinkageWithPayInfoResult(str, str2, str3, payStatus);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountLinkageWithPayInfoResult)) {
            return false;
        }
        AccountLinkageWithPayInfoResult accountLinkageWithPayInfoResult = (AccountLinkageWithPayInfoResult) obj;
        if (Intrinsics.a(this.sub, accountLinkageWithPayInfoResult.sub) && Intrinsics.a(this.ecMemberId, accountLinkageWithPayInfoResult.ecMemberId) && Intrinsics.a(this.deviceId, accountLinkageWithPayInfoResult.deviceId) && this.payStatus == accountLinkageWithPayInfoResult.payStatus) {
            return true;
        }
        return false;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getEcMemberId() {
        return this.ecMemberId;
    }

    public final PayStatus getPayStatus() {
        return this.payStatus;
    }

    public final String getSub() {
        return this.sub;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String str = this.sub;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.ecMemberId;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.deviceId;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        PayStatus payStatus = this.payStatus;
        if (payStatus != null) {
            i10 = payStatus.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        return "AccountLinkageWithPayInfoResult(sub=" + this.sub + ", ecMemberId=" + this.ecMemberId + ", deviceId=" + this.deviceId + ", payStatus=" + this.payStatus + ')';
    }
}
