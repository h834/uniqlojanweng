package xl;

import java.util.ArrayList;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: SelectedIStoreItem.kt */
/* loaded from: classes2.dex */
public final class g1 {

    /* renamed from: a, reason: collision with root package name */
    public final double f35889a;

    /* renamed from: b, reason: collision with root package name */
    public final String f35890b;

    /* renamed from: c, reason: collision with root package name */
    public final String f35891c;

    /* renamed from: d, reason: collision with root package name */
    public final String f35892d;

    /* renamed from: e, reason: collision with root package name */
    public final String f35893e;

    /* renamed from: f, reason: collision with root package name */
    public final String f35894f;

    /* renamed from: g, reason: collision with root package name */
    public final String f35895g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f35896i;

    /* renamed from: j, reason: collision with root package name */
    public final String f35897j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final ArrayList<String> f35898k;

    /* renamed from: l, reason: collision with root package name */
    public final String f35899l;

    /* renamed from: m, reason: collision with root package name */
    public final String f35900m;

    /* renamed from: n, reason: collision with root package name */
    public final String f35901n;

    /* renamed from: o, reason: collision with root package name */
    public final String f35902o;

    public g1(double d5, String str, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, @NotNull ArrayList<String> skuFilters, String str10, String str11, String str12, String str13) {
        Intrinsics.checkNotNullParameter(skuFilters, "skuFilters");
        this.f35889a = d5;
        this.f35890b = str;
        this.f35891c = str2;
        this.f35892d = str3;
        this.f35893e = str4;
        this.f35894f = str5;
        this.f35895g = str6;
        this.h = str7;
        this.f35896i = str8;
        this.f35897j = str9;
        this.f35898k = skuFilters;
        this.f35899l = str10;
        this.f35900m = str11;
        this.f35901n = str12;
        this.f35902o = str13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        if (Double.compare(this.f35889a, g1Var.f35889a) == 0 && Intrinsics.a(this.f35890b, g1Var.f35890b) && Intrinsics.a(this.f35891c, g1Var.f35891c) && Intrinsics.a(this.f35892d, g1Var.f35892d) && Intrinsics.a(this.f35893e, g1Var.f35893e) && Intrinsics.a(this.f35894f, g1Var.f35894f) && Intrinsics.a(this.f35895g, g1Var.f35895g) && Intrinsics.a(this.h, g1Var.h) && Intrinsics.a(this.f35896i, g1Var.f35896i) && Intrinsics.a(this.f35897j, g1Var.f35897j) && Intrinsics.a(this.f35898k, g1Var.f35898k) && Intrinsics.a(this.f35899l, g1Var.f35899l) && Intrinsics.a(this.f35900m, g1Var.f35900m) && Intrinsics.a(this.f35901n, g1Var.f35901n) && Intrinsics.a(this.f35902o, g1Var.f35902o)) {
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
        int hashCode13 = Double.hashCode(this.f35889a) * 31;
        int i10 = 0;
        String str = this.f35890b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode13 + hashCode) * 31;
        String str2 = this.f35891c;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f35892d;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f35893e;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f35894f;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f35895g;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str7 = this.h;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str8 = this.f35896i;
        if (str8 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str8.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str9 = this.f35897j;
        if (str9 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str9.hashCode();
        }
        int hashCode14 = (this.f35898k.hashCode() + ((i18 + hashCode9) * 31)) * 31;
        String str10 = this.f35899l;
        if (str10 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str10.hashCode();
        }
        int i19 = (hashCode14 + hashCode10) * 31;
        String str11 = this.f35900m;
        if (str11 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str11.hashCode();
        }
        int i20 = (i19 + hashCode11) * 31;
        String str12 = this.f35901n;
        if (str12 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str12.hashCode();
        }
        int i21 = (i20 + hashCode12) * 31;
        String str13 = this.f35902o;
        if (str13 != null) {
            i10 = str13.hashCode();
        }
        return i21 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SelectedIStoreItem(productPrice=");
        sb2.append(this.f35889a);
        sb2.append(", colorName=");
        sb2.append(this.f35890b);
        sb2.append(", sizeName=");
        sb2.append(this.f35891c);
        sb2.append(", pldName=");
        sb2.append(this.f35892d);
        sb2.append(", colorCode=");
        sb2.append(this.f35893e);
        sb2.append(", sizeCode=");
        sb2.append(this.f35894f);
        sb2.append(", pldCode=");
        sb2.append(this.f35895g);
        sb2.append(", colorDisplayCode=");
        sb2.append(this.h);
        sb2.append(", sizeDisplayCode=");
        sb2.append(this.f35896i);
        sb2.append(", pldDisplayCode=");
        sb2.append(this.f35897j);
        sb2.append(", skuFilters=");
        sb2.append(this.f35898k);
        sb2.append(", itemName=");
        sb2.append(this.f35899l);
        sb2.append(", productSelectedSkuCode=");
        sb2.append(this.f35900m);
        sb2.append(", productSelectedSkuL2Id=");
        sb2.append(this.f35901n);
        sb2.append(", priceGroupSequence=");
        return a0.a.n(sb2, this.f35902o, ")");
    }
}
