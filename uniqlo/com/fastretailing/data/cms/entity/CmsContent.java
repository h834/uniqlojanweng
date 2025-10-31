package com.fastretailing.data.cms.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsContent.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsContent {

    @b("content")
    private final List<CmsSection> content;

    public CmsContent(List<CmsSection> list) {
        this.content = list;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsContent copy$default(CmsContent cmsContent, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = cmsContent.content;
        }
        return cmsContent.copy(list);
    }

    public final List<CmsSection> component1() {
        return this.content;
    }

    @NotNull
    public final CmsContent copy(List<CmsSection> list) {
        return new CmsContent(list);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CmsContent) && Intrinsics.a(this.content, ((CmsContent) obj).content)) {
            return true;
        }
        return false;
    }

    public final List<CmsSection> getContent() {
        return this.content;
    }

    public int hashCode() {
        List<CmsSection> list = this.content;
        if (list == null) {
            return 0;
        }
        return list.hashCode();
    }

    @NotNull
    public String toString() {
        return x.j(new StringBuilder("CmsContent(content="), this.content, ')');
    }
}
