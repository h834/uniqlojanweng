package com.fastretailing.data.navigation.entity;

import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PropertiesEr.kt */
@Metadata
/* loaded from: classes.dex */
public final class PropertiesEr {

    @b("brandId")
    private final String brandId;

    @b("__catalogVersion")
    private final String catalogVersion;
    private final String categoryId;

    @b("__cathyCreatedAt")
    private final String cathyCreatedAt;

    @b("__cathyDoc")
    private final String cathyDoc;

    @b("__cathyNode")
    private final String cathyNode;

    @b("__cathyUpdatedAt")
    private final String cathyUpdatedAt;

    @b("classesId")
    private final String classesId;

    @b("__configBrand")
    private final String configBrand;

    @b("__configLanguage")
    private final String configLanguage;

    @b("__configPreviewUrl")
    private final String configPreviewUrl;

    @b("__configRegion")
    private final String configRegion;

    @b("__configTarget")
    private final String configTarget;

    @b("languageId")
    private final String languageId;

    @b("levelId")
    private final String levelId;

    @b("Non global sync")
    private final String nonGlobalSync;

    @b("regionId")
    private final String regionId;

    @b("title")
    private final String title;

    @b("Version")
    private final String version;

    public PropertiesEr(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19) {
        this.cathyCreatedAt = str;
        this.languageId = str2;
        this.brandId = str3;
        this.catalogVersion = str4;
        this.cathyNode = str5;
        this.cathyUpdatedAt = str6;
        this.configBrand = str7;
        this.configLanguage = str8;
        this.configRegion = str9;
        this.configTarget = str10;
        this.levelId = str11;
        this.regionId = str12;
        this.title = str13;
        this.categoryId = str14;
        this.cathyDoc = str15;
        this.classesId = str16;
        this.configPreviewUrl = str17;
        this.nonGlobalSync = str18;
        this.version = str19;
    }

    public static /* synthetic */ PropertiesEr copy$default(PropertiesEr propertiesEr, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, int i10, Object obj) {
        String str20;
        String str21;
        String str22;
        String str23;
        String str24;
        String str25;
        String str26;
        String str27;
        String str28;
        String str29;
        String str30;
        String str31;
        String str32;
        String str33;
        String str34;
        String str35;
        String str36;
        String str37;
        String str38;
        if ((i10 & 1) != 0) {
            str20 = propertiesEr.cathyCreatedAt;
        } else {
            str20 = str;
        }
        if ((i10 & 2) != 0) {
            str21 = propertiesEr.languageId;
        } else {
            str21 = str2;
        }
        if ((i10 & 4) != 0) {
            str22 = propertiesEr.brandId;
        } else {
            str22 = str3;
        }
        if ((i10 & 8) != 0) {
            str23 = propertiesEr.catalogVersion;
        } else {
            str23 = str4;
        }
        if ((i10 & 16) != 0) {
            str24 = propertiesEr.cathyNode;
        } else {
            str24 = str5;
        }
        if ((i10 & 32) != 0) {
            str25 = propertiesEr.cathyUpdatedAt;
        } else {
            str25 = str6;
        }
        if ((i10 & 64) != 0) {
            str26 = propertiesEr.configBrand;
        } else {
            str26 = str7;
        }
        if ((i10 & 128) != 0) {
            str27 = propertiesEr.configLanguage;
        } else {
            str27 = str8;
        }
        if ((i10 & 256) != 0) {
            str28 = propertiesEr.configRegion;
        } else {
            str28 = str9;
        }
        if ((i10 & 512) != 0) {
            str29 = propertiesEr.configTarget;
        } else {
            str29 = str10;
        }
        if ((i10 & 1024) != 0) {
            str30 = propertiesEr.levelId;
        } else {
            str30 = str11;
        }
        if ((i10 & 2048) != 0) {
            str31 = propertiesEr.regionId;
        } else {
            str31 = str12;
        }
        if ((i10 & 4096) != 0) {
            str32 = propertiesEr.title;
        } else {
            str32 = str13;
        }
        if ((i10 & 8192) != 0) {
            str33 = propertiesEr.categoryId;
        } else {
            str33 = str14;
        }
        String str39 = str33;
        if ((i10 & 16384) != 0) {
            str34 = propertiesEr.cathyDoc;
        } else {
            str34 = str15;
        }
        String str40 = str34;
        if ((i10 & 32768) != 0) {
            str35 = propertiesEr.classesId;
        } else {
            str35 = str16;
        }
        String str41 = str35;
        if ((i10 & 65536) != 0) {
            str36 = propertiesEr.configPreviewUrl;
        } else {
            str36 = str17;
        }
        String str42 = str36;
        if ((i10 & 131072) != 0) {
            str37 = propertiesEr.nonGlobalSync;
        } else {
            str37 = str18;
        }
        if ((i10 & 262144) != 0) {
            str38 = propertiesEr.version;
        } else {
            str38 = str19;
        }
        return propertiesEr.copy(str20, str21, str22, str23, str24, str25, str26, str27, str28, str29, str30, str31, str32, str39, str40, str41, str42, str37, str38);
    }

