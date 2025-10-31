package qm;

import a2.p;
import com.fastretailing.data.search.entity.BusinessStatus;
import gk.b0;
import gk.q;
import gk.x;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.r;
import lj.o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: StoreListItemBusinessModel.kt */
/* loaded from: classes2.dex */
public final class h {

    /* renamed from: a, reason: collision with root package name */
    public final String f28579a;

    /* renamed from: b, reason: collision with root package name */
    @NotNull
    public final b0 f28580b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<q> f28581c;

    /* renamed from: d, reason: collision with root package name */
    @NotNull
    public final Map<om.a, String> f28582d;

    /* renamed from: e, reason: collision with root package name */
    @NotNull
    public final Map<om.a, String> f28583e;

    /* renamed from: f, reason: collision with root package name */
    public final String f28584f;

    /* renamed from: g, reason: collision with root package name */
    public final String f28585g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f28586i;

    /* renamed from: j, reason: collision with root package name */
    public final String f28587j;

    /* renamed from: k, reason: collision with root package name */
    public final boolean f28588k;

    /* renamed from: l, reason: collision with root package name */
    public final x f28589l;

    /* renamed from: m, reason: collision with root package name */
    public final Boolean f28590m;

    /* renamed from: n, reason: collision with root package name */
    public final uk.d f28591n;

    /* renamed from: o, reason: collision with root package name */
    public final String f28592o;

    /* renamed from: p, reason: collision with root package name */
    public final String f28593p;

    /* renamed from: q, reason: collision with root package name */
    @NotNull
    public final BusinessStatus f28594q;

    /* renamed from: r, reason: collision with root package name */
    public final String f28595r;

    /* renamed from: s, reason: collision with root package name */
    @NotNull
    public final String f28596s;

