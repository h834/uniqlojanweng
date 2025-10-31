package com.fastretailing.data.cms.entity;

import a0.a;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsInfoProperties.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsInfoProperties {

    @b("brandId")
    @NotNull
    private final String brandId;

    @b("categoryId")
    @NotNull
    private final String categoryId;

    @b("classesId")
    @NotNull
    private final String classesId;

    @b("genderId")
    @NotNull
    private final String genderId;

    @b("gendersId")
    @NotNull
    private final String gendersId;

    @b("levelId")
    @NotNull
    private final String levelId;

    @b("title")
    @NotNull
    private final String title;

    public CmsInfoProperties(@NotNull String brandId, @NotNull String levelId, @NotNull String gendersId, @NotNull String classesId, @NotNull String title, @NotNull String categoryId, @NotNull String genderId) {
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(levelId, "levelId");
        Intrinsics.checkNotNullParameter(gendersId, "gendersId");
        Intrinsics.checkNotNullParameter(classesId, "classesId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(genderId, "genderId");
        this.brandId = brandId;
        this.levelId = levelId;
        this.gendersId = gendersId;
        this.classesId = classesId;
        this.title = title;
        this.categoryId = categoryId;
        this.genderId = genderId;
    }

    public static /* synthetic */ CmsInfoProperties copy$default(CmsInfoProperties cmsInfoProperties, String str, String str2, String str3, String str4, String str5, String str6, String str7, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsInfoProperties.brandId;
        }
        if ((i10 & 2) != 0) {
            str2 = cmsInfoProperties.levelId;
        }
        String str8 = str2;
        if ((i10 & 4) != 0) {
            str3 = cmsInfoProperties.gendersId;
        }
        String str9 = str3;
        if ((i10 & 8) != 0) {
            str4 = cmsInfoProperties.classesId;
        }
        String str10 = str4;
        if ((i10 & 16) != 0) {
            str5 = cmsInfoProperties.title;
        }
        String str11 = str5;
        if ((i10 & 32) != 0) {
            str6 = cmsInfoProperties.categoryId;
        }
        String str12 = str6;
        if ((i10 & 64) != 0) {
            str7 = cmsInfoProperties.genderId;
        }
        return cmsInfoProperties.copy(str, str8, str9, str10, str11, str12, str7);
    }

    @NotNull
    public final String component1() {
        return this.brandId;
    }

    @NotNull
    public final String component2() {
        return this.levelId;
    }

    @NotNull
    public final String component3() {
        return this.gendersId;
    }

    @NotNull
    public final String component4() {
        return this.classesId;
    }

    @NotNull
    public final String component5() {
        return this.title;
    }

    @NotNull
    public final String component6() {
        return this.categoryId;
    }

    @NotNull
    public final String component7() {
        return this.genderId;
    }

    @NotNull
    public final CmsInfoProperties copy(@NotNull String brandId, @NotNull String levelId, @NotNull String gendersId, @NotNull String classesId, @NotNull String title, @NotNull String categoryId, @NotNull String genderId) {
        Intrinsics.checkNotNullParameter(brandId, "brandId");
        Intrinsics.checkNotNullParameter(levelId, "levelId");
        Intrinsics.checkNotNullParameter(gendersId, "gendersId");
        Intrinsics.checkNotNullParameter(classesId, "classesId");
        Intrinsics.checkNotNullParameter(title, "title");
        Intrinsics.checkNotNullParameter(categoryId, "categoryId");
        Intrinsics.checkNotNullParameter(genderId, "genderId");
        return new CmsInfoProperties(brandId, levelId, gendersId, classesId, title, categoryId, genderId);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsInfoProperties)) {
            return false;
        }
        CmsInfoProperties cmsInfoProperties = (CmsInfoProperties) obj;
        if (Intrinsics.a(this.brandId, cmsInfoProperties.brandId) && Intrinsics.a(this.levelId, cmsInfoProperties.levelId) && Intrinsics.a(this.gendersId, cmsInfoProperties.gendersId) && Intrinsics.a(this.classesId, cmsInfoProperties.classesId) && Intrinsics.a(this.title, cmsInfoProperties.title) && Intrinsics.a(this.categoryId, cmsInfoProperties.categoryId) && Intrinsics.a(this.genderId, cmsInfoProperties.genderId)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final String getBrandId() {
        return this.brandId;
    }

    @NotNull
    public final String getCategoryId() {
        return this.categoryId;
    }

    @NotNull
    public final String getClassesId() {
        return this.classesId;
    }

    @NotNull
    public final String getGenderId() {
        return this.genderId;
    }

    @NotNull
    public final String getGendersId() {
        return this.gendersId;
    }

    @NotNull
    public final String getLevelId() {
        return this.levelId;
    }

    @NotNull
    public final String getTitle() {
        return this.title;
    }

    public int hashCode() {
        return this.genderId.hashCode() + a.d(this.categoryId, a.d(this.title, a.d(this.classesId, a.d(this.gendersId, a.d(this.levelId, this.brandId.hashCode() * 31, 31), 31), 31), 31), 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsInfoProperties(brandId=");
        sb2.append(this.brandId);
        sb2.append(", levelId=");
        sb2.append(this.levelId);
        sb2.append(", gendersId=");
        sb2.append(this.gendersId);
        sb2.append(", classesId=");
        sb2.append(this.classesId);
        sb2.append(", title=");
        sb2.append(this.title);
        sb2.append(", categoryId=");
        sb2.append(this.categoryId);
        sb2.append(", genderId=");
        return androidx.activity.b.h(sb2, this.genderId, ')');
    }
}
