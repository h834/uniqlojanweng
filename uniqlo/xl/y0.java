package xl;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ProductBusinessModel.kt */
/* loaded from: classes2.dex */
public final class y0 {
    public final boolean A;

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f36200a;

    /* renamed from: b, reason: collision with root package name */
    public final d0 f36201b;

    /* renamed from: c, reason: collision with root package name */
    public final String f36202c;

    /* renamed from: d, reason: collision with root package name */
    public final String f36203d;

    /* renamed from: e, reason: collision with root package name */
    public final String f36204e;

    /* renamed from: f, reason: collision with root package name */
    public final double f36205f;

    /* renamed from: g, reason: collision with root package name */
    public final Double f36206g;
    public final w0 h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final List<g0> f36207i;

    /* renamed from: j, reason: collision with root package name */
    public final s0 f36208j;

    /* renamed from: k, reason: collision with root package name */
    public final int f36209k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f36210l;

    /* renamed from: m, reason: collision with root package name */
    public final boolean f36211m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f36212n;

    /* renamed from: o, reason: collision with root package name */
    public final boolean f36213o;

    /* renamed from: p, reason: collision with root package name */
    public final q f36214p;

    /* renamed from: q, reason: collision with root package name */
    public final boolean f36215q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final gk.r f36216r;

    /* renamed from: s, reason: collision with root package name */
    public final Boolean f36217s;

    /* renamed from: t, reason: collision with root package name */
    public final boolean f36218t;
    public final Float u;

    /* renamed from: v, reason: collision with root package name */
    public final String f36219v;

    /* renamed from: w, reason: collision with root package name */
    public final String f36220w;

    /* renamed from: x, reason: collision with root package name */
    @NotNull
    public final String f36221x;

    /* renamed from: y, reason: collision with root package name */
    public final boolean f36222y;

    /* renamed from: z, reason: collision with root package name */
    public final boolean f36223z;

    /* JADX WARN: Removed duplicated region for block: B:41:0x00b7 A[SYNTHETIC] */
    /* JADX WARN: Removed duplicated region for block: B:43:? A[LOOP:0: B:32:0x0089->B:43:?, LOOP_END, SYNTHETIC] */
    /*
        Code decompiled incorrectly, please refer to instructions dump.
    */
    public y0(@NotNull String currency, d0 d0Var, String str, String str2, String str3, double d5, Double d10, w0 w0Var, @NotNull List<g0> flags, s0 s0Var, int i10, boolean z10, boolean z11, boolean z12, boolean z13, q qVar, boolean z14, @NotNull gk.r stockStatus, Boolean bool, boolean z15, Float f10, String str4, String str5) {
        boolean z16;
        boolean z17;
        boolean z18;
        String str6;
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(stockStatus, "stockStatus");
        this.f36200a = currency;
        this.f36201b = d0Var;
        this.f36202c = str;
        this.f36203d = str2;
        this.f36204e = str3;
        this.f36205f = d5;
        this.f36206g = d10;
        this.h = w0Var;
        this.f36207i = flags;
        this.f36208j = s0Var;
        this.f36209k = i10;
        this.f36210l = z10;
        this.f36211m = z11;
        this.f36212n = z12;
        this.f36213o = z13;
        this.f36214p = qVar;
        this.f36215q = z14;
        this.f36216r = stockStatus;
        this.f36217s = bool;
        this.f36218t = z15;
        this.u = f10;
        this.f36219v = str4;
        this.f36220w = str5;
        this.f36221x = (qVar == null || (str6 = qVar.f36041b) == null) ? "" : str6;
        List<g0> list = flags;
        boolean z19 = false;
        if (!(list instanceof Collection) || !list.isEmpty()) {
            for (g0 g0Var : list) {
                if (!Intrinsics.a(g0Var.f35883b, wl.a0.LIMITED_OFFER.getValue())) {
                    if (!Intrinsics.a(g0Var.f35883b, wl.a0.ONLINE_LIMITED.getValue())) {
                        z16 = false;
                        if (!z16) {
                            z17 = true;
                            break;
                        }
                    }
                }
                z16 = true;
                if (!z16) {
                }
            }
        }
        z17 = false;
        this.f36222y = z17;
        String str7 = this.f36204e;
        if (str7 != null) {
            if ((this.f36211m && this.f36210l) && this.f36215q) {
                z18 = true;
                this.f36223z = z18;
                if (str7 != null && this.f36215q) {
                    z19 = true;
                }
                this.A = z19;
            }
        }
        z18 = false;
        this.f36223z = z18;
        if (str7 != null) {
            z19 = true;
        }
        this.A = z19;
    }

