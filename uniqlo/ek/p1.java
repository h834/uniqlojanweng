package ek;

import com.fastretailing.data.navigation.entity.CmsContentVariantType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class p1 extends o {

    /* renamed from: a, reason: collision with root package name */
    public final String f13177a;

    /* renamed from: b, reason: collision with root package name */
    public final List<o> f13178b;

    /* renamed from: c, reason: collision with root package name */
    public final Integer f13179c;

    /* renamed from: d, reason: collision with root package name */
    public final CmsContentVariantType f13180d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final r f13181e;

    /* JADX WARN: Multi-variable type inference failed */
    public p1(String str, List<? extends o> list, Integer num, CmsContentVariantType cmsContentVariantType, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13177a = str;
        this.f13178b = list;
        this.f13179c = num;
        this.f13180d = cmsContentVariantType;
        this.f13181e = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof p1)) {
            return false;
        }
        p1 p1Var = (p1) obj;
        if (Intrinsics.a(this.f13177a, p1Var.f13177a) && Intrinsics.a(this.f13178b, p1Var.f13178b) && Intrinsics.a(this.f13179c, p1Var.f13179c) && this.f13180d == p1Var.f13180d && Intrinsics.a(this.f13181e, p1Var.f13181e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        String str = this.f13177a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        List<o> list = this.f13178b;
        if (list == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = list.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Integer num = this.f13179c;
        if (num == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = num.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        CmsContentVariantType cmsContentVariantType = this.f13180d;
        if (cmsContentVariantType != null) {
            i10 = cmsContentVariantType.hashCode();
        }
        return this.f13181e.hashCode() + ((i13 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "TabLayoutData(type=" + this.f13177a + ", children=" + this.f13178b + ", defaultIndex=" + this.f13179c + ", variant=" + this.f13180d + ", contentCardER=" + this.f13181e + ")";
    }
}
