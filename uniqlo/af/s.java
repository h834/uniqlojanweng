package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
/* loaded from: classes2.dex */
public final class s extends f0.e.d.a.b.AbstractC0008d.AbstractC0009a {

    /* renamed from: a, reason: collision with root package name */
    public final long f780a;

    /* renamed from: b, reason: collision with root package name */
    public final String f781b;

    /* renamed from: c, reason: collision with root package name */
    public final String f782c;

    /* renamed from: d, reason: collision with root package name */
    public final long f783d;

    /* renamed from: e, reason: collision with root package name */
    public final int f784e;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Application_Execution_Thread_Frame.java */
    /* loaded from: classes2.dex */
    public static final class a extends f0.e.d.a.b.AbstractC0008d.AbstractC0009a.AbstractC0010a {

        /* renamed from: a, reason: collision with root package name */
        public long f785a;

        /* renamed from: b, reason: collision with root package name */
        public String f786b;

        /* renamed from: c, reason: collision with root package name */
        public String f787c;

        /* renamed from: d, reason: collision with root package name */
        public long f788d;

        /* renamed from: e, reason: collision with root package name */
        public int f789e;

        /* renamed from: f, reason: collision with root package name */
        public byte f790f;

        public final s a() {
            String str;
            if (this.f790f == 7 && (str = this.f786b) != null) {
                return new s(this.f785a, str, this.f787c, this.f788d, this.f789e);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f790f & 1) == 0) {
                sb2.append(" pc");
            }
            if (this.f786b == null) {
                sb2.append(" symbol");
            }
            if ((this.f790f & 2) == 0) {
                sb2.append(" offset");
            }
            if ((this.f790f & 4) == 0) {
                sb2.append(" importance");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }
    }

    public s(long j10, String str, String str2, long j11, int i10) {
        this.f780a = j10;
        this.f781b = str;
        this.f782c = str2;
        this.f783d = j11;
        this.f784e = i10;
    }

    @Override // af.f0.e.d.a.b.AbstractC0008d.AbstractC0009a
    public final String a() {
        return this.f782c;
    }

    @Override // af.f0.e.d.a.b.AbstractC0008d.AbstractC0009a
    public final int b() {
        return this.f784e;
    }

    @Override // af.f0.e.d.a.b.AbstractC0008d.AbstractC0009a
    public final long c() {
        return this.f783d;
    }

    @Override // af.f0.e.d.a.b.AbstractC0008d.AbstractC0009a
    public final long d() {
        return this.f780a;
    }

    @Override // af.f0.e.d.a.b.AbstractC0008d.AbstractC0009a
    @NonNull
    public final String e() {
        return this.f781b;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d.a.b.AbstractC0008d.AbstractC0009a)) {
            return false;
        }
        f0.e.d.a.b.AbstractC0008d.AbstractC0009a abstractC0009a = (f0.e.d.a.b.AbstractC0008d.AbstractC0009a) obj;
        if (this.f780a == abstractC0009a.d() && this.f781b.equals(abstractC0009a.e()) && ((str = this.f782c) != null ? str.equals(abstractC0009a.a()) : abstractC0009a.a() == null) && this.f783d == abstractC0009a.c() && this.f784e == abstractC0009a.b()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode;
        long j10 = this.f780a;
        int hashCode2 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ this.f781b.hashCode()) * 1000003;
        String str = this.f782c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i10 = (hashCode2 ^ hashCode) * 1000003;
        long j11 = this.f783d;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f784e;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Frame{pc=");
        sb2.append(this.f780a);
        sb2.append(", symbol=");
        sb2.append(this.f781b);
        sb2.append(", file=");
        sb2.append(this.f782c);
        sb2.append(", offset=");
        sb2.append(this.f783d);
        sb2.append(", importance=");
        return a0.f.k(sb2, this.f784e, "}");
    }
}
