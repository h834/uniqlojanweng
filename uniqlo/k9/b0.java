package k9;

import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/* compiled from: RegistrationResult.kt */
/* loaded from: classes.dex */
public final class b0 {

    /* renamed from: a, reason: collision with root package name */
    @kh.b("registeredBankAccountCode")
    private final String f20659a;

    /* renamed from: b, reason: collision with root package name */
    @kh.b("storecardDesignatedCode")
    private final String f20660b;

    /* renamed from: c, reason: collision with root package name */
    @kh.b("dPayDesignatedCode")
    private final String f20661c;

    public final String a() {
        return this.f20661c;
    }

    public final String b() {
        return this.f20659a;
    }

    public final String c() {
        return this.f20660b;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof b0)) {
            return false;
        }
        b0 b0Var = (b0) obj;
        if (Intrinsics.a(this.f20659a, b0Var.f20659a) && Intrinsics.a(this.f20660b, b0Var.f20660b) && Intrinsics.a(this.f20661c, b0Var.f20661c)) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        String str = this.f20659a;
        int i10 = 0;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = hashCode * 31;
        String str2 = this.f20660b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 + hashCode2) * 31;
        String str3 = this.f20661c;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i12 + i10;
    }

    @NotNull
    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RegistrationResult(registeredBankAccountCode=");
        sb2.append(this.f20659a);
        sb2.append(", storeDesignatedCode=");
        sb2.append(this.f20660b);
        sb2.append(", dPayDesignatedCode=");
        return androidx.activity.b.h(sb2, this.f20661c, ')');
    }
}
