package ek;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b1 extends o {

    @NotNull
    public final yr.d A;

    /* renamed from: a, reason: collision with root package name */
    public final String f13010a;

    /* renamed from: b, reason: collision with root package name */
    public final List<o> f13011b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13012c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13013d;

    /* renamed from: e, reason: collision with root package name */
    public final String f13014e;

    /* renamed from: f, reason: collision with root package name */
    public final List<o> f13015f;

    /* renamed from: i, reason: collision with root package name */
    public final List<o> f13016i;

    /* renamed from: p, reason: collision with root package name */
    public final String f13017p;

    /* renamed from: q, reason: collision with root package name */
    public final String f13018q;

    /* renamed from: r, reason: collision with root package name */
    public final String f13019r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final r f13020s;

    /* renamed from: t, reason: collision with root package name */
    public boolean f13021t;
    public boolean u;

    /* renamed from: v, reason: collision with root package name */
    public boolean f13022v;

    /* renamed from: w, reason: collision with root package name */
    public boolean f13023w;

    /* renamed from: x, reason: collision with root package name */
    public boolean f13024x;

    /* renamed from: y, reason: collision with root package name */
    @NotNull
    public final yr.d f13025y;

    /* renamed from: z, reason: collision with root package name */
    @NotNull
    public final yr.d f13026z;

    public b1() {
        throw null;
    }

    public b1(String str, List list, String str2, String str3, String str4, List list2, List list3, String str5, String str6, String str7, r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13010a = str;
        this.f13011b = list;
        this.f13012c = str2;
        this.f13013d = str3;
        this.f13014e = str4;
        this.f13015f = list2;
        this.f13016i = list3;
        this.f13017p = str5;
        this.f13018q = str6;
        this.f13019r = str7;
        this.f13020s = contentCardER;
        this.f13021t = false;
        this.u = false;
        this.f13022v = false;
        this.f13023w = false;
        this.f13024x = false;
        this.f13025y = yr.e.a(new z0(this));
        this.f13026z = yr.e.a(new a1(this));
        this.A = yr.e.a(new y0(this));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b1)) {
            return false;
        }
        b1 b1Var = (b1) obj;
        if (Intrinsics.a(this.f13010a, b1Var.f13010a) && Intrinsics.a(this.f13011b, b1Var.f13011b) && Intrinsics.a(this.f13012c, b1Var.f13012c) && Intrinsics.a(this.f13013d, b1Var.f13013d) && Intrinsics.a(this.f13014e, b1Var.f13014e) && Intrinsics.a(this.f13015f, b1Var.f13015f) && Intrinsics.a(this.f13016i, b1Var.f13016i) && Intrinsics.a(this.f13017p, b1Var.f13017p) && Intrinsics.a(this.f13018q, b1Var.f13018q) && Intrinsics.a(this.f13019r, b1Var.f13019r) && Intrinsics.a(this.f13020s, b1Var.f13020s) && this.f13021t == b1Var.f13021t && this.u == b1Var.u && this.f13022v == b1Var.f13022v && this.f13023w == b1Var.f13023w && this.f13024x == b1Var.f13024x) {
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
        String str = this.f13010a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        List<o> list = this.f13011b;
        if (list == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f13012c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.f13013d;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f13014e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<o> list2 = this.f13015f;
        if (list2 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list2.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        List<o> list3 = this.f13016i;
        if (list3 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = list3.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.f13017p;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str6 = this.f13018q;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str7 = this.f13019r;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return Boolean.hashCode(this.f13024x) + a0.f.d(this.f13023w, a0.f.d(this.f13022v, a0.f.d(this.u, a0.f.d(this.f13021t, (this.f13020s.hashCode() + ((i19 + i10) * 31)) * 31, 31), 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        return "MediaWithProductsLayoutData(type=" + this.f13010a + ", buttonContainer=" + this.f13011b + ", buttonText=" + this.f13012c + ", gaCategory=" + this.f13013d + ", gaLabel=" + this.f13014e + ", media=" + this.f13015f + ", modalContents=" + this.f13016i + ", modalTitle=" + this.f13017p + ", subCategoryId=" + this.f13018q + ", title=" + this.f13019r + ", contentCardER=" + this.f13020s + ", productsPaginationCompleted=" + this.f13021t + ", productsPaginationStarted=" + this.u + ", addedSpaceBetweenMediaAndProducts=" + this.f13022v + ", mediaShown=" + this.f13023w + ", buttonContainerShown=" + this.f13024x + ")";
    }
}
