package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
/* loaded from: classes2.dex */
public final class z extends f0.e.AbstractC0014e {

    /* renamed from: a, reason: collision with root package name */
    public final int f826a;

    /* renamed from: b, reason: collision with root package name */
    public final String f827b;

    /* renamed from: c, reason: collision with root package name */
    public final String f828c;

    /* renamed from: d, reason: collision with root package name */
    public final boolean f829d;

    /* compiled from: AutoValue_CrashlyticsReport_Session_OperatingSystem.java */
    /* loaded from: classes2.dex */
    public static final class a extends f0.e.AbstractC0014e.a {

        /* renamed from: a, reason: collision with root package name */
        public int f830a;

        /* renamed from: b, reason: collision with root package name */
        public String f831b;

        /* renamed from: c, reason: collision with root package name */
        public String f832c;

        /* renamed from: d, reason: collision with root package name */
        public boolean f833d;

        /* renamed from: e, reason: collision with root package name */
        public byte f834e;

        public final z a() {
            String str;
            String str2;
            if (this.f834e == 3 && (str = this.f831b) != null && (str2 = this.f832c) != null) {
                return new z(this.f830a, str, str2, this.f833d);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f834e & 1) == 0) {
                sb2.append(" platform");
            }
            if (this.f831b == null) {
                sb2.append(" version");
            }
            if (this.f832c == null) {
                sb2.append(" buildVersion");
            }
            if ((this.f834e & 2) == 0) {
                sb2.append(" jailbroken");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }
    }

    public z(int i10, String str, String str2, boolean z10) {
        this.f826a = i10;
        this.f827b = str;
        this.f828c = str2;
        this.f829d = z10;
    }

    @Override // af.f0.e.AbstractC0014e
    @NonNull
    public final String a() {
        return this.f828c;
    }

    @Override // af.f0.e.AbstractC0014e
    public final int b() {
        return this.f826a;
    }

    @Override // af.f0.e.AbstractC0014e
    @NonNull
    public final String c() {
        return this.f827b;
    }

    @Override // af.f0.e.AbstractC0014e
    public final boolean d() {
        return this.f829d;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.AbstractC0014e)) {
            return false;
        }
        f0.e.AbstractC0014e abstractC0014e = (f0.e.AbstractC0014e) obj;
        if (this.f826a == abstractC0014e.b() && this.f827b.equals(abstractC0014e.c()) && this.f828c.equals(abstractC0014e.a()) && this.f829d == abstractC0014e.d()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (((((this.f826a ^ 1000003) * 1000003) ^ this.f827b.hashCode()) * 1000003) ^ this.f828c.hashCode()) * 1000003;
        if (this.f829d) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return hashCode ^ i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OperatingSystem{platform=");
        sb2.append(this.f826a);
        sb2.append(", version=");
        sb2.append(this.f827b);
        sb2.append(", buildVersion=");
        sb2.append(this.f828c);
        sb2.append(", jailbroken=");
        return a0.f.m(sb2, this.f829d, "}");
    }
}
