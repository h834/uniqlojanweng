package nk;

import a0.f;
import a2.p;
import ag.x;
import gk.r;
import gk.s;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import wl.a0;
import xl.g0;

/* compiled from: FavoriteProductItem.kt */
/* loaded from: classes2.dex */
public final class b {
    public final boolean A;
    public final boolean B;
    public final String C;
    public final Boolean D;
    public final String E;
    public final String F;
    public final Float G;
    public final String H;
    public final String I;
    public boolean J;
    public final boolean K;
    public final boolean L;
    public final boolean M;
    public final boolean N;
    public final boolean O;
    public final boolean P;
    public final boolean Q;
    public final boolean R;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f24461a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final s f24462b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final String f24463c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f24464d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f24465e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f24466f;

    /* renamed from: g, reason: collision with root package name */
    public final String f24467g;

    @NotNull
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final float f24468i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final r f24469j;

    /* renamed from: k, reason: collision with root package name */
    @NotNull
    public final String f24470k;

    /* renamed from: l, reason: collision with root package name */
    @NotNull
    public final String f24471l;

    /* renamed from: m, reason: collision with root package name */
    @NotNull
    public final String f24472m;

    /* renamed from: n, reason: collision with root package name */
    public final String f24473n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final String f24474o;

    /* renamed from: p, reason: collision with root package name */
    @NotNull
    public final String f24475p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f24476q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final String f24477r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final String f24478s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final String f24479t;
    public final boolean u;

    /* renamed from: v, reason: collision with root package name */
    @NotNull
    public final Map<String, String> f24480v;

    /* renamed from: w, reason: collision with root package name */
    @NotNull
    public final List<g0> f24481w;

    /* renamed from: x, reason: collision with root package name */
    public final boolean f24482x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f24483y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f24484z;

