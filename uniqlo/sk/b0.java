package sk;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b0 extends androidx.datastore.preferences.protobuf.m {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f30884a;

    /* renamed from: b, reason: collision with root package name */
    public final float f30885b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f30886c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f30887d;

    /* renamed from: e, reason: collision with root package name */
    public final String f30888e;

    /* renamed from: f, reason: collision with root package name */
    public final Integer f30889f;

    /* renamed from: g, reason: collision with root package name */
    public final String f30890g;
    public final Integer h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f30891i;

    public b0(@NotNull String str, float f10, @NotNull String str2, @NotNull String str3, String str4, Integer num, String str5, Integer num2, boolean z10) {
        ag.x.l(str, "imageUrl", str2, "title", str3, "description");
        this.f30884a = str;
        this.f30885b = f10;
        this.f30886c = str2;
        this.f30887d = str3;
        this.f30888e = str4;
        this.f30889f = num;
        this.f30890g = str5;
        this.h = num2;
        this.f30891i = z10;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (Intrinsics.a(this.f30884a, b0Var.f30884a) && Float.compare(this.f30885b, b0Var.f30885b) == 0 && Intrinsics.a(this.f30886c, b0Var.f30886c) && Intrinsics.a(this.f30887d, b0Var.f30887d) && Intrinsics.a(this.f30888e, b0Var.f30888e) && Intrinsics.a(this.f30889f, b0Var.f30889f) && Intrinsics.a(this.f30890g, b0Var.f30890g) && Intrinsics.a(this.h, b0Var.h) && this.f30891i == b0Var.f30891i) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int d5 = a0.a.d(this.f30887d, a0.a.d(this.f30886c, ag.x.b(this.f30885b, this.f30884a.hashCode() * 31, 31), 31), 31);
        int i10 = 0;
        String str = this.f30888e;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        Integer num = this.f30889f;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f30890g;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num2 = this.h;
        if (num2 != null) {
            i10 = num2.hashCode();
        }
        return Boolean.hashCode(this.f30891i) + ((i13 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ImagePlusTextDataWithMargin(imageUrl=");
        sb2.append(this.f30884a);
        sb2.append(", imageRatio=");
        sb2.append(this.f30885b);
        sb2.append(", title=");
        sb2.append(this.f30886c);
        sb2.append(", description=");
        sb2.append(this.f30887d);
        sb2.append(", price=");
        sb2.append(this.f30888e);
        sb2.append(", priceColor=");
        sb2.append(this.f30889f);
        sb2.append(", flag=");
        sb2.append(this.f30890g);
        sb2.append(", flagColor=");
        sb2.append(this.h);
        sb2.append(", showDivider=");
        return a0.f.m(sb2, this.f30891i, ")");
    }
}
