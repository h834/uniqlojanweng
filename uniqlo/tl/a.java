package tl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.d0;
import xl.w0;
import zr.z;

/* compiled from: ScanProductItem.kt */
/* loaded from: classes2.dex */
public final class a {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f31715a;

    /* renamed from: b, reason: collision with root package name */
    public final String f31716b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f31717c;

    /* renamed from: d, reason: collision with root package name */
    public final String f31718d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f31719e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<d0> f31720f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final List<w0> f31721g;
    public final Double h;

    /* renamed from: i, reason: collision with root package name */
    public final int f31722i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final String f31723j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f31724k;

    public a(@NotNull String productId, String str, @NotNull String name, String str2, @NotNull String imageUrl, @NotNull List<d0> colors, @NotNull List<w0> sizes, Double d5, int i10) {
        String str3;
        String str4;
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(name, "name");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(colors, "colors");
        Intrinsics.checkNotNullParameter(sizes, "sizes");
        this.f31715a = productId;
        this.f31716b = str;
        this.f31717c = name;
        this.f31718d = str2;
        this.f31719e = imageUrl;
        this.f31720f = colors;
        this.f31721g = sizes;
        this.h = d5;
        this.f31722i = i10;
        d0 d0Var = (d0) z.v(colors);
        if (d0Var != null) {
            str3 = d0Var.f35845b;
        } else {
            str3 = null;
        }
        str3 = str3 == null ? "" : str3;
        d0 d0Var2 = (d0) z.v(colors);
        if (d0Var2 != null) {
            str4 = d0Var2.f35847d;
        } else {
            str4 = null;
        }
        this.f31723j = ag.x.h(str3, " ", str4 == null ? "" : str4);
        String[] elements = new String[2];
        elements[0] = str2;
        w0 w0Var = (w0) z.v(sizes);
        String str5 = w0Var != null ? w0Var.f36162c : null;
        elements[1] = str5 != null ? str5 : "";
        Intrinsics.checkNotNullParameter(elements, "elements");
        this.f31724k = z.z(zr.m.h(elements), " ", null, null, null, 62);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof a)) {
            return false;
        }
        a aVar = (a) obj;
        if (Intrinsics.a(this.f31715a, aVar.f31715a) && Intrinsics.a(this.f31716b, aVar.f31716b) && Intrinsics.a(this.f31717c, aVar.f31717c) && Intrinsics.a(this.f31718d, aVar.f31718d) && Intrinsics.a(this.f31719e, aVar.f31719e) && Intrinsics.a(this.f31720f, aVar.f31720f) && Intrinsics.a(this.f31721g, aVar.f31721g) && Intrinsics.a(this.h, aVar.h) && this.f31722i == aVar.f31722i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = this.f31715a.hashCode() * 31;
        int i10 = 0;
        String str = this.f31716b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d5 = a0.a.d(this.f31717c, (hashCode3 + hashCode) * 31, 31);
        String str2 = this.f31718d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int c10 = a2.p.c(this.f31721g, a2.p.c(this.f31720f, a0.a.d(this.f31719e, (d5 + hashCode2) * 31, 31), 31), 31);
        Double d10 = this.h;
        if (d10 != null) {
            i10 = d10.hashCode();
        }
        return Integer.hashCode(this.f31722i) + ((c10 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ScanProductItem(productId=");
        sb2.append(this.f31715a);
        sb2.append(", l2Id=");
        sb2.append(this.f31716b);
        sb2.append(", name=");
        sb2.append(this.f31717c);
        sb2.append(", genderName=");
        sb2.append(this.f31718d);
        sb2.append(", imageUrl=");
        sb2.append(this.f31719e);
        sb2.append(", colors=");
        sb2.append(this.f31720f);
        sb2.append(", sizes=");
        sb2.append(this.f31721g);
        sb2.append(", price=");
        sb2.append(this.h);
        sb2.append(", amount=");
        return a0.f.k(sb2, this.f31722i, ")");
    }
}
