package xe;

import java.io.File;

/* compiled from: AutoValue_CrashlyticsReportWithSessionId.java */
/* loaded from: classes2.dex */
public final class b extends y {

    /* renamed from: a, reason: collision with root package name */
    public final af.f0 f35548a;

    /* renamed from: b, reason: collision with root package name */
    public final String f35549b;

    /* renamed from: c, reason: collision with root package name */
    public final File f35550c;

    public b(af.b bVar, String str, File file) {
        this.f35548a = bVar;
        if (str != null) {
            this.f35549b = str;
            if (file != null) {
                this.f35550c = file;
                return;
            }
            throw new NullPointerException("Null reportFile");
        }
        throw new NullPointerException("Null sessionId");
    }

    @Override // xe.y
    public final af.f0 a() {
        return this.f35548a;
    }

    @Override // xe.y
    public final File b() {
        return this.f35550c;
    }

    @Override // xe.y
    public final String c() {
        return this.f35549b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof y)) {
            return false;
        }
        y yVar = (y) obj;
        if (this.f35548a.equals(yVar.a()) && this.f35549b.equals(yVar.c()) && this.f35550c.equals(yVar.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((((this.f35548a.hashCode() ^ 1000003) * 1000003) ^ this.f35549b.hashCode()) * 1000003) ^ this.f35550c.hashCode();
    }

    public final String toString() {
        return "CrashlyticsReportWithSessionId{report=" + this.f35548a + ", sessionId=" + this.f35549b + ", reportFile=" + this.f35550c + "}";
    }
}
