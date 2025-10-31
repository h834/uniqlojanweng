package com.fastretailing.data.cms.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsMembershipBanner.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsMembershipBannerProperties {

    @b("Non global sync")
    private final String nonGlobalSync;

    @b("Version")
    private final String version;

    public CmsMembershipBannerProperties(String str, String str2) {
        this.version = str;
        this.nonGlobalSync = str2;
    }

    public static /* synthetic */ CmsMembershipBannerProperties copy$default(CmsMembershipBannerProperties cmsMembershipBannerProperties, String str, String str2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsMembershipBannerProperties.version;
        }
        if ((i10 & 2) != 0) {
            str2 = cmsMembershipBannerProperties.nonGlobalSync;
        }
        return cmsMembershipBannerProperties.copy(str, str2);
    }

    public final String component1() {
        return this.version;
    }

    public final String component2() {
        return this.nonGlobalSync;
    }

    @NotNull
    public final CmsMembershipBannerProperties copy(String str, String str2) {
        return new CmsMembershipBannerProperties(str, str2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsMembershipBannerProperties)) {
            return false;
        }
        CmsMembershipBannerProperties cmsMembershipBannerProperties = (CmsMembershipBannerProperties) obj;
        if (Intrinsics.a(this.version, cmsMembershipBannerProperties.version) && Intrinsics.a(this.nonGlobalSync, cmsMembershipBannerProperties.nonGlobalSync)) {
            return true;
        }
        return false;
    }

    public final String getNonGlobalSync() {
        return this.nonGlobalSync;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int hashCode;
        String str = this.version;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.nonGlobalSync;
        if (str2 != null) {
            i10 = str2.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsMembershipBannerProperties(version=");
        sb2.append(this.version);
        sb2.append(", nonGlobalSync=");
        return androidx.activity.b.h(sb2, this.nonGlobalSync, ')');
    }
}
