package ek;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class n1 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13145a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13146b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13147c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13148d;

    /* renamed from: e, reason: collision with root package name */
    public final v0 f13149e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f13150f;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f13151i;

    /* renamed from: p, reason: collision with root package name */
    public final String f13152p;

    /* renamed from: q, reason: collision with root package name */
    public final String f13153q;

    /* renamed from: r, reason: collision with root package name */
    public final r f13154r;

    public n1() {
        this(null, null, null, null, null, null, null, null, 1023);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n1)) {
            return false;
        }
        n1 n1Var = (n1) obj;
        if (Intrinsics.a(this.f13145a, n1Var.f13145a) && Intrinsics.a(this.f13146b, n1Var.f13146b) && Intrinsics.a(this.f13147c, n1Var.f13147c) && Intrinsics.a(this.f13148d, n1Var.f13148d) && Intrinsics.a(this.f13149e, n1Var.f13149e) && Intrinsics.a(this.f13150f, n1Var.f13150f) && Intrinsics.a(this.f13151i, n1Var.f13151i) && Intrinsics.a(this.f13152p, n1Var.f13152p) && Intrinsics.a(this.f13153q, n1Var.f13153q) && Intrinsics.a(this.f13154r, n1Var.f13154r)) {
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
        int i10 = 0;
        String str = this.f13145a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f13146b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f13147c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f13148d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        v0 v0Var = this.f13149e;
        if (v0Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = v0Var.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Integer num = this.f13150f;
        if (num == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = num.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Integer num2 = this.f13151i;
        if (num2 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = num2.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.f13152p;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str6 = this.f13153q;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        r rVar = this.f13154r;
        if (rVar != null) {
            i10 = rVar.hashCode();
        }
        return i19 + i10;
    }

    @NotNull
    public final String toString() {
        return "SubCategoryLayoutData(gaCategory=" + this.f13145a + ", gaLabel=" + this.f13146b + ", title=" + this.f13147c + ", description=" + this.f13148d + ", media=" + this.f13149e + ", subCategoryId=" + this.f13150f + ", parentGenderId=" + this.f13151i + ", type=" + this.f13152p + ", url=" + this.f13153q + ", contentCardER=" + this.f13154r + ")";
    }

    public n1(String str, String str2, String str3, String str4, v0 v0Var, String str5, String str6, r rVar, int i10) {
        str = (i10 & 1) != 0 ? "" : str;
        str2 = (i10 & 2) != 0 ? "" : str2;
        str3 = (i10 & 4) != 0 ? "" : str3;
        str4 = (i10 & 8) != 0 ? "" : str4;
        v0Var = (i10 & 16) != 0 ? null : v0Var;
        Integer num = (i10 & 32) != 0 ? 0 : null;
        Integer num2 = (i10 & 64) != 0 ? 0 : null;
        str5 = (i10 & 128) != 0 ? "" : str5;
        str6 = (i10 & 256) != 0 ? "" : str6;
        rVar = (i10 & 512) != 0 ? null : rVar;
        this.f13145a = str;
        this.f13146b = str2;
        this.f13147c = str3;
        this.f13148d = str4;
        this.f13149e = v0Var;
        this.f13150f = num;
        this.f13151i = num2;
        this.f13152p = str5;
        this.f13153q = str6;
        this.f13154r = rVar;
    }
}
