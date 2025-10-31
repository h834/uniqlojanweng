package om;

import a0.f;
import a2.p;
import ag.x;
import com.fastretailing.data.search.entity.BusinessStatus;
import gk.b0;
import gk.q;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import lj.o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreDetailBusinessModel.kt */
/* loaded from: classes2.dex */
public final class b {
    public final String A;
    public final String B;
    public final String C;
    public final String D;
    public final boolean E;
    public final boolean F;
    public final boolean G;
    public final boolean H;
    public final String I;
    public final boolean J;
    public final String K;
    public final String L;
    public final boolean M;
    public final List<String> N;
    public final boolean O;

    @NotNull
    public final BusinessStatus P;
    public final String Q;
    public final String R;
    public final String S;

    @NotNull
    public final String T;

    @NotNull
    public final String U;

    /* renamed from: a, reason: collision with root package name */
    public final long f26681a;

    /* renamed from: b, reason: collision with root package name */
    public final String f26682b;

    /* renamed from: c, reason: collision with root package name */
    public final String f26683c;

    /* renamed from: d, reason: collision with root package name */
    public final b0 f26684d;

    /* renamed from: e, reason: collision with root package name */
    public final boolean f26685e;

    /* renamed from: f, reason: collision with root package name */
    @NotNull
    public final List<String> f26686f;

    /* renamed from: g, reason: collision with root package name */
    @NotNull
    public final List<q> f26687g;

    @NotNull
    public final Map<a, String> h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final Map<a, String> f26688i;

    /* renamed from: j, reason: collision with root package name */
    public final String f26689j;

    /* renamed from: k, reason: collision with root package name */
    public final String f26690k;

    /* renamed from: l, reason: collision with root package name */
    public final String f26691l;

    /* renamed from: m, reason: collision with root package name */
    public final String f26692m;

    /* renamed from: n, reason: collision with root package name */
    public final String f26693n;

    /* renamed from: o, reason: collision with root package name */
    public final String f26694o;

    /* renamed from: p, reason: collision with root package name */
    public final String f26695p;

    /* renamed from: q, reason: collision with root package name */
    public final int f26696q;

    /* renamed from: r, reason: collision with root package name */
    public final String f26697r;

    /* renamed from: s, reason: collision with root package name */
    public final String f26698s;

    /* renamed from: t, reason: collision with root package name */
    public final String f26699t;
    public final String u;

    /* renamed from: v, reason: collision with root package name */
    public final String f26700v;

    /* renamed from: w, reason: collision with root package name */
    public final String f26701w;

    /* renamed from: x, reason: collision with root package name */
    public final String f26702x;

    /* renamed from: y, reason: collision with root package name */
    public final String f26703y;

    /* renamed from: z, reason: collision with root package name */
    public final String f26704z;

    public b() {
        throw null;
    }

