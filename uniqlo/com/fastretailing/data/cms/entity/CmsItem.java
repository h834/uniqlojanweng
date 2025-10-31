package com.fastretailing.data.cms.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsItem.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsItem {

    @b("destination")
    private final CmsDestination destination;

    @b("layout")
    private final CmsLayout layout;

    public CmsItem(CmsLayout cmsLayout, CmsDestination cmsDestination) {
        this.layout = cmsLayout;
        this.destination = cmsDestination;
    }

    public static /* synthetic */ CmsItem copy$default(CmsItem cmsItem, CmsLayout cmsLayout, CmsDestination cmsDestination, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cmsLayout = cmsItem.layout;
        }
        if ((i10 & 2) != 0) {
            cmsDestination = cmsItem.destination;
        }
        return cmsItem.copy(cmsLayout, cmsDestination);
    }

    public final CmsLayout component1() {
        return this.layout;
    }

    public final CmsDestination component2() {
        return this.destination;
    }

    @NotNull
    public final CmsItem copy(CmsLayout cmsLayout, CmsDestination cmsDestination) {
        return new CmsItem(cmsLayout, cmsDestination);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsItem)) {
            return false;
        }
        CmsItem cmsItem = (CmsItem) obj;
        if (Intrinsics.a(this.layout, cmsItem.layout) && Intrinsics.a(this.destination, cmsItem.destination)) {
            return true;
        }
        return false;
    }

    public final CmsDestination getDestination() {
        return this.destination;
    }

    public final CmsLayout getLayout() {
        return this.layout;
    }

    public int hashCode() {
        int hashCode;
        CmsLayout cmsLayout = this.layout;
        int i10 = 0;
        if (cmsLayout == null) {
            hashCode = 0;
        } else {
            hashCode = cmsLayout.hashCode();
        }
        int i11 = hashCode * 31;
        CmsDestination cmsDestination = this.destination;
        if (cmsDestination != null) {
            i10 = cmsDestination.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        return "CmsItem(layout=" + this.layout + ", destination=" + this.destination + ')';
    }
}
