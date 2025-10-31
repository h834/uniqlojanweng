package ek;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class v0 implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    public final String f13242a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f13243b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13244c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13245d;

    /* renamed from: e, reason: collision with root package name */
    public final Integer f13246e;

    /* renamed from: f, reason: collision with root package name */
    public final String f13247f;

    /* renamed from: i, reason: collision with root package name */
    public final String f13248i;

    /* renamed from: p, reason: collision with root package name */
    public final String f13249p;

    /* renamed from: q, reason: collision with root package name */
    public final String f13250q;

    /* renamed from: r, reason: collision with root package name */
    public final Boolean f13251r;

    /* renamed from: s, reason: collision with root package name */
    public final Boolean f13252s;

    /* renamed from: t, reason: collision with root package name */
    public final CmsContentVariantType f13253t;
    public final r u;

    public v0() {
        this(0);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof v0)) {
            return false;
        }
        v0 v0Var = (v0) obj;
        if (Intrinsics.a(this.f13242a, v0Var.f13242a) && Intrinsics.a(this.f13243b, v0Var.f13243b) && Intrinsics.a(this.f13244c, v0Var.f13244c) && Intrinsics.a(this.f13245d, v0Var.f13245d) && Intrinsics.a(this.f13246e, v0Var.f13246e) && Intrinsics.a(this.f13247f, v0Var.f13247f) && Intrinsics.a(this.f13248i, v0Var.f13248i) && Intrinsics.a(this.f13249p, v0Var.f13249p) && Intrinsics.a(this.f13250q, v0Var.f13250q) && Intrinsics.a(this.f13251r, v0Var.f13251r) && Intrinsics.a(this.f13252s, v0Var.f13252s) && this.f13253t == v0Var.f13253t && Intrinsics.a(this.u, v0Var.u)) {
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
        String str = this.f13242a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        Integer num = this.f13243b;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f13244c;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.f13245d;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Integer num2 = this.f13246e;
        if (num2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = num2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str4 = this.f13247f;
        if (str4 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str4.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str5 = this.f13248i;
        if (str5 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str5.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str6 = this.f13249p;
        if (str6 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str6.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str7 = this.f13250q;
        if (str7 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str7.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        Boolean bool = this.f13251r;
        if (bool == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = bool.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        Boolean bool2 = this.f13252s;
        if (bool2 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = bool2.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        CmsContentVariantType cmsContentVariantType = this.f13253t;
        if (cmsContentVariantType == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = cmsContentVariantType.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        r rVar = this.u;
        if (rVar != null) {
            i10 = rVar.hashCode();
        }
        return i22 + i10;
    }

    @NotNull
    public final String toString() {
        return "MediaData(alt=" + this.f13242a + ", height=" + this.f13243b + ", src=" + this.f13244c + ", type=" + this.f13245d + ", width=" + this.f13246e + ", videoUrl=" + this.f13247f + ", posterImage=" + this.f13248i + ", altText=" + this.f13249p + ", aspectRatio=" + this.f13250q + ", loop=" + this.f13251r + ", progressBar=" + this.f13252s + ", variant=" + this.f13253t + ", contentCardER=" + this.u + ")";
    }

    public v0(String str, Integer num, String str2, String str3, Integer num2, String str4, String str5, String str6, String str7, Boolean bool, Boolean bool2, CmsContentVariantType cmsContentVariantType, r rVar) {
        this.f13242a = str;
        this.f13243b = num;
        this.f13244c = str2;
        this.f13245d = str3;
        this.f13246e = num2;
        this.f13247f = str4;
        this.f13248i = str5;
        this.f13249p = str6;
        this.f13250q = str7;
        this.f13251r = bool;
        this.f13252s = bool2;
        this.f13253t = cmsContentVariantType;
        this.u = rVar;
    }

    /* JADX WARN: Illegal instructions before constructor call */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public /* synthetic */ v0(int i10) {
        this("", 0, "", "", 0, "", "", "", "", r11, r11, null, null);
        Boolean bool = Boolean.FALSE;
    }
}
