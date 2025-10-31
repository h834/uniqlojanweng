package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: ActivationData.kt */
/* loaded from: classes.dex */
public final class d {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("uqpayLinkedPaymentType")
    private final String f20665a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("paymentMethodId")
    private final String f20666b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("paymentCreditCardInformation")
    private final w f20667c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("registeredBankAccountInformation")
    private final z f20668d;

    /* renamed from: e, reason: collision with root package name */
    @kh.b("dPayInformation")
    private final n f20669e;

    public d(String str, String str2, w wVar, z zVar, n nVar, int i10) {
        str2 = (i10 & 2) != 0 ? null : str2;
        wVar = (i10 & 4) != 0 ? null : wVar;
        zVar = (i10 & 8) != 0 ? null : zVar;
        nVar = (i10 & 16) != 0 ? null : nVar;
        this.f20665a = str;
        this.f20666b = str2;
        this.f20667c = wVar;
        this.f20668d = zVar;
        this.f20669e = nVar;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (Intrinsics.a(this.f20665a, dVar.f20665a) && Intrinsics.a(this.f20666b, dVar.f20666b) && Intrinsics.a(this.f20667c, dVar.f20667c) && Intrinsics.a(this.f20668d, dVar.f20668d) && Intrinsics.a(this.f20669e, dVar.f20669e)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        String str = this.f20665a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f20666b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        w wVar = this.f20667c;
        if (wVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = wVar.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        z zVar = this.f20668d;
        if (zVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = zVar.hashCode();
        }
        int i14 = (i13 + hashCode4) * 31;
        n nVar = this.f20669e;
        if (nVar != null) {
            i10 = nVar.hashCode();
        }
        return i14 + i10;
    }

    @NotNull
    public final String toString() {
        return "ActivationData(linkedPaymentType=" + this.f20665a + ", paymentMethodId=" + this.f20666b + ", cardInfo=" + this.f20667c + ", bankAccountInfo=" + this.f20668d + ", dPayInformation=" + this.f20669e + ')';
    }
}
