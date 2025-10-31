package com.fastretailing.data.cms.entity;

import java.util.List;
import kh.b;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: GenderSections.kt */
@Metadata
/* loaded from: classes.dex */
public final class GenderSections {

    @b("sections")
    private final List<CmsContent> cmsSections;

    @b("floatingTicker")
    private final FloatingTicker floatingTicker;

    @b("gender")
    private final String gender;

    public GenderSections(String str, List<CmsContent> list, FloatingTicker floatingTicker) {
        this.gender = str;
        this.cmsSections = list;
        this.floatingTicker = floatingTicker;
    }

    /* JADX WARN: Multi-variable type inference failed */
    public static /* synthetic */ GenderSections copy$default(GenderSections genderSections, String str, List list, FloatingTicker floatingTicker, int i10, Object obj) {
        if ((i10 & 1) != 0) {
            str = genderSections.gender;
        }
        if ((i10 & 2) != 0) {
            list = genderSections.cmsSections;
        }
        if ((i10 & 4) != 0) {
            floatingTicker = genderSections.floatingTicker;
        }
        return genderSections.copy(str, list, floatingTicker);
    }

    public final String component1() {
        return this.gender;
    }

    public final List<CmsContent> component2() {
        return this.cmsSections;
    }

    public final FloatingTicker component3() {
        return this.floatingTicker;
    }

    @NotNull
    public final GenderSections copy(String str, List<CmsContent> list, FloatingTicker floatingTicker) {
        return new GenderSections(str, list, floatingTicker);
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof GenderSections)) {
            return false;
        }
        GenderSections genderSections = (GenderSections) obj;
        if (Intrinsics.a(this.gender, genderSections.gender) && Intrinsics.a(this.cmsSections, genderSections.cmsSections) && Intrinsics.a(this.floatingTicker, genderSections.floatingTicker)) {
            return true;
        }
        return false;
    }

    public final List<CmsContent> getCmsSections() {
        return this.cmsSections;
    }

    public final FloatingTicker getFloatingTicker() {
        return this.floatingTicker;
    }

    public final String getGender() {
        return this.gender;
    }

    public int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.gender;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        List<CmsContent> list = this.cmsSections;
        if (list == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        FloatingTicker floatingTicker = this.floatingTicker;
        if (floatingTicker != null) {
            i10 = floatingTicker.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public String toString() {
        return "GenderSections(gender=" + this.gender + ", cmsSections=" + this.cmsSections + ", floatingTicker=" + this.floatingTicker + ')';
    }
}
