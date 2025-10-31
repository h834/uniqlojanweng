package com.fastretailing.data.product.entity.local;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: TrendingWordsResult.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("type")
    private String f8090a = null;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("title")
    private String f8091b = null;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("url")
    private String f8092c = null;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("l1CategoryId")
    private Integer f8093d = null;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("l1CategoryName")
    private String f8094e = null;

    /* renamed from: f, reason: collision with root package name */
    @kh.b("l2CategoryId")
    private Integer f8095f = null;

    /* renamed from: g, reason: collision with root package name */
    @kh.b("l2CategoryName")
    private String f8096g = null;

    @kh.b("l3CategoryId")
    private Integer h = null;

    /* renamed from: i, reason: collision with root package name */
    @kh.b("l3CategoryName")
    private String f8097i = null;

    public final Integer a() {
        return this.f8093d;
    }

    public final String b() {
        return this.f8094e;
    }

    public final Integer c() {
        return this.f8095f;
    }

    public final String d() {
        return this.f8096g;
    }

    public final Integer e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f8090a, dVar.f8090a) && Intrinsics.a(this.f8091b, dVar.f8091b) && Intrinsics.a(this.f8092c, dVar.f8092c) && Intrinsics.a(this.f8093d, dVar.f8093d) && Intrinsics.a(this.f8094e, dVar.f8094e) && Intrinsics.a(this.f8095f, dVar.f8095f) && Intrinsics.a(this.f8096g, dVar.f8096g) && Intrinsics.a(this.h, dVar.h) && Intrinsics.a(this.f8097i, dVar.f8097i)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f8097i;
    }

    public final String g() {
        return this.f8091b;
    }

    public final String h() {
        return this.f8090a;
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
        String str = this.f8090a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f8091b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f8092c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        Integer num = this.f8093d;
        if (num == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = num.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str4 = this.f8094e;
        if (str4 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str4.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        Integer num2 = this.f8095f;
        if (num2 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = num2.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str5 = this.f8096g;
        if (str5 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str5.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        Integer num3 = this.h;
        if (num3 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = num3.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str6 = this.f8097i;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return i18 + i10;
    }

    public final String i() {
        return this.f8092c;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Items(type=");
        sb2.append(this.f8090a);
        sb2.append(", title=");
        sb2.append(this.f8091b);
        sb2.append(", url=");
        sb2.append(this.f8092c);
        sb2.append(", l1CategoryId=");
        sb2.append(this.f8093d);
        sb2.append(", l1CategoryName=");
        sb2.append(this.f8094e);
        sb2.append(", l2CategoryId=");
        sb2.append(this.f8095f);
        sb2.append(", l2CategoryName=");
        sb2.append(this.f8096g);
        sb2.append(", l3CategoryId=");
        sb2.append(this.h);
        sb2.append(", l3CategoryName=");
        return androidx.activity.b.h(sb2, this.f8097i, ')');
    }
}
