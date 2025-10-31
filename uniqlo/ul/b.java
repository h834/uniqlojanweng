package ul;

import ag.x;
import java.util.ArrayList;
import java.util.List;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import xl.d0;
import xl.s0;
import xl.w0;

/* compiled from: StoreModeBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {

    /* renamed from: a, reason: collision with root package name */
    @NotNull
    public final String f32672a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final String f32673b;

    /* renamed from: c, reason: collision with root package name */
    public final String f32674c;

    /* renamed from: d, reason: collision with root package name */
    public final String f32675d;

    /* renamed from: e, reason: collision with root package name */
    public final w0 f32676e;

    /* renamed from: f, reason: collision with root package name */
    public final s0 f32677f;

    /* renamed from: g, reason: collision with root package name */
    public final d0 f32678g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f32679i;

    /* renamed from: j, reason: collision with root package name */
    public final String f32680j;

    /* renamed from: k, reason: collision with root package name */
    public final String f32681k;

    /* renamed from: l, reason: collision with root package name */
    public final List<d0> f32682l;

    /* renamed from: m, reason: collision with root package name */
    public final List<w0> f32683m;

    /* renamed from: n, reason: collision with root package name */
    public final List<s0> f32684n;

    /* renamed from: o, reason: collision with root package name */
    public final String f32685o;

    /* renamed from: p, reason: collision with root package name */
    public final Double f32686p;

    /* renamed from: q, reason: collision with root package name */
    public final int f32687q;

    /* renamed from: r, reason: collision with root package name */
    @NotNull
    public final String f32688r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final String f32689s;

    /* renamed from: t, reason: collision with root package name */
    @NotNull
    public final List<a> f32690t;

    /* compiled from: StoreModeBusinessModel.kt */
    /* loaded from: classes2.dex */
    public static final class a {

        /* renamed from: a, reason: collision with root package name */
        @NotNull
        public final String f32691a;

        /* renamed from: b, reason: collision with root package name */
        @NotNull
        public final String f32692b;

        public a(@NotNull String l3Id, @NotNull String epc) {
            Intrinsics.checkNotNullParameter(l3Id, "l3Id");
            Intrinsics.checkNotNullParameter(epc, "epc");
            this.f32691a = l3Id;
            this.f32692b = epc;
        }

        public final boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof a)) {
                return false;
            }
            a aVar = (a) obj;
            if (Intrinsics.a(this.f32691a, aVar.f32691a) && Intrinsics.a(this.f32692b, aVar.f32692b)) {
                return true;
            }
            return false;
        }

        public final int hashCode() {
            return this.f32692b.hashCode() + (this.f32691a.hashCode() * 31);
        }

        @NotNull
        public final String toString() {
            StringBuilder sb2 = new StringBuilder("Plu(l3Id=");
            sb2.append(this.f32691a);
            sb2.append(", epc=");
            return a0.a.n(sb2, this.f32692b, ")");
        }
    }

    public b(@NotNull String productId, @NotNull String l1Id, String str, String str2, w0 w0Var, s0 s0Var, d0 d0Var, String str3, String str4, String str5, String str6, List<d0> list, List<w0> list2, List<s0> list3, String str7, Double d5, int i10, @NotNull String imsL2Id, @NotNull String communicationCode, @NotNull List<a> pluInfo) {
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(imsL2Id, "imsL2Id");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(pluInfo, "pluInfo");
        this.f32672a = productId;
        this.f32673b = l1Id;
        this.f32674c = str;
        this.f32675d = str2;
        this.f32676e = w0Var;
        this.f32677f = s0Var;
        this.f32678g = d0Var;
        this.h = str3;
        this.f32679i = str4;
        this.f32680j = str5;
        this.f32681k = str6;
        this.f32682l = list;
        this.f32683m = list2;
        this.f32684n = list3;
        this.f32685o = str7;
        this.f32686p = d5;
        this.f32687q = i10;
        this.f32688r = imsL2Id;
        this.f32689s = communicationCode;
        this.f32690t = pluInfo;
    }

    public static b a(b bVar, int i10, ArrayList arrayList, int i11) {
        String productId;
        String l1Id;
        String str;
        String str2;
        w0 w0Var;
        s0 s0Var;
        d0 d0Var;
        String str3;
        String str4;
        String str5;
        String str6;
        List<d0> list;
        List<w0> list2;
        List<s0> list3;
        String str7;
        Double d5;
        int i12;
        String imsL2Id;
        List<a> pluInfo;
        String communicationCode = null;
        if ((i11 & 1) != 0) {
            productId = bVar.f32672a;
        } else {
            productId = null;
        }
        if ((i11 & 2) != 0) {
            l1Id = bVar.f32673b;
        } else {
            l1Id = null;
        }
        if ((i11 & 4) != 0) {
            str = bVar.f32674c;
        } else {
            str = null;
        }
        if ((i11 & 8) != 0) {
            str2 = bVar.f32675d;
        } else {
            str2 = null;
        }
        if ((i11 & 16) != 0) {
            w0Var = bVar.f32676e;
        } else {
            w0Var = null;
        }
        if ((i11 & 32) != 0) {
            s0Var = bVar.f32677f;
        } else {
            s0Var = null;
        }
        if ((i11 & 64) != 0) {
            d0Var = bVar.f32678g;
        } else {
            d0Var = null;
        }
        if ((i11 & 128) != 0) {
            str3 = bVar.h;
        } else {
            str3 = null;
        }
        if ((i11 & 256) != 0) {
            str4 = bVar.f32679i;
        } else {
            str4 = null;
        }
        if ((i11 & 512) != 0) {
            str5 = bVar.f32680j;
        } else {
            str5 = null;
        }
        if ((i11 & 1024) != 0) {
            str6 = bVar.f32681k;
        } else {
            str6 = null;
        }
        if ((i11 & 2048) != 0) {
            list = bVar.f32682l;
        } else {
            list = null;
        }
        if ((i11 & 4096) != 0) {
            list2 = bVar.f32683m;
        } else {
            list2 = null;
        }
        if ((i11 & 8192) != 0) {
            list3 = bVar.f32684n;
        } else {
            list3 = null;
        }
        if ((i11 & 16384) != 0) {
            str7 = bVar.f32685o;
        } else {
            str7 = null;
        }
        if ((32768 & i11) != 0) {
            d5 = bVar.f32686p;
        } else {
            d5 = null;
        }
        if ((65536 & i11) != 0) {
            i12 = bVar.f32687q;
        } else {
            i12 = i10;
        }
        if ((131072 & i11) != 0) {
            imsL2Id = bVar.f32688r;
        } else {
            imsL2Id = null;
        }
        if ((262144 & i11) != 0) {
            communicationCode = bVar.f32689s;
        }
        if ((i11 & 524288) != 0) {
            pluInfo = bVar.f32690t;
        } else {
            pluInfo = arrayList;
        }
        Intrinsics.checkNotNullParameter(productId, "productId");
        Intrinsics.checkNotNullParameter(l1Id, "l1Id");
        Intrinsics.checkNotNullParameter(imsL2Id, "imsL2Id");
        Intrinsics.checkNotNullParameter(communicationCode, "communicationCode");
        Intrinsics.checkNotNullParameter(pluInfo, "pluInfo");
        return new b(productId, l1Id, str, str2, w0Var, s0Var, d0Var, str3, str4, str5, str6, list, list2, list3, str7, d5, i12, imsL2Id, communicationCode, pluInfo);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (Intrinsics.a(this.f32672a, bVar.f32672a) && Intrinsics.a(this.f32673b, bVar.f32673b) && Intrinsics.a(this.f32674c, bVar.f32674c) && Intrinsics.a(this.f32675d, bVar.f32675d) && Intrinsics.a(this.f32676e, bVar.f32676e) && Intrinsics.a(this.f32677f, bVar.f32677f) && Intrinsics.a(this.f32678g, bVar.f32678g) && Intrinsics.a(this.h, bVar.h) && Intrinsics.a(this.f32679i, bVar.f32679i) && Intrinsics.a(this.f32680j, bVar.f32680j) && Intrinsics.a(this.f32681k, bVar.f32681k) && Intrinsics.a(this.f32682l, bVar.f32682l) && Intrinsics.a(this.f32683m, bVar.f32683m) && Intrinsics.a(this.f32684n, bVar.f32684n) && Intrinsics.a(this.f32685o, bVar.f32685o) && Intrinsics.a(this.f32686p, bVar.f32686p) && this.f32687q == bVar.f32687q && Intrinsics.a(this.f32688r, bVar.f32688r) && Intrinsics.a(this.f32689s, bVar.f32689s) && Intrinsics.a(this.f32690t, bVar.f32690t)) {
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
        int d5 = a0.a.d(this.f32673b, this.f32672a.hashCode() * 31, 31);
        int i10 = 0;
        String str = this.f32674c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (d5 + hashCode) * 31;
        String str2 = this.f32675d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        w0 w0Var = this.f32676e;
        if (w0Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = w0Var.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        s0 s0Var = this.f32677f;
        if (s0Var == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = s0Var.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        d0 d0Var = this.f32678g;
        if (d0Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = d0Var.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str3 = this.h;
        if (str3 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str3.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str4 = this.f32679i;
        if (str4 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str4.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str5 = this.f32680j;
        if (str5 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str5.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str6 = this.f32681k;
        if (str6 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str6.hashCode();
        }
        int i19 = (i18 + hashCode9) * 31;
        List<d0> list = this.f32682l;
        if (list == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = list.hashCode();
        }
        int i20 = (i19 + hashCode10) * 31;
        List<w0> list2 = this.f32683m;
        if (list2 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = list2.hashCode();
        }
        int i21 = (i20 + hashCode11) * 31;
        List<s0> list3 = this.f32684n;
        if (list3 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = list3.hashCode();
        }
        int i22 = (i21 + hashCode12) * 31;
        String str7 = this.f32685o;
        if (str7 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str7.hashCode();
        }
        int i23 = (i22 + hashCode13) * 31;
        Double d10 = this.f32686p;
        if (d10 != null) {
            i10 = d10.hashCode();
        }
        return this.f32690t.hashCode() + a0.a.d(this.f32689s, a0.a.d(this.f32688r, x.c(this.f32687q, (i23 + i10) * 31, 31), 31), 31);
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StoreModeBusinessModel(productId=");
        sb2.append(this.f32672a);
        sb2.append(", l1Id=");
        sb2.append(this.f32673b);
        sb2.append(", l2Id=");
        sb2.append(this.f32674c);
        sb2.append(", repL2Id=");
        sb2.append(this.f32675d);
        sb2.append(", repSize=");
        sb2.append(this.f32676e);
        sb2.append(", repPld=");
        sb2.append(this.f32677f);
        sb2.append(", repColor=");
        sb2.append(this.f32678g);
        sb2.append(", name=");
        sb2.append(this.h);
        sb2.append(", genderName=");
        sb2.append(this.f32679i);
        sb2.append(", repColorDisplayCode=");
        sb2.append(this.f32680j);
        sb2.append(", imageUrl=");
        sb2.append(this.f32681k);
        sb2.append(", colors=");
        sb2.append(this.f32682l);
        sb2.append(", sizes=");
        sb2.append(this.f32683m);
        sb2.append(", plds=");
        sb2.append(this.f32684n);
        sb2.append(", priceGroupSequence=");
        sb2.append(this.f32685o);
        sb2.append(", price=");
        sb2.append(this.f32686p);
        sb2.append(", amount=");
        sb2.append(this.f32687q);
        sb2.append(", imsL2Id=");
        sb2.append(this.f32688r);
        sb2.append(", communicationCode=");
        sb2.append(this.f32689s);
        sb2.append(", pluInfo=");
        return androidx.activity.b.i(sb2, this.f32690t, ")");
    }
}
