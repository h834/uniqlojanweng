package com.fastretailing.data.cms.entity;

import a0.f;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoResultSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoResultSpaList {
    private final boolean forMessageResult;
    private final List<CmsInfoResultSpa> list;

    public CmsInfoResultSpaList(List<CmsInfoResultSpa> list, boolean z10) {
        this.list = list;
        this.forMessageResult = z10;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsInfoResultSpaList copy$default(CmsInfoResultSpaList cmsInfoResultSpaList, List list, boolean z10, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = cmsInfoResultSpaList.list;
        }
        if ((i10 & 2) != 0) {
            z10 = cmsInfoResultSpaList.forMessageResult;
        }
        return cmsInfoResultSpaList.copy(list, z10);
    }

    public final List<CmsInfoResultSpa> component1() {
        return this.list;
    }

    public final boolean component2() {
        return this.forMessageResult;
    }

    @NotNull
    public final CmsInfoResultSpaList copy(List<CmsInfoResultSpa> list, boolean z10) {
        return new CmsInfoResultSpaList(list, z10);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfoResultSpaList)) {
            return false;
        }
        CmsInfoResultSpaList cmsInfoResultSpaList = (CmsInfoResultSpaList) obj;
        if (Intrinsics.a(this.list, cmsInfoResultSpaList.list) && this.forMessageResult == cmsInfoResultSpaList.forMessageResult) {
            return true;
        }
        return false;
    }

    public final boolean getForMessageResult() {
        return this.forMessageResult;
    }

    public final List<CmsInfoResultSpa> getList() {
        return this.list;
    }

    public int hashCode() {
        int hashCode;
        List<CmsInfoResultSpa> list = this.list;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        return Boolean.hashCode(this.forMessageResult) + (hashCode * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsInfoResultSpaList(list=");
        sb2.append(this.list);
        sb2.append(", forMessageResult=");
        return f.l(sb2, this.forMessageResult, ')');
    }

    public /* synthetic */ CmsInfoResultSpaList(List list, boolean z10, int i10, DefaultConstructorMarker defaultConstructorMarker) {
        this(list, (i10 & 2) != 0 ? false : z10);
    }
}
