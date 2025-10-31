package sk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class n0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final h2 f31018a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31019b;

    /* renamed from: c, reason: collision with root package name */
    public final String f31020c;

    /* renamed from: d, reason: collision with root package name */
    public final String f31021d;

    /* renamed from: e, reason: collision with root package name */
    public final y0 f31022e;

    /* renamed from: f, reason: collision with root package name */
    public final String f31023f;

    /* renamed from: g, reason: collision with root package name */
    public final String f31024g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final Integer f31025i;

    /* renamed from: j, reason: collision with root package name */
    public final Integer f31026j;

    /* renamed from: k, reason: collision with root package name */
    public final String f31027k;

    /* renamed from: l, reason: collision with root package name */
    public final String f31028l;

    /* renamed from: m, reason: collision with root package name */
    public final String f31029m;

    /* renamed from: n, reason: collision with root package name */
    public final Integer f31030n;

    /* renamed from: o, reason: collision with root package name */
    public final String f31031o;

    /* renamed from: p, reason: collision with root package name */
    public final Integer f31032p;

    /* renamed from: q, reason: collision with root package name */
    public final List<k0> f31033q;

    /* renamed from: r, reason: collision with root package name */
    public final String f31034r;

    /* renamed from: s, reason: collision with root package name */
    public final Integer f31035s;

    /* renamed from: t, reason: collision with root package name */
    public final n f31036t;

    public n0(@NotNull h2 videoImageData, String str, String str2, String str3, y0 y0Var, String str4, String str5, String str6, Integer num, Integer num2, String str7, String str8, String str9, Integer num3, String str10, Integer num4, ArrayList arrayList, String str11, Integer num5, n nVar) {
        Intrinsics.checkNotNullParameter(videoImageData, "videoImageData");
        this.f31018a = videoImageData;
        this.f31019b = str;
        this.f31020c = str2;
        this.f31021d = str3;
        this.f31022e = y0Var;
        this.f31023f = str4;
        this.f31024g = str5;
        this.h = str6;
        this.f31025i = num;
        this.f31026j = num2;
        this.f31027k = str7;
        this.f31028l = str8;
        this.f31029m = str9;
        this.f31030n = num3;
        this.f31031o = str10;
        this.f31032p = num4;
        this.f31033q = arrayList;
        this.f31034r = str11;
        this.f31035s = num5;
        this.f31036t = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof n0)) {
            return false;
        }
        n0 n0Var = (n0) obj;
        if (Intrinsics.a(this.f31018a, n0Var.f31018a) && Intrinsics.a(this.f31019b, n0Var.f31019b) && Intrinsics.a(this.f31020c, n0Var.f31020c) && Intrinsics.a(this.f31021d, n0Var.f31021d) && this.f31022e == n0Var.f31022e && Intrinsics.a(this.f31023f, n0Var.f31023f) && Intrinsics.a(this.f31024g, n0Var.f31024g) && Intrinsics.a(this.h, n0Var.h) && Intrinsics.a(this.f31025i, n0Var.f31025i) && Intrinsics.a(this.f31026j, n0Var.f31026j) && Intrinsics.a(this.f31027k, n0Var.f31027k) && Intrinsics.a(this.f31028l, n0Var.f31028l) && Intrinsics.a(this.f31029m, n0Var.f31029m) && Intrinsics.a(this.f31030n, n0Var.f31030n) && Intrinsics.a(this.f31031o, n0Var.f31031o) && Intrinsics.a(this.f31032p, n0Var.f31032p) && Intrinsics.a(this.f31033q, n0Var.f31033q) && Intrinsics.a(this.f31034r, n0Var.f31034r) && Intrinsics.a(this.f31035s, n0Var.f31035s) && this.f31036t == n0Var.f31036t) {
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
        int hashCode14;
        int hashCode15;
        int hashCode16;
        int hashCode17;
        int hashCode18;
        int hashCode19 = this.f31018a.hashCode() * 31;
        int i10 = 0;
        String str = this.f31019b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode19 + hashCode) * 31;
        String str2 = this.f31020c;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f31021d;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        y0 y0Var = this.f31022e;
        if (y0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = y0Var.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f31023f;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str5 = this.f31024g;
        if (str5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str5.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str6 = this.h;
        if (str6 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str6.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Integer num = this.f31025i;
        if (num == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = num.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        Integer num2 = this.f31026j;
        if (num2 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = num2.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str7 = this.f31027k;
        if (str7 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str7.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str8 = this.f31028l;
        if (str8 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str8.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str9 = this.f31029m;
        if (str9 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str9.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        Integer num3 = this.f31030n;
        if (num3 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = num3.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str10 = this.f31031o;
        if (str10 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str10.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        Integer num4 = this.f31032p;
        if (num4 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = num4.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        List<k0> list = this.f31033q;
        if (list == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = list.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        String str11 = this.f31034r;
        if (str11 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str11.hashCode();
        }
        int i27 = (i26 + hashCode17) * 31;
        Integer num5 = this.f31035s;
        if (num5 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = num5.hashCode();
        }
        int i28 = (i27 + hashCode18) * 31;
        n nVar = this.f31036t;
        if (nVar != null) {
            i10 = nVar.hashCode();
        }
        return i28 + i10;
    }

    @NotNull
    public final String toString() {
        return "MediaBannerData(videoImageData=" + this.f31018a + ", title=" + this.f31019b + ", description=" + this.f31020c + ", categoryText=" + this.f31021d + ", type=" + this.f31022e + ", layout=" + this.f31023f + ", price=" + this.f31024g + ", priceLabel=" + this.h + ", priceColor=" + this.f31025i + ", textColor=" + this.f31026j + ", buttonLabel=" + this.f31027k + ", productName=" + this.f31028l + ", modelName=" + this.f31029m + ", modelNameColor=" + this.f31030n + ", copyrightText=" + this.f31031o + ", copyrightTextColor=" + this.f31032p + ", logoImages=" + this.f31033q + ", dualPriceOriginal=" + this.f31034r + ", dualPriceColor=" + this.f31035s + ", dualPriceOriginalAlignment=" + this.f31036t + ")";
    }
}
