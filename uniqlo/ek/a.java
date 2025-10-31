package ek;

import com.fastretailing.data.navigation.entity.CmsContentType;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class a extends o {

    /* renamed from: a, reason: collision with root package name */
    public final CmsContentType f12990a;

    /* renamed from: b, reason: collision with root package name */
    public final String f12991b;

    /* renamed from: c, reason: collision with root package name */
    public final Boolean f12992c;

    /* renamed from: d, reason: collision with root package name */
    public final List<o> f12993d;

    /* renamed from: e, reason: collision with root package name */
    public final String f12994e;

    /* renamed from: f, reason: collision with root package name */
    public final String f12995f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final r f12996i;

    /* JADX WARN: Multi-variable type inference failed */
    public a(CmsContentType cmsContentType, String str, Boolean bool, List<? extends o> list, String str2, String str3, @NotNull r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f12990a = cmsContentType;
        this.f12991b = str;
        this.f12992c = bool;
        this.f12993d = list;
        this.f12994e = str2;
        this.f12995f = str3;
        this.f12996i = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (this.f12990a == aVar.f12990a && Intrinsics.a(this.f12991b, aVar.f12991b) && Intrinsics.a(this.f12992c, aVar.f12992c) && Intrinsics.a(this.f12993d, aVar.f12993d) && Intrinsics.a(this.f12994e, aVar.f12994e) && Intrinsics.a(this.f12995f, aVar.f12995f) && Intrinsics.a(this.f12996i, aVar.f12996i)) {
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
        int i10 = 0;
        CmsContentType cmsContentType = this.f12990a;
        if (cmsContentType == null) {
            hashCode = 0;
        } else {
            hashCode = cmsContentType.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f12991b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        Boolean bool = this.f12992c;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        List<o> list = this.f12993d;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str2 = this.f12994e;
        if (str2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str3 = this.f12995f;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return this.f12996i.hashCode() + ((i15 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        return "AccordionLayoutData(type=" + this.f12990a + ", label=" + this.f12991b + ", expended=" + this.f12992c + ", children=" + this.f12993d + ", gaCategory=" + this.f12994e + ", gaLabel=" + this.f12995f + ", contentCardER=" + this.f12996i + ")";
    }
}
