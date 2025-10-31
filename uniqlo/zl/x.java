package zl;

import java.io.Serializable;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductCatalogL3List.kt */
/* loaded from: classes2.dex */
public final class x implements Serializable {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f38991a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f38992b;

    /* renamed from: c, reason: collision with root package name */
    public final String f38993c;

    /* renamed from: d, reason: collision with root package name */
    public final String f38994d;

    /* renamed from: e, reason: collision with root package name */
    public final String f38995e;

    /* renamed from: f, reason: collision with root package name */
    public final String f38996f;

    /* renamed from: i, reason: collision with root package name */
    public final String f38997i;

    /* renamed from: p, reason: collision with root package name */
    public final String f38998p;

    /* renamed from: q, reason: collision with root package name */
    public final String f38999q;

    public x(@NotNull String genderKey, @NotNull String classKey, String str, String str2, String str3, String str4, String str5, String str6, String str7) {
        Intrinsics.checkNotNullParameter(genderKey, "genderKey");
        Intrinsics.checkNotNullParameter(classKey, "classKey");
        this.f38991a = genderKey;
        this.f38992b = classKey;
        this.f38993c = str;
        this.f38994d = str2;
        this.f38995e = str3;
        this.f38996f = str4;
        this.f38997i = str5;
        this.f38998p = str6;
        this.f38999q = str7;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof x)) {
            return false;
        }
        x xVar = (x) obj;
        if (Intrinsics.a(this.f38991a, xVar.f38991a) && Intrinsics.a(this.f38992b, xVar.f38992b) && Intrinsics.a(this.f38993c, xVar.f38993c) && Intrinsics.a(this.f38994d, xVar.f38994d) && Intrinsics.a(this.f38995e, xVar.f38995e) && Intrinsics.a(this.f38996f, xVar.f38996f) && Intrinsics.a(this.f38997i, xVar.f38997i) && Intrinsics.a(this.f38998p, xVar.f38998p) && Intrinsics.a(this.f38999q, xVar.f38999q)) {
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
        int d5 = a0.a.d(this.f38992b, this.f38991a.hashCode() * 31, 31);
        int i10 = 0;
        String str = this.f38993c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str2 = this.f38994d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f38995e;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f38996f;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f38997i;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f38998p;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str7 = this.f38999q;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductCatalogL3List(genderKey=");
        sb2.append(this.f38991a);
        sb2.append(", classKey=");
        sb2.append(this.f38992b);
        sb2.append(", categoryKey=");
        sb2.append(this.f38993c);
        sb2.append(", colorFilter=");
        sb2.append(this.f38994d);
        sb2.append(", flagFilter=");
        sb2.append(this.f38995e);
        sb2.append(", sizeFilter=");
        sb2.append(this.f38996f);
        sb2.append(", sortFilter=");
        sb2.append(this.f38997i);
        sb2.append(", priceFilter=");
        sb2.append(this.f38998p);
        sb2.append(", categoryPath=");
        return a0.a.n(sb2, this.f38999q, ")");
    }
}
