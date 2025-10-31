package rl;

import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: NormalizedOrderStatusData.kt */
/* loaded from: classes2.dex */
public final class c {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f29898a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f29899b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f29900c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f29901d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f29902e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f29903f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f29904g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final Boolean f29905i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final String f29906j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f29907k;

    /* renamed from: l, reason: collision with root package name */
    public final List<String> f29908l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f29909m;

    /* renamed from: n, reason: collision with root package name */
    public final long f29910n;

    /* renamed from: o, reason: collision with root package name */
    public final String f29911o;

    /* renamed from: p, reason: collision with root package name */
    public final Boolean f29912p;

    /* renamed from: q, reason: collision with root package name */
    public final Long f29913q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final t f29914r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f29915s;

    /* renamed from: t, reason: collision with root package name */
    public final m f29916t;
    public final List<n> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final String f29917v;

    /* renamed from: w, reason: collision with root package name */
    public final k f29918w;

    /* renamed from: x, reason: collision with root package name */
    public final Boolean f29919x;

    public c(@NotNull String status, @NotNull String subStatus, @NotNull String statusWording, boolean z10, Long l10, @NotNull String no2, @NotNull String eReceiptId, boolean z11, Boolean bool, @NotNull String integratedOrderNo, @NotNull String splitType, List list, boolean z12, long j10, String str, Boolean bool2, Long l11, @NotNull t totalAmount, boolean z13, m mVar, ArrayList arrayList, @NotNull String preOrderType, k kVar, Boolean bool3) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(subStatus, "subStatus");
        Intrinsics.checkNotNullParameter(statusWording, "statusWording");
        Intrinsics.checkNotNullParameter(no2, "no");
        Intrinsics.checkNotNullParameter(eReceiptId, "eReceiptId");
        Intrinsics.checkNotNullParameter(integratedOrderNo, "integratedOrderNo");
        Intrinsics.checkNotNullParameter(splitType, "splitType");
        Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
        Intrinsics.checkNotNullParameter(preOrderType, "preOrderType");
        this.f29898a = status;
        this.f29899b = subStatus;
        this.f29900c = statusWording;
        this.f29901d = z10;
        this.f29902e = l10;
        this.f29903f = no2;
        this.f29904g = eReceiptId;
        this.h = z11;
        this.f29905i = bool;
        this.f29906j = integratedOrderNo;
        this.f29907k = splitType;
        this.f29908l = list;
        this.f29909m = z12;
        this.f29910n = j10;
        this.f29911o = str;
        this.f29912p = bool2;
        this.f29913q = l11;
        this.f29914r = totalAmount;
        this.f29915s = z13;
        this.f29916t = mVar;
        this.u = arrayList;
        this.f29917v = preOrderType;
        this.f29918w = kVar;
        this.f29919x = bool3;
    }

    public final boolean equals(Object obj) {
        boolean z10;
        boolean z11;
        boolean equals;
        boolean equals2;
        boolean equals3;
        if (obj == null || !(obj instanceof c)) {
            return false;
        }
        c cVar = (c) obj;
        if (Intrinsics.a(this.f29898a, cVar.f29898a) && Intrinsics.a(this.f29899b, cVar.f29899b) && Intrinsics.a(this.f29900c, cVar.f29900c) && this.f29901d == cVar.f29901d && Intrinsics.a(this.f29902e, cVar.f29902e) && Intrinsics.a(this.f29903f, cVar.f29903f) && Intrinsics.a(this.f29904g, cVar.f29904g) && this.h == cVar.h && Intrinsics.a(this.f29905i, cVar.f29905i) && Intrinsics.a(this.f29906j, cVar.f29906j) && Intrinsics.a(this.f29907k, cVar.f29907k) && this.f29909m == cVar.f29909m && this.f29910n == cVar.f29910n && Intrinsics.a(this.f29911o, cVar.f29911o) && Intrinsics.a(this.f29912p, cVar.f29912p) && Intrinsics.a(this.f29913q, cVar.f29913q) && this.f29915s == cVar.f29915s && Intrinsics.a(this.f29917v, cVar.f29917v) && Intrinsics.a(this.f29919x, cVar.f29919x)) {
            z10 = true;
        } else {
            z10 = false;
        }
        boolean equals4 = this.f29914r.equals(cVar.f29914r);
        List<String> list = this.f29908l;
        List<String> list2 = cVar.f29908l;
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
        m mVar = cVar.f29916t;
        m mVar2 = this.f29916t;
        if (mVar2 == null) {
            if (mVar == null) {
                equals = true;
            }
            equals = false;
        } else {
            if (mVar != null) {
                equals = mVar2.equals(mVar);
            }
            equals = false;
        }
        List<n> list3 = cVar.u;
        List<n> list4 = this.u;
        if (list4 == null) {
            if (list3 == null) {
                equals2 = true;
            }
            equals2 = false;
        } else {
            if (list3 != null) {
                equals2 = list4.equals(list3);
            }
            equals2 = false;
        }
        k kVar = cVar.f29918w;
        k kVar2 = this.f29918w;
        if (kVar2 == null) {
            if (kVar == null) {
                equals3 = true;
            }
            equals3 = false;
        } else {
            if (kVar != null) {
                equals3 = kVar2.equals(kVar);
            }
            equals3 = false;
        }
        if (!z10 || !equals4 || !z11 || !equals || !equals2 || !equals3) {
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
        int d5 = a0.f.d(this.f29901d, a0.a.d(this.f29900c, a0.a.d(this.f29899b, this.f29898a.hashCode() * 31, 31), 31), 31);
        int i10 = 0;
        Long l10 = this.f29902e;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        int d10 = a0.f.d(this.h, a0.a.d(this.f29904g, a0.a.d(this.f29903f, (d5 + hashCode) * 31, 31), 31), 31);
        Boolean bool = this.f29905i;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int d11 = a0.a.d(this.f29907k, a0.a.d(this.f29906j, (d10 + hashCode2) * 31, 31), 31);
        List<String> list = this.f29908l;
        if (list == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list.hashCode();
        }
        int b9 = a2.p.b(this.f29910n, a0.f.d(this.f29909m, (d11 + hashCode3) * 31, 31), 31);
        String str = this.f29911o;
        if (str == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str.hashCode();
        }
        int i11 = (b9 + hashCode4) * 31;
        Boolean bool2 = this.f29912p;
        if (bool2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = bool2.hashCode();
        }
        int i12 = (i11 + hashCode5) * 31;
        Long l11 = this.f29913q;
        if (l11 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = l11.hashCode();
        }
        int d12 = a0.f.d(this.f29915s, (this.f29914r.hashCode() + ((i12 + hashCode6) * 31)) * 31, 31);
        m mVar = this.f29916t;
        if (mVar == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = mVar.hashCode();
        }
        int i13 = (d12 + hashCode7) * 31;
        List<n> list2 = this.u;
        if (list2 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = list2.hashCode();
        }
        int d13 = a0.a.d(this.f29917v, (i13 + hashCode8) * 31, 31);
        k kVar = this.f29918w;
        if (kVar == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = kVar.hashCode();
        }
        int i14 = (d13 + hashCode9) * 31;
        Boolean bool3 = this.f29919x;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        return "NormalizedOrderStatusData(status=" + this.f29898a + ", subStatus=" + this.f29899b + ", statusWording=" + this.f29900c + ", returnableOrderFlag=" + this.f29901d + ", returnDueDate=" + this.f29902e + ", no=" + this.f29903f + ", eReceiptId=" + this.f29904g + ", htmlExistenceFlag=" + this.h + ", returnExistenceFlag=" + this.f29905i + ", integratedOrderNo=" + this.f29906j + ", splitType=" + this.f29907k + ", splitOrders=" + this.f29908l + ", cancelable=" + this.f29909m + ", createdDateTime=" + this.f29910n + ", image=" + this.f29911o + ", active=" + this.f29912p + ", totalItems=" + this.f29913q + ", totalAmount=" + this.f29914r + ", isProvisionalOrder=" + this.f29915s + ", payAtStore=" + this.f29916t + ", payment=" + this.u + ", preOrderType=" + this.f29917v + ", delivery=" + this.f29918w + ", showDeliveryStatusBar=" + this.f29919x + ")";
    }
}
