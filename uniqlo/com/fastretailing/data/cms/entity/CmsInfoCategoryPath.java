package com.fastretailing.data.cms.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoCategoryPath.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoCategoryPath {

    @b("name")
    @NotNull
    private final String name;

    public CmsInfoCategoryPath(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        this.name = name;
    }

    public static /* synthetic */ CmsInfoCategoryPath copy$default(CmsInfoCategoryPath cmsInfoCategoryPath, String str, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsInfoCategoryPath.name;
        }
        return cmsInfoCategoryPath.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final CmsInfoCategoryPath copy(@NotNull String name) {
        Intrinsics.checkNotNullParameter(name, "name");
        return new CmsInfoCategoryPath(name);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof CmsInfoCategoryPath) && Intrinsics.a(this.name, ((CmsInfoCategoryPath) obj).name)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    @NotNull
    public String toString() {
        return androidx.activity.b.h(new StringBuilder("CmsInfoCategoryPath(name="), this.name, ')');
    }
}
