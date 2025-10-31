package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
/* loaded from: classes2.dex */
public final class l extends f0.e.d {

    /* renamed from: a, reason: collision with root package name */
    public final long f733a;

    /* renamed from: b, reason: collision with root package name */
    public final String f734b;

    /* renamed from: c, reason: collision with root package name */
    public final f0.e.d.a f735c;

    /* renamed from: d, reason: collision with root package name */
    public final f0.e.d.c f736d;

    /* renamed from: e, reason: collision with root package name */
    public final f0.e.d.AbstractC0012d f737e;

    /* renamed from: f, reason: collision with root package name */
    public final f0.e.d.f f738f;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event.java */
    /* loaded from: classes2.dex */
    public static final class a extends f0.e.d.b {

        /* renamed from: a, reason: collision with root package name */
        public long f739a;

        /* renamed from: b, reason: collision with root package name */
        public String f740b;

        /* renamed from: c, reason: collision with root package name */
        public f0.e.d.a f741c;

        /* renamed from: d, reason: collision with root package name */
        public f0.e.d.c f742d;

        /* renamed from: e, reason: collision with root package name */
        public f0.e.d.AbstractC0012d f743e;

        /* renamed from: f, reason: collision with root package name */
        public f0.e.d.f f744f;

        /* renamed from: g, reason: collision with root package name */
        public byte f745g;

        public a() {
        }

        public final l a() {
            String str;
            f0.e.d.a aVar;
            f0.e.d.c cVar;
            if (this.f745g == 1 && (str = this.f740b) != null && (aVar = this.f741c) != null && (cVar = this.f742d) != null) {
                return new l(this.f739a, str, aVar, cVar, this.f743e, this.f744f);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((1 & this.f745g) == 0) {
                sb2.append(" timestamp");
            }
            if (this.f740b == null) {
                sb2.append(" type");
            }
            if (this.f741c == null) {
                sb2.append(" app");
            }
            if (this.f742d == null) {
                sb2.append(" device");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }

        public a(f0.e.d dVar) {
            this.f739a = dVar.e();
            this.f740b = dVar.f();
            this.f741c = dVar.a();
            this.f742d = dVar.b();
            this.f743e = dVar.c();
            this.f744f = dVar.d();
            this.f745g = (byte) 1;
        }
    }

    public l(long j10, String str, f0.e.d.a aVar, f0.e.d.c cVar, f0.e.d.AbstractC0012d abstractC0012d, f0.e.d.f fVar) {
        this.f733a = j10;
        this.f734b = str;
        this.f735c = aVar;
        this.f736d = cVar;
        this.f737e = abstractC0012d;
        this.f738f = fVar;
    }

    @Override // af.f0.e.d
    @NonNull
    public final f0.e.d.a a() {
        return this.f735c;
    }

    @Override // af.f0.e.d
    @NonNull
    public final f0.e.d.c b() {
        return this.f736d;
    }

    @Override // af.f0.e.d
    public final f0.e.d.AbstractC0012d c() {
        return this.f737e;
    }

    @Override // af.f0.e.d
    public final f0.e.d.f d() {
        return this.f738f;
    }

    @Override // af.f0.e.d
    public final long e() {
        return this.f733a;
    }

    public final boolean equals(Object obj) {
        f0.e.d.AbstractC0012d abstractC0012d;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d)) {
            return false;
        }
        f0.e.d dVar = (f0.e.d) obj;
        if (this.f733a == dVar.e() && this.f734b.equals(dVar.f()) && this.f735c.equals(dVar.a()) && this.f736d.equals(dVar.b()) && ((abstractC0012d = this.f737e) != null ? abstractC0012d.equals(dVar.c()) : dVar.c() == null)) {
            f0.e.d.f fVar = this.f738f;
            if (fVar == null) {
                if (dVar.d() == null) {
                    return true;
                }
            } else if (fVar.equals(dVar.d())) {
                return true;
            }
        }
        return false;
    }

    @Override // af.f0.e.d
    @NonNull
    public final String f() {
        return this.f734b;
    }

    public final int hashCode() {
        int hashCode;
        long j10 = this.f733a;
        int hashCode2 = (((((((((int) ((j10 >>> 32) ^ j10)) ^ 1000003) * 1000003) ^ this.f734b.hashCode()) * 1000003) ^ this.f735c.hashCode()) * 1000003) ^ this.f736d.hashCode()) * 1000003;
        int i10 = 0;
        f0.e.d.AbstractC0012d abstractC0012d = this.f737e;
        if (abstractC0012d == null) {
            hashCode = 0;
        } else {
            hashCode = abstractC0012d.hashCode();
        }
        int i11 = (hashCode2 ^ hashCode) * 1000003;
        f0.e.d.f fVar = this.f738f;
        if (fVar != null) {
            i10 = fVar.hashCode();
        }
        return i11 ^ i10;
    }

    public final String toString() {
        return "Event{timestamp=" + this.f733a + ", type=" + this.f734b + ", app=" + this.f735c + ", device=" + this.f736d + ", log=" + this.f737e + ", rollouts=" + this.f738f + "}";
    }
}
