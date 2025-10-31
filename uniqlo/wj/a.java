package wj;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.d0;
import xl.s0;
import xl.w0;

/* compiled from: BarcodeHistoryItem.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f34289a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f34290b;

    /* renamed from: c, reason: collision with root package name */
    public final String f34291c;

    /* renamed from: d, reason: collision with root package name */
    public final String f34292d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f34293e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f34294f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f34295g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final List<d0> f34296i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final List<w0> f34297j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final List<s0> f34298k;

    /* renamed from: l, reason: collision with root package name */
    public final String f34299l;

    /* renamed from: m, reason: collision with root package name */
    public final Double f34300m;

    /* renamed from: n, reason: collision with root package name */
    @NotNull
    public final String f34301n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final String f34302o;

    public a(@NotNull String productId, @NotNull String l1Id, String str, String str2, @NotNull String name, @NotNull String repColorDisplayCode, @NotNull String imageUrl, boolean z10, @NotNull List<d0> colors, @NotNull List<w0> sizes, @NotNull List<s0> plds, String str3, Double d5) {
        String str4;
        String str5;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(repColorDisplayCode, "repColorDisplayCode");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        Intrinsics.checkNotNullParameter(plds, "plds");
        this.f34289a = productId;
        this.f34290b = l1Id;
        this.f34291c = str;
        this.f34292d = str2;
        this.f34293e = name;
        this.f34294f = repColorDisplayCode;
        this.f34295g = imageUrl;
        this.h = z10;
        this.f34296i = colors;
        this.f34297j = sizes;
        this.f34298k = plds;
        this.f34299l = str3;
        this.f34300m = d5;
        d0 d0Var = (d0) zr.z.v(colors);
        if (d0Var != null) {
            str4 = d0Var.f35845b;
        } else {
            str4 = null;
        }
        str4 = str4 == null ? "" : str4;
        d0 d0Var2 = (d0) zr.z.v(colors);
        if (d0Var2 != null) {
            str5 = d0Var2.f35847d;
        } else {
            str5 = null;
        }
        this.f34301n = ag.x.h(str4, " ", str5 == null ? "" : str5);
        w0 w0Var = (w0) zr.z.v(sizes);
        String str6 = w0Var != null ? w0Var.f36162c : null;
        this.f34302o = str6 != null ? str6 : "";
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f34289a, aVar.f34289a) && Intrinsics.a(this.f34290b, aVar.f34290b) && Intrinsics.a(this.f34291c, aVar.f34291c) && Intrinsics.a(this.f34292d, aVar.f34292d) && Intrinsics.a(this.f34293e, aVar.f34293e) && Intrinsics.a(this.f34294f, aVar.f34294f) && Intrinsics.a(this.f34295g, aVar.f34295g) && this.h == aVar.h && Intrinsics.a(this.f34296i, aVar.f34296i) && Intrinsics.a(this.f34297j, aVar.f34297j) && Intrinsics.a(this.f34298k, aVar.f34298k) && Intrinsics.a(this.f34299l, aVar.f34299l) && Intrinsics.a(this.f34300m, aVar.f34300m)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int d5 = a0.a.d(this.f34290b, this.f34289a.hashCode() * 31, 31);
        int i10 = 0;
        String str = this.f34291c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str2 = this.f34292d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int c10 = a2.p.c(this.f34298k, a2.p.c(this.f34297j, a2.p.c(this.f34296i, a0.f.d(this.h, a0.a.d(this.f34295g, a0.a.d(this.f34294f, a0.a.d(this.f34293e, (i11 + hashCode2) * 31, 31), 31), 31), 31), 31), 31), 31);
        String str3 = this.f34299l;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (c10 + hashCode3) * 31;
        Double d10 = this.f34300m;
        if (d10 != null) {
            i10 = d10.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        return "BarcodeHistoryItem(productId=" + this.f34289a + ", l1Id=" + this.f34290b + ", l2Id=" + this.f34291c + ", repL2Id=" + this.f34292d + ", name=" + this.f34293e + ", repColorDisplayCode=" + this.f34294f + ", imageUrl=" + this.f34295g + ", isFavorite=" + this.h + ", colors=" + this.f34296i + ", sizes=" + this.f34297j + ", plds=" + this.f34298k + ", priceGroupSequence=" + this.f34299l + ", price=" + this.f34300m + ")";
    }
}