    /* JADX WARN: Code restructure failed: missing block: B:65:0x01d0, code lost:
    
        if (r1 == false) goto L87;
     */
    /* JADX WARN: Removed duplicated region for block: B:21:0x0154  */
    /* JADX WARN: Removed duplicated region for block: B:24:0x015b  */
    /* JADX WARN: Removed duplicated region for block: B:35:0x0179  */
    /* JADX WARN: Removed duplicated region for block: B:40:0x0184  */
    /* JADX WARN: Removed duplicated region for block: B:44:0x018c  */
    /* JADX WARN: Removed duplicated region for block: B:52:0x01a7  */
    /* JADX WARN: Removed duplicated region for block: B:57:0x01b8  */
    /* JADX WARN: Removed duplicated region for block: B:61:0x01c0  */
    /* JADX WARN: Removed duplicated region for block: B:63:0x01c8  */
    /* JADX WARN: Removed duplicated region for block: B:69:0x01c5  */
    /* JADX WARN: Removed duplicated region for block: B:72:0x0191  */
    /* JADX WARN: Removed duplicated region for block: B:77:0x0156  */
    /* JADX WARN: Removed duplicated region for block: B:82:0x0128  */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public b(@NotNull String id2, @NotNull s productType, @NotNull String l1Id, @NotNull String repL2Id, @NotNull String l2id, @NotNull String imageUrl, String str, @NotNull String currency, float f10, @NotNull r onlineStockStatus, @NotNull String color, @NotNull String colorCode, @NotNull String colorDisplayCode, String str2, @NotNull String sizeCode, @NotNull String sizeDisplayCode, boolean z10, @NotNull String pld, @NotNull String pldCode, @NotNull String pldDisplayCode, boolean z11, @NotNull Map<String, String> chips, @NotNull List<g0> flags, boolean z12, boolean z13, boolean z14, boolean z15, boolean z16, String str3, Boolean bool, String str4, String str5, Float f11, String str6, String str7) {
        boolean z17;
        List<g0> list;
        Iterator<T> it;
        boolean z18;
        boolean z19;
        boolean z20;
        boolean z21;
        boolean z22;
        Boolean bool2;
        Boolean bool3;
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(repL2Id, "repL2Id");
        Intrinsics.checkNotNullParameter(l2id, "l2id");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(onlineStockStatus, "onlineStockStatus");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(colorCode, "colorCode");
        Intrinsics.checkNotNullParameter(colorDisplayCode, "colorDisplayCode");
        Intrinsics.checkNotNullParameter(sizeCode, "sizeCode");
        Intrinsics.checkNotNullParameter(sizeDisplayCode, "sizeDisplayCode");
        Intrinsics.checkNotNullParameter(pld, "pld");
        Intrinsics.checkNotNullParameter(pldCode, "pldCode");
        Intrinsics.checkNotNullParameter(pldDisplayCode, "pldDisplayCode");
        Intrinsics.checkNotNullParameter(chips, "chips");
        Intrinsics.checkNotNullParameter(flags, "flags");
        this.f24461a = id2;
        this.f24462b = productType;
        this.f24463c = l1Id;
        this.f24464d = repL2Id;
        this.f24465e = l2id;
        this.f24466f = imageUrl;
        this.f24467g = str;
        this.h = currency;
        this.f24468i = f10;
        this.f24469j = onlineStockStatus;
        this.f24470k = color;
        this.f24471l = colorCode;
        this.f24472m = colorDisplayCode;
        this.f24473n = str2;
        this.f24474o = sizeCode;
        this.f24475p = sizeDisplayCode;
        this.f24476q = z10;
        this.f24477r = pld;
        this.f24478s = pldCode;
        this.f24479t = pldDisplayCode;
        this.u = z11;
        this.f24480v = chips;
        this.f24481w = flags;
        this.f24482x = z12;
        this.f24483y = z13;
        this.f24484z = z14;
        this.A = z15;
        this.B = z16;
        this.C = str3;
        this.D = bool;
        this.E = str4;
        this.F = str5;
        this.G = f11;
        this.H = str6;
        this.I = str7;
        boolean z23 = true;
        this.J = true;
        if (!z16) {
            if (sizeCode.length() > 0) {
                z17 = true;
                this.K = z17;
                list = flags;
                if ((list instanceof Collection) || !list.isEmpty()) {
                    it = list.iterator();
                    while (it.hasNext()) {
                        if (Intrinsics.a(((g0) it.next()).f35883b, a0.COMING_SOON.getValue())) {
                            z18 = true;
                            break;
                        }
                    }
                }
                z18 = false;
                z19 = this.f24482x;
                this.L = (z19 || !this.K || z18) ? false : true;
                this.M = this.f24462b != s.FLOWER;
                if (z19) {
                    if ((this.f24474o.length() > 0) && !this.K && !this.f24476q) {
                        z20 = true;
                        this.N = z20;
                        z21 = this.f24482x;
                        this.O = (z21 || this.C == null) ? false : true;
                        if (z21 && this.K) {
                            bool3 = this.D;
                            if ((bool3 == null ? bool3.booleanValue() : false) || this.f24469j.isAvailable() || z18) {
                                z22 = true;
                                this.P = z22;
                                this.Q = !this.f24483y && this.f24469j.isAvailable();
                                if (this.f24482x && this.K) {
                                    bool2 = this.D;
                                    if (bool2 == null ? bool2.booleanValue() : false) {
                                        if (!this.f24469j.isAvailable()) {
                                        }
                                    }
                                }
                                z23 = false;
                                this.R = z23;
                            }
                        }
                        z22 = false;
                        this.P = z22;
                        this.Q = !this.f24483y && this.f24469j.isAvailable();
                        if (this.f24482x) {
                            bool2 = this.D;
                            if (bool2 == null ? bool2.booleanValue() : false) {
                            }
                        }
                        z23 = false;
                        this.R = z23;
                    }
                }
                z20 = false;
                this.N = z20;
                z21 = this.f24482x;
                this.O = (z21 || this.C == null) ? false : true;
                if (z21) {
                    bool3 = this.D;
                    if (bool3 == null ? bool3.booleanValue() : false) {
                    }
                    z22 = true;
                    this.P = z22;
                    this.Q = !this.f24483y && this.f24469j.isAvailable();
                    if (this.f24482x) {
                    }
                    z23 = false;
                    this.R = z23;
                }
                z22 = false;
                this.P = z22;
                this.Q = !this.f24483y && this.f24469j.isAvailable();
                if (this.f24482x) {
                }
                z23 = false;
                this.R = z23;
            }
        }
        z17 = false;
        this.K = z17;
        list = flags;
        if (list instanceof Collection) {
        }
        it = list.iterator();
        while (it.hasNext()) {
        }
        z18 = false;
        z19 = this.f24482x;
        this.L = (z19 || !this.K || z18) ? false : true;
        this.M = this.f24462b != s.FLOWER;
        if (z19) {
        }
        z20 = false;
        this.N = z20;
        z21 = this.f24482x;
        this.O = (z21 || this.C == null) ? false : true;
        if (z21) {
        }
        z22 = false;
        this.P = z22;
        this.Q = !this.f24483y && this.f24469j.isAvailable();
        if (this.f24482x) {
        }
        z23 = false;
        this.R = z23;
    }

