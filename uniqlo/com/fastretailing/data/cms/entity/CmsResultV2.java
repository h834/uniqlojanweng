package com.fastretailing.data.cms.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsResultV2.kt */
@Metadata
/* loaded from: classes.dex */
public final class CmsResultV2 {

    @b("sectionTop")
    private final GenderSections sectionTop;

    @b("sectionsByGenre")
    private final List<GenderSections> sectionsByGenre;

    @b("sections")
    private final List<CmsContent> sectionsForMessage;

    public CmsResultV2(List<GenderSections> list, List<CmsContent> list2, GenderSections genderSections) {
        this.sectionsByGenre = list;
        this.sectionsForMessage = list2;
        this.sectionTop = genderSections;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ CmsResultV2 copy$default(CmsResultV2 cmsResultV2, List list, List list2, GenderSections genderSections, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            list = cmsResultV2.sectionsByGenre;
        }
        if ((i10 & 2) != 0) {
            list2 = cmsResultV2.sectionsForMessage;
        }
        if ((i10 & 4) != 0) {
            genderSections = cmsResultV2.sectionTop;
        }
        return cmsResultV2.copy(list, list2, genderSections);
    }

    public final List<GenderSections> component1() {
        return this.sectionsByGenre;
    }

    public final List<CmsContent> component2() {
        return this.sectionsForMessage;
    }

    public final GenderSections component3() {
        return this.sectionTop;
    }

    @NotNull
    public final CmsResultV2 copy(List<GenderSections> list, List<CmsContent> list2, GenderSections genderSections) {
        return new CmsResultV2(list, list2, genderSections);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof CmsResultV2)) {
            return false;
        }
        CmsResultV2 cmsResultV2 = (CmsResultV2) obj;
        if (Intrinsics.a(this.sectionsByGenre, cmsResultV2.sectionsByGenre) && Intrinsics.a(this.sectionsForMessage, cmsResultV2.sectionsForMessage) && Intrinsics.a(this.sectionTop, cmsResultV2.sectionTop)) {
            return true;
        }
        return false;
    }

    public final GenderSections getSectionTop() {
        return this.sectionTop;
    }

    public final List<GenderSections> getSectionsByGenre() {
        return this.sectionsByGenre;
    }

    public final List<CmsContent> getSectionsForMessage() {
        return this.sectionsForMessage;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        List<GenderSections> list = this.sectionsByGenre;
        int i10 = 0;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        List<CmsContent> list2 = this.sectionsForMessage;
        if (list2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        GenderSections genderSections = this.sectionTop;
        if (genderSections != null) {
            i10 = genderSections.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        return "CmsResultV2(sectionsByGenre=" + this.sectionsByGenre + ", sectionsForMessage=" + this.sectionsForMessage + ", sectionTop=" + this.sectionTop + ')';
    }
}
