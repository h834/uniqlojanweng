package hl;

import androidx.datastore.preferences.protobuf.m;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PdpCmsBusinessModel.kt */
/* loaded from: classes2.dex */
public final class f extends m {

    /* renamed from: a, reason: collision with root package name */
    public final String f15974a;

    /* renamed from: b, reason: collision with root package name */
    public final String f15975b;

    /* renamed from: c, reason: collision with root package name */
    public final String f15976c;

    /* renamed from: d, reason: collision with root package name */
    public final String f15977d;

    /* renamed from: e, reason: collision with root package name */
    public final String f15978e;

    /* renamed from: f, reason: collision with root package name */
    public final String f15979f;

    /* renamed from: g, reason: collision with root package name */
    public final String f15980g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final Boolean f15981i;

    /* renamed from: j, reason: collision with root package name */
    public final String f15982j;

    /* renamed from: k, reason: collision with root package name */
    public final String f15983k;

    /* renamed from: l, reason: collision with root package name */
    public final Boolean f15984l;

    /* renamed from: m, reason: collision with root package name */
    public final Boolean f15985m;

    public f(String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, Boolean bool, String str9, String str10, Boolean bool2, Boolean bool3) {
        this.f15974a = str;
        this.f15975b = str2;
        this.f15976c = str3;
        this.f15977d = str4;
        this.f15978e = str5;
        this.f15979f = str6;
        this.f15980g = str7;
        this.h = str8;
        this.f15981i = bool;
        this.f15982j = str9;
        this.f15983k = str10;
        this.f15984l = bool2;
        this.f15985m = bool3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (Intrinsics.a(this.f15974a, fVar.f15974a) && Intrinsics.a(this.f15975b, fVar.f15975b) && Intrinsics.a(this.f15976c, fVar.f15976c) && Intrinsics.a(this.f15977d, fVar.f15977d) && Intrinsics.a(this.f15978e, fVar.f15978e) && Intrinsics.a(this.f15979f, fVar.f15979f) && Intrinsics.a(this.f15980g, fVar.f15980g) && Intrinsics.a(this.h, fVar.h) && Intrinsics.a(this.f15981i, fVar.f15981i) && Intrinsics.a(this.f15982j, fVar.f15982j) && Intrinsics.a(this.f15983k, fVar.f15983k) && Intrinsics.a(this.f15984l, fVar.f15984l) && Intrinsics.a(this.f15985m, fVar.f15985m)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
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
        int i10 = 0;
        String str = this.f15974a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f15975b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f15976c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f15977d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f15978e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f15979f;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str7 = this.f15980g;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str8 = this.h;
        if (str8 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str8.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Boolean bool = this.f15981i;
        if (bool == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = bool.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str9 = this.f15982j;
        if (str9 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str9.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str10 = this.f15983k;
        if (str10 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str10.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        Boolean bool2 = this.f15984l;
        if (bool2 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = bool2.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        Boolean bool3 = this.f15985m;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return i22 + i10;
    }

    @NotNull
    public final String toString() {
        return "PdpRecommendedItems(heading=" + this.f15974a + ", headingType=" + this.f15975b + ", pageType=" + this.f15976c + ", gender=" + this.f15977d + ", contentsType=" + this.f15978e + ", schemeForRecoPF=" + this.f15979f + ", scheme=" + this.f15980g + ", platform=" + this.h + ", isDiscountFilter=" + this.f15981i + ", categoryId=" + this.f15982j + ", isArea=" + this.f15983k + ", isLimitedOfferFilter=" + this.f15984l + ", isNewFilter=" + this.f15985m + ")";
    }
}
