package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: CreditCard.kt */
/* loaded from: classes.dex */
public final class k {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("storecardDesignatedCode")
    private final String f20692a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("creditCardBrand")
    private final String f20693b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("maskedCreditCardNo")
    private final String f20694c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("creditCardExpiryDate")
    private final String f20695d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("registrationDateTime")
    private final String f20696e;

    /* renamed from: f, reason: collision with root package name */
    @kh.b("creditCardHolder")
    private final String f20697f;

    /* renamed from: g, reason: collision with root package name */
    @kh.b("isAuthenticated")
    private final Boolean f20698g;

    @kh.b("paymentMethodId")
    private final String h;

    public final String a() {
        return this.f20693b;
    }

    public final String b() {
        return this.f20695d;
    }

    public final String c() {
        return this.f20697f;
    }

    public final String d() {
        return this.f20694c;
    }

    public final String e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof k)) {
            return false;
        }
        k kVar = (k) obj;
        if (Intrinsics.a(this.f20692a, kVar.f20692a) && Intrinsics.a(this.f20693b, kVar.f20693b) && Intrinsics.a(this.f20694c, kVar.f20694c) && Intrinsics.a(this.f20695d, kVar.f20695d) && Intrinsics.a(this.f20696e, kVar.f20696e) && Intrinsics.a(this.f20697f, kVar.f20697f) && Intrinsics.a(this.f20698g, kVar.f20698g) && Intrinsics.a(this.h, kVar.h)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.f20696e;
    }

    public final String g() {
        return this.f20692a;
    }

    public final Boolean h() {
        return this.f20698g;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6;
        int hashCode7;
        String str = this.f20692a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f20693b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f20694c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f20695d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f20696e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f20697f;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        Boolean bool = this.f20698g;
        if (bool == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = bool.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str7 = this.h;
        if (str7 != null) {
            i10 = str7.hashCode();
        }
        return i17 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("CreditCard(storecardDesignatedCode=");
        sb2.append(this.f20692a);
        sb2.append(", creditCardBrand=");
        sb2.append(this.f20693b);
        sb2.append(", maskedCreditCardNo=");
        sb2.append(this.f20694c);
        sb2.append(", creditCardExpiryDate=");
        sb2.append(this.f20695d);
        sb2.append(", registrationDateTime=");
        sb2.append(this.f20696e);
        sb2.append(", creditCardHolder=");
        sb2.append(this.f20697f);
        sb2.append(", isAuthenticated=");
        sb2.append(this.f20698g);
        sb2.append(", paymentMethodId=");
        return androidx.activity.b.h(sb2, this.h, ')');
    }
}
