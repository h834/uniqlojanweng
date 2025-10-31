package com.fastretailing.data.cms.entity;

import a2.p;
import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoResult.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoResult {

    @b("body")
    @NotNull
    private final List<CmsInfoBody> body;

    @b("categoryPath")
    @NotNull
    private final List<CmsInfoCategoryPath> categoryPath;

    @b("properties")
    @NotNull
    private final CmsInfoProperties properties;

    public CmsInfoResult(@NotNull CmsInfoProperties properties, @NotNull List<CmsInfoBody> body, @NotNull List<CmsInfoCategoryPath> categoryPath) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(categoryPath, "categoryPath");
        this.properties = properties;
        this.body = body;
        this.categoryPath = categoryPath;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsInfoResult copy$default(CmsInfoResult cmsInfoResult, CmsInfoProperties cmsInfoProperties, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            cmsInfoProperties = cmsInfoResult.properties;
        }
        if ((i10 & 2) != 0) {
            list = cmsInfoResult.body;
        }
        if ((i10 & 4) != 0) {
            list2 = cmsInfoResult.categoryPath;
        }
        return cmsInfoResult.copy(cmsInfoProperties, list, list2);
    }

    @NotNull
    public final CmsInfoProperties component1() {
        return this.properties;
    }

    @NotNull
    public final List<CmsInfoBody> component2() {
        return this.body;
    }

    @NotNull
    public final List<CmsInfoCategoryPath> component3() {
        return this.categoryPath;
    }

    @NotNull
    public final CmsInfoResult copy(@NotNull CmsInfoProperties properties, @NotNull List<CmsInfoBody> body, @NotNull List<CmsInfoCategoryPath> categoryPath) {
        Intrinsics.checkNotNullParameter(properties, "properties");
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(categoryPath, "categoryPath");
        return new CmsInfoResult(properties, body, categoryPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfoResult)) {
            return false;
        }
        CmsInfoResult cmsInfoResult = (CmsInfoResult) obj;
        if (Intrinsics.a(this.properties, cmsInfoResult.properties) && Intrinsics.a(this.body, cmsInfoResult.body) && Intrinsics.a(this.categoryPath, cmsInfoResult.categoryPath)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<CmsInfoBody> getBody() {
        return this.body;
    }

    @NotNull
    public final List<CmsInfoCategoryPath> getCategoryPath() {
        return this.categoryPath;
    }

    @NotNull
    public final CmsInfoProperties getProperties() {
        return this.properties;
    }

    public int hashCode() {
        return this.categoryPath.hashCode() + p.c(this.body, this.properties.hashCode() * 31, 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsInfoResult(properties=");
        sb2.append(this.properties);
        sb2.append(", body=");
        sb2.append(this.body);
        sb2.append(", categoryPath=");
        return x.j(sb2, this.categoryPath, ')');
    }
}
