package com.fastretailing.data.cms.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsMembershipBanner.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsMembershipBannerSpa {

    @b("registered")
    private final CmsMembershipBanner registered;

    @b("unlinked")
    private final CmsMembershipBanner unlinked;

    @b("unregistered")
    private final CmsMembershipBanner unregistered;

    public CmsMembershipBannerSpa(CmsMembershipBanner cmsMembershipBanner, CmsMembershipBanner cmsMembershipBanner2, CmsMembershipBanner cmsMembershipBanner3) {
        this.unlinked = cmsMembershipBanner;
        this.unregistered = cmsMembershipBanner2;
        this.registered = cmsMembershipBanner3;
    }

    public static /* synthetic */ CmsMembershipBannerSpa copy$default(CmsMembershipBannerSpa cmsMembershipBannerSpa, CmsMembershipBanner cmsMembershipBanner, CmsMembershipBanner cmsMembershipBanner2, CmsMembershipBanner cmsMembershipBanner3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cmsMembershipBanner = cmsMembershipBannerSpa.unlinked;
        }
        if ((i10 & 2) != 0) {
            cmsMembershipBanner2 = cmsMembershipBannerSpa.unregistered;
        }
        if ((i10 & 4) != 0) {
            cmsMembershipBanner3 = cmsMembershipBannerSpa.registered;
        }
        return cmsMembershipBannerSpa.copy(cmsMembershipBanner, cmsMembershipBanner2, cmsMembershipBanner3);
    }

    public final CmsMembershipBanner component1() {
        return this.unlinked;
    }

    public final CmsMembershipBanner component2() {
        return this.unregistered;
    }

    public final CmsMembershipBanner component3() {
        return this.registered;
    }

    @NotNull
    public final CmsMembershipBannerSpa copy(CmsMembershipBanner cmsMembershipBanner, CmsMembershipBanner cmsMembershipBanner2, CmsMembershipBanner cmsMembershipBanner3) {
        return new CmsMembershipBannerSpa(cmsMembershipBanner, cmsMembershipBanner2, cmsMembershipBanner3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsMembershipBannerSpa)) {
            return false;
        }
        CmsMembershipBannerSpa cmsMembershipBannerSpa = (CmsMembershipBannerSpa) obj;
        if (Intrinsics.a(this.unlinked, cmsMembershipBannerSpa.unlinked) && Intrinsics.a(this.unregistered, cmsMembershipBannerSpa.unregistered) && Intrinsics.a(this.registered, cmsMembershipBannerSpa.registered)) {
            return true;
        }
        return false;
    }

    public final CmsMembershipBanner getRegistered() {
        return this.registered;
    }

    public final CmsMembershipBanner getUnlinked() {
        return this.unlinked;
    }

    public final CmsMembershipBanner getUnregistered() {
        return this.unregistered;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        CmsMembershipBanner cmsMembershipBanner = this.unlinked;
        int i10 = 0;
        if (cmsMembershipBanner == null) {
            hashCode = 0;
        } else {
            hashCode = cmsMembershipBanner.hashCode();
        }
        int i11 = hashCode * 31;
        CmsMembershipBanner cmsMembershipBanner2 = this.unregistered;
        if (cmsMembershipBanner2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = cmsMembershipBanner2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        CmsMembershipBanner cmsMembershipBanner3 = this.registered;
        if (cmsMembershipBanner3 != null) {
            i10 = cmsMembershipBanner3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        return "CmsMembershipBannerSpa(unlinked=" + this.unlinked + ", unregistered=" + this.unregistered + ", registered=" + this.registered + ')';
    }
}
