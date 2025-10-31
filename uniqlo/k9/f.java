package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: BankAccount.kt */
/* loaded from: classes.dex */
public final class f {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("registeredBankAccountCode")
    private final String f20675a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("accountNo")
    private final String f20676b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("bankName")
    private final String f20677c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("bankCode")
    private final String f20678d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("branchCode")
    private final String f20679e;

    /* renamed from: f, reason: collision with root package name */
    @kh.b("accountType")
    private final String f20680f;

    /* renamed from: g, reason: collision with root package name */
    @kh.b("accountHolder")
    private final String f20681g;

    @kh.b("registrationDateTime")
    private final String h;

    /* renamed from: i, reason: collision with root package name */
    @kh.b("paymentMethodId")
    private final String f20682i;

    public final String a() {
        return this.f20676b;
    }

    public final String b() {
        return this.f20678d;
    }

    public final String c() {
        return this.f20677c;
    }

    public final String d() {
        return this.f20682i;
    }

    public final String e() {
        return this.f20675a;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f)) {
            return false;
        }
        f fVar = (f) obj;
        if (Intrinsics.a(this.f20675a, fVar.f20675a) && Intrinsics.a(this.f20676b, fVar.f20676b) && Intrinsics.a(this.f20677c, fVar.f20677c) && Intrinsics.a(this.f20678d, fVar.f20678d) && Intrinsics.a(this.f20679e, fVar.f20679e) && Intrinsics.a(this.f20680f, fVar.f20680f) && Intrinsics.a(this.f20681g, fVar.f20681g) && Intrinsics.a(this.h, fVar.h) && Intrinsics.a(this.f20682i, fVar.f20682i)) {
            return true;
        }
        return false;
    }

    public final String f() {
        return this.h;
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
        String str = this.f20675a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f20676b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f20677c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f20678d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f20679e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f20680f;
        if (str6 == null) {
            hashCode6 = 0;
        } else {
            hashCode6 = str6.hashCode();
        }
        int i16 = (i15 + hashCode6) * 31;
        String str7 = this.f20681g;
        if (str7 == null) {
            hashCode7 = 0;
        } else {
            hashCode7 = str7.hashCode();
        }
        int i17 = (i16 + hashCode7) * 31;
        String str8 = this.h;
        if (str8 == null) {
            hashCode8 = 0;
        } else {
            hashCode8 = str8.hashCode();
        }
        int i18 = (i17 + hashCode8) * 31;
        String str9 = this.f20682i;
        if (str9 != null) {
            i10 = str9.hashCode();
        }
        return i18 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BankAccount(registeredBankAccountCode=");
        sb2.append(this.f20675a);
        sb2.append(", accountNo=");
        sb2.append(this.f20676b);
        sb2.append(", bankName=");
        sb2.append(this.f20677c);
        sb2.append(", bankCode=");
        sb2.append(this.f20678d);
        sb2.append(", branchCode=");
        sb2.append(this.f20679e);
        sb2.append(", bankAccountType=");
        sb2.append(this.f20680f);
        sb2.append(", accountHolder=");
        sb2.append(this.f20681g);
        sb2.append(", registrationDateTime=");
        sb2.append(this.h);
        sb2.append(", paymentMethodId=");
        return androidx.activity.b.h(sb2, this.f20682i, ')');
    }
}
