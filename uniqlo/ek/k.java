package ek;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CmsERLayoutBusinessModel.kt */
/* loaded from: classes2.dex */
public final class k extends o {

    /* renamed from: a, reason: collision with root package name */
    public final List<i> f13119a;

    /* renamed from: b, reason: collision with root package name */
    public final String f13120b;

    /* renamed from: c, reason: collision with root package name */
    public boolean f13121c;

    /* renamed from: d, reason: collision with root package name */
    public Integer f13122d;

    /* renamed from: e, reason: collision with root package name */
    public boolean f13123e;

    /* renamed from: f, reason: collision with root package name */
    public boolean f13124f;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final r f13125i;

    public k() {
        throw null;
    }

    public k(List list, String str, r contentCardER) {
        Intrinsics.checkNotNullParameter(contentCardER, "contentCardER");
        this.f13119a = list;
        this.f13120b = str;
        this.f13121c = false;
        this.f13122d = null;
        this.f13123e = true;
        this.f13124f = false;
        this.f13125i = contentCardER;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (Intrinsics.a(this.f13119a, kVar.f13119a) && Intrinsics.a(this.f13120b, kVar.f13120b) && this.f13121c == kVar.f13121c && Intrinsics.a(this.f13122d, kVar.f13122d) && this.f13123e == kVar.f13123e && this.f13124f == kVar.f13124f && Intrinsics.a(this.f13125i, kVar.f13125i)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        List<i> list = this.f13119a;
        if (list == null) {
            hashCode = 0;
        } else {
            hashCode = list.hashCode();
        }
        int i11 = hashCode * 31;
        String str = this.f13120b;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int d5 = a0.f.d(this.f13121c, (i11 + hashCode2) * 31, 31);
        Integer num = this.f13122d;
        if (num != null) {
            i10 = num.hashCode();
        }
        return this.f13125i.hashCode() + a0.f.d(this.f13124f, a0.f.d(this.f13123e, (d5 + i10) * 31, 31), 31);
    }

    @NotNull
    public final String toString() {
        return "ClassListCategoryLayoutData(categoryList=" + this.f13119a + ", type=" + this.f13120b + ", isSubCategoryData=" + this.f13121c + ", categoryPosition=" + this.f13122d + ", showAnimation=" + this.f13123e + ", showCategoryAnimation=" + this.f13124f + ", contentCardER=" + this.f13125i + ")";
    }
}