    public static y0 a(y0 y0Var, int i10, boolean z10, boolean z11, gk.r rVar, String str, int i11) {
        String currency;
        d0 d0Var;
        String str2;
        String str3;
        String str4;
        double d5;
        Double d10;
        w0 w0Var;
        List<g0> flags;
        s0 s0Var;
        int i12;
        boolean z12;
        boolean z13;
        boolean z14;
        boolean z15;
        q qVar;
        boolean z16;
        gk.r stockStatus;
        Boolean bool;
        boolean z17;
        Float f10;
        String str5;
        String str6;
        if ((i11 & 1) != 0) {
            currency = y0Var.f36200a;
        } else {
            currency = null;
        }
        if ((i11 & 2) != 0) {
            d0Var = y0Var.f36201b;
        } else {
            d0Var = null;
        }
        if ((i11 & 4) != 0) {
            str2 = y0Var.f36202c;
        } else {
            str2 = null;
        }
        if ((i11 & 8) != 0) {
            str3 = y0Var.f36203d;
        } else {
            str3 = null;
        }
        if ((i11 & 16) != 0) {
            str4 = y0Var.f36204e;
        } else {
            str4 = null;
        }
        if ((i11 & 32) != 0) {
            d5 = y0Var.f36205f;
        } else {
            d5 = 0.0d;
        }
        if ((i11 & 64) != 0) {
            d10 = y0Var.f36206g;
        } else {
            d10 = null;
        }
        if ((i11 & 128) != 0) {
            w0Var = y0Var.h;
        } else {
            w0Var = null;
        }
        if ((i11 & 256) != 0) {
            flags = y0Var.f36207i;
        } else {
            flags = null;
        }
        if ((i11 & 512) != 0) {
            s0Var = y0Var.f36208j;
        } else {
            s0Var = null;
        }
        if ((i11 & 1024) != 0) {
            i12 = y0Var.f36209k;
        } else {
            i12 = i10;
        }
        if ((i11 & 2048) != 0) {
            z12 = y0Var.f36210l;
        } else {
            z12 = false;
        }
        if ((i11 & 4096) != 0) {
            z13 = y0Var.f36211m;
        } else {
            z13 = false;
        }
        if ((i11 & 8192) != 0) {
            z14 = y0Var.f36212n;
        } else {
            z14 = z10;
        }
        if ((i11 & 16384) != 0) {
            z15 = y0Var.f36213o;
        } else {
            z15 = z11;
        }
        if ((32768 & i11) != 0) {
            qVar = y0Var.f36214p;
        } else {
            qVar = null;
        }
        if ((65536 & i11) != 0) {
            z16 = y0Var.f36215q;
        } else {
            z16 = false;
        }
        if ((131072 & i11) != 0) {
            stockStatus = y0Var.f36216r;
        } else {
            stockStatus = rVar;
        }
        if ((i11 & 262144) != 0) {
            bool = y0Var.f36217s;
        } else {
            bool = null;
        }
        if ((524288 & i11) != 0) {
            z17 = y0Var.f36218t;
        } else {
            z17 = false;
        }
        if ((1048576 & i11) != 0) {
            f10 = y0Var.u;
        } else {
            f10 = null;
        }
        if ((2097152 & i11) != 0) {
            str5 = y0Var.f36219v;
        } else {
            str5 = null;
        }
        if ((i11 & 4194304) != 0) {
            str6 = y0Var.f36220w;
        } else {
            str6 = str;
        }
        Intrinsics.checkNotNullParameter(currency, "currency");
        Intrinsics.checkNotNullParameter(flags, "flags");
        Intrinsics.checkNotNullParameter(stockStatus, "stockStatus");
        return new y0(currency, d0Var, str2, str3, str4, d5, d10, w0Var, flags, s0Var, i12, z12, z13, z14, z15, qVar, z16, stockStatus, bool, z17, f10, str5, str6);
    }

