package xl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductPickupBusinessModel.kt */
/* loaded from: classes2.dex */
public final class r0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f36053a;

    /* renamed from: b, reason: collision with root package name */
    public final String f36054b;

    /* renamed from: c, reason: collision with root package name */
    public final String f36055c;

    /* renamed from: d, reason: collision with root package name */
    public final Float f36056d;

    /* renamed from: e, reason: collision with root package name */
    public final String f36057e;

    /* renamed from: f, reason: collision with root package name */
    public final List<g0> f36058f;

    /* renamed from: g, reason: collision with root package name */
    public final Boolean f36059g;
    public final Boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final String f36060i;

    /* renamed from: j, reason: collision with root package name */
    public final String f36061j;

    /* renamed from: k, reason: collision with root package name */
    public final String f36062k;

    /* renamed from: l, reason: collision with root package name */
    public final String f36063l;

    /* renamed from: m, reason: collision with root package name */
    public final Float f36064m;

    /* renamed from: n, reason: collision with root package name */
    public final String f36065n;

    public r0(String str, String str2, String str3, Float f10, String str4, ArrayList arrayList, Boolean bool, Boolean bool2, String str5, String str6, String str7, String str8, Float f11, String str9) {
        this.f36053a = str;
        this.f36054b = str2;
        this.f36055c = str3;
        this.f36056d = f10;
        this.f36057e = str4;
        this.f36058f = arrayList;
        this.f36059g = bool;
        this.h = bool2;
        this.f36060i = str5;
        this.f36061j = str6;
        this.f36062k = str7;
        this.f36063l = str8;
        this.f36064m = f11;
        this.f36065n = str9;
        new h1.n(Intrinsics.a(bool2, Boolean.TRUE));
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r0)) {
            return false;
        }
        r0 r0Var = (r0) obj;
        if (Intrinsics.a(this.f36053a, r0Var.f36053a) && Intrinsics.a(this.f36054b, r0Var.f36054b) && Intrinsics.a(this.f36055c, r0Var.f36055c) && Intrinsics.a(this.f36056d, r0Var.f36056d) && Intrinsics.a(this.f36057e, r0Var.f36057e) && Intrinsics.a(this.f36058f, r0Var.f36058f) && Intrinsics.a(this.f36059g, r0Var.f36059g) && Intrinsics.a(this.h, r0Var.h) && Intrinsics.a(this.f36060i, r0Var.f36060i) && Intrinsics.a(this.f36061j, r0Var.f36061j) && Intrinsics.a(this.f36062k, r0Var.f36062k) && Intrinsics.a(this.f36063l, r0Var.f36063l) && Intrinsics.a(this.f36064m, r0Var.f36064m) && Intrinsics.a(this.f36065n, r0Var.f36065n)) {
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
        int hashCode13;
        int i10 = 0;
        String str = this.f36053a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f36054b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f36055c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Float f10 = this.f36056d;
        if (f10 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = f10.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f36057e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        List<g0> list = this.f36058f;
        if (list == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = list.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Boolean bool = this.f36059g;
        if (bool == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = bool.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Boolean bool2 = this.h;
        if (bool2 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = bool2.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str5 = this.f36060i;
        if (str5 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str5.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str6 = this.f36061j;
        if (str6 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str6.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str7 = this.f36062k;
        if (str7 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str7.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str8 = this.f36063l;
        if (str8 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str8.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        Float f11 = this.f36064m;
        if (f11 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = f11.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str9 = this.f36065n;
        if (str9 != null) {
            i10 = str9.hashCode();
        }
        return i23 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductPickupItem(name=");
        sb2.append(this.f36053a);
        sb2.append(", mainImageUrl=");
        sb2.append(this.f36054b);
        sb2.append(", currency=");
        sb2.append(this.f36055c);
        sb2.append(", price=");
        sb2.append(this.f36056d);
        sb2.append(", productId=");
        sb2.append(this.f36057e);
        sb2.append(", flags=");
        sb2.append(this.f36058f);
        sb2.append(", discount=");
        sb2.append(this.f36059g);
        sb2.append(", isFavorite=");
        sb2.append(this.h);
        sb2.append(", l1Id=");
        sb2.append(this.f36060i);
        sb2.append(", colorCode=");
        sb2.append(this.f36061j);
        sb2.append(", l2Id=");
        sb2.append(this.f36062k);
        sb2.append(", priceGroupSequence=");
        sb2.append(this.f36063l);
        sb2.append(", dualPrice=");
        sb2.append(this.f36064m);
        sb2.append(", dualPriceCurrency=");
        return a0.a.n(sb2, this.f36065n, ")");
    }
}
