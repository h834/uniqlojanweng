package com.fastretailing.data.cms.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsSection.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsSection {

    @b("items")
    private final List<CmsItem> items;

    @b("layoutType")
    private final CmsLayoutType layoutType;

    public CmsSection(CmsLayoutType cmsLayoutType, List<CmsItem> list) {
        this.layoutType = cmsLayoutType;
        this.items = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsSection copy$default(CmsSection cmsSection, CmsLayoutType cmsLayoutType, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cmsLayoutType = cmsSection.layoutType;
        }
        if ((i10 & 2) != 0) {
            list = cmsSection.items;
        }
        return cmsSection.copy(cmsLayoutType, list);
    }

    public final CmsLayoutType component1() {
        return this.layoutType;
    }

    public final List<CmsItem> component2() {
        return this.items;
    }

    @NotNull
    public final CmsSection copy(CmsLayoutType cmsLayoutType, List<CmsItem> list) {
        return new CmsSection(cmsLayoutType, list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsSection)) {
            return false;
        }
        CmsSection cmsSection = (CmsSection) obj;
        if (this.layoutType == cmsSection.layoutType && Intrinsics.a(this.items, cmsSection.items)) {
            return true;
        }
        return false;
    }

    public final List<CmsItem> getItems() {
        return this.items;
    }

    public final CmsLayoutType getLayoutType() {
        return this.layoutType;
    }

    public int hashCode() {
        int hashCode;
        CmsLayoutType cmsLayoutType = this.layoutType;
        int i10 = 0;
        if (cmsLayoutType == null) {
            hashCode = 0;
        } else {
            hashCode = cmsLayoutType.hashCode();
        }
        int i11 = hashCode * 31;
        List<CmsItem> list = this.items;
        if (list != null) {
            i10 = list.hashCode();
        }
        return i11 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsSection(layoutType=");
        sb2.append(this.layoutType);
        sb2.append(", items=");
        return x.j(sb2, this.items, ')');
    }
}
