package rl;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusBusinessModel.kt */
/* loaded from: classes2.dex */
public final class l {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f29940a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final h f29941b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final s f29942c;

    /* renamed from: d, reason: collision with root package name */
    public final f f29943d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f29944e;

    /* renamed from: f, reason: collision with root package name */
    public final g f29945f;

    /* renamed from: g, reason: collision with root package name */
    public final e f29946g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final Long f29947i;

    /* renamed from: j, reason: collision with root package name */
    public final Long f29948j;

    /* renamed from: k, reason: collision with root package name */
    public final b f29949k;

    /* renamed from: l, reason: collision with root package name */
    public final Boolean f29950l;

    /* renamed from: m, reason: collision with root package name */
    public final u f29951m;

    /* renamed from: n, reason: collision with root package name */
    public final Integer f29952n;

    /* renamed from: o, reason: collision with root package name */
    public final double f29953o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final String f29954p;

    /* renamed from: q, reason: collision with root package name */
    public final String f29955q;

    /* renamed from: r, reason: collision with root package name */
    public final String f29956r;

    /* renamed from: s, reason: collision with root package name */
    public final String f29957s;

    /* renamed from: t, reason: collision with root package name */
    public final Long f29958t;
    public final String u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final String f29959v;

    /* renamed from: w, reason: collision with root package name */
    public final boolean f29960w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f29961x;

    /* renamed from: y, reason: collision with root package name */
    public final Boolean f29962y;

    /* renamed from: z, reason: collision with root package name */
    public final Long f29963z;

