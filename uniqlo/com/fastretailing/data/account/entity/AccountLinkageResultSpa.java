package com.fastretailing.data.account.entity;

import a2.p;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AccountLinkageResultSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class AccountLinkageResultSpa {

    @b("accountEmail")
    private final String accountEmail;

    @b("channelKey")
    private final ChannelKey channelKey;

    @b("createTimestamp")
    private final long createTimestamp;

    @b("memberId")
    private final String memberId;

    @b("status")
    private final String status;

    @b("sub")
    private final String sub;

    @b("updateTimestamp")
    private final long updateTimestamp;

    public AccountLinkageResultSpa(String str, String str2, long j10, long j11, ChannelKey channelKey, String str3, String str4) {
        this.sub = str;
        this.accountEmail = str2;
        this.createTimestamp = j10;
        this.updateTimestamp = j11;
        this.channelKey = channelKey;
        this.memberId = str3;
        this.status = str4;
    }

    public static /* synthetic */ AccountLinkageResultSpa copy$default(AccountLinkageResultSpa accountLinkageResultSpa, String str, String str2, long j10, long j11, ChannelKey channelKey, String str3, String str4, int i10, Object obj) {
        String str5;
        String str6;
        long j12;
        long j13;
        ChannelKey channelKey2;
        String str7;
        String str8;
        if ((i10 & 1) != 0) {
            str5 = accountLinkageResultSpa.sub;
        } else {
            str5 = str;
        }
        if ((i10 & 2) != 0) {
            str6 = accountLinkageResultSpa.accountEmail;
        } else {
            str6 = str2;
        }
        if ((i10 & 4) != 0) {
            j12 = accountLinkageResultSpa.createTimestamp;
        } else {
            j12 = j10;
        }
        if ((i10 & 8) != 0) {
            j13 = accountLinkageResultSpa.updateTimestamp;
        } else {
            j13 = j11;
        }
        if ((i10 & 16) != 0) {
            channelKey2 = accountLinkageResultSpa.channelKey;
        } else {
            channelKey2 = channelKey;
        }
        if ((i10 & 32) != 0) {
            str7 = accountLinkageResultSpa.memberId;
        } else {
            str7 = str3;
        }
        if ((i10 & 64) != 0) {
            str8 = accountLinkageResultSpa.status;
        } else {
            str8 = str4;
        }
        return accountLinkageResultSpa.copy(str5, str6, j12, j13, channelKey2, str7, str8);
    }

    public final String component1() {
        return this.sub;
    }

    public final String component2() {
        return this.accountEmail;
    }

    public final long component3() {
        return this.createTimestamp;
    }

    public final long component4() {
        return this.updateTimestamp;
    }

    public final ChannelKey component5() {
        return this.channelKey;
    }

    public final String component6() {
        return this.memberId;
    }

    public final String component7() {
        return this.status;
    }

    @NotNull
    public final AccountLinkageResultSpa copy(String str, String str2, long j10, long j11, ChannelKey channelKey, String str3, String str4) {
        return new AccountLinkageResultSpa(str, str2, j10, j11, channelKey, str3, str4);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AccountLinkageResultSpa)) {
            return false;
        }
        AccountLinkageResultSpa accountLinkageResultSpa = (AccountLinkageResultSpa) obj;
        if (Intrinsics.a(this.sub, accountLinkageResultSpa.sub) && Intrinsics.a(this.accountEmail, accountLinkageResultSpa.accountEmail) && this.createTimestamp == accountLinkageResultSpa.createTimestamp && this.updateTimestamp == accountLinkageResultSpa.updateTimestamp && this.channelKey == accountLinkageResultSpa.channelKey && Intrinsics.a(this.memberId, accountLinkageResultSpa.memberId) && Intrinsics.a(this.status, accountLinkageResultSpa.status)) {
            return true;
        }
        return false;
    }

    public final String getAccountEmail() {
        return this.accountEmail;
    }

    public final ChannelKey getChannelKey() {
        return this.channelKey;
    }

    public final long getCreateTimestamp() {
        return this.createTimestamp;
    }

    public final String getMemberId() {
        return this.memberId;
    }

    public final String getStatus() {
        return this.status;
    }

    public final String getSub() {
        return this.sub;
    }

    public final long getUpdateTimestamp() {
        return this.updateTimestamp;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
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
        int b9 = p.b(this.updateTimestamp, p.b(this.createTimestamp, (i11 + hashCode2) * 31, 31), 31);
        ChannelKey channelKey = this.channelKey;
        if (channelKey == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = channelKey.hashCode();
        }
        int i12 = (b9 + hashCode3) * 31;
        String str3 = this.memberId;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        String str4 = this.status;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("AccountLinkageResultSpa(sub=");
        sb2.append(this.sub);
        sb2.append(", accountEmail=");
        sb2.append(this.accountEmail);
        sb2.append(", createTimestamp=");
        sb2.append(this.createTimestamp);
        sb2.append(", updateTimestamp=");
        sb2.append(this.updateTimestamp);
        sb2.append(", channelKey=");
        sb2.append(this.channelKey);
        sb2.append(", memberId=");
        sb2.append(this.memberId);
        sb2.append(", status=");
        return androidx.activity.b.h(sb2, this.status, ')');
    }
}
