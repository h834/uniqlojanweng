package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.java */
/* loaded from: classes2.dex */
public final class w extends f0.e.d.AbstractC0013e {

    /* renamed from: a, reason: collision with root package name */
    public final f0.e.d.AbstractC0013e.b f814a;

    /* renamed from: b, reason: collision with root package name */
    public final String f815b;

    /* renamed from: c, reason: collision with root package name */
    public final String f816c;

    /* renamed from: d, reason: collision with root package name */
    public final long f817d;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_RolloutAssignment.java */
    /* loaded from: classes2.dex */
    public static final class a extends f0.e.d.AbstractC0013e.a {

        /* renamed from: a, reason: collision with root package name */
        public f0.e.d.AbstractC0013e.b f818a;

        /* renamed from: b, reason: collision with root package name */
        public String f819b;

        /* renamed from: c, reason: collision with root package name */
        public String f820c;

        /* renamed from: d, reason: collision with root package name */
        public long f821d;

        /* renamed from: e, reason: collision with root package name */
        public byte f822e;

        public final w a() {
            f0.e.d.AbstractC0013e.b bVar;
            String str;
            String str2;
            if (this.f822e == 1 && (bVar = this.f818a) != null && (str = this.f819b) != null && (str2 = this.f820c) != null) {
                return new w(bVar, str, str2, this.f821d);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f818a == null) {
                sb2.append(" rolloutVariant");
            }
            if (this.f819b == null) {
                sb2.append(" parameterKey");
            }
            if (this.f820c == null) {
                sb2.append(" parameterValue");
            }
            if ((1 & this.f822e) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }
    }

    public w(f0.e.d.AbstractC0013e.b bVar, String str, String str2, long j10) {
        this.f814a = bVar;
        this.f815b = str;
        this.f816c = str2;
        this.f817d = j10;
    }

    @Override // af.f0.e.d.AbstractC0013e
    @NonNull
    public final String a() {
        return this.f815b;
    }

    @Override // af.f0.e.d.AbstractC0013e
    @NonNull
    public final String b() {
        return this.f816c;
    }

    @Override // af.f0.e.d.AbstractC0013e
    @NonNull
    public final f0.e.d.AbstractC0013e.b c() {
        return this.f814a;
    }

    @Override // af.f0.e.d.AbstractC0013e
    @NonNull
    public final long d() {
        return this.f817d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d.AbstractC0013e)) {
            return false;
        }
        f0.e.d.AbstractC0013e abstractC0013e = (f0.e.d.AbstractC0013e) obj;
        if (this.f814a.equals(abstractC0013e.c()) && this.f815b.equals(abstractC0013e.a()) && this.f816c.equals(abstractC0013e.b()) && this.f817d == abstractC0013e.d()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((this.f814a.hashCode() ^ 1000003) * 1000003) ^ this.f815b.hashCode()) * 1000003) ^ this.f816c.hashCode()) * 1000003;
        long j10 = this.f817d;
        return hashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutVariant=");
        sb2.append(this.f814a);
        sb2.append(", parameterKey=");
        sb2.append(this.f815b);
        sb2.append(", parameterValue=");
        sb2.append(this.f816c);
        sb2.append(", templateVersion=");
        return a2.p.j(sb2, this.f817d, "}");
    }
}
