package o8;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusCache.kt */
/* loaded from: classes.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    public final Long f25639a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f25640b;

    /* renamed from: c, reason: collision with root package name */
    public final String f25641c;

    /* renamed from: d, reason: collision with root package name */
    public final g f25642d;

    /* renamed from: e, reason: collision with root package name */
    public final String f25643e;

    /* renamed from: f, reason: collision with root package name */
    public final String f25644f;

    /* renamed from: g, reason: collision with root package name */
    public final String f25645g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f25646i;

    /* renamed from: j, reason: collision with root package name */
    public final String f25647j;

    /* renamed from: k, reason: collision with root package name */
    public final String f25648k;

    /* renamed from: l, reason: collision with root package name */
    public final String f25649l;

    /* renamed from: m, reason: collision with root package name */
    public final List<String> f25650m;

    /* renamed from: n, reason: collision with root package name */
    public final String f25651n;

    /* renamed from: o, reason: collision with root package name */
    public final List<String> f25652o;

    /* renamed from: p, reason: collision with root package name */
    public final Long f25653p;

    /* renamed from: q, reason: collision with root package name */
    public final Long f25654q;

    public c(Long l10, Long l11, String str, g gVar, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List<String> list, String str10, List<String> list2, Long l12, Long l13) {
        this.f25639a = l10;
        this.f25640b = l11;
        this.f25641c = str;
        this.f25642d = gVar;
        this.f25643e = str2;
        this.f25644f = str3;
        this.f25645g = str4;
        this.h = str5;
        this.f25646i = str6;
        this.f25647j = str7;
        this.f25648k = str8;
        this.f25649l = str9;
        this.f25650m = list;
        this.f25651n = str10;
        this.f25652o = list2;
        this.f25653p = l12;
        this.f25654q = l13;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.a(this.f25639a, cVar.f25639a) && Intrinsics.a(this.f25640b, cVar.f25640b) && Intrinsics.a(this.f25641c, cVar.f25641c) && Intrinsics.a(this.f25642d, cVar.f25642d) && Intrinsics.a(this.f25643e, cVar.f25643e) && Intrinsics.a(this.f25644f, cVar.f25644f) && Intrinsics.a(this.f25645g, cVar.f25645g) && Intrinsics.a(this.h, cVar.h) && Intrinsics.a(this.f25646i, cVar.f25646i) && Intrinsics.a(this.f25647j, cVar.f25647j) && Intrinsics.a(this.f25648k, cVar.f25648k) && Intrinsics.a(this.f25649l, cVar.f25649l) && Intrinsics.a(this.f25650m, cVar.f25650m) && Intrinsics.a(this.f25651n, cVar.f25651n) && Intrinsics.a(this.f25652o, cVar.f25652o) && Intrinsics.a(this.f25653p, cVar.f25653p) && Intrinsics.a(this.f25654q, cVar.f25654q)) {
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
        int i10 = 0;
        Long l10 = this.f25639a;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        int i11 = hashCode * 31;
        Long l11 = this.f25640b;
        if (l11 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = l11.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str = this.f25641c;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        g gVar = this.f25642d;
        if (gVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = gVar.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str2 = this.f25643e;
        if (str2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str3 = this.f25644f;
        if (str3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str3.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str4 = this.f25645g;
        if (str4 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str4.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.h;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str6 = this.f25646i;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str7 = this.f25647j;
        if (str7 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str7.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str8 = this.f25648k;
        if (str8 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str8.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str9 = this.f25649l;
        if (str9 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str9.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        List<String> list = this.f25650m;
        if (list == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = list.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str10 = this.f25651n;
        if (str10 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str10.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        List<String> list2 = this.f25652o;
        if (list2 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = list2.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        Long l12 = this.f25653p;
        if (l12 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = l12.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        Long l13 = this.f25654q;
        if (l13 != null) {
            i10 = l13.hashCode();
        }
        return i26 + i10;
    }

    @NotNull
    public final String toString() {
        return "OrderStatusDeliveryCache(deliveryDateFrom=" + this.f25639a + ", deliveryDateTo=" + this.f25640b + ", userSelected=" + this.f25641c + ", preOrderDeliveryTimeWording=" + this.f25642d + ", methodType=" + this.f25643e + ", optionType=" + this.f25644f + ", location=" + this.f25645g + ", unattendedDeliveryType=" + this.h + ", deliveryStoreName=" + this.f25646i + ", storeName=" + this.f25647j + ", shippingCarrier=" + this.f25648k + ", shippingCarrierWording=" + this.f25649l + ", voucherNo=" + this.f25650m + ", trackingUrl=" + this.f25651n + ", trackingUrls=" + this.f25652o + ", storeArrivalDate=" + this.f25653p + ", shipmentDate=" + this.f25654q + ')';
    }
}
