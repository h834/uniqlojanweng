package sk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class r1 extends i {

    /* renamed from: g, reason: collision with root package name */
    public final String f31068g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final yk.b f31069i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final List<xl.p> f31070j;

    /* renamed from: k, reason: collision with root package name */
    public final String f31071k;

    /* renamed from: l, reason: collision with root package name */
    public final Boolean f31072l;

    /* renamed from: m, reason: collision with root package name */
    public final Boolean f31073m;

    /* renamed from: n, reason: collision with root package name */
    public final Boolean f31074n;

    public /* synthetic */ r1(String str, yk.b bVar, String str2, Boolean bool, Boolean bool2, Boolean bool3, int i10) {
        this((i10 & 1) != 0 ? null : str, 0, bVar, (i10 & 8) != 0 ? new ArrayList() : null, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : bool, (i10 & 64) != 0 ? null : bool2, (i10 & 128) != 0 ? null : bool3);
    }

    @Override // sk.i
    public final String a() {
        return this.f31071k;
    }

    @Override // sk.i
    public final String b() {
        return this.f31068g;
    }

    @Override // sk.i
    public final Boolean c() {
        return this.f31072l;
    }

    @Override // sk.i
    public final Boolean d() {
        return this.f31074n;
    }

    @Override // sk.i
    public final Boolean e() {
        return this.f31073m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof r1)) {
            return false;
        }
        r1 r1Var = (r1) obj;
        if (Intrinsics.a(this.f31068g, r1Var.f31068g) && this.h == r1Var.h && this.f31069i == r1Var.f31069i && Intrinsics.a(this.f31070j, r1Var.f31070j) && Intrinsics.a(this.f31071k, r1Var.f31071k) && Intrinsics.a(this.f31072l, r1Var.f31072l) && Intrinsics.a(this.f31073m, r1Var.f31073m) && Intrinsics.a(this.f31074n, r1Var.f31074n)) {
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
        String str = this.f31068g;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = a2.p.c(this.f31070j, (this.f31069i.hashCode() + ag.x.c(this.h, hashCode * 31, 31)) * 31, 31);
        String str2 = this.f31071k;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (c10 + hashCode2) * 31;
        Boolean bool = this.f31072l;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        Boolean bool2 = this.f31073m;
        if (bool2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bool2.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        Boolean bool3 = this.f31074n;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        return "RankingData(title=" + this.f31068g + ", totalCount=" + this.h + ", pageType=" + this.f31069i + ", products=" + this.f31070j + ", scheme=" + this.f31071k + ", isDiscount=" + this.f31072l + ", isNewFilter=" + this.f31073m + ", isLimitedOffer=" + this.f31074n + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public r1(String str, int i10, @NotNull yk.b pageType, @NotNull List<xl.p> products, String str2, Boolean bool, Boolean bool2, Boolean bool3) {
        super(products);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(products, "products");
        this.f31068g = str;
        this.h = i10;
        this.f31069i = pageType;
        this.f31070j = products;
        this.f31071k = str2;
        this.f31072l = bool;
        this.f31073m = bool2;
        this.f31074n = bool3;
    }
}
