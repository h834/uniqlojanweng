package ek;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13033a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13034b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f13035c;

    /* renamed from: d, reason: collision with root package name */
    public final Boolean f13036d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13037e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13038f;

    /* renamed from: i, reason: collision with root package name */
    public final String f13039i;

    /* renamed from: p, reason: collision with root package name */
    public final Boolean f13040p;

    /* renamed from: q, reason: collision with root package name */
    public final String f13041q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final fk.f f13042r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f13043s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final fk.e f13044t;

    @NotNull
    public final t u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final r f13045v;

    public d(String str, String str2, Boolean bool, Boolean bool2, String str3, String str4, String str5, Boolean bool3, String str6, fk.f variant, fk.e buttonSize, t destination, r contentCardER) {
        Intrinsics.checkNotNullParameter(variant, "variant");
        Intrinsics.checkNotNullParameter(buttonSize, "buttonSize");
        Intrinsics.checkNotNullParameter(destination, "destination");
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13033a = str;
        this.f13034b = str2;
        this.f13035c = bool;
        this.f13036d = bool2;
        this.f13037e = str3;
        this.f13038f = str4;
        this.f13039i = str5;
        this.f13040p = bool3;
        this.f13041q = str6;
        this.f13042r = variant;
        this.f13043s = true;
        this.f13044t = buttonSize;
        this.u = destination;
        this.f13045v = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f13033a, dVar.f13033a) && Intrinsics.a(this.f13034b, dVar.f13034b) && Intrinsics.a(this.f13035c, dVar.f13035c) && Intrinsics.a(this.f13036d, dVar.f13036d) && Intrinsics.a(this.f13037e, dVar.f13037e) && Intrinsics.a(this.f13038f, dVar.f13038f) && Intrinsics.a(this.f13039i, dVar.f13039i) && Intrinsics.a(this.f13040p, dVar.f13040p) && Intrinsics.a(this.f13041q, dVar.f13041q) && this.f13042r == dVar.f13042r && this.f13043s == dVar.f13043s && this.f13044t == dVar.f13044t && Intrinsics.a(this.u, dVar.u) && Intrinsics.a(this.f13045v, dVar.f13045v)) {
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
        String str = this.f13033a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f13034b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool = this.f13035c;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Boolean bool2 = this.f13036d;
        if (bool2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bool2.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str3 = this.f13037e;
        if (str3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str3.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str4 = this.f13038f;
        if (str4 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str4.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str5 = this.f13039i;
        if (str5 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str5.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Boolean bool3 = this.f13040p;
        if (bool3 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = bool3.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str6 = this.f13041q;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return this.f13045v.hashCode() + ((this.u.hashCode() + ((this.f13044t.hashCode() + a0.f.d(this.f13043s, (this.f13042r.hashCode() + ((i18 + i10) * 31)) * 31, 31)) * 31)) * 31);
    }

    @NotNull
    public final String toString() {
        return "ButtonLayoutData(type=" + this.f13033a + ", children=" + this.f13034b + ", disabled=" + this.f13035c + ", ecRenewal=" + this.f13036d + ", gaCategory=" + this.f13037e + ", gaLabel=" + this.f13038f + ", href=" + this.f13039i + ", isSmall=" + this.f13040p + ", target=" + this.f13041q + ", variant=" + this.f13042r + ", isAllCaps=" + this.f13043s + ", buttonSize=" + this.f13044t + ", destination=" + this.u + ", contentCardER=" + this.f13045v + ")";
    }
}
