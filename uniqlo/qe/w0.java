package qe;

/* compiled from: com.google.firebase:firebase-auth@@23.1.0 */
/* loaded from: classes2.dex */
public final class w0 extends t0 {

    /* renamed from: a, reason: collision with root package name */
    public final String f28447a;

    /* renamed from: b, reason: collision with root package name */
    public final String f28448b;

    /* renamed from: c, reason: collision with root package name */
    public final String f28449c;

    public w0(String str, String str2, String str3) {
        this.f28447a = str;
        this.f28448b = str2;
        this.f28449c = str3;
    }

    @Override // qe.t0
    public final String a() {
        return this.f28448b;
    }

    @Override // qe.t0
    public final String b() {
        return this.f28449c;
    }

    @Override // qe.t0
    public final String c() {
        return this.f28447a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (obj instanceof t0) {
            t0 t0Var = (t0) obj;
            String str = this.f28447a;
            if (str != null ? str.equals(t0Var.c()) : t0Var.c() == null) {
                String str2 = this.f28448b;
                if (str2 != null ? str2.equals(t0Var.a()) : t0Var.a() == null) {
                    String str3 = this.f28449c;
                    if (str3 != null ? str3.equals(t0Var.b()) : t0Var.b() == null) {
                        return true;
                    }
                }
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10 = 0;
        String str = this.f28447a;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode ^ 1000003) * 1000003;
        String str2 = this.f28448b;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 ^ hashCode2) * 1000003;
        String str3 = this.f28449c;
        if (str3 != null) {
            i10 = str3.hashCode();
        }
        return i10 ^ i12;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("AttestationResult{recaptchaV2Token=");
        sb2.append(this.f28447a);
        sb2.append(", playIntegrityToken=");
        sb2.append(this.f28448b);
        sb2.append(", recaptchaEnterpriseToken=");
        return a0.a.n(sb2, this.f28449c, "}");
    }
}
