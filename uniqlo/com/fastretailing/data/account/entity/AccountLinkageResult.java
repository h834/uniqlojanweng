package com.fastretailing.data.account.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountLinkageResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class AccountLinkageResult {

    @b("accountEmail")
    private final String accountEmail;

    @b("createTimestamp")
    private final Long createTimestamp;

    @b("deviceId")
    private final String deviceId;

    @b("ecMemberId")
    private final String ecMemberId;

    @b("payStatus")
    private final String payStatus;

    @b("sub")
    private final String sub;

    @b("updateTimestamp")
    private final Long updateTimestamp;

    public AccountLinkageResult(String str, String str2, Long l10, Long l11, String str3, String str4, String str5) {
        this.sub = str;
        this.accountEmail = str2;
        this.createTimestamp = l10;
        this.updateTimestamp = l11;
        this.ecMemberId = str3;
        this.deviceId = str4;
        this.payStatus = str5;
    }

    public static /* synthetic */ AccountLinkageResult copy$default(AccountLinkageResult accountLinkageResult, String str, String str2, Long l10, Long l11, String str3, String str4, String str5, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = accountLinkageResult.sub;
        }
        if ((i10 & 2) != 0) {
            str2 = accountLinkageResult.accountEmail;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            l10 = accountLinkageResult.createTimestamp;
        }
        Long l12 = l10;
        if ((i10 & 8) != 0) {
            l11 = accountLinkageResult.updateTimestamp;
        }
        Long l13 = l11;
        if ((i10 & 16) != 0) {
            str3 = accountLinkageResult.ecMemberId;
        }
        String str7 = str3;
        if ((i10 & 32) != 0) {
            str4 = accountLinkageResult.deviceId;
        }
        String str8 = str4;
        if ((i10 & 64) != 0) {
            str5 = accountLinkageResult.payStatus;
        }
        return accountLinkageResult.copy(str, str6, l12, l13, str7, str8, str5);
    }

    public final String component1() {
        return this.sub;
    }

    public final String component2() {
        return this.accountEmail;
    }

    public final Long component3() {
        return this.createTimestamp;
    }

    public final Long component4() {
        return this.updateTimestamp;
    }

    public final String component5() {
        return this.ecMemberId;
    }

    public final String component6() {
        return this.deviceId;
    }

    public final String component7() {
        return this.payStatus;
    }

    @NotNull
    public final AccountLinkageResult copy(String str, String str2, Long l10, Long l11, String str3, String str4, String str5) {
        return new AccountLinkageResult(str, str2, l10, l11, str3, str4, str5);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountLinkageResult)) {
            return false;
        }
        AccountLinkageResult accountLinkageResult = (AccountLinkageResult) obj;
        if (Intrinsics.a(this.sub, accountLinkageResult.sub) && Intrinsics.a(this.accountEmail, accountLinkageResult.accountEmail) && Intrinsics.a(this.createTimestamp, accountLinkageResult.createTimestamp) && Intrinsics.a(this.updateTimestamp, accountLinkageResult.updateTimestamp) && Intrinsics.a(this.ecMemberId, accountLinkageResult.ecMemberId) && Intrinsics.a(this.deviceId, accountLinkageResult.deviceId) && Intrinsics.a(this.payStatus, accountLinkageResult.payStatus)) {
            return true;
        }
        return false;
    }

    public final String getAccountEmail() {
        return this.accountEmail;
    }

    public final Long getCreateTimestamp() {
        return this.createTimestamp;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final String getEcMemberId() {
        return this.ecMemberId;
    }

    public final String getPayStatus() {
        return this.payStatus;
    }

    public final String getSub() {
        return this.sub;
    }

    public final Long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        String str = this.sub;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.accountEmail;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Long l10 = this.createTimestamp;
        if (l10 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = l10.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Long l11 = this.updateTimestamp;
        if (l11 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = l11.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str3 = this.ecMemberId;
        if (str3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str3.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str4 = this.deviceId;
        if (str4 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str4.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str5 = this.payStatus;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("AccountLinkageResult(sub=");
        sb2.append(this.sub);
        sb2.append(", accountEmail=");
        sb2.append(this.accountEmail);
        sb2.append(", createTimestamp=");
        sb2.append(this.createTimestamp);
        sb2.append(", updateTimestamp=");
        sb2.append(this.updateTimestamp);
        sb2.append(", ecMemberId=");
        sb2.append(this.ecMemberId);
        sb2.append(", deviceId=");
        sb2.append(this.deviceId);
        sb2.append(", payStatus=");
        return androidx.activity.b.h(sb2, this.payStatus, ')');
    }
}
