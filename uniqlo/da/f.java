package da;

import da.p;

/* compiled from: AutoValue_ComplianceData.java */
/* loaded from: classes.dex */
public final class f extends p {

    /* renamed from: a, reason: collision with root package name */
    public final s f11876a;

    /* renamed from: b, reason: collision with root package name */
    public final p.a f11877b;

    public f(s sVar, p.a aVar) {
        this.f11876a = sVar;
        this.f11877b = aVar;
    }

    @Override // da.p
    public final s a() {
        return this.f11876a;
    }

    @Override // da.p
    public final p.a b() {
        return this.f11877b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof p)) {
            return false;
        }
        p pVar = (p) obj;
        s sVar = this.f11876a;
        if (sVar != null ? sVar.equals(pVar.a()) : pVar.a() == null) {
            p.a aVar = this.f11877b;
            if (aVar == null) {
                if (pVar.b() == null) {
                    return true;
                }
            } else if (aVar.equals(pVar.b())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        int i10 = 0;
        s sVar = this.f11876a;
        if (sVar == null) {
            hashCode = 0;
        } else {
            hashCode = sVar.hashCode();
        }
        int i11 = (hashCode ^ 1000003) * 1000003;
        p.a aVar = this.f11877b;
        if (aVar != null) {
            i10 = aVar.hashCode();
        }
        return i10 ^ i11;
    }

    public final String toString() {
        return "ComplianceData{privacyContext=" + this.f11876a + ", productIdOrigin=" + this.f11877b + "}";
    }
}