    public h(String str, @NotNull b0 storeTypeCode, @NotNull ArrayList availableGenders, @NotNull Map openTimes, @NotNull Map closeTimes, String str2, String str3, String str4, String str5, String str6, boolean z10, x xVar, Boolean bool, String str7, String str8, @NotNull BusinessStatus businessStatus, String str9) {
        String obj;
        Intrinsics.checkNotNullParameter(storeTypeCode, "storeTypeCode");
        Intrinsics.checkNotNullParameter(availableGenders, "availableGenders");
        Intrinsics.checkNotNullParameter(openTimes, "openTimes");
        Intrinsics.checkNotNullParameter(closeTimes, "closeTimes");
        Intrinsics.checkNotNullParameter(businessStatus, "businessStatus");
        this.f28579a = str;
        this.f28580b = storeTypeCode;
        this.f28581c = availableGenders;
        this.f28582d = openTimes;
        this.f28583e = closeTimes;
        this.f28584f = str2;
        this.f28585g = str3;
        this.h = str4;
        this.f28586i = str5;
        this.f28587j = str6;
        this.f28588k = z10;
        this.f28589l = xVar;
        this.f28590m = bool;
        String str10 = null;
        this.f28591n = null;
        this.f28592o = str7;
        this.f28593p = str8;
        this.f28594q = businessStatus;
        this.f28595r = str9;
        StringBuilder sb2 = new StringBuilder();
        if (o0.f(str7)) {
            p.q(sb2, "(", str7, ") ");
        }
        if (o0.f(str8)) {
            p.q(sb2, "(", str8, ") ");
        }
        if (str != null && (obj = r.U(str).toString()) != null) {
            str10 = r.T(obj).toString();
        }
        sb2.append(str10 == null ? "" : str10);
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        this.f28596s = sb3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof h)) {
            return false;
        }
        h hVar = (h) obj;
        if (Intrinsics.a(this.f28579a, hVar.f28579a) && this.f28580b == hVar.f28580b && Intrinsics.a(this.f28581c, hVar.f28581c) && Intrinsics.a(this.f28582d, hVar.f28582d) && Intrinsics.a(this.f28583e, hVar.f28583e) && Intrinsics.a(this.f28584f, hVar.f28584f) && Intrinsics.a(this.f28585g, hVar.f28585g) && Intrinsics.a(this.h, hVar.h) && Intrinsics.a(this.f28586i, hVar.f28586i) && Intrinsics.a(this.f28587j, hVar.f28587j) && this.f28588k == hVar.f28588k && this.f28589l == hVar.f28589l && Intrinsics.a(this.f28590m, hVar.f28590m) && Intrinsics.a(this.f28591n, hVar.f28591n) && Intrinsics.a(this.f28592o, hVar.f28592o) && Intrinsics.a(this.f28593p, hVar.f28593p) && this.f28594q == hVar.f28594q && Intrinsics.a(this.f28595r, hVar.f28595r)) {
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
        int i10 = 0;
        String str = this.f28579a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode12 = (this.f28583e.hashCode() + ((this.f28582d.hashCode() + p.c(this.f28581c, (this.f28580b.hashCode() + (hashCode * 31)) * 31, 31)) * 31)) * 31;
        String str2 = this.f28584f;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (hashCode12 + hashCode2) * 31;
        String str3 = this.f28585g;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        String str4 = this.h;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        String str5 = this.f28586i;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        String str6 = this.f28587j;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int d5 = a0.f.d(this.f28588k, (i14 + hashCode6) * 31, 31);
        x xVar = this.f28589l;
        if (xVar == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = xVar.hashCode();
        }
        int i15 = (d5 + hashCode7) * 31;
        Boolean bool = this.f28590m;
        if (bool == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = bool.hashCode();
        }
        int i16 = (i15 + hashCode8) * 31;
        uk.d dVar = this.f28591n;
        if (dVar == null) {
            hashCode9 = 0;
        } else {
            hashCode9 = dVar.hashCode();
        }
        int i17 = (i16 + hashCode9) * 31;
        String str7 = this.f28592o;
        if (str7 == null) {
            hashCode10 = 0;
        } else {
            hashCode10 = str7.hashCode();
        }
        int i18 = (i17 + hashCode10) * 31;
        String str8 = this.f28593p;
        if (str8 == null) {
            hashCode11 = 0;
        } else {
            hashCode11 = str8.hashCode();
        }
        int hashCode13 = (this.f28594q.hashCode() + ((i18 + hashCode11) * 31)) * 31;
        String str9 = this.f28595r;
        if (str9 != null) {
            i10 = str9.hashCode();
        }
        return hashCode13 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("StoreListItemBusinessModel(storeName=");
        sb2.append(this.f28579a);
        sb2.append(", storeTypeCode=");
        sb2.append(this.f28580b);
        sb2.append(", availableGenders=");
        sb2.append(this.f28581c);
        sb2.append(", openTimes=");
        sb2.append(this.f28582d);
        sb2.append(", closeTimes=");
        sb2.append(this.f28583e);
        sb2.append(", openHours=");
        sb2.append(this.f28584f);
        sb2.append(", storeHoliday=");
        sb2.append(this.f28585g);
        sb2.append(", lat=");
        sb2.append(this.h);
        sb2.append(", lon=");
        sb2.append(this.f28586i);
        sb2.append(", distance=");
        sb2.append(this.f28587j);
        sb2.append(", inventoryFlag=");
        sb2.append(this.f28588k);
        sb2.append(", stockStatus=");
        sb2.append(this.f28589l);
        sb2.append(", orderAndPickFlag=");
        sb2.append(this.f28590m);
        sb2.append(", storeInventory=");
        sb2.append(this.f28591n);
        sb2.append(", businessStatusShortComment=");
        sb2.append(this.f28592o);
        sb2.append(", irregularOpenTimeShortComment=");
        sb2.append(this.f28593p);
        sb2.append(", businessStatus=");
        sb2.append(this.f28594q);
        sb2.append(", g1ImsStoreId6=");
        return a0.a.n(sb2, this.f28595r, ")");
    }
}
