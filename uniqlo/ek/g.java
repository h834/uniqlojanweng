package ek;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13062a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13063b;

    /* renamed from: c, reason: collision with root package name */
    public final String f13064c;

    /* renamed from: d, reason: collision with root package name */
    public final String f13065d;

    /* renamed from: e, reason: collision with root package name */
    public final CmsContentVariantType f13066e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final r f13067f;

    public g(String str, String str2, String str3, String str4, CmsContentVariantType cmsContentVariantType, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13062a = str;
        this.f13063b = str2;
        this.f13064c = str3;
        this.f13065d = str4;
        this.f13066e = cmsContentVariantType;
        this.f13067f = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g)) {
            return false;
        }
        g gVar = (g) obj;
        if (Intrinsics.a(this.f13062a, gVar.f13062a) && Intrinsics.a(this.f13063b, gVar.f13063b) && Intrinsics.a(this.f13064c, gVar.f13064c) && Intrinsics.a(this.f13065d, gVar.f13065d) && this.f13066e == gVar.f13066e && Intrinsics.a(this.f13067f, gVar.f13067f)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int i10 = 0;
        String str = this.f13062a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f13063b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f13064c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f13065d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        CmsContentVariantType cmsContentVariantType = this.f13066e;
        if (cmsContentVariantType != null) {
            i10 = cmsContentVariantType.hashCode();
        }
        return this.f13067f.hashCode() + ((i14 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "CaptionLayoutData(type=" + this.f13062a + ", children=" + this.f13063b + ", color=" + this.f13064c + ", textAlign=" + this.f13065d + ", variant=" + this.f13066e + ", contentCardER=" + this.f13067f + ")";
    }
}
