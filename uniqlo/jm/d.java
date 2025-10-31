package jm;

import a0.f;
import a2.p;
import gk.b0;
import gk.q;
import gk.x;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import kotlin.jvm.internal.Intrinsics;
import lj.o0;
import org.jetbrains.annotations.NotNull;

/* compiled from: SearchStoreItemBusinessModel.kt */
/* loaded from: classes2.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    public final int f20435a;

    /* renamed from: b, reason: collision with root package name */
    public final String f20436b;

    /* renamed from: c, reason: collision with root package name */
    @NotNull
    public final List<q> f20437c;

    /* renamed from: d, reason: collision with root package name */
    public final String f20438d;

    /* renamed from: e, reason: collision with root package name */
    public final String f20439e;

    /* renamed from: f, reason: collision with root package name */
    public final String f20440f;

    /* renamed from: g, reason: collision with root package name */
    public final b0 f20441g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    @NotNull
    public final Map<om.a, String> f20442i;

    /* renamed from: j, reason: collision with root package name */
    @NotNull
    public final Map<om.a, String> f20443j;

    /* renamed from: k, reason: collision with root package name */
    public final x f20444k;

    /* renamed from: l, reason: collision with root package name */
    public final boolean f20445l;

    /* renamed from: m, reason: collision with root package name */
    public final String f20446m;

    /* renamed from: n, reason: collision with root package name */
    public final String f20447n;

    /* renamed from: o, reason: collision with root package name */
    @NotNull
    public final String f20448o;

    public d(int i10, String str, @NotNull ArrayList genders, String str2, String str3, String str4, b0 b0Var, String str5, @NotNull LinkedHashMap openTimes, @NotNull LinkedHashMap closeTimes, x xVar, boolean z10, String str6, String str7) {
        Intrinsics.checkNotNullParameter(genders, "genders");
        Intrinsics.checkNotNullParameter(openTimes, "openTimes");
        Intrinsics.checkNotNullParameter(closeTimes, "closeTimes");
        this.f20435a = i10;
        this.f20436b = str;
        this.f20437c = genders;
        this.f20438d = str2;
        this.f20439e = str3;
        this.f20440f = str4;
        this.f20441g = b0Var;
        this.h = str5;
        this.f20442i = openTimes;
        this.f20443j = closeTimes;
        this.f20444k = xVar;
        this.f20445l = z10;
        this.f20446m = str6;
        this.f20447n = str7;
        StringBuilder sb2 = new StringBuilder();
        if (o0.f(str6)) {
            p.q(sb2, "(", str6, ") ");
        }
        if (o0.f(str7)) {
            p.q(sb2, "(", str7, ") ");
        }
        sb2.append(str == null ? "" : str);
        String sb3 = sb2.toString();
        Intrinsics.checkNotNullExpressionValue(sb3, "toString(...)");
        this.f20448o = sb3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f20435a == dVar.f20435a && Intrinsics.a(this.f20436b, dVar.f20436b) && Intrinsics.a(this.f20437c, dVar.f20437c) && Intrinsics.a(this.f20438d, dVar.f20438d) && Intrinsics.a(this.f20439e, dVar.f20439e) && Intrinsics.a(this.f20440f, dVar.f20440f) && this.f20441g == dVar.f20441g && Intrinsics.a(this.h, dVar.h) && Intrinsics.a(this.f20442i, dVar.f20442i) && Intrinsics.a(this.f20443j, dVar.f20443j) && this.f20444k == dVar.f20444k && this.f20445l == dVar.f20445l && Intrinsics.a(this.f20446m, dVar.f20446m) && Intrinsics.a(this.f20447n, dVar.f20447n)) {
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
        int hashCode9 = Integer.hashCode(this.f20435a) * 31;
        int i10 = 0;
        String str = this.f20436b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int c10 = p.c(this.f20437c, (hashCode9 + hashCode) * 31, 31);
        String str2 = this.f20438d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (c10 + hashCode2) * 31;
        String str3 = this.f20439e;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (i11 + hashCode3) * 31;
        String str4 = this.f20440f;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i13 = (i12 + hashCode4) * 31;
        b0 b0Var = this.f20441g;
        if (b0Var == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = b0Var.hashCode();
        }
        int i14 = (i13 + hashCode5) * 31;
        String str5 = this.h;
        if (str5 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str5.hashCode();
        }
        int hashCode10 = (this.f20443j.hashCode() + ((this.f20442i.hashCode() + ((i14 + hashCode6) * 31)) * 31)) * 31;
        x xVar = this.f20444k;
        if (xVar == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = xVar.hashCode();
        }
        int d5 = f.d(this.f20445l, (hashCode10 + hashCode7) * 31, 31);
        String str6 = this.f20446m;
        if (str6 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str6.hashCode();
        }
        int i15 = (d5 + hashCode8) * 31;
        String str7 = this.f20447n;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("SearchStoreItemBusinessModel(storeId=");
        sb2.append(this.f20435a);
        sb2.append(", storeName=");
        sb2.append(this.f20436b);
        sb2.append(", genders=");
        sb2.append(this.f20437c);
        sb2.append(", g1ImsStoreId6=");
        sb2.append(this.f20438d);
        sb2.append(", lat=");
        sb2.append(this.f20439e);
        sb2.append(", lon=");
        sb2.append(this.f20440f);
        sb2.append(", storeTypeCode=");
        sb2.append(this.f20441g);
        sb2.append(", distance=");
        sb2.append(this.h);
        sb2.append(", openTimes=");
        sb2.append(this.f20442i);
        sb2.append(", closeTimes=");
        sb2.append(this.f20443j);
        sb2.append(", stockStatus=");
        sb2.append(this.f20444k);
        sb2.append(", storeInvPurchaseAvailable=");
        sb2.append(this.f20445l);
        sb2.append(", businessStatusShortComment=");
        sb2.append(this.f20446m);
        sb2.append(", irregularOpenTimeShortComment=");
        return a0.a.n(sb2, this.f20447n, ")");
    }
}
