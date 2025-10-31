package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
/* loaded from: classes2.dex */
public final class k extends f0.e.c {

    /* renamed from: a, reason: collision with root package name */
    public final int f716a;

    /* renamed from: b, reason: collision with root package name */
    public final String f717b;

    /* renamed from: c, reason: collision with root package name */
    public final int f718c;

    /* renamed from: d, reason: collision with root package name */
    public final long f719d;

    /* renamed from: e, reason: collision with root package name */
    public final long f720e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f721f;

    /* renamed from: g, reason: collision with root package name */
    public final int f722g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f723i;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Device.java */
    /* loaded from: classes2.dex */
    public static final class a extends f0.e.c.a {

        /* renamed from: a, reason: collision with root package name */
        public int f724a;

        /* renamed from: b, reason: collision with root package name */
        public String f725b;

        /* renamed from: c, reason: collision with root package name */
        public int f726c;

        /* renamed from: d, reason: collision with root package name */
        public long f727d;

        /* renamed from: e, reason: collision with root package name */
        public long f728e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f729f;

        /* renamed from: g, reason: collision with root package name */
        public int f730g;
        public String h;

        /* renamed from: i, reason: collision with root package name */
        public String f731i;

        /* renamed from: j, reason: collision with root package name */
        public byte f732j;

        public final k a() {
            String str;
            String str2;
            String str3;
            if (this.f732j == 63 && (str = this.f725b) != null && (str2 = this.h) != null && (str3 = this.f731i) != null) {
                return new k(this.f724a, str, this.f726c, this.f727d, this.f728e, this.f729f, this.f730g, str2, str3);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f732j & 1) == 0) {
                sb2.append(" arch");
            }
            if (this.f725b == null) {
                sb2.append(" model");
            }
            if ((this.f732j & 2) == 0) {
                sb2.append(" cores");
            }
            if ((this.f732j & 4) == 0) {
                sb2.append(" ram");
            }
            if ((this.f732j & 8) == 0) {
                sb2.append(" diskSpace");
            }
            if ((this.f732j & 16) == 0) {
                sb2.append(" simulator");
            }
            if ((this.f732j & 32) == 0) {
                sb2.append(" state");
            }
            if (this.h == null) {
                sb2.append(" manufacturer");
            }
            if (this.f731i == null) {
                sb2.append(" modelClass");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }
    }

    public k(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f716a = i10;
        this.f717b = str;
        this.f718c = i11;
        this.f719d = j10;
        this.f720e = j11;
        this.f721f = z10;
        this.f722g = i12;
        this.h = str2;
        this.f723i = str3;
    }

    @Override // af.f0.e.c
    @NonNull
    public final int a() {
        return this.f716a;
    }

    @Override // af.f0.e.c
    public final int b() {
        return this.f718c;
    }

    @Override // af.f0.e.c
    public final long c() {
        return this.f720e;
    }

    @Override // af.f0.e.c
    @NonNull
    public final String d() {
        return this.h;
    }

    @Override // af.f0.e.c
    @NonNull
    public final String e() {
        return this.f717b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.c)) {
            return false;
        }
        f0.e.c cVar = (f0.e.c) obj;
        if (this.f716a == cVar.a() && this.f717b.equals(cVar.e()) && this.f718c == cVar.b() && this.f719d == cVar.g() && this.f720e == cVar.c() && this.f721f == cVar.i() && this.f722g == cVar.h() && this.h.equals(cVar.d()) && this.f723i.equals(cVar.f())) {
            return true;
        }
        return false;
    }

    @Override // af.f0.e.c
    @NonNull
    public final String f() {
        return this.f723i;
    }

    @Override // af.f0.e.c
    public final long g() {
        return this.f719d;
    }

    @Override // af.f0.e.c
    public final int h() {
        return this.f722g;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (((((this.f716a ^ 1000003) * 1000003) ^ this.f717b.hashCode()) * 1000003) ^ this.f718c) * 1000003;
        long j10 = this.f719d;
        int i11 = (hashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f720e;
        int i12 = (i11 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        if (this.f721f) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return ((((((i12 ^ i10) * 1000003) ^ this.f722g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.f723i.hashCode();
    }

    @Override // af.f0.e.c
    public final boolean i() {
        return this.f721f;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{arch=");
        sb2.append(this.f716a);
        sb2.append(", model=");
        sb2.append(this.f717b);
        sb2.append(", cores=");
        sb2.append(this.f718c);
        sb2.append(", ram=");
        sb2.append(this.f719d);
        sb2.append(", diskSpace=");
        sb2.append(this.f720e);
        sb2.append(", simulator=");
        sb2.append(this.f721f);
        sb2.append(", state=");
        sb2.append(this.f722g);
        sb2.append(", manufacturer=");
        sb2.append(this.h);
        sb2.append(", modelClass=");
        return a0.a.n(sb2, this.f723i, "}");
    }
}
