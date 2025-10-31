package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: DPay.kt */
/* loaded from: classes.dex */
public final class m {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("dPayDesignatedCode")
    private final String f20702a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("paymentMethodId")
    private final String f20703b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("optInNumber")
    private final String f20704c;

    /* renamed from: d, reason: collision with root package name */
    @kh.b("registrationDateTime")
    private final String f20705d;

    public final String a() {
        return this.f20702a;
    }

    public final String b() {
        return this.f20703b;
    }

    public final String c() {
        return this.f20705d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof m)) {
            return false;
        }
        m mVar = (m) obj;
        if (Intrinsics.a(this.f20702a, mVar.f20702a) && Intrinsics.a(this.f20703b, mVar.f20703b) && Intrinsics.a(this.f20704c, mVar.f20704c) && Intrinsics.a(this.f20705d, mVar.f20705d)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        String str = this.f20702a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f20703b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f20704c;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i13 = (i12 + hashCode3) * 31;
        String str4 = this.f20705d;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i13 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DPay(dPayDesignatedCode=");
        sb2.append(this.f20702a);
        sb2.append(", paymentMethodId=");
        sb2.append(this.f20703b);
        sb2.append(", optInNumber=");
        sb2.append(this.f20704c);
        sb2.append(", registrationDateTime=");
        return androidx.activity.b.h(sb2, this.f20705d, ')');
    }
}
