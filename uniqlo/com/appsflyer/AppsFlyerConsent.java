package com.appsflyer;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata
/* loaded from: classes.dex */
public final class AppsFlyerConsent {

    @NotNull
    public static final Companion Companion = new Companion(null);
    private final Boolean AFInAppEventParameterName;
    private final Boolean AFKeystoreWrapper;
    private final boolean values;

    @Metadata
    /* loaded from: classes.dex */
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker defaultConstructorMarker) {
            this();
        }

        @NotNull
        public final AppsFlyerConsent forGDPRUser(boolean z10, boolean z11) {
            return new AppsFlyerConsent(true, Boolean.valueOf(z10), Boolean.valueOf(z11), null);
        }

        /* JADX WARN: Multi-variable type inference failed */
        @NotNull
        public final AppsFlyerConsent forNonGDPRUser() {
            return new AppsFlyerConsent(false, null, 0 == true ? 1 : 0, 0 == true ? 1 : 0);
        }
    }

    public /* synthetic */ AppsFlyerConsent(boolean z10, Boolean bool, Boolean bool2, DefaultConstructorMarker defaultConstructorMarker) {
        this(z10, bool, bool2);
    }

    public static /* synthetic */ AppsFlyerConsent copy$default(AppsFlyerConsent appsFlyerConsent, boolean z10, Boolean bool, Boolean bool2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            z10 = appsFlyerConsent.values;
        }
        if ((i10 & 2) != 0) {
            bool = appsFlyerConsent.AFKeystoreWrapper;
        }
        if ((i10 & 4) != 0) {
            bool2 = appsFlyerConsent.AFInAppEventParameterName;
        }
        return appsFlyerConsent.copy(z10, bool, bool2);
    }

    @NotNull
    public static final AppsFlyerConsent forGDPRUser(boolean z10, boolean z11) {
        return Companion.forGDPRUser(z10, z11);
    }

    @NotNull
    public static final AppsFlyerConsent forNonGDPRUser() {
        return Companion.forNonGDPRUser();
    }

    public final boolean component1() {
        return this.values;
    }

    public final Boolean component2() {
        return this.AFKeystoreWrapper;
    }

    public final Boolean component3() {
        return this.AFInAppEventParameterName;
    }

    @NotNull
    public final AppsFlyerConsent copy(boolean z10, Boolean bool, Boolean bool2) {
        return new AppsFlyerConsent(z10, bool, bool2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AppsFlyerConsent)) {
            return false;
        }
        AppsFlyerConsent appsFlyerConsent = (AppsFlyerConsent) obj;
        if (this.values == appsFlyerConsent.values && Intrinsics.a(this.AFKeystoreWrapper, appsFlyerConsent.AFKeystoreWrapper) && Intrinsics.a(this.AFInAppEventParameterName, appsFlyerConsent.AFInAppEventParameterName)) {
            return true;
        }
        return false;
    }

    public final Boolean getHasConsentForAdsPersonalization() {
        return this.AFInAppEventParameterName;
    }

    public final Boolean getHasConsentForDataUsage() {
        return this.AFKeystoreWrapper;
    }

    /* JADX WARN: Multi-variable type inference failed */
    /* JADX WARN: Type inference failed for: r0v1, types: [int] */
    /* JADX WARN: Type inference failed for: r0v6 */
    /* JADX WARN: Type inference failed for: r0v7 */
    public final int hashCode() {
        int hashCode;
        boolean z10 = this.values;
        ?? r02 = z10;
        if (z10) {
            r02 = 1;
        }
        int i10 = r02 * 31;
        Boolean bool = this.AFKeystoreWrapper;
        int i11 = 0;
        if (bool == null) {
            hashCode = 0;
        } else {
            hashCode = bool.hashCode();
        }
        int i12 = (i10 + hashCode) * 31;
        Boolean bool2 = this.AFInAppEventParameterName;
        if (bool2 != null) {
            i11 = bool2.hashCode();
        }
        return i12 + i11;
    }

    public final boolean isUserSubjectToGDPR() {
        return this.values;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AppsFlyerConsent(isUserSubjectToGDPR=");
        sb2.append(this.values);
        sb2.append(", hasConsentForDataUsage=");
        sb2.append(this.AFKeystoreWrapper);
        sb2.append(", hasConsentForAdsPersonalization=");
        sb2.append(this.AFInAppEventParameterName);
        sb2.append(')');
        return sb2.toString();
    }

    private AppsFlyerConsent(boolean z10, Boolean bool, Boolean bool2) {
        this.values = z10;
        this.AFKeystoreWrapper = bool;
        this.AFInAppEventParameterName = bool2;
    }
}
