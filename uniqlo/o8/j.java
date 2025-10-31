package o8;

import a2.p;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderStatusCache.kt */
/* loaded from: classes.dex */
public final class j {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f25702a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f25703b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f25704c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f25705d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f25706e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f25707f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f25708g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final Boolean f25709i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final String f25710j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f25711k;

    /* renamed from: l, reason: collision with root package name */
    public final List<String> f25712l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f25713m;

    /* renamed from: n, reason: collision with root package name */
    public final long f25714n;

    /* renamed from: o, reason: collision with root package name */
    public final String f25715o;

    /* renamed from: p, reason: collision with root package name */
    public final Boolean f25716p;

    /* renamed from: q, reason: collision with root package name */
    public final Long f25717q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final k f25718r;

    /* renamed from: s, reason: collision with root package name */
    public final boolean f25719s;

    /* renamed from: t, reason: collision with root package name */
    public final d f25720t;
    public final List<e> u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final String f25721v;

    /* renamed from: w, reason: collision with root package name */
    public final c f25722w;

    /* renamed from: x, reason: collision with root package name */
    public final Boolean f25723x;

    public j(@NotNull String status, @NotNull String subStatus, @NotNull String statusWording, boolean z10, Long l10, @NotNull String no2, @NotNull String eReceiptId, boolean z11, Boolean bool, @NotNull String integratedOrderNo, @NotNull String splitType, List list, boolean z12, long j10, String str, Boolean bool2, Long l11, @NotNull k totalAmount, boolean z13, d dVar, ArrayList arrayList, @NotNull String preOrderType, c cVar, Boolean bool3) {
        Intrinsics.checkNotNullParameter(status, "status");
        Intrinsics.checkNotNullParameter(subStatus, "subStatus");
        Intrinsics.checkNotNullParameter(statusWording, "statusWording");
        Intrinsics.checkNotNullParameter(no2, "no");
        Intrinsics.checkNotNullParameter(eReceiptId, "eReceiptId");
        Intrinsics.checkNotNullParameter(integratedOrderNo, "integratedOrderNo");
        Intrinsics.checkNotNullParameter(splitType, "splitType");
        Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
        Intrinsics.checkNotNullParameter(preOrderType, "preOrderType");
        this.f25702a = status;
        this.f25703b = subStatus;
        this.f25704c = statusWording;
        this.f25705d = z10;
        this.f25706e = l10;
        this.f25707f = no2;
        this.f25708g = eReceiptId;
        this.h = z11;
        this.f25709i = bool;
        this.f25710j = integratedOrderNo;
        this.f25711k = splitType;
        this.f25712l = list;
        this.f25713m = z12;
        this.f25714n = j10;
        this.f25715o = str;
        this.f25716p = bool2;
        this.f25717q = l11;
        this.f25718r = totalAmount;
        this.f25719s = z13;
        this.f25720t = dVar;
        this.u = arrayList;
        this.f25721v = preOrderType;
        this.f25722w = cVar;
        this.f25723x = bool3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (Intrinsics.a(this.f25702a, jVar.f25702a) && Intrinsics.a(this.f25703b, jVar.f25703b) && Intrinsics.a(this.f25704c, jVar.f25704c) && this.f25705d == jVar.f25705d && Intrinsics.a(this.f25706e, jVar.f25706e) && Intrinsics.a(this.f25707f, jVar.f25707f) && Intrinsics.a(this.f25708g, jVar.f25708g) && this.h == jVar.h && Intrinsics.a(this.f25709i, jVar.f25709i) && Intrinsics.a(this.f25710j, jVar.f25710j) && Intrinsics.a(this.f25711k, jVar.f25711k) && Intrinsics.a(this.f25712l, jVar.f25712l) && this.f25713m == jVar.f25713m && this.f25714n == jVar.f25714n && Intrinsics.a(this.f25715o, jVar.f25715o) && Intrinsics.a(this.f25716p, jVar.f25716p) && Intrinsics.a(this.f25717q, jVar.f25717q) && Intrinsics.a(this.f25718r, jVar.f25718r) && this.f25719s == jVar.f25719s && Intrinsics.a(this.f25720t, jVar.f25720t) && Intrinsics.a(this.u, jVar.u) && Intrinsics.a(this.f25721v, jVar.f25721v) && Intrinsics.a(this.f25722w, jVar.f25722w) && Intrinsics.a(this.f25723x, jVar.f25723x)) {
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
        int d5 = a0.f.d(this.f25705d, a0.a.d(this.f25704c, a0.a.d(this.f25703b, this.f25702a.hashCode() * 31, 31), 31), 31);
        int i10 = 0;
        Long l10 = this.f25706e;
        if (l10 == null) {
            hashCode = 0;
        } else {
            hashCode = l10.hashCode();
        }
        int d10 = a0.f.d(this.h, a0.a.d(this.f25708g, a0.a.d(this.f25707f, (d5 + hashCode) * 31, 31), 31), 31);
        Boolean bool = this.f25709i;
        if (bool == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = bool.hashCode();
        }
        int d11 = a0.a.d(this.f25711k, a0.a.d(this.f25710j, (d10 + hashCode2) * 31, 31), 31);
        List<String> list = this.f25712l;
        if (list == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = list.hashCode();
        }
        int b9 = p.b(this.f25714n, a0.f.d(this.f25713m, (d11 + hashCode3) * 31, 31), 31);
        String str = this.f25715o;
        if (str == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str.hashCode();
        }
        int i11 = (b9 + hashCode4) * 31;
        Boolean bool2 = this.f25716p;
        if (bool2 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = bool2.hashCode();
        }
        int i12 = (i11 + hashCode5) * 31;
        Long l11 = this.f25717q;
        if (l11 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = l11.hashCode();
        }
        int d12 = a0.f.d(this.f25719s, (this.f25718r.hashCode() + ((i12 + hashCode6) * 31)) * 31, 31);
        d dVar = this.f25720t;
        if (dVar == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = dVar.hashCode();
        }
        int i13 = (d12 + hashCode7) * 31;
        List<e> list2 = this.u;
        if (list2 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = list2.hashCode();
        }
        int d13 = a0.a.d(this.f25721v, (i13 + hashCode8) * 31, 31);
        c cVar = this.f25722w;
        if (cVar == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = cVar.hashCode();
        }
        int i14 = (d13 + hashCode9) * 31;
        Boolean bool3 = this.f25723x;
        if (bool3 != null) {
            i10 = bool3.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        return "PreviousOrderStatusCache(status=" + this.f25702a + ", subStatus=" + this.f25703b + ", statusWording=" + this.f25704c + ", returnableOrderFlag=" + this.f25705d + ", returnDueDate=" + this.f25706e + ", no=" + this.f25707f + ", eReceiptId=" + this.f25708g + ", htmlExistenceFlag=" + this.h + ", returnExistenceFlag=" + this.f25709i + ", integratedOrderNo=" + this.f25710j + ", splitType=" + this.f25711k + ", splitOrders=" + this.f25712l + ", cancelable=" + this.f25713m + ", createdDateTime=" + this.f25714n + ", image=" + this.f25715o + ", active=" + this.f25716p + ", totalItems=" + this.f25717q + ", totalAmount=" + this.f25718r + ", isProvisionalOrder=" + this.f25719s + ", payAtStore=" + this.f25720t + ", payment=" + this.u + ", preOrderType=" + this.f25721v + ", delivery=" + this.f25722w + ", showDeliveryStatusBar=" + this.f25723x + ')';
    }
}
