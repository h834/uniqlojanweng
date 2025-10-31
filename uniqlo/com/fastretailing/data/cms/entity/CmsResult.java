package com.fastretailing.data.cms.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsResult {

    @b("sections")
    private final List<CmsSection> sections;

    public CmsResult(List<CmsSection> list) {
        this.sections = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsResult copy$default(CmsResult cmsResult, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = cmsResult.sections;
        }
        return cmsResult.copy(list);
    }

    public final List<CmsSection> component1() {
        return this.sections;
    }

    @NotNull
    public final CmsResult copy(List<CmsSection> list) {
        return new CmsResult(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CmsResult) && Intrinsics.a(this.sections, ((CmsResult) obj).sections)) {
            return true;
        }
        return false;
    }

    public final List<CmsSection> getSections() {
        return this.sections;
    }

    public int hashCode() {
        List<CmsSection> list = this.sections;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return x.j(new StringBuilder("CmsResult(sections="), this.sections, ')');
    }
}