    public l(@NotNull String no2, @NotNull h status, @NotNull s orderSubStatus, f fVar, boolean z10, g gVar, e eVar, String str, Long l10, Long l11, b bVar, Boolean bool, u uVar, Integer num, double d5, @NotNull String currencyCode, String str2, String str3, String str4, Long l12, String str5, @NotNull String orderNumber, boolean z11, boolean z12, Boolean bool2, Long l13) {
        Intrinsics.checkNotNullParameter(no2, "no");
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(orderSubStatus, "orderSubStatus");
        Intrinsics.checkNotNullParameter(currencyCode, "currencyCode");
        Intrinsics.checkNotNullParameter(orderNumber, "orderNumber");
        this.f29940a = no2;
        this.f29941b = status;
        this.f29942c = orderSubStatus;
        this.f29943d = fVar;
        this.f29944e = z10;
        this.f29945f = gVar;
        this.f29946g = eVar;
        this.h = str;
        this.f29947i = l10;
        this.f29948j = l11;
        this.f29949k = bVar;
        this.f29950l = bool;
        this.f29951m = uVar;
        this.f29952n = num;
        this.f29953o = d5;
        this.f29954p = currencyCode;
        this.f29955q = str2;
        this.f29956r = str3;
        this.f29957s = str4;
        this.f29958t = l12;
        this.u = str5;
        this.f29959v = orderNumber;
        this.f29960w = z11;
        this.f29961x = z12;
        this.f29962y = bool2;
        this.f29963z = l13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof l)) {
            return false;
        }
        l lVar = (l) obj;
        if (Intrinsics.a(this.f29940a, lVar.f29940a) && this.f29941b == lVar.f29941b && this.f29942c == lVar.f29942c && this.f29943d == lVar.f29943d && this.f29944e == lVar.f29944e && this.f29945f == lVar.f29945f && this.f29946g == lVar.f29946g && Intrinsics.a(this.h, lVar.h) && Intrinsics.a(this.f29947i, lVar.f29947i) && Intrinsics.a(this.f29948j, lVar.f29948j) && this.f29949k == lVar.f29949k && Intrinsics.a(this.f29950l, lVar.f29950l) && this.f29951m == lVar.f29951m && Intrinsics.a(this.f29952n, lVar.f29952n) && Double.compare(this.f29953o, lVar.f29953o) == 0 && Intrinsics.a(this.f29954p, lVar.f29954p) && Intrinsics.a(this.f29955q, lVar.f29955q) && Intrinsics.a(this.f29956r, lVar.f29956r) && Intrinsics.a(this.f29957s, lVar.f29957s) && Intrinsics.a(this.f29958t, lVar.f29958t) && Intrinsics.a(this.u, lVar.u) && Intrinsics.a(this.f29959v, lVar.f29959v) && this.f29960w == lVar.f29960w && this.f29961x == lVar.f29961x && Intrinsics.a(this.f29962y, lVar.f29962y) && Intrinsics.a(this.f29963z, lVar.f29963z)) {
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
        int hashCode7;
        int hashCode8;
        int hashCode9;
        int hashCode10;
        int hashCode11;
        int hashCode12;
        int hashCode13;
        int hashCode14;
        int hashCode15;
        int hashCode16;
        int hashCode17 = (this.f29942c.hashCode() + ((this.f29941b.hashCode() + (this.f29940a.hashCode() * 31)) * 31)) * 31;
        int i10 = 0;
        f fVar = this.f29943d;
        if (fVar == null) {
            hashCode = 0;
        } else {
            hashCode = fVar.hashCode();
        }
        int d5 = a0.f.d(this.f29944e, (hashCode17 + hashCode) * 31, 31);
        g gVar = this.f29945f;
        if (gVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = gVar.hashCode();
        }
        int i11 = (d5 + hashCode2) * 31;
        e eVar = this.f29946g;
        if (eVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = eVar.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        String str = this.h;
        if (str == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        Long l10 = this.f29947i;
        if (l10 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = l10.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        Long l11 = this.f29948j;
        if (l11 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = l11.hashCode();
        }
        int i15 = (i14 + hashCode6) * 31;
        b bVar = this.f29949k;
        if (bVar == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = bVar.hashCode();
        }
        int i16 = (i15 + hashCode7) * 31;
        Boolean bool = this.f29950l;
        if (bool == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = bool.hashCode();
        }
        int i17 = (i16 + hashCode8) * 31;
        u uVar = this.f29951m;
        if (uVar == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = uVar.hashCode();
        }
        int i18 = (i17 + hashCode9) * 31;
        Integer num = this.f29952n;
        if (num == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = num.hashCode();
        }
        int d10 = a0.a.d(this.f29954p, (Double.hashCode(this.f29953o) + ((i18 + hashCode10) * 31)) * 31, 31);
        String str2 = this.f29955q;
        if (str2 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str2.hashCode();
        }
        int i19 = (d10 + hashCode11) * 31;
        String str3 = this.f29956r;
        if (str3 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str3.hashCode();
        }
        int i20 = (i19 + hashCode12) * 31;
        String str4 = this.f29957s;
        if (str4 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str4.hashCode();
        }
        int i21 = (i20 + hashCode13) * 31;
        Long l12 = this.f29958t;
        if (l12 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = l12.hashCode();
        }
        int i22 = (i21 + hashCode14) * 31;
        String str5 = this.u;
        if (str5 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str5.hashCode();
        }
        int d11 = a0.f.d(this.f29961x, a0.f.d(this.f29960w, a0.a.d(this.f29959v, (i22 + hashCode15) * 31, 31), 31), 31);
        Boolean bool2 = this.f29962y;
        if (bool2 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = bool2.hashCode();
        }
        int i23 = (d11 + hashCode16) * 31;
        Long l13 = this.f29963z;
        if (l13 != null) {
            i10 = l13.hashCode();
        }
        return i23 + i10;
    }

    @NotNull
    public final String toString() {
        return "OrderStatusItemBusinessModel(no=" + this.f29940a + ", status=" + this.f29941b + ", orderSubStatus=" + this.f29942c + ", methodType=" + this.f29943d + ", paymentPaid=" + this.f29944e + ", paymentType=" + this.f29945f + ", location=" + this.f29946g + ", imageUrl=" + this.h + ", deliveryDateFrom=" + this.f29947i + ", deliveryDateTo=" + this.f29948j + ", deliveryUserSelectedDateTime=" + this.f29949k + ", showDeliveryStatusBar=" + this.f29950l + ", unattendedDeliveryType=" + this.f29951m + ", totalItems=" + this.f29952n + ", totalAmount=" + this.f29953o + ", currencyCode=" + this.f29954p + ", deliveryStoreName=" + this.f29955q + ", deliveryLocation=" + this.f29956r + ", storeName=" + this.f29957s + ", deadline=" + this.f29958t + ", payAtStore=" + this.u + ", orderNumber=" + this.f29959v + ", isProvisional=" + this.f29960w + ", returnableOrderFlag=" + this.f29961x + ", returnExistenceFlag=" + this.f29962y + ", returnDueDate=" + this.f29963z + ")";
    }
}