    public static b a(b bVar, List flags) {
        String id2 = bVar.f24461a;
        s productType = bVar.f24462b;
        String l1Id = bVar.f24463c;
        String repL2Id = bVar.f24464d;
        String l2id = bVar.f24465e;
        String imageUrl = bVar.f24466f;
        String str = bVar.f24467g;
        String currency = bVar.h;
        r onlineStockStatus = bVar.f24469j;
        String color = bVar.f24470k;
        String colorCode = bVar.f24471l;
        String colorDisplayCode = bVar.f24472m;
        String str2 = bVar.f24473n;
        String sizeCode = bVar.f24474o;
        String sizeDisplayCode = bVar.f24475p;
        boolean z10 = bVar.f24476q;
        String pld = bVar.f24477r;
        String pldCode = bVar.f24478s;
        String pldDisplayCode = bVar.f24479t;
        boolean z11 = bVar.u;
        Map<String, String> chips = bVar.f24480v;
        boolean z12 = bVar.f24482x;
        boolean z13 = bVar.f24483y;
        boolean z14 = bVar.f24484z;
        boolean z15 = bVar.A;
        boolean z16 = bVar.B;
        String str3 = bVar.C;
        Boolean bool = bVar.D;
        String str4 = bVar.E;
        String str5 = bVar.F;
        Float f10 = bVar.G;
        String str6 = bVar.H;
        String str7 = bVar.I;
        bVar.getClass();
        Intrinsics.checkNotNullParameter(id2, "id");
        Intrinsics.checkNotNullParameter(productType, "productType");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(repL2Id, "repL2Id");
        Intrinsics.checkNotNullParameter(l2id, "l2id");
        Intrinsics.checkNotNullParameter(imageUrl, "imageUrl");
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(onlineStockStatus, "onlineStockStatus");
        Intrinsics.checkNotNullParameter(color, "color");
        Intrinsics.checkNotNullParameter(colorCode, "colorCode");
        Intrinsics.checkNotNullParameter(colorDisplayCode, "colorDisplayCode");
        Intrinsics.checkNotNullParameter(sizeCode, "sizeCode");
        Intrinsics.checkNotNullParameter(sizeDisplayCode, "sizeDisplayCode");
        Intrinsics.checkNotNullParameter(pld, "pld");
        Intrinsics.checkNotNullParameter(pldCode, "pldCode");
        Intrinsics.checkNotNullParameter(pldDisplayCode, "pldDisplayCode");
        Intrinsics.checkNotNullParameter(chips, "chips");
        Intrinsics.checkNotNullParameter(flags, "flags");
        return new b(id2, productType, l1Id, repL2Id, l2id, imageUrl, str, currency, -1.0f, onlineStockStatus, color, colorCode, colorDisplayCode, str2, sizeCode, sizeDisplayCode, z10, pld, pldCode, pldDisplayCode, z11, chips, flags, z12, z13, z14, z15, z16, str3, bool, str4, str5, f10, str6, str7);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f24461a, bVar.f24461a) && this.f24462b == bVar.f24462b && Intrinsics.a(this.f24463c, bVar.f24463c) && Intrinsics.a(this.f24464d, bVar.f24464d) && Intrinsics.a(this.f24465e, bVar.f24465e) && Intrinsics.a(this.f24466f, bVar.f24466f) && Intrinsics.a(this.f24467g, bVar.f24467g) && Intrinsics.a(this.h, bVar.h) && Float.compare(this.f24468i, bVar.f24468i) == 0 && this.f24469j == bVar.f24469j && Intrinsics.a(this.f24470k, bVar.f24470k) && Intrinsics.a(this.f24471l, bVar.f24471l) && Intrinsics.a(this.f24472m, bVar.f24472m) && Intrinsics.a(this.f24473n, bVar.f24473n) && Intrinsics.a(this.f24474o, bVar.f24474o) && Intrinsics.a(this.f24475p, bVar.f24475p) && this.f24476q == bVar.f24476q && Intrinsics.a(this.f24477r, bVar.f24477r) && Intrinsics.a(this.f24478s, bVar.f24478s) && Intrinsics.a(this.f24479t, bVar.f24479t) && this.u == bVar.u && Intrinsics.a(this.f24480v, bVar.f24480v) && Intrinsics.a(this.f24481w, bVar.f24481w) && this.f24482x == bVar.f24482x && this.f24483y == bVar.f24483y && this.f24484z == bVar.f24484z && this.A == bVar.A && this.B == bVar.B && Intrinsics.a(this.C, bVar.C) && Intrinsics.a(this.D, bVar.D) && Intrinsics.a(this.E, bVar.E) && Intrinsics.a(this.F, bVar.F) && Intrinsics.a(this.G, bVar.G) && Intrinsics.a(this.H, bVar.H) && Intrinsics.a(this.I, bVar.I)) {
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
        int d5 = a0.a.d(this.f24466f, a0.a.d(this.f24465e, a0.a.d(this.f24464d, a0.a.d(this.f24463c, (this.f24462b.hashCode() + (this.f24461a.hashCode() * 31)) * 31, 31), 31), 31), 31);
        int i10 = 0;
        String str = this.f24467g;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int d10 = a0.a.d(this.f24472m, a0.a.d(this.f24471l, a0.a.d(this.f24470k, (this.f24469j.hashCode() + x.b(this.f24468i, a0.a.d(this.h, (d5 + hashCode) * 31, 31), 31)) * 31, 31), 31), 31);
        String str2 = this.f24473n;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int d11 = f.d(this.B, f.d(this.A, f.d(this.f24484z, f.d(this.f24483y, f.d(this.f24482x, p.c(this.f24481w, (this.f24480v.hashCode() + f.d(this.u, a0.a.d(this.f24479t, a0.a.d(this.f24478s, a0.a.d(this.f24477r, f.d(this.f24476q, a0.a.d(this.f24475p, a0.a.d(this.f24474o, (d10 + hashCode2) * 31, 31), 31), 31), 31), 31), 31), 31)) * 31, 31), 31), 31), 31), 31), 31);
        String str3 = this.C;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i11 = (d11 + hashCode3) * 31;
        Boolean bool = this.D;
        if (bool == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = bool.hashCode();
        }
        int i12 = (i11 + hashCode4) * 31;
        String str4 = this.E;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i13 = (i12 + hashCode5) * 31;
        String str5 = this.F;
        if (str5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str5.hashCode();
        }
        int i14 = (i13 + hashCode6) * 31;
        Float f10 = this.G;
        if (f10 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = f10.hashCode();
        }
        int i15 = (i14 + hashCode7) * 31;
        String str6 = this.H;
        if (str6 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str6.hashCode();
        }
        int i16 = (i15 + hashCode8) * 31;
        String str7 = this.I;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("FavoriteProductItem(id=");
        sb2.append(this.f24461a);
        sb2.append(", productType=");
        sb2.append(this.f24462b);
        sb2.append(", l1Id=");
        sb2.append(this.f24463c);
        sb2.append(", repL2Id=");
        sb2.append(this.f24464d);
        sb2.append(", l2id=");
        sb2.append(this.f24465e);
        sb2.append(", imageUrl=");
        sb2.append(this.f24466f);
        sb2.append(", name=");
        sb2.append(this.f24467g);
        sb2.append(", currency=");
        sb2.append(this.h);
        sb2.append(", price=");
        sb2.append(this.f24468i);
        sb2.append(", onlineStockStatus=");
        sb2.append(this.f24469j);
        sb2.append(", color=");
        sb2.append(this.f24470k);
        sb2.append(", colorCode=");
        sb2.append(this.f24471l);
        sb2.append(", colorDisplayCode=");
        sb2.append(this.f24472m);
        sb2.append(", size=");
        sb2.append(this.f24473n);
        sb2.append(", sizeCode=");
        sb2.append(this.f24474o);
        sb2.append(", sizeDisplayCode=");
        sb2.append(this.f24475p);
        sb2.append(", sizeHidden=");
        sb2.append(this.f24476q);
        sb2.append(", pld=");
        sb2.append(this.f24477r);
        sb2.append(", pldCode=");
        sb2.append(this.f24478s);
        sb2.append(", pldDisplayCode=");
        sb2.append(this.f24479t);
        sb2.append(", pldHidden=");
        sb2.append(this.u);
        sb2.append(", chips=");
        sb2.append(this.f24480v);
        sb2.append(", flags=");
        sb2.append(this.f24481w);
        sb2.append(", displayAvailable=");
        sb2.append(this.f24482x);
        sb2.append(", salesAvailable=");
        sb2.append(this.f24483y);
        sb2.append(", isPinned=");
        sb2.append(this.f24484z);
        sb2.append(", discount=");
        sb2.append(this.A);
        sb2.append(", isRepresentative=");
        sb2.append(this.B);
        sb2.append(", alterationGroupId=");
        sb2.append(this.C);
        sb2.append(", backInStockAvailable=");
        sb2.append(this.D);
        sb2.append(", priceGroupSequence=");
        sb2.append(this.E);
        sb2.append(", genderName=");
        sb2.append(this.F);
        sb2.append(", dualPrice=");
        sb2.append(this.G);
        sb2.append(", dualPriceCurrency=");
        sb2.append(this.H);
        sb2.append(", arrivalDescription=");
        return a0.a.n(sb2, this.I, ")");
    }
}
