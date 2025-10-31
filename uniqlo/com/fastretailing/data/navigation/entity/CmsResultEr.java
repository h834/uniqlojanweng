package com.fastretailing.data.navigation.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import zr.b0;

/* compiled from: CmsResultEr.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsResultEr {

    @b("body")
    private final List<CmsBodyEr> body;

    @b("categoryPath")
    private final List<CategoryPathEr> categoryPath;

    @b("properties")
    private final PropertiesEr propertiesEr;

    public CmsResultEr(List<CmsBodyEr> list, PropertiesEr propertiesEr, List<CategoryPathEr> list2) {
        this.body = list;
        this.propertiesEr = propertiesEr;
        this.categoryPath = list2;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsResultEr copy$default(CmsResultEr cmsResultEr, List list, PropertiesEr propertiesEr, List list2, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = cmsResultEr.body;
        }
        if ((i10 & 2) != 0) {
            propertiesEr = cmsResultEr.propertiesEr;
        }
        if ((i10 & 4) != 0) {
            list2 = cmsResultEr.categoryPath;
        }
        return cmsResultEr.copy(list, propertiesEr, list2);
    }

    public final List<CmsBodyEr> component1() {
        return this.body;
    }

    public final PropertiesEr component2() {
        return this.propertiesEr;
    }

    public final List<CategoryPathEr> component3() {
        return this.categoryPath;
    }

    @NotNull
    public final CmsResultEr copy(List<CmsBodyEr> list, PropertiesEr propertiesEr, List<CategoryPathEr> list2) {
        return new CmsResultEr(list, propertiesEr, list2);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsResultEr)) {
            return false;
        }
        CmsResultEr cmsResultEr = (CmsResultEr) obj;
        if (Intrinsics.a(this.body, cmsResultEr.body) && Intrinsics.a(this.propertiesEr, cmsResultEr.propertiesEr) && Intrinsics.a(this.categoryPath, cmsResultEr.categoryPath)) {
            return true;
        }
        return false;
    }

    public final List<CmsBodyEr> getBody() {
        return this.body;
    }

    public final List<CategoryPathEr> getCategoryPath() {
        return this.categoryPath;
    }

    public final PropertiesEr getPropertiesEr() {
        return this.propertiesEr;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        List<CmsBodyEr> list = this.body;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        PropertiesEr propertiesEr = this.propertiesEr;
        if (propertiesEr == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = propertiesEr.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<CategoryPathEr> list2 = this.categoryPath;
        if (list2 != null) {
            i10 = list2.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsResultEr(body=");
        sb2.append(this.body);
        sb2.append(", propertiesEr=");
        sb2.append(this.propertiesEr);
        sb2.append(", categoryPath=");
        return x.j(sb2, this.categoryPath, ')');
    }

    public CmsResultEr() {
        this(b0.f39229a, null, null);
    }
}
