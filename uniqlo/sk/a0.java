package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30864a;

    /* renamed from: b, reason: collision with root package name */
    public final float f30865b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f30866c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f30867d;

    /* renamed from: e, reason: collision with root package name */
    public final String f30868e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f30869f;

    /* renamed from: g, reason: collision with root package name */
    public final String f30870g;
    public final Integer h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f30871i;

    /* renamed from: j, reason: collision with root package name */
    public final String f30872j;

    /* renamed from: k, reason: collision with root package name */
    public final Integer f30873k;

    public a0(@NotNull String str, float f10, @NotNull String str2, @NotNull String str3, String str4, Integer num, String str5, Integer num2, boolean z10, String str6, Integer num3) {
        ag.x.l(str, "imageUrl", str2, "title", str3, "description");
        this.f30864a = str;
        this.f30865b = f10;
        this.f30866c = str2;
        this.f30867d = str3;
        this.f30868e = str4;
        this.f30869f = num;
        this.f30870g = str5;
        this.h = num2;
        this.f30871i = z10;
        this.f30872j = str6;
        this.f30873k = num3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a0)) {
            return false;
        }
        a0 a0Var = (a0) obj;
        if (Intrinsics.a(this.f30864a, a0Var.f30864a) && Float.compare(this.f30865b, a0Var.f30865b) == 0 && Intrinsics.a(this.f30866c, a0Var.f30866c) && Intrinsics.a(this.f30867d, a0Var.f30867d) && Intrinsics.a(this.f30868e, a0Var.f30868e) && Intrinsics.a(this.f30869f, a0Var.f30869f) && Intrinsics.a(this.f30870g, a0Var.f30870g) && Intrinsics.a(this.h, a0Var.h) && this.f30871i == a0Var.f30871i && Intrinsics.a(this.f30872j, a0Var.f30872j) && Intrinsics.a(this.f30873k, a0Var.f30873k)) {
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
        int d5 = a0.a.d(this.f30867d, a0.a.d(this.f30866c, ag.x.b(this.f30865b, this.f30864a.hashCode() * 31, 31), 31), 31);
        int i10 = 0;
        String str = this.f30868e;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        Integer num = this.f30869f;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f30870g;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num2 = this.h;
        if (num2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num2.hashCode();
        }
        int d10 = a0.f.d(this.f30871i, (i13 + hashCode4) * 31, 31);
        String str3 = this.f30872j;
        if (str3 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str3.hashCode();
        }
        int i14 = (d10 + hashCode5) * 31;
        Integer num3 = this.f30873k;
        if (num3 != null) {
            i10 = num3.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        return "ImagePlusTextData(imageUrl=" + this.f30864a + ", imageRatio=" + this.f30865b + ", title=" + this.f30866c + ", description=" + this.f30867d + ", price=" + this.f30868e + ", priceColor=" + this.f30869f + ", flag=" + this.f30870g + ", flagColor=" + this.h + ", showDivider=" + this.f30871i + ", dualPriceOriginal=" + this.f30872j + ", dualPriceColor=" + this.f30873k + ")";
    }
}
