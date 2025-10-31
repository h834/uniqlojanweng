package da;

/* compiled from: AutoValue_ExternalPrivacyContext.java */
/* loaded from: classes.dex */
public final class i extends s {

    /* renamed from: a, reason: collision with root package name */
    public final r f11881a;

    public i(r rVar) {
        this.f11881a = rVar;
    }

    @Override // da.s
    public final r a() {
        return this.f11881a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof s)) {
            return false;
        }
        r rVar = this.f11881a;
        r a10 = ((s) obj).a();
        if (rVar == null) {
            if (a10 == null) {
                return true;
            }
            return false;
        }
        return rVar.equals(a10);
    }

    public final int hashCode() {
        int hashCode;
        r rVar = this.f11881a;
        if (rVar == null) {
            hashCode = 0;
        } else {
            hashCode = rVar.hashCode();
        }
        return hashCode ^ 1000003;
    }

    public final String toString() {
        return "ExternalPrivacyContext{prequest=" + this.f11881a + "}";
    }
}
