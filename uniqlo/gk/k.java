package gk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CollectionProductIds.kt */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f14828a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f14829b;

    /* renamed from: c, reason: collision with root package name */
    public final String f14830c;

    /* renamed from: d, reason: collision with root package name */
    public final String f14831d;

    /* renamed from: e, reason: collision with root package name */
    public final String f14832e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f14833f;

    /* renamed from: g, reason: collision with root package name */
    public final String f14834g;

    public /* synthetic */ k(String str, String str2, String str3, String str4, String str5) {
        this(str, str2, str3, str4, str5, false, null);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (Intrinsics.a(this.f14828a, kVar.f14828a) && Intrinsics.a(this.f14829b, kVar.f14829b) && Intrinsics.a(this.f14830c, kVar.f14830c) && Intrinsics.a(this.f14831d, kVar.f14831d) && Intrinsics.a(this.f14832e, kVar.f14832e) && this.f14833f == kVar.f14833f && Intrinsics.a(this.f14834g, kVar.f14834g)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int d5 = a0.a.d(this.f14829b, this.f14828a.hashCode() * 31, 31);
        int i10 = 0;
        String str = this.f14830c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str2 = this.f14831d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f14832e;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int d10 = a0.f.d(this.f14833f, (i12 + hashCode3) * 31, 31);
        String str4 = this.f14834g;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return d10 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CollectionProductIds(l1Id=");
        sb2.append(this.f14828a);
        sb2.append(", colorCode=");
        sb2.append(this.f14829b);
        sb2.append(", sizeCode=");
        sb2.append(this.f14830c);
        sb2.append(", pldCode=");
        sb2.append(this.f14831d);
        sb2.append(", l2Id=");
        sb2.append(this.f14832e);
        sb2.append(", isRepresentative=");
        sb2.append(this.f14833f);
        sb2.append(", productId=");
        return a0.a.n(sb2, this.f14834g, ")");
    }

    public k(@NotNull String l1Id, @NotNull String colorCode, String str, String str2, String str3, boolean z10, String str4) {
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(colorCode, "colorCode");
        this.f14828a = l1Id;
        this.f14829b = colorCode;
        this.f14830c = str;
        this.f14831d = str2;
        this.f14832e = str3;
        this.f14833f = z10;
        this.f14834g = str4;
    }
}
