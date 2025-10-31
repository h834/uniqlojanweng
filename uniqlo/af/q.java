package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Signal.java */
/* loaded from: classes2.dex */
public final class q extends f0.e.d.a.b.c {

    /* renamed from: a, reason: collision with root package name */
    public final String f774a;

    /* renamed from: b, reason: collision with root package name */
    public final String f775b;

    /* renamed from: c, reason: collision with root package name */
    public final long f776c;

    public q(String str, String str2, long j10) {
        this.f774a = str;
        this.f775b = str2;
        this.f776c = j10;
    }

    @Override // af.f0.e.d.a.b.c
    @NonNull
    public final long a() {
        return this.f776c;
    }

    @Override // af.f0.e.d.a.b.c
    @NonNull
    public final String b() {
        return this.f775b;
    }

    @Override // af.f0.e.d.a.b.c
    @NonNull
    public final String c() {
        return this.f774a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d.a.b.c)) {
            return false;
        }
        f0.e.d.a.b.c cVar = (f0.e.d.a.b.c) obj;
        if (this.f774a.equals(cVar.c()) && this.f775b.equals(cVar.b()) && this.f776c == cVar.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((this.f774a.hashCode() ^ 1000003) * 1000003) ^ this.f775b.hashCode()) * 1000003;
        long j10 = this.f776c;
        return hashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Signal{name=");
        sb2.append(this.f774a);
        sb2.append(", code=");
        sb2.append(this.f775b);
        sb2.append(", address=");
        return a2.p.j(sb2, this.f776c, "}");
    }
}
