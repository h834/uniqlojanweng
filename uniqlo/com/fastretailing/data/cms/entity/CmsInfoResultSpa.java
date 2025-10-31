package com.fastretailing.data.cms.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: CmsInfoResultSpa.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoResultSpa {

    @b("body")
    @NotNull
    private final List<CmsInfoBodySpa> body;

    @b("categoryPath")
    @NotNull
    private final List<CmsInfoCategoryPath> categoryPath;

    public CmsInfoResultSpa(@NotNull List<CmsInfoBodySpa> body, @NotNull List<CmsInfoCategoryPath> categoryPath) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(categoryPath, "categoryPath");
        this.body = body;
        this.categoryPath = categoryPath;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsInfoResultSpa copy$default(CmsInfoResultSpa cmsInfoResultSpa, List list, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = cmsInfoResultSpa.body;
        }
        if ((i10 & 2) != 0) {
            list2 = cmsInfoResultSpa.categoryPath;
        }
        return cmsInfoResultSpa.copy(list, list2);
    }

    @NotNull
    public final List<CmsInfoBodySpa> component1() {
        return this.body;
    }

    @NotNull
    public final List<CmsInfoCategoryPath> component2() {
        return this.categoryPath;
    }

    @NotNull
    public final CmsInfoResultSpa copy(@NotNull List<CmsInfoBodySpa> body, @NotNull List<CmsInfoCategoryPath> categoryPath) {
        Intrinsics.checkNotNullParameter(body, "body");
        Intrinsics.checkNotNullParameter(categoryPath, "categoryPath");
        return new CmsInfoResultSpa(body, categoryPath);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfoResultSpa)) {
            return false;
        }
        CmsInfoResultSpa cmsInfoResultSpa = (CmsInfoResultSpa) obj;
        if (Intrinsics.a(this.body, cmsInfoResultSpa.body) && Intrinsics.a(this.categoryPath, cmsInfoResultSpa.categoryPath)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<CmsInfoBodySpa> getBody() {
        return this.body;
    }

    @NotNull
    public final List<CmsInfoCategoryPath> getCategoryPath() {
        return this.categoryPath;
    }

    public int hashCode() {
        return this.categoryPath.hashCode() + (this.body.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsInfoResultSpa(body=");
        sb2.append(this.body);
        sb2.append(", categoryPath=");
        return x.j(sb2, this.categoryPath, ')');
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public CmsInfoResultSpa() {
        this(r0, r0);
        b0 b0Var = b0.f39229a;
    }
}