    public final int b() {
        int i10;
        int i11 = 0;
        q qVar = this.f36214p;
        if (qVar != null) {
            i10 = qVar.f36040a;
        } else {
            i10 = 0;
        }
        int i12 = this.f36209k;
        if (i10 > 0) {
            if (qVar != null) {
                i11 = qVar.f36040a;
            }
            return Math.min(i12, Math.min(10, i11));
        }
        return Math.min(i12, 10);
    }

    public final boolean c() {
        if (this.f36209k > 0) {
            gk.r rVar = gk.r.IN_STOCK;
            gk.r rVar2 = this.f36216r;
            if (rVar2 == rVar || rVar2 == gk.r.LOW_STOCK || rVar2 == gk.r.BACK_ORDER_MAY_TRANSIT || rVar2 == gk.r.BACK_ORDER_WILL_TRANSIT || rVar2 == gk.r.PRE_ORDER) {
                return true;
            }
        }
        return false;
    }

    public final boolean d() {
        List<g0> list = this.f36207i;
        if ((list instanceof Collection) && list.isEmpty()) {
            return false;
        }
        Iterator<T> it = list.iterator();
        while (it.hasNext()) {
            if (Intrinsics.a(((g0) it.next()).f35883b, wl.a0.COMING_SOON.getValue())) {
                return true;
            }
        }
        return false;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof y0)) {
            return false;
        }
        y0 y0Var = (y0) obj;
        if (Intrinsics.a(this.f36200a, y0Var.f36200a) && Intrinsics.a(this.f36201b, y0Var.f36201b) && Intrinsics.a(this.f36202c, y0Var.f36202c) && Intrinsics.a(this.f36203d, y0Var.f36203d) && Intrinsics.a(this.f36204e, y0Var.f36204e) && Double.compare(this.f36205f, y0Var.f36205f) == 0 && Intrinsics.a(this.f36206g, y0Var.f36206g) && Intrinsics.a(this.h, y0Var.h) && Intrinsics.a(this.f36207i, y0Var.f36207i) && Intrinsics.a(this.f36208j, y0Var.f36208j) && this.f36209k == y0Var.f36209k && this.f36210l == y0Var.f36210l && this.f36211m == y0Var.f36211m && this.f36212n == y0Var.f36212n && this.f36213o == y0Var.f36213o && Intrinsics.a(this.f36214p, y0Var.f36214p) && this.f36215q == y0Var.f36215q && this.f36216r == y0Var.f36216r && Intrinsics.a(this.f36217s, y0Var.f36217s) && this.f36218t == y0Var.f36218t && Intrinsics.a(this.u, y0Var.u) && Intrinsics.a(this.f36219v, y0Var.f36219v) && Intrinsics.a(this.f36220w, y0Var.f36220w)) {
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
        int hashCode12 = this.f36200a.hashCode() * 31;
        int i10 = 0;
        d0 d0Var = this.f36201b;
        if (d0Var == null) {
            hashCode = 0;
        } else {
            hashCode = d0Var.hashCode();
        }
        int i11 = (hashCode12 + hashCode) * 31;
        String str = this.f36202c;
        if (str == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str2 = this.f36203d;
        if (str2 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str2.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str3 = this.f36204e;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int hashCode13 = (Double.hashCode(this.f36205f) + ((i13 + hashCode4) * 31)) * 31;
        Double d5 = this.f36206g;
        if (d5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = d5.hashCode();
        }
        int i14 = (hashCode13 + hashCode5) * 31;
        w0 w0Var = this.h;
        if (w0Var == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = w0Var.hashCode();
        }
        int c10 = a2.p.c(this.f36207i, (i14 + hashCode6) * 31, 31);
        s0 s0Var = this.f36208j;
        if (s0Var == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = s0Var.hashCode();
        }
        int d10 = a0.f.d(this.f36213o, a0.f.d(this.f36212n, a0.f.d(this.f36211m, a0.f.d(this.f36210l, ag.x.c(this.f36209k, (c10 + hashCode7) * 31, 31), 31), 31), 31), 31);
        q qVar = this.f36214p;
        if (qVar == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = qVar.hashCode();
        }
        int hashCode14 = (this.f36216r.hashCode() + a0.f.d(this.f36215q, (d10 + hashCode8) * 31, 31)) * 31;
        Boolean bool = this.f36217s;
        if (bool == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = bool.hashCode();
        }
        int d11 = a0.f.d(this.f36218t, (hashCode14 + hashCode9) * 31, 31);
        Float f10 = this.u;
        if (f10 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = f10.hashCode();
        }
        int i15 = (d11 + hashCode10) * 31;
        String str4 = this.f36219v;
        if (str4 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str4.hashCode();
        }
        int i16 = (i15 + hashCode11) * 31;
        String str5 = this.f36220w;
        if (str5 != null) {
            i10 = str5.hashCode();
        }
        return i16 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ProductSku(currency=");
        sb2.append(this.f36200a);
        sb2.append(", color=");
        sb2.append(this.f36201b);
        sb2.append(", l2Id=");
        sb2.append(this.f36202c);
        sb2.append(", alterationGroupId=");
        sb2.append(this.f36203d);
        sb2.append(", skuCode=");
        sb2.append(this.f36204e);
        sb2.append(", priceBase=");
        sb2.append(this.f36205f);
        sb2.append(", pricePromo=");
        sb2.append(this.f36206g);
        sb2.append(", size=");
        sb2.append(this.h);
        sb2.append(", flags=");
        sb2.append(this.f36207i);
        sb2.append(", pld=");
        sb2.append(this.f36208j);
        sb2.append(", stockQuantity=");
        sb2.append(this.f36209k);
        sb2.append(", salesAvailable=");
        sb2.append(this.f36210l);
        sb2.append(", displayAvailable=");
        sb2.append(this.f36211m);
        sb2.append(", isFavorite=");
        sb2.append(this.f36212n);
        sb2.append(", backInStockAvailable=");
        sb2.append(this.f36213o);
        sb2.append(", limitedPurchase=");
        sb2.append(this.f36214p);
        sb2.append(", searchInOtherStoresAvailable=");
        sb2.append(this.f36215q);
        sb2.append(", stockStatus=");
        sb2.append(this.f36216r);
        sb2.append(", discount=");
        sb2.append(this.f36217s);
        sb2.append(", isRepresentative=");
        sb2.append(this.f36218t);
        sb2.append(", dualPrice=");
        sb2.append(this.u);
        sb2.append(", dualPriceCurrency=");
        sb2.append(this.f36219v);
        sb2.append(", arrivalDescription=");
        return a0.a.n(sb2, this.f36220w, ")");
    }

    public /* synthetic */ y0(String str, d0 d0Var, String str2, String str3, String str4, double d5, Double d10, w0 w0Var, ArrayList arrayList, s0 s0Var, boolean z10, boolean z11, boolean z12, boolean z13, q qVar, boolean z14, Boolean bool, boolean z15, Float f10, String str5, String str6, int i10) {
        this(str, d0Var, str2, str3, str4, d5, d10, w0Var, arrayList, s0Var, 0, z10, z11, z12, (i10 & 16384) != 0 ? false : z13, (32768 & i10) != 0 ? null : qVar, (65536 & i10) != 0 ? true : z14, (131072 & i10) != 0 ? gk.r.OUT_OF_STOCK : null, bool, (524288 & i10) != 0 ? false : z15, f10, str5, (i10 & 4194304) != 0 ? null : str6);
    }
}
