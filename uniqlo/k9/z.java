package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RegisteredBankAccountInformation.kt */
/* loaded from: classes.dex */
public final class z {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("registeredBankAccountCode")
    private final String f20739a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("accountNo")
    private final String f20740b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("bankCode")
    private final String f20741c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("branchCode")
    private final String f20742d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("accountType")
    private final String f20743e;

    /* renamed from: f, reason: collision with root package name */
    @kh.b("accountHolder")
    private final String f20744f;

    public z(String str, String str2, String str3, String str4, String str5, String str6) {
        this.f20739a = str;
        this.f20740b = str2;
        this.f20741c = str3;
        this.f20742d = str4;
        this.f20743e = str5;
        this.f20744f = str6;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof z)) {
            return false;
        }
        z zVar = (z) obj;
        if (Intrinsics.a(this.f20739a, zVar.f20739a) && Intrinsics.a(this.f20740b, zVar.f20740b) && Intrinsics.a(this.f20741c, zVar.f20741c) && Intrinsics.a(this.f20742d, zVar.f20742d) && Intrinsics.a(this.f20743e, zVar.f20743e) && Intrinsics.a(this.f20744f, zVar.f20744f)) {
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
        String str = this.f20739a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f20740b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f20741c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f20742d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        String str5 = this.f20743e;
        if (str5 == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = str5.hashCode();
        }
        int i15 = (i14 + hashCode5) * 31;
        String str6 = this.f20744f;
        if (str6 != null) {
            i10 = str6.hashCode();
        }
        return i15 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RegisteredBankAccountInformation(registeredBankAccountCode=");
        sb2.append(this.f20739a);
        sb2.append(", accountNo=");
        sb2.append(this.f20740b);
        sb2.append(", bankCode=");
        sb2.append(this.f20741c);
        sb2.append(", branchCode=");
        sb2.append(this.f20742d);
        sb2.append(", accountType=");
        sb2.append(this.f20743e);
        sb2.append(", accountHolder=");
        return androidx.activity.b.h(sb2, this.f20744f, ')');
    }
}
