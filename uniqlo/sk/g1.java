package sk;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: HomeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class g1 extends i {

    /* renamed from: g, reason: collision with root package name */
    public final String f30935g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final yk.b f30936i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final List<xl.p> f30937j;

    /* renamed from: k, reason: collision with root package name */
    public final String f30938k;

    /* renamed from: l, reason: collision with root package name */
    public final Boolean f30939l;

    /* renamed from: m, reason: collision with root package name */
    public final Boolean f30940m;

    /* renamed from: n, reason: collision with root package name */
    public final Boolean f30941n;

    public /* synthetic */ g1(String str, yk.b bVar, String str2, Boolean bool, Boolean bool2, Boolean bool3, int i10) {
        this((i10 & 1) != 0 ? null : str, 0, bVar, (i10 & 8) != 0 ? new ArrayList() : null, (i10 & 16) != 0 ? null : str2, (i10 & 32) != 0 ? null : bool, (i10 & 64) != 0 ? null : bool2, (i10 & 128) != 0 ? null : bool3);
    }

    public static g1 f(g1 g1Var, String str, int i10, List products) {
        yk.b pageType = g1Var.f30936i;
        String str2 = g1Var.f30938k;
        Boolean bool = g1Var.f30939l;
        Boolean bool2 = g1Var.f30940m;
        Boolean bool3 = g1Var.f30941n;
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(products, "products");
        return new g1(str, i10, pageType, products, str2, bool, bool2, bool3);
    }

    @Override // sk.i
    public final String a() {
        return this.f30938k;
    }

    @Override // sk.i
    public final String b() {
        return this.f30935g;
    }

    @Override // sk.i
    public final Boolean c() {
        return this.f30939l;
    }

    @Override // sk.i
    public final Boolean d() {
        return this.f30941n;
    }

    @Override // sk.i
    public final Boolean e() {
        return this.f30940m;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof g1)) {
            return false;
        }
        g1 g1Var = (g1) obj;
        if (Intrinsics.a(this.f30935g, g1Var.f30935g) && this.h == g1Var.h && this.f30936i == g1Var.f30936i && Intrinsics.a(this.f30937j, g1Var.f30937j) && Intrinsics.a(this.f30938k, g1Var.f30938k) && Intrinsics.a(this.f30939l, g1Var.f30939l) && Intrinsics.a(this.f30940m, g1Var.f30940m) && Intrinsics.a(this.f30941n, g1Var.f30941n)) {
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
        String str = this.f30935g;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = a2.p.c(this.f30937j, (this.f30936i.hashCode() + ag.x.c(this.h, hashCode * 31, 31)) * 31, 31);
        String str2 = this.f30938k;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (c10 + hashCode2) * 31;
        Boolean bool = this.f30939l;
        if (bool == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = bool.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        Boolean bool2 = this.f30940m;
        if (bool2 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bool2.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        Boolean bool3 = this.f30941n;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        return "NewRecommendationData(title=" + this.f30935g + ", totalCount=" + this.h + ", pageType=" + this.f30936i + ", products=" + this.f30937j + ", scheme=" + this.f30938k + ", isDiscount=" + this.f30939l + ", isNewFilter=" + this.f30940m + ", isLimitedOffer=" + this.f30941n + ")";
    }

    /* JADX WARN: 'super' call moved to the top of the method (can break code semantics) */
    public g1(String str, int i10, @NotNull yk.b pageType, @NotNull List<xl.p> products, String str2, Boolean bool, Boolean bool2, Boolean bool3) {
        super(products);
        Intrinsics.checkNotNullParameter(pageType, "pageType");
        Intrinsics.checkNotNullParameter(products, "products");
        this.f30935g = str;
        this.h = i10;
        this.f30936i = pageType;
        this.f30937j = products;
        this.f30938k = str2;
        this.f30939l = bool;
        this.f30940m = bool2;
        this.f30941n = bool3;
    }
}
