package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_BinaryImage.java */
/* loaded from: classes2.dex */
public final class o extends f0.e.d.a.b.AbstractC0006a {

    /* renamed from: a, reason: collision with root package name */
    public final long f765a;

    /* renamed from: b, reason: collision with root package name */
    public final long f766b;

    /* renamed from: c, reason: collision with root package name */
    public final String f767c;

    /* renamed from: d, reason: collision with root package name */
    public final String f768d;

    public o(long j10, long j11, String str, String str2) {
        this.f765a = j10;
        this.f766b = j11;
        this.f767c = str;
        this.f768d = str2;
    }

    @Override // af.f0.e.d.a.b.AbstractC0006a
    @NonNull
    public final long a() {
        return this.f765a;
    }

    @Override // af.f0.e.d.a.b.AbstractC0006a
    @NonNull
    public final String b() {
        return this.f767c;
    }

    @Override // af.f0.e.d.a.b.AbstractC0006a
    public final long c() {
        return this.f766b;
    }

    @Override // af.f0.e.d.a.b.AbstractC0006a
    public final String d() {
        return this.f768d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d.a.b.AbstractC0006a)) {
            return false;
        }
        f0.e.d.a.b.AbstractC0006a abstractC0006a = (f0.e.d.a.b.AbstractC0006a) obj;
        if (this.f765a == abstractC0006a.a() && this.f766b == abstractC0006a.c() && this.f767c.equals(abstractC0006a.b())) {
            String str = this.f768d;
            if (str == null) {
                if (abstractC0006a.d() == null) {
                    return true;
                }
            } else if (str.equals(abstractC0006a.d())) {
                return true;
            }
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        long j10 = this.f765a;
        long j11 = this.f766b;
        int hashCode2 = (((((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f767c.hashCode()) * 1000003;
        String str = this.f768d;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        return hashCode2 ^ hashCode;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("BinaryImage{baseAddress=");
        sb2.append(this.f765a);
        sb2.append(", size=");
        sb2.append(this.f766b);
        sb2.append(", name=");
        sb2.append(this.f767c);
        sb2.append(", uuid=");
        return a0.a.n(sb2, this.f768d, "}");
    }
}
