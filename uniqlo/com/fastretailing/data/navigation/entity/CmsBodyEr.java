package com.fastretailing.data.navigation.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsBodyEr.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsBodyEr {

    @b("baby")
    private final List<CmsContentEr> baby;

    @b("categoryId")
    private final String categoryId;

    @b("contentsArea")
    private final List<CmsContentEr> contentsArea;

    @b("gaCategory")
    private final String gaCategory;

    @b("kids")
    private final List<CmsContentEr> kids;

    @b("kidsBaby")
    private final List<CmsContentEr> kidsBaby;

    @b("lineupArea")
    private final List<CmsContentEr> lineupArea;

    @b("men")
    private final List<CmsContentEr> men;

    @b("topArea")
    private final List<CmsContentEr> topArea;

    @b("_type")
    private final CmsContentType type;

    @b("women")
    private final List<CmsContentEr> women;

    public CmsBodyEr(CmsContentType cmsContentType, List<CmsContentEr> list, List<CmsContentEr> list2, List<CmsContentEr> list3, List<CmsContentEr> list4, List<CmsContentEr> list5, String str, String str2, List<CmsContentEr> list6, List<CmsContentEr> list7, List<CmsContentEr> list8) {
        this.type = cmsContentType;
        this.baby = list;
        this.kids = list2;
        this.kidsBaby = list3;
        this.men = list4;
        this.women = list5;
        this.categoryId = str;
        this.gaCategory = str2;
        this.topArea = list6;
        this.lineupArea = list7;
        this.contentsArea = list8;
    }

    public static /* synthetic */ CmsBodyEr copy$default(CmsBodyEr cmsBodyEr, CmsContentType cmsContentType, List list, List list2, List list3, List list4, List list5, String str, String str2, List list6, List list7, List list8, int i10, Object obj) {
        CmsContentType cmsContentType2;
        List list9;
        List list10;
        List list11;
        List list12;
        List list13;
        String str3;
        String str4;
        List list14;
        List list15;
        List list16;
        if ((i10 & 1) != 0) {
            cmsContentType2 = cmsBodyEr.type;
        } else {
            cmsContentType2 = cmsContentType;
        }
        if ((i10 & 2) != 0) {
            list9 = cmsBodyEr.baby;
        } else {
            list9 = list;
        }
        if ((i10 & 4) != 0) {
            list10 = cmsBodyEr.kids;
        } else {
            list10 = list2;
        }
        if ((i10 & 8) != 0) {
            list11 = cmsBodyEr.kidsBaby;
        } else {
            list11 = list3;
        }
        if ((i10 & 16) != 0) {
            list12 = cmsBodyEr.men;
        } else {
            list12 = list4;
        }
        if ((i10 & 32) != 0) {
            list13 = cmsBodyEr.women;
        } else {
            list13 = list5;
        }
        if ((i10 & 64) != 0) {
            str3 = cmsBodyEr.categoryId;
        } else {
            str3 = str;
        }
        if ((i10 & 128) != 0) {
            str4 = cmsBodyEr.gaCategory;
        } else {
            str4 = str2;
        }
        if ((i10 & 256) != 0) {
            list14 = cmsBodyEr.topArea;
        } else {
            list14 = list6;
        }
        if ((i10 & 512) != 0) {
            list15 = cmsBodyEr.lineupArea;
        } else {
            list15 = list7;
        }
        if ((i10 & 1024) != 0) {
            list16 = cmsBodyEr.contentsArea;
        } else {
            list16 = list8;
        }
        return cmsBodyEr.copy(cmsContentType2, list9, list10, list11, list12, list13, str3, str4, list14, list15, list16);
    }

    public final CmsContentType component1() {
        return this.type;
    }

    public final List<CmsContentEr> component10() {
        return this.lineupArea;
    }

    public final List<CmsContentEr> component11() {
        return this.contentsArea;
    }

    public final List<CmsContentEr> component2() {
        return this.baby;
    }

    public final List<CmsContentEr> component3() {
        return this.kids;
    }

    public final List<CmsContentEr> component4() {
        return this.kidsBaby;
    }

    public final List<CmsContentEr> component5() {
        return this.men;
    }

    public final List<CmsContentEr> component6() {
        return this.women;
    }

    public final String component7() {
        return this.categoryId;
    }

    public final String component8() {
        return this.gaCategory;
    }

    public final List<CmsContentEr> component9() {
        return this.topArea;
    }

    @NotNull
    public final CmsBodyEr copy(CmsContentType cmsContentType, List<CmsContentEr> list, List<CmsContentEr> list2, List<CmsContentEr> list3, List<CmsContentEr> list4, List<CmsContentEr> list5, String str, String str2, List<CmsContentEr> list6, List<CmsContentEr> list7, List<CmsContentEr> list8) {
        return new CmsBodyEr(cmsContentType, list, list2, list3, list4, list5, str, str2, list6, list7, list8);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsBodyEr)) {
            return false;
        }
        CmsBodyEr cmsBodyEr = (CmsBodyEr) obj;
        if (this.type == cmsBodyEr.type && Intrinsics.a(this.baby, cmsBodyEr.baby) && Intrinsics.a(this.kids, cmsBodyEr.kids) && Intrinsics.a(this.kidsBaby, cmsBodyEr.kidsBaby) && Intrinsics.a(this.men, cmsBodyEr.men) && Intrinsics.a(this.women, cmsBodyEr.women) && Intrinsics.a(this.categoryId, cmsBodyEr.categoryId) && Intrinsics.a(this.gaCategory, cmsBodyEr.gaCategory) && Intrinsics.a(this.topArea, cmsBodyEr.topArea) && Intrinsics.a(this.lineupArea, cmsBodyEr.lineupArea) && Intrinsics.a(this.contentsArea, cmsBodyEr.contentsArea)) {
            return true;
        }
        return false;
    }

    public final List<CmsContentEr> getBaby() {
        return this.baby;
    }

    public final String getCategoryId() {
        return this.categoryId;
    }

    public final List<CmsContentEr> getContentsArea() {
        return this.contentsArea;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final List<CmsContentEr> getKids() {
        return this.kids;
    }

    public final List<CmsContentEr> getKidsBaby() {
        return this.kidsBaby;
    }

    public final List<CmsContentEr> getLineupArea() {
        return this.lineupArea;
    }

    public final List<CmsContentEr> getMen() {
        return this.men;
    }

    public final List<CmsContentEr> getTopArea() {
        return this.topArea;
    }

    public final CmsContentType getType() {
        return this.type;
    }

    public final List<CmsContentEr> getWomen() {
        return this.women;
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
        CmsContentType cmsContentType = this.type;
        int i10 = 0;
        if (cmsContentType == null) {
            hashCode = 0;
        } else {
            hashCode = cmsContentType.hashCode();
        }
        int i11 = hashCode * 31;
        List<CmsContentEr> list = this.baby;
        if (list == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        List<CmsContentEr> list2 = this.kids;
        if (list2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<CmsContentEr> list3 = this.kidsBaby;
        if (list3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        List<CmsContentEr> list4 = this.men;
        if (list4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = list4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<CmsContentEr> list5 = this.women;
        if (list5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list5.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str = this.categoryId;
        if (str == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str2 = this.gaCategory;
        if (str2 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str2.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        List<CmsContentEr> list6 = this.topArea;
        if (list6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = list6.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        List<CmsContentEr> list7 = this.lineupArea;
        if (list7 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = list7.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        List<CmsContentEr> list8 = this.contentsArea;
        if (list8 != null) {
            i10 = list8.hashCode();
        }
        return i20 + i10;
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsBodyEr(type=");
        sb2.append(this.type);
        sb2.append(", baby=");
        sb2.append(this.baby);
        sb2.append(", kids=");
        sb2.append(this.kids);
        sb2.append(", kidsBaby=");
        sb2.append(this.kidsBaby);
        sb2.append(", men=");
        sb2.append(this.men);
        sb2.append(", women=");
        sb2.append(this.women);
        sb2.append(", categoryId=");
        sb2.append(this.categoryId);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", topArea=");
        sb2.append(this.topArea);
        sb2.append(", lineupArea=");
        sb2.append(this.lineupArea);
        sb2.append(", contentsArea=");
        return x.j(sb2, this.contentsArea, ')');
    }
}
