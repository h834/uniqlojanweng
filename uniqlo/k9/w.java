package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: PaymentCreditCardInformation.kt */
/* loaded from: classes.dex */
public final class w {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("storecardDesignatedCode")
    private final String f20729a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("maskedCreditCardNo")
    private final String f20730b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("creditCardExpiryDate")
    private final String f20731c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("creditCardHolder")
    private final String f20732d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("isAuthenticated")
    private final Boolean f20733e;

    public w(String str, String str2, String str3, String str4, Boolean bool) {
        this.f20729a = str;
        this.f20730b = str2;
        this.f20731c = str3;
        this.f20732d = str4;
        this.f20733e = bool;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof w)) {
            return false;
        }
        w wVar = (w) obj;
        if (Intrinsics.a(this.f20729a, wVar.f20729a) && Intrinsics.a(this.f20730b, wVar.f20730b) && Intrinsics.a(this.f20731c, wVar.f20731c) && Intrinsics.a(this.f20732d, wVar.f20732d) && Intrinsics.a(this.f20733e, wVar.f20733e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String str = this.f20729a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f20730b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f20731c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f20732d;
        if (str4 == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = str4.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        Boolean bool = this.f20733e;
        if (bool != null) {
            i10 = bool.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        return "PaymentCreditCardInformation(storecardDesignatedCode=" + this.f20729a + ", maskedCreditCardNo=" + this.f20730b + ", creditCardExpiryDate=" + this.f20731c + ", creditCardHolder=" + this.f20732d + ", isAuthenticated=" + this.f20733e + ')';
    }
}
