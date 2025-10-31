package com.fastretailing.data.cms.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsProductIdsAndColors.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsProductIdsAndColors {

    /* renamed from: default, reason: not valid java name */
    @b("default")
    private final List<String> f1default;

    @b("deprioritized")
    private final List<String> deprioritized;

    @b("prioritized")
    private final List<String> prioritized;

    public CmsProductIdsAndColors(List<String> list, List<String> list2, List<String> list3) {
        this.prioritized = list;
        this.f1default = list2;
        this.deprioritized = list3;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsProductIdsAndColors copy$default(CmsProductIdsAndColors cmsProductIdsAndColors, List list, List list2, List list3, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = cmsProductIdsAndColors.prioritized;
        }
        if ((i10 & 2) != 0) {
            list2 = cmsProductIdsAndColors.f1default;
        }
        if ((i10 & 4) != 0) {
            list3 = cmsProductIdsAndColors.deprioritized;
        }
        return cmsProductIdsAndColors.copy(list, list2, list3);
    }

    public final List<String> component1() {
        return this.prioritized;
    }

    public final List<String> component2() {
        return this.f1default;
    }

    public final List<String> component3() {
        return this.deprioritized;
    }

    @NotNull
    public final CmsProductIdsAndColors copy(List<String> list, List<String> list2, List<String> list3) {
        return new CmsProductIdsAndColors(list, list2, list3);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsProductIdsAndColors)) {
            return false;
        }
        CmsProductIdsAndColors cmsProductIdsAndColors = (CmsProductIdsAndColors) obj;
        if (Intrinsics.a(this.prioritized, cmsProductIdsAndColors.prioritized) && Intrinsics.a(this.f1default, cmsProductIdsAndColors.f1default) && Intrinsics.a(this.deprioritized, cmsProductIdsAndColors.deprioritized)) {
            return true;
        }
        return false;
    }

    public final List<String> getDefault() {
        return this.f1default;
    }

    public final List<String> getDeprioritized() {
        return this.deprioritized;
    }

    public final List<String> getPrioritized() {
        return this.prioritized;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        List<String> list = this.prioritized;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        List<String> list2 = this.f1default;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<String> list3 = this.deprioritized;
        if (list3 != null) {
            i10 = list3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsProductIdsAndColors(prioritized=");
        sb2.append(this.prioritized);
        sb2.append(", default=");
        sb2.append(this.f1default);
        sb2.append(", deprioritized=");
        return x.j(sb2, this.deprioritized, ')');
    }
}
