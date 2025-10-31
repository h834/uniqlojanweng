package af;

import af.g0;

/* compiled from: AutoValue_StaticSessionData_AppData.java */
/* loaded from: classes2.dex */
public final class c0 extends g0.a {

    /* renamed from: a, reason: collision with root package name */
    public final String f659a;

    /* renamed from: b, reason: collision with root package name */
    public final String f660b;

    /* renamed from: c, reason: collision with root package name */
    public final String f661c;

    /* renamed from: d, reason: collision with root package name */
    public final String f662d;

    /* renamed from: e, reason: collision with root package name */
    public final int f663e;

    /* renamed from: f, reason: collision with root package name */
    public final ue.d f664f;

    public c0(String str, String str2, String str3, String str4, int i10, ue.d dVar) {
        if (str != null) {
            this.f659a = str;
            if (str2 != null) {
                this.f660b = str2;
                if (str3 != null) {
                    this.f661c = str3;
                    if (str4 != null) {
                        this.f662d = str4;
                        this.f663e = i10;
                        if (dVar != null) {
                            this.f664f = dVar;
                            return;
                        }
                        throw new NullPointerException("Null developmentPlatformProvider");
                    }
                    throw new NullPointerException("Null installUuid");
                }
                throw new NullPointerException("Null versionName");
            }
            throw new NullPointerException("Null versionCode");
        }
        throw new NullPointerException("Null appIdentifier");
    }

    @Override // af.g0.a
    public final String a() {
        return this.f659a;
    }

    @Override // af.g0.a
    public final int b() {
        return this.f663e;
    }

    @Override // af.g0.a
    public final ue.d c() {
        return this.f664f;
    }

    @Override // af.g0.a
    public final String d() {
        return this.f662d;
    }

    @Override // af.g0.a
    public final String e() {
        return this.f660b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.a)) {
            return false;
        }
        g0.a aVar = (g0.a) obj;
        if (this.f659a.equals(aVar.a()) && this.f660b.equals(aVar.e()) && this.f661c.equals(aVar.f()) && this.f662d.equals(aVar.d()) && this.f663e == aVar.b() && this.f664f.equals(aVar.c())) {
            return true;
        }
        return false;
    }

    @Override // af.g0.a
    public final String f() {
        return this.f661c;
    }

    public final int hashCode() {
        return ((((((((((this.f659a.hashCode() ^ 1000003) * 1000003) ^ this.f660b.hashCode()) * 1000003) ^ this.f661c.hashCode()) * 1000003) ^ this.f662d.hashCode()) * 1000003) ^ this.f663e) * 1000003) ^ this.f664f.hashCode();
    }

    public final String toString() {
        return "AppData{appIdentifier=" + this.f659a + ", versionCode=" + this.f660b + ", versionName=" + this.f661c + ", installUuid=" + this.f662d + ", deliveryMechanism=" + this.f663e + ", developmentPlatformProvider=" + this.f664f + "}";
    }
}
