package rl;

import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedOrderStatusData.kt */
/* loaded from: classes2.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    public final Long f29924a;

    /* renamed from: b, reason: collision with root package name */
    public final Long f29925b;

    /* renamed from: c, reason: collision with root package name */
    public final String f29926c;

    /* renamed from: d, reason: collision with root package name */
    public final p f29927d;

    /* renamed from: e, reason: collision with root package name */
    public final String f29928e;

    /* renamed from: f, reason: collision with root package name */
    public final String f29929f;

    /* renamed from: g, reason: collision with root package name */
    public final String f29930g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f29931i;

    /* renamed from: j, reason: collision with root package name */
    public final String f29932j;

    /* renamed from: k, reason: collision with root package name */
    public final String f29933k;

    /* renamed from: l, reason: collision with root package name */
    public final String f29934l;

    /* renamed from: m, reason: collision with root package name */
    public final List<String> f29935m;

    /* renamed from: n, reason: collision with root package name */
    public final String f29936n;

    /* renamed from: o, reason: collision with root package name */
    public final List<String> f29937o;

    /* renamed from: p, reason: collision with root package name */
    public final Long f29938p;

    /* renamed from: q, reason: collision with root package name */
    public final Long f29939q;

    public k(Long l10, Long l11, String str, p pVar, String str2, String str3, String str4, String str5, String str6, String str7, String str8, String str9, List<String> list, String str10, List<String> list2, Long l12, Long l13) {
        this.f29924a = l10;
        this.f29925b = l11;
        this.f29926c = str;
        this.f29927d = pVar;
        this.f29928e = str2;
        this.f29929f = str3;
        this.f29930g = str4;
        this.h = str5;
        this.f29931i = str6;
        this.f29932j = str7;
        this.f29933k = str8;
        this.f29934l = str9;
        this.f29935m = list;
        this.f29936n = str10;
        this.f29937o = list2;
        this.f29938p = l12;
        this.f29939q = l13;
    }

    public final boolean equals(Object obj) {
        boolean z10;
        boolean equals;
        boolean z11;
        boolean z12;
        if (obj == null || !(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (Intrinsics.a(this.f29924a, kVar.f29924a) && Intrinsics.a(this.f29925b, kVar.f29925b) && Intrinsics.a(this.f29926c, kVar.f29926c) && Intrinsics.a(this.f29928e, kVar.f29928e) && Intrinsics.a(this.f29929f, kVar.f29929f) && Intrinsics.a(this.f29930g, kVar.f29930g) && Intrinsics.a(this.h, kVar.h) && Intrinsics.a(this.f29931i, kVar.f29931i) && Intrinsics.a(this.f29933k, kVar.f29933k) && Intrinsics.a(this.f29934l, kVar.f29934l) && Intrinsics.a(this.f29936n, kVar.f29936n) && Intrinsics.a(this.f29938p, kVar.f29938p) && Intrinsics.a(this.f29939q, kVar.f29939q)) {
            z10 = true;
        } else {
            z10 = false;
        }
        p pVar = kVar.f29927d;
        p pVar2 = this.f29927d;
        if (pVar2 == null) {
            if (pVar == null) {
                equals = true;
            }
            equals = false;
        } else {
            if (pVar != null) {
                equals = pVar2.equals(pVar);
            }
            equals = false;
        }
        List<String> list = this.f29935m;
        List<String> list2 = kVar.f29935m;
        if (list == null) {
            if (list2 == null) {
                z11 = true;
            }
            z11 = false;
        } else {
            if (list2 != null && list.size() == list2.size()) {
                int i10 = 0;
                z11 = true;
                for (Object obj2 : list) {
                    int i11 = i10 + 1;
                    if (i10 >= 0) {
                        if (!Intrinsics.a((String) obj2, list2.get(i10))) {
                            z11 = false;
                        }
                        i10 = i11;
                    } else {
                        zr.p.h();
                        throw null;
                    }
                }
            }
            z11 = false;
        }
        List<String> list3 = this.f29937o;
        List<String> list4 = kVar.f29937o;
        if (list3 == null) {
            if (list4 == null) {
                z12 = true;
            }
            z12 = false;
        } else {
            if (list4 != null && list3.size() == list4.size()) {
                int i12 = 0;
                z12 = true;
                for (Object obj3 : list3) {
                    int i13 = i12 + 1;
                    if (i12 >= 0) {
                        if (!Intrinsics.a((String) obj3, list4.get(i12))) {
                            z12 = false;
                        }
                        i12 = i13;
                    } else {
                        zr.p.h();
                        throw null;
                    }
                }
            }
            z12 = false;
        }
        if (!z10 || !equals || !z11 || !z12) {
            return false;
        }
        return true;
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
        Long l10 = this.f29924a;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        int i11 = hashCode * 31;
        Long l11 = this.f29925b;
        if (l11 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = l11.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str = this.f29926c;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        p pVar = this.f29927d;
        if (pVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = pVar.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str2 = this.f29928e;
        if (str2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str2.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str3 = this.f29929f;
        if (str3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str3.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str4 = this.f29930g;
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
        String str6 = this.f29931i;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        String str7 = this.f29932j;
        if (str7 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str7.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        String str8 = this.f29933k;
        if (str8 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str8.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        String str9 = this.f29934l;
        if (str9 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str9.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        List<String> list = this.f29935m;
        if (list == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = list.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        String str10 = this.f29936n;
        if (str10 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str10.hashCode();
        }
        int i24 = (i23 + hashCode14) * 31;
        List<String> list2 = this.f29937o;
        if (list2 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = list2.hashCode();
        }
        int i25 = (i24 + hashCode15) * 31;
        Long l12 = this.f29938p;
        if (l12 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = l12.hashCode();
        }
        int i26 = (i25 + hashCode16) * 31;
        Long l13 = this.f29939q;
        if (l13 != null) {
            i10 = l13.hashCode();
        }
        return i26 + i10;
    }

    @NotNull
    public final String toString() {
        return "OrderStatusDeliveryData(deliveryDateFrom=" + this.f29924a + ", deliveryDateTo=" + this.f29925b + ", userSelected=" + this.f29926c + ", preOrderDeliveryTimeWording=" + this.f29927d + ", methodType=" + this.f29928e + ", optionType=" + this.f29929f + ", location=" + this.f29930g + ", unattendedDeliveryType=" + this.h + ", deliveryStoreName=" + this.f29931i + ", storeName=" + this.f29932j + ", shippingCarrier=" + this.f29933k + ", shippingCarrierWording=" + this.f29934l + ", voucherNo=" + this.f29935m + ", trackingUrl=" + this.f29936n + ", trackingUrls=" + this.f29937o + ", storeArrivalDate=" + this.f29938p + ", shipmentDate=" + this.f29939q + ")";
    }
}
