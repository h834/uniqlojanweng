package com.fastretailing.data.cms.entity;

import ag.x;
import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsMembershipBanner.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsMembershipBannerContent {

    @b("children")
    @NotNull
    private final List<CmsImageSpa> children;

    @b("gaCategory")
    private final String gaCategory;

    @b("gaLabel")
    private final String gaLabel;

    @b("target")
    private final String target;

    @b("_type")
    private final String type;

    @b("url")
    private final String url;

    public CmsMembershipBannerContent(String str, String str2, String str3, String str4, String str5, @NotNull List<CmsImageSpa> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        this.type = str;
        this.url = str2;
        this.target = str3;
        this.gaCategory = str4;
        this.gaLabel = str5;
        this.children = children;
    }

    public static /* synthetic */ CmsMembershipBannerContent copy$default(CmsMembershipBannerContent cmsMembershipBannerContent, String str, String str2, String str3, String str4, String str5, List list, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = cmsMembershipBannerContent.type;
        }
        if ((i10 & 2) != 0) {
            str2 = cmsMembershipBannerContent.url;
        }
        String str6 = str2;
        if ((i10 & 4) != 0) {
            str3 = cmsMembershipBannerContent.target;
        }
        String str7 = str3;
        if ((i10 & 8) != 0) {
            str4 = cmsMembershipBannerContent.gaCategory;
        }
        String str8 = str4;
        if ((i10 & 16) != 0) {
            str5 = cmsMembershipBannerContent.gaLabel;
        }
        String str9 = str5;
        if ((i10 & 32) != 0) {
            list = cmsMembershipBannerContent.children;
        }
        return cmsMembershipBannerContent.copy(str, str6, str7, str8, str9, list);
    }

    public final String component1() {
        return this.type;
    }

    public final String component2() {
        return this.url;
    }

    public final String component3() {
        return this.target;
    }

    public final String component4() {
        return this.gaCategory;
    }

    public final String component5() {
        return this.gaLabel;
    }

    @NotNull
    public final List<CmsImageSpa> component6() {
        return this.children;
    }

    @NotNull
    public final CmsMembershipBannerContent copy(String str, String str2, String str3, String str4, String str5, @NotNull List<CmsImageSpa> children) {
        Intrinsics.checkNotNullParameter(children, "children");
        return new CmsMembershipBannerContent(str, str2, str3, str4, str5, children);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsMembershipBannerContent)) {
            return false;
        }
        CmsMembershipBannerContent cmsMembershipBannerContent = (CmsMembershipBannerContent) obj;
        if (Intrinsics.a(this.type, cmsMembershipBannerContent.type) && Intrinsics.a(this.url, cmsMembershipBannerContent.url) && Intrinsics.a(this.target, cmsMembershipBannerContent.target) && Intrinsics.a(this.gaCategory, cmsMembershipBannerContent.gaCategory) && Intrinsics.a(this.gaLabel, cmsMembershipBannerContent.gaLabel) && Intrinsics.a(this.children, cmsMembershipBannerContent.children)) {
            return true;
        }
        return false;
    }

    @NotNull
    public final List<CmsImageSpa> getChildren() {
        return this.children;
    }

    public final String getGaCategory() {
        return this.gaCategory;
    }

    public final String getGaLabel() {
        return this.gaLabel;
    }

    public final String getTarget() {
        return this.target;
    }

    public final String getType() {
        return this.type;
    }

    public final String getUrl() {
        return this.url;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String str = this.type;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.url;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.target;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.gaCategory;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.gaLabel;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return this.children.hashCode() + ((i14 + i10) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb2 = new StringBuilder("CmsMembershipBannerContent(type=");
        sb2.append(this.type);
        sb2.append(", url=");
        sb2.append(this.url);
        sb2.append(", target=");
        sb2.append(this.target);
        sb2.append(", gaCategory=");
        sb2.append(this.gaCategory);
        sb2.append(", gaLabel=");
        sb2.append(this.gaLabel);
        sb2.append(", children=");
        return x.j(sb2, this.children, ')');
    }
}