    public b(long j10, String str, String str2, b0 b0Var, boolean z10, ArrayList categoryLabels, ArrayList availableGenders, LinkedHashMap openTimes, LinkedHashMap closeTimes, String str3, String str4, String str5, String str6, String str7, String str8, String str9, int i10, String str10, String str11, String str12, String str13, String str14, String str15, String str16, String str17, String str18, String str19, String str20, String str21, String str22, boolean z11, String str23, boolean z12, String str24, String str25, boolean z13, ArrayList arrayList, BusinessStatus businessStatus, String str26, String str27, String str28) {
        String obj;
        Intrinsics.checkNotNullParameter(categoryLabels, "categoryLabels");
        Intrinsics.checkNotNullParameter(availableGenders, "availableGenders");
        Intrinsics.checkNotNullParameter(openTimes, "openTimes");
        Intrinsics.checkNotNullParameter(closeTimes, "closeTimes");
        Intrinsics.checkNotNullParameter(businessStatus, "businessStatus");
        this.f26681a = j10;
        this.f26682b = str;
        this.f26683c = str2;
        this.f26684d = b0Var;
        this.f26685e = z10;
        this.f26686f = categoryLabels;
        this.f26687g = availableGenders;
        this.h = openTimes;
        this.f26688i = closeTimes;
        this.f26689j = str3;
        this.f26690k = str4;
        this.f26691l = str5;
        this.f26692m = str6;
        this.f26693n = str7;
        this.f26694o = str8;
        this.f26695p = str9;
        this.f26696q = i10;
        this.f26697r = str10;
        this.f26698s = str11;
        this.f26699t = str12;
        this.u = str13;
        this.f26700v = str14;
        this.f26701w = str15;
        this.f26702x = str16;
        this.f26703y = str17;
        this.f26704z = str18;
        this.A = str19;
        this.B = str20;
        this.C = str21;
        this.D = str22;
        this.E = false;
        this.F = true;
        this.G = false;
        this.H = z11;
        this.I = str23;
        this.J = z12;
        this.K = str24;
        this.L = str25;
        this.M = z13;
        this.N = arrayList;
        this.O = false;
        this.P = businessStatus;
        this.Q = str26;
        this.R = str27;
        this.S = str28;
        StringBuilder sb2 = new StringBuilder();
        if (o0.f(str26)) {
            p.q(sb2, "(", str26, ") ");
        }
        if (o0.f(str27)) {
            p.q(sb2, "(", str27, ") ");
        }
        String obj2 = (str2 == null || (obj = r.U(str2).toString()) == null) ? null : r.T(obj).toString();
        sb2.append(obj2 == null ? "" : obj2);
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        this.T = sb3;
        StringBuilder sb4 = new StringBuilder();
        if (o0.f(str5)) {
            sb4.append(str5);
        }
        if (o0.f(str6)) {
            sb4.append("\n\n");
            sb4.append(str6);
        }
        if (o0.f(str7)) {
            sb4.append("\n\n");
            sb4.append(str7);
        }
        if (o0.f(str8)) {
            sb4.append("\n\n");
            sb4.append(str8);
        }
        String sb5 = sb4.toString();
        Intrinsics.checkNotNullExpressionValue(sb5, "toString(...)");
        this.U = sb5;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b)) {
            return false;
        }
        b bVar = (b) obj;
        if (this.f26681a == bVar.f26681a && Intrinsics.a(this.f26682b, bVar.f26682b) && Intrinsics.a(this.f26683c, bVar.f26683c) && this.f26684d == bVar.f26684d && this.f26685e == bVar.f26685e && Intrinsics.a(this.f26686f, bVar.f26686f) && Intrinsics.a(this.f26687g, bVar.f26687g) && Intrinsics.a(this.h, bVar.h) && Intrinsics.a(this.f26688i, bVar.f26688i) && Intrinsics.a(this.f26689j, bVar.f26689j) && Intrinsics.a(this.f26690k, bVar.f26690k) && Intrinsics.a(this.f26691l, bVar.f26691l) && Intrinsics.a(this.f26692m, bVar.f26692m) && Intrinsics.a(this.f26693n, bVar.f26693n) && Intrinsics.a(this.f26694o, bVar.f26694o) && Intrinsics.a(this.f26695p, bVar.f26695p) && this.f26696q == bVar.f26696q && Intrinsics.a(this.f26697r, bVar.f26697r) && Intrinsics.a(this.f26698s, bVar.f26698s) && Intrinsics.a(this.f26699t, bVar.f26699t) && Intrinsics.a(this.u, bVar.u) && Intrinsics.a(this.f26700v, bVar.f26700v) && Intrinsics.a(this.f26701w, bVar.f26701w) && Intrinsics.a(this.f26702x, bVar.f26702x) && Intrinsics.a(this.f26703y, bVar.f26703y) && Intrinsics.a(this.f26704z, bVar.f26704z) && Intrinsics.a(this.A, bVar.A) && Intrinsics.a(this.B, bVar.B) && Intrinsics.a(this.C, bVar.C) && Intrinsics.a(this.D, bVar.D) && this.E == bVar.E && this.F == bVar.F && this.G == bVar.G && this.H == bVar.H && Intrinsics.a(this.I, bVar.I) && this.J == bVar.J && Intrinsics.a(this.K, bVar.K) && Intrinsics.a(this.L, bVar.L) && this.M == bVar.M && Intrinsics.a(this.N, bVar.N) && this.O == bVar.O && this.P == bVar.P && Intrinsics.a(this.Q, bVar.Q) && Intrinsics.a(this.R, bVar.R) && Intrinsics.a(this.S, bVar.S)) {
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
        int hashCode17;
        int hashCode18;
        int hashCode19;
        int hashCode20;
        int hashCode21;
        int hashCode22;
        int hashCode23;
        int hashCode24;
        int hashCode25;
        int hashCode26;
        int hashCode27;
        int hashCode28;
        int hashCode29;
        int hashCode30 = Long.hashCode(this.f26681a) * 31;
        int i10 = 0;
        String str = this.f26682b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode30 + hashCode) * 31;
        String str2 = this.f26683c;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        b0 b0Var = this.f26684d;
        if (b0Var == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = b0Var.hashCode();
        }
        int hashCode31 = (this.f26688i.hashCode() + ((this.h.hashCode() + p.c(this.f26687g, p.c(this.f26686f, f.d(this.f26685e, (i12 + hashCode3) * 31, 31), 31), 31)) * 31)) * 31;
        String str3 = this.f26689j;
        if (str3 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str3.hashCode();
        }
        int i13 = (hashCode31 + hashCode4) * 31;
        String str4 = this.f26690k;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        String str5 = this.f26691l;
        if (str5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str5.hashCode();
        }
        int i15 = (i14 + hashCode6) * 31;
        String str6 = this.f26692m;
        if (str6 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str6.hashCode();
        }
        int i16 = (i15 + hashCode7) * 31;
        String str7 = this.f26693n;
        if (str7 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str7.hashCode();
        }
        int i17 = (i16 + hashCode8) * 31;
        String str8 = this.f26694o;
        if (str8 == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = str8.hashCode();
        }
        int i18 = (i17 + hashCode9) * 31;
        String str9 = this.f26695p;
        if (str9 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str9.hashCode();
        }
        int c10 = x.c(this.f26696q, (i18 + hashCode10) * 31, 31);
        String str10 = this.f26697r;
        if (str10 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str10.hashCode();
        }
        int i19 = (c10 + hashCode11) * 31;
        String str11 = this.f26698s;
        if (str11 == null) {
            hashCode12 = 0;
        } else {
            hashCode12 = str11.hashCode();
        }
        int i20 = (i19 + hashCode12) * 31;
        String str12 = this.f26699t;
        if (str12 == null) {
            hashCode13 = 0;
        } else {
            hashCode13 = str12.hashCode();
        }
        int i21 = (i20 + hashCode13) * 31;
        String str13 = this.u;
        if (str13 == null) {
            hashCode14 = 0;
        } else {
            hashCode14 = str13.hashCode();
        }
        int i22 = (i21 + hashCode14) * 31;
        String str14 = this.f26700v;
        if (str14 == null) {
            hashCode15 = 0;
        } else {
            hashCode15 = str14.hashCode();
        }
        int i23 = (i22 + hashCode15) * 31;
        String str15 = this.f26701w;
        if (str15 == null) {
            hashCode16 = 0;
        } else {
            hashCode16 = str15.hashCode();
        }
        int i24 = (i23 + hashCode16) * 31;
        String str16 = this.f26702x;
        if (str16 == null) {
            hashCode17 = 0;
        } else {
            hashCode17 = str16.hashCode();
        }
        int i25 = (i24 + hashCode17) * 31;
        String str17 = this.f26703y;
        if (str17 == null) {
            hashCode18 = 0;
        } else {
            hashCode18 = str17.hashCode();
        }
        int i26 = (i25 + hashCode18) * 31;
        String str18 = this.f26704z;
        if (str18 == null) {
            hashCode19 = 0;
        } else {
            hashCode19 = str18.hashCode();
        }
        int i27 = (i26 + hashCode19) * 31;
        String str19 = this.A;
        if (str19 == null) {
            hashCode20 = 0;
        } else {
            hashCode20 = str19.hashCode();
        }
        int i28 = (i27 + hashCode20) * 31;
        String str20 = this.B;
        if (str20 == null) {
            hashCode21 = 0;
        } else {
            hashCode21 = str20.hashCode();
        }
        int i29 = (i28 + hashCode21) * 31;
        String str21 = this.C;
        if (str21 == null) {
            hashCode22 = 0;
        } else {
            hashCode22 = str21.hashCode();
        }
        int i30 = (i29 + hashCode22) * 31;
        String str22 = this.D;
        if (str22 == null) {
            hashCode23 = 0;
        } else {
            hashCode23 = str22.hashCode();
        }
        int d5 = f.d(this.H, f.d(this.G, f.d(this.F, f.d(this.E, (i30 + hashCode23) * 31, 31), 31), 31), 31);
        String str23 = this.I;
        if (str23 == null) {
            hashCode24 = 0;
        } else {
            hashCode24 = str23.hashCode();
        }
        int d10 = f.d(this.J, (d5 + hashCode24) * 31, 31);
        String str24 = this.K;
        if (str24 == null) {
            hashCode25 = 0;
        } else {
            hashCode25 = str24.hashCode();
        }
        int i31 = (d10 + hashCode25) * 31;
        String str25 = this.L;
        if (str25 == null) {
            hashCode26 = 0;
        } else {
            hashCode26 = str25.hashCode();
        }
        int d11 = f.d(this.M, (i31 + hashCode26) * 31, 31);
        List<String> list = this.N;
        if (list == null) {
            hashCode27 = 0;
        } else {
            hashCode27 = list.hashCode();
        }
        int hashCode32 = (this.P.hashCode() + f.d(this.O, (d11 + hashCode27) * 31, 31)) * 31;
        String str26 = this.Q;
        if (str26 == null) {
            hashCode28 = 0;
        } else {
            hashCode28 = str26.hashCode();
        }
        int i32 = (hashCode32 + hashCode28) * 31;
        String str27 = this.R;
        if (str27 == null) {
            hashCode29 = 0;
        } else {
            hashCode29 = str27.hashCode();
        }
        int i33 = (i32 + hashCode29) * 31;
        String str28 = this.S;
        if (str28 != null) {
            i10 = str28.hashCode();
        }
        return i33 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StoreDetailBusinessModel(storeId=");
        sb2.append(this.f26681a);
        sb2.append(", g1ImsStoreId6=");
        sb2.append(this.f26682b);
        sb2.append(", storeName=");
        sb2.append(this.f26683c);
        sb2.append(", storeTypeCode=");
        sb2.append(this.f26684d);
        sb2.append(", parkingFlag=");
        sb2.append(this.f26685e);
        sb2.append(", categoryLabels=");
        sb2.append(this.f26686f);
        sb2.append(", availableGenders=");
        sb2.append(this.f26687g);
        sb2.append(", openTimes=");
        sb2.append(this.h);
        sb2.append(", closeTimes=");
        sb2.append(this.f26688i);
        sb2.append(", openHours=");
        sb2.append(this.f26689j);
        sb2.append(", storeHoliday=");
        sb2.append(this.f26690k);
        sb2.append(", announcement=");
        sb2.append(this.f26691l);
        sb2.append(", comment1=");
        sb2.append(this.f26692m);
        sb2.append(", comment2=");
        sb2.append(this.f26693n);
        sb2.append(", comment3=");
        sb2.append(this.f26694o);
        sb2.append(", pickupLocation=");
        sb2.append(this.f26695p);
        sb2.append(", clickAndCollectFlg=");
        sb2.append(this.f26696q);
        sb2.append(", postcode=");
        sb2.append(this.f26697r);
        sb2.append(", area1Name=");
        sb2.append(this.f26698s);
        sb2.append(", municipality=");
        sb2.append(this.f26699t);
        sb2.append(", number=");
        sb2.append(this.u);
        sb2.append(", building=");
        sb2.append(this.f26700v);
        sb2.append(", address=");
        sb2.append(this.f26701w);
        sb2.append(", phone=");
        sb2.append(this.f26702x);
        sb2.append(", lat=");
        sb2.append(this.f26703y);
        sb2.append(", lon=");
        sb2.append(this.f26704z);
        sb2.append(", carAccess=");
        sb2.append(this.A);
        sb2.append(", parkingComment=");
        sb2.append(this.B);
        sb2.append(", busAccess=");
        sb2.append(this.C);
        sb2.append(", trainAccess=");
        sb2.append(this.D);
        sb2.append(", newFlag=");
        sb2.append(this.E);
        sb2.append(", refitFlag=");
        sb2.append(this.F);
        sb2.append(", closedFlag=");
        sb2.append(this.G);
        sb2.append(", regionalRecruitFlag=");
        sb2.append(this.H);
        sb2.append(", regionalRecruitLinkUrl=");
        sb2.append(this.I);
        sb2.append(", recruitFlag=");
        sb2.append(this.J);
        sb2.append(", recruitLinkUrl=");
        sb2.append(this.K);
        sb2.append(", storeUrl=");
        sb2.append(this.L);
        sb2.append(", inventoryFlag=");
        sb2.append(this.M);
        sb2.append(", storeImages=");
        sb2.append(this.N);
        sb2.append(", isFavorite=");
        sb2.append(this.O);
        sb2.append(", businessStatus=");
        sb2.append(this.P);
        sb2.append(", businessStatusShortComment=");
        sb2.append(this.Q);
        sb2.append(", irregularOpenTimeShortComment=");
        sb2.append(this.R);
        sb2.append(", paymentMethods=");
        return a0.a.n(sb2, this.S, ")");
    }
}
