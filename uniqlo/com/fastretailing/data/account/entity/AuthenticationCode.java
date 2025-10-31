package com.fastretailing.data.account.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: AuthenticationCode.kt */
@Metadata
/* loaded from: classes.dex */
public final class AuthenticationCode {

    @b("basketId")
    private final String basketId;

    @b("code")
    private final String code;

    @b("codeVerifier")
    private final String codeVerifier;

    @b("deviceId")
    private final String deviceId;

    @b("hasShortSession")
    private final Boolean hasShortSession;

    @b("isUQPayEnabled")
    private final Boolean isUQPayEnabled;

    public AuthenticationCode(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2) {
        this.code = str;
        this.codeVerifier = str2;
        this.basketId = str3;
        this.deviceId = str4;
        this.hasShortSession = bool;
        this.isUQPayEnabled = bool2;
    }

    public static /* synthetic */ AuthenticationCode copy$default(AuthenticationCode authenticationCode, String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = authenticationCode.code;
        }
        if ((i10 & 2) != 0) {
            str2 = authenticationCode.codeVerifier;
        }
        String str5 = str2;
        if ((i10 & 4) != 0) {
            str3 = authenticationCode.basketId;
        }
        String str6 = str3;
        if ((i10 & 8) != 0) {
            str4 = authenticationCode.deviceId;
        }
        String str7 = str4;
        if ((i10 & 16) != 0) {
            bool = authenticationCode.hasShortSession;
        }
        Boolean bool3 = bool;
        if ((i10 & 32) != 0) {
            bool2 = authenticationCode.isUQPayEnabled;
        }
        return authenticationCode.copy(str, str5, str6, str7, bool3, bool2);
    }

    public final String component1() {
        return this.code;
    }

    public final String component2() {
        return this.codeVerifier;
    }

    public final String component3() {
        return this.basketId;
    }

    public final String component4() {
        return this.deviceId;
    }

    public final Boolean component5() {
        return this.hasShortSession;
    }

    public final Boolean component6() {
        return this.isUQPayEnabled;
    }

    @NotNull
    public final AuthenticationCode copy(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2) {
        return new AuthenticationCode(str, str2, str3, str4, bool, bool2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AuthenticationCode)) {
            return false;
        }
        AuthenticationCode authenticationCode = (AuthenticationCode) obj;
        if (Intrinsics.a(this.code, authenticationCode.code) && Intrinsics.a(this.codeVerifier, authenticationCode.codeVerifier) && Intrinsics.a(this.basketId, authenticationCode.basketId) && Intrinsics.a(this.deviceId, authenticationCode.deviceId) && Intrinsics.a(this.hasShortSession, authenticationCode.hasShortSession) && Intrinsics.a(this.isUQPayEnabled, authenticationCode.isUQPayEnabled)) {
            return true;
        }
        return false;
    }

    public final String getBasketId() {
        return this.basketId;
    }

    public final String getCode() {
        return this.code;
    }

    public final String getCodeVerifier() {
        return this.codeVerifier;
    }

    public final String getDeviceId() {
        return this.deviceId;
    }

    public final Boolean getHasShortSession() {
        return this.hasShortSession;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        String str = this.code;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.codeVerifier;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.basketId;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.deviceId;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Boolean bool = this.hasShortSession;
        if (bool == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = bool.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Boolean bool2 = this.isUQPayEnabled;
        if (bool2 != null) {
            i10 = bool2.hashCode();
        }
        return i15 + i10;
    }

    public final Boolean isUQPayEnabled() {
        return this.isUQPayEnabled;
    }

    @NotNull
    public String toString() {
        return "AuthenticationCode(code=" + this.code + ", codeVerifier=" + this.codeVerifier + ", basketId=" + this.basketId + ", deviceId=" + this.deviceId + ", hasShortSession=" + this.hasShortSession + ", isUQPayEnabled=" + this.isUQPayEnabled + ')';
    }

    public /* synthetic */ AuthenticationCode(String str, String str2, String str3, String str4, Boolean bool, Boolean bool2, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(str, str2, str3, str4, (i10 & 16) != 0 ? null : bool, (i10 & 32) != 0 ? null : bool2);
    }
}
