package ek;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g1 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13069a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13070b;

    /* renamed from: c, reason: collision with root package name */
    public final h1 f13071c;

    /* renamed from: d, reason: collision with root package name */
    public final CmsContentVariantType f13072d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final r f13073e;

    public g1(String str, String str2, h1 h1Var, CmsContentVariantType cmsContentVariantType, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13069a = str;
        this.f13070b = str2;
        this.f13071c = h1Var;
        this.f13072d = cmsContentVariantType;
        this.f13073e = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        if (Intrinsics.a(this.f13069a, g1Var.f13069a) && Intrinsics.a(this.f13070b, g1Var.f13070b) && Intrinsics.a(this.f13071c, g1Var.f13071c) && this.f13072d == g1Var.f13072d && Intrinsics.a(this.f13073e, g1Var.f13073e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        String str = this.f13069a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f13070b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        h1 h1Var = this.f13071c;
        if (h1Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = h1Var.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        CmsContentVariantType cmsContentVariantType = this.f13072d;
        if (cmsContentVariantType != null) {
            i10 = cmsContentVariantType.hashCode();
        }
        return this.f13073e.hashCode() + ((i13 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "ProductCollectionLayoutData(type=" + this.f13069a + ", gaCategory=" + this.f13070b + ", productIds=" + this.f13071c + ", variant=" + this.f13072d + ", contentCardER=" + this.f13073e + ")";
    }
}
