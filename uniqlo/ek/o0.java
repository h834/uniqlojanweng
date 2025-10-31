package ek;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class o0 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13155a;

    /* renamed from: b, reason: collision with root package name */
    public final a0 f13156b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13157c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13158d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13159e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13160f;

    /* renamed from: i, reason: collision with root package name */
    public final String f13161i;

    /* renamed from: p, reason: collision with root package name */
    public final String f13162p;

    /* renamed from: q, reason: collision with root package name */
    public final String f13163q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final r f13164r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final t f13165s;

    public o0(String str, a0 a0Var, String str2, String str3, String str4, String str5, String str6, r contentCardER, t destination) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        Intrinsics.checkNotNullParameter(destination, "destination");
        this.f13155a = str;
        this.f13156b = a0Var;
        this.f13157c = str2;
        this.f13158d = str3;
        this.f13159e = str4;
        this.f13160f = "";
        this.f13161i = "";
        this.f13162p = str5;
        this.f13163q = str6;
        this.f13164r = contentCardER;
        this.f13165s = destination;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof o0)) {
            return false;
        }
        o0 o0Var = (o0) obj;
        if (Intrinsics.a(this.f13155a, o0Var.f13155a) && this.f13156b == o0Var.f13156b && Intrinsics.a(this.f13157c, o0Var.f13157c) && Intrinsics.a(this.f13158d, o0Var.f13158d) && Intrinsics.a(this.f13159e, o0Var.f13159e) && Intrinsics.a(this.f13160f, o0Var.f13160f) && Intrinsics.a(this.f13161i, o0Var.f13161i) && Intrinsics.a(this.f13162p, o0Var.f13162p) && Intrinsics.a(this.f13163q, o0Var.f13163q) && Intrinsics.a(this.f13164r, o0Var.f13164r) && Intrinsics.a(this.f13165s, o0Var.f13165s)) {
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
        int i10 = 0;
        String str = this.f13155a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        a0 a0Var = this.f13156b;
        if (a0Var == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = a0Var.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f13157c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.f13158d;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f13159e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str5 = this.f13160f;
        if (str5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str5.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str6 = this.f13161i;
        if (str6 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str6.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str7 = this.f13162p;
        if (str7 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str7.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str8 = this.f13163q;
        if (str8 != null) {
            i10 = str8.hashCode();
        }
        return this.f13165s.hashCode() + ((this.f13164r.hashCode() + ((i18 + i10) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "LinkTextLayoutData(title=" + this.f13155a + ", icon=" + this.f13156b + ", iconPosition=" + this.f13157c + ", type=" + this.f13158d + ", href=" + this.f13159e + ", gaCategory=" + this.f13160f + ", gaLabel=" + this.f13161i + ", children=" + this.f13162p + ", target=" + this.f13163q + ", contentCardER=" + this.f13164r + ", destination=" + this.f13165s + ")";
    }
}
