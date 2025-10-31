package ao;

import ag.x;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: OrderDisplayItem.kt */
/* loaded from: classes2.dex */
public final class h implements i {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f6113a;

    /* renamed from: b, reason: collision with root package name */
    public final String f6114b;

    /* renamed from: c, reason: collision with root package name */
    public final String f6115c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final String f6116d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final String f6117e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final String f6118f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final String f6119g;
    public final boolean h;

    /* renamed from: i, reason: collision with root package name */
    public final boolean f6120i;

    /* renamed from: j, reason: collision with root package name */
    public final l f6121j;

    /* renamed from: k, reason: collision with root package name */
    public final int f6122k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f6123l;

    /* renamed from: m, reason: collision with root package name */
    public final String f6124m;

    /* renamed from: n, reason: collision with root package name */
    public final boolean f6125n;

    public h(String mainMessage, String str, String str2, String totalItems, String totalAmount, String statusMessage, String url, boolean z10, boolean z11, l lVar, int i10, boolean z12, String str3, boolean z13, int i11) {
        String str4;
        String str5;
        boolean z14;
        boolean z15;
        l lVar2;
        int i12;
        boolean z16;
        String str6;
        if ((i11 & 2) != 0) {
            str4 = null;
        } else {
            str4 = str;
        }
        if ((i11 & 4) != 0) {
            str5 = null;
        } else {
            str5 = str2;
        }
        if ((i11 & 128) != 0) {
            z14 = true;
        } else {
            z14 = z10;
        }
        if ((i11 & 256) != 0) {
            z15 = false;
        } else {
            z15 = z11;
        }
        if ((i11 & 512) != 0) {
            lVar2 = null;
        } else {
            lVar2 = lVar;
        }
        if ((i11 & 1024) != 0) {
            i12 = 0;
        } else {
            i12 = i10;
        }
        if ((i11 & 2048) != 0) {
            z16 = false;
        } else {
            z16 = z12;
        }
        if ((i11 & 4096) != 0) {
            str6 = null;
        } else {
            str6 = str3;
        }
        boolean z17 = (i11 & 8192) == 0 ? z13 : false;
        Intrinsics.checkNotNullParameter(mainMessage, "mainMessage");
        Intrinsics.checkNotNullParameter(totalItems, "totalItems");
        Intrinsics.checkNotNullParameter(totalAmount, "totalAmount");
        Intrinsics.checkNotNullParameter(statusMessage, "statusMessage");
        Intrinsics.checkNotNullParameter(url, "url");
        this.f6113a = mainMessage;
        this.f6114b = str4;
        this.f6115c = str5;
        this.f6116d = totalItems;
        this.f6117e = totalAmount;
        this.f6118f = statusMessage;
        this.f6119g = url;
        this.h = z14;
        this.f6120i = z15;
        this.f6121j = lVar2;
        this.f6122k = i12;
        this.f6123l = z16;
        this.f6124m = str6;
        this.f6125n = z17;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.a(this.f6113a, hVar.f6113a) && Intrinsics.a(this.f6114b, hVar.f6114b) && Intrinsics.a(this.f6115c, hVar.f6115c) && Intrinsics.a(this.f6116d, hVar.f6116d) && Intrinsics.a(this.f6117e, hVar.f6117e) && Intrinsics.a(this.f6118f, hVar.f6118f) && Intrinsics.a(this.f6119g, hVar.f6119g) && this.h == hVar.h && this.f6120i == hVar.f6120i && this.f6121j == hVar.f6121j && this.f6122k == hVar.f6122k && this.f6123l == hVar.f6123l && Intrinsics.a(this.f6124m, hVar.f6124m) && this.f6125n == hVar.f6125n) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4 = this.f6113a.hashCode() * 31;
        int i10 = 0;
        String str = this.f6114b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode4 + hashCode) * 31;
        String str2 = this.f6115c;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int d5 = a0.f.d(this.f6120i, a0.f.d(this.h, a0.a.d(this.f6119g, a0.a.d(this.f6118f, a0.a.d(this.f6117e, a0.a.d(this.f6116d, (i11 + hashCode2) * 31, 31), 31), 31), 31), 31), 31);
        l lVar = this.f6121j;
        if (lVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = lVar.hashCode();
        }
        int d10 = a0.f.d(this.f6123l, x.c(this.f6122k, (d5 + hashCode3) * 31, 31), 31);
        String str3 = this.f6124m;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return Boolean.hashCode(this.f6125n) + ((d10 + i10) * 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("NormalOrderDisplayItem(mainMessage=");
        sb2.append(this.f6113a);
        sb2.append(", detailMessage=");
        sb2.append(this.f6114b);
        sb2.append(", imageUrl=");
        sb2.append(this.f6115c);
        sb2.append(", totalItems=");
        sb2.append(this.f6116d);
        sb2.append(", totalAmount=");
        sb2.append(this.f6117e);
        sb2.append(", statusMessage=");
        sb2.append(this.f6118f);
        sb2.append(", url=");
        sb2.append(this.f6119g);
        sb2.append(", orderStatusEnabled=");
        sb2.append(this.h);
        sb2.append(", orderStatusBarVisible=");
        sb2.append(this.f6120i);
        sb2.append(", orderStatusBarType=");
        sb2.append(this.f6121j);
        sb2.append(", orderStatusBarNotches=");
        sb2.append(this.f6122k);
        sb2.append(", orderReturnDetailButtonVisible=");
        sb2.append(this.f6123l);
        sb2.append(", orderReturnDetailUrl=");
        sb2.append(this.f6124m);
        sb2.append(", orderOpenMembershipButtonVisible=");
        return a0.f.m(sb2, this.f6125n, ")");
    }
}
