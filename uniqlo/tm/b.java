package tm;

import a2.p;
import com.fastretailing.data.product.entity.LimitedPurchase;
import gk.x;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.d0;
import xl.g0;
import xl.s0;
import xl.w0;

/* compiled from: StoreProductSku.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f31779a;

    /* renamed from: b, reason: collision with root package name */
    public final d0 f31780b;

    /* renamed from: c, reason: collision with root package name */
    public final String f31781c;

    /* renamed from: d, reason: collision with root package name */
    public final String f31782d;

    /* renamed from: e, reason: collision with root package name */
    public final double f31783e;

    /* renamed from: f, reason: collision with root package name */
    public final Double f31784f;

    /* renamed from: g, reason: collision with root package name */
    public final w0 f31785g;
    public final int h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final x f31786i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final List<g0> f31787j;

    /* renamed from: k, reason: collision with root package name */
    public final s0 f31788k;

    /* renamed from: l, reason: collision with root package name */
    public final LimitedPurchase f31789l;

    public b(@NotNull String currency, d0 d0Var, String str, String str2, double d5, Double d10, w0 w0Var, int i10, @NotNull x stockStatus, @NotNull List<g0> flags, s0 s0Var, LimitedPurchase limitedPurchase) {
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(stockStatus, "stockStatus");
        Intrinsics.checkNotNullParameter(flags, "flags");
        this.f31779a = currency;
        this.f31780b = d0Var;
        this.f31781c = str;
        this.f31782d = str2;
        this.f31783e = d5;
        this.f31784f = d10;
        this.f31785g = w0Var;
        this.h = i10;
        this.f31786i = stockStatus;
        this.f31787j = flags;
        this.f31788k = s0Var;
        this.f31789l = limitedPurchase;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f31779a, bVar.f31779a) && Intrinsics.a(this.f31780b, bVar.f31780b) && Intrinsics.a(this.f31781c, bVar.f31781c) && Intrinsics.a(this.f31782d, bVar.f31782d) && Double.compare(this.f31783e, bVar.f31783e) == 0 && Intrinsics.a(this.f31784f, bVar.f31784f) && Intrinsics.a(this.f31785g, bVar.f31785g) && this.h == bVar.h && this.f31786i == bVar.f31786i && Intrinsics.a(this.f31787j, bVar.f31787j) && Intrinsics.a(this.f31788k, bVar.f31788k) && Intrinsics.a(this.f31789l, bVar.f31789l)) {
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
        int hashCode7 = this.f31779a.hashCode() * 31;
        int i10 = 0;
        d0 d0Var = this.f31780b;
        if (d0Var == null) {
            hashCode = 0;
        } else {
            hashCode = d0Var.hashCode();
        }
        int i11 = (hashCode7 + hashCode) * 31;
        String str = this.f31781c;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f31782d;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int hashCode8 = (Double.hashCode(this.f31783e) + ((i12 + hashCode3) * 31)) * 31;
        Double d5 = this.f31784f;
        if (d5 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = d5.hashCode();
        }
        int i13 = (hashCode8 + hashCode4) * 31;
        w0 w0Var = this.f31785g;
        if (w0Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = w0Var.hashCode();
        }
        int c10 = p.c(this.f31787j, (this.f31786i.hashCode() + ag.x.c(this.h, (i13 + hashCode5) * 31, 31)) * 31, 31);
        s0 s0Var = this.f31788k;
        if (s0Var == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = s0Var.hashCode();
        }
        int i14 = (c10 + hashCode6) * 31;
        LimitedPurchase limitedPurchase = this.f31789l;
        if (limitedPurchase != null) {
            i10 = limitedPurchase.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        return "StoreProductSku(currency=" + this.f31779a + ", color=" + this.f31780b + ", l2Id=" + this.f31781c + ", skuCode=" + this.f31782d + ", priceBase=" + this.f31783e + ", pricePromo=" + this.f31784f + ", size=" + this.f31785g + ", stockQuantity=" + this.h + ", stockStatus=" + this.f31786i + ", flags=" + this.f31787j + ", pld=" + this.f31788k + ", limitedPurchase=" + this.f31789l + ")";
    }
}