    public final String component1() {
        return this.cathyCreatedAt;
    }

    public final String component10() {
        return this.configTarget;
    }

    public final String component11() {
        return this.levelId;
    }

    public final String component12() {
        return this.regionId;
    }

    public final String component13() {
        return this.title;
    }

    public final String component14() {
        return this.categoryId;
    }

    public final String component15() {
        return this.cathyDoc;
    }

    public final String component16() {
        return this.classesId;
    }

    public final String component17() {
        return this.configPreviewUrl;
    }

    public final String component18() {
        return this.nonGlobalSync;
    }

    public final String component19() {
        return this.version;
    }

    public final String component2() {
        return this.languageId;
    }

    public final String component3() {
        return this.brandId;
    }

    public final String component4() {
        return this.catalogVersion;
    }

    public final String component5() {
        return this.cathyNode;
    }

    public final String component6() {
        return this.cathyUpdatedAt;
    }

    public final String component7() {
        return this.configBrand;
    }

    public final String component8() {
        return this.configLanguage;
    }

    public final String component9() {
        return this.configRegion;
    }

    @NotNull
    public final PropertiesEr copy(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19) {
        return new PropertiesEr(str, str2, str3, str4, str5, str6, str7, str8, str9, str10, str11, str12, str13, str14, str15, str16, str17, str18, str19);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof PropertiesEr)) {
            return false;
        }
        PropertiesEr propertiesEr = (PropertiesEr) obj;
        if (Intrinsics.a(this.cathyCreatedAt, propertiesEr.cathyCreatedAt) && Intrinsics.a(this.languageId, propertiesEr.languageId) && Intrinsics.a(this.brandId, propertiesEr.brandId) && Intrinsics.a(this.catalogVersion, propertiesEr.catalogVersion) && Intrinsics.a(this.cathyNode, propertiesEr.cathyNode) && Intrinsics.a(this.cathyUpdatedAt, propertiesEr.cathyUpdatedAt) && Intrinsics.a(this.configBrand, propertiesEr.configBrand) && Intrinsics.a(this.configLanguage, propertiesEr.configLanguage) && Intrinsics.a(this.configRegion, propertiesEr.configRegion) && Intrinsics.a(this.configTarget, propertiesEr.configTarget) && Intrinsics.a(this.levelId, propertiesEr.levelId) && Intrinsics.a(this.regionId, propertiesEr.regionId) && Intrinsics.a(this.title, propertiesEr.title) && Intrinsics.a(this.categoryId, propertiesEr.categoryId) && Intrinsics.a(this.cathyDoc, propertiesEr.cathyDoc) && Intrinsics.a(this.classesId, propertiesEr.classesId) && Intrinsics.a(this.configPreviewUrl, propertiesEr.configPreviewUrl) && Intrinsics.a(this.nonGlobalSync, propertiesEr.nonGlobalSync) && Intrinsics.a(this.version, propertiesEr.version)) {
            return true;
        }
        return false;
    }

    public final String getBrandId() {
        return this.brandId;
    }

    public final String getCatalogVersion() {
        return this.catalogVersion;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final String getCathyCreatedAt() {
        return this.cathyCreatedAt;
    }

    public final String getCathyDoc() {
        return this.cathyDoc;
    }

    public final String getCathyNode() {
        return this.cathyNode;
    }

    public final String getCathyUpdatedAt() {
        return this.cathyUpdatedAt;
    }

    public final String getClassesId() {
        return this.classesId;
    }

    public final String getConfigBrand() {
        return this.configBrand;
    }

    public final String getConfigLanguage() {
        return this.configLanguage;
    }

    public final String getConfigPreviewUrl() {
        return this.configPreviewUrl;
    }

    public final String getConfigRegion() {
        return this.configRegion;
    }

    public final String getConfigTarget() {
        return this.configTarget;
    }

    public final String getLanguageId() {
        return this.languageId;
    }

    public final String getLevelId() {
        return this.levelId;
    }

    public final String getNonGlobalSync() {
        return this.nonGlobalSync;
    }

    public final String getRegionId() {
        return this.regionId;
    }

    public final String getTitle() {
        return this.title;
    }

    public final String getVersion() {
        return this.version;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        int hashCode16;
        int hashCode17;
        int hashCode18;
        String str = this.cathyCreatedAt;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.languageId;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.brandId;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.catalogVersion;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.cathyNode;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.cathyUpdatedAt;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str7 = this.configBrand;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str8 = this.configLanguage;
        if (str8 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str8.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str9 = this.configRegion;
        if (str9 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str9.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str10 = this.configTarget;
        if (str10 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str10.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str11 = this.levelId;
        if (str11 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str11.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str12 = this.regionId;
        if (str12 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str12.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        String str13 = this.title;
        if (str13 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str13.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str14 = this.categoryId;
        if (str14 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str14.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        String str15 = this.cathyDoc;
        if (str15 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str15.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        String str16 = this.classesId;
        if (str16 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str16.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str17 = this.configPreviewUrl;
        if (str17 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str17.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        String str18 = this.nonGlobalSync;
        if (str18 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = str18.hashCode();
        }
        int i28 = (i27 + hashCode18) * 31;
        String str19 = this.version;
        if (str19 != null) {
            i10 = str19.hashCode();
        }
        return i28 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("PropertiesEr(cathyCreatedAt=");
        sb2.append(this.cathyCreatedAt);
        sb2.append(", languageId=");
        sb2.append(this.languageId);
        sb2.append(", brandId=");
        sb2.append(this.brandId);
        sb2.append(", catalogVersion=");
        sb2.append(this.catalogVersion);
        sb2.append(", cathyNode=");
        sb2.append(this.cathyNode);
        sb2.append(", cathyUpdatedAt=");
        sb2.append(this.cathyUpdatedAt);
        sb2.append(", configBrand=");
        sb2.append(this.configBrand);
        sb2.append(", configLanguage=");
        sb2.append(this.configLanguage);
        sb2.append(", configRegion=");
        sb2.append(this.configRegion);
        sb2.append(", configTarget=");
        sb2.append(this.configTarget);
        sb2.append(", levelId=");
        sb2.append(this.levelId);
        sb2.append(", regionId=");
        sb2.append(this.regionId);
        sb2.append(", title=");
        sb2.append(this.title);
        sb2.append(", categoryId=");
        sb2.append(this.categoryId);
        sb2.append(", cathyDoc=");
        sb2.append(this.cathyDoc);
        sb2.append(", classesId=");
        sb2.append(this.classesId);
        sb2.append(", configPreviewUrl=");
        sb2.append(this.configPreviewUrl);
        sb2.append(", nonGlobalSync=");
        sb2.append(this.nonGlobalSync);
        sb2.append(", version=");
        return androidx.activity.b.h(sb2, this.version, ')');
    }
}
