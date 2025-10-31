package af;

import af.f0;

/* compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
/* loaded from: classes2.dex */
public final class u extends f0.e.d.c {

    /* renamed from: a, reason: collision with root package name */
    public final Double f800a;

    /* renamed from: b, reason: collision with root package name */
    public final int f801b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f802c;

    /* renamed from: d, reason: collision with root package name */
    public final int f803d;

    /* renamed from: e, reason: collision with root package name */
    public final long f804e;

    /* renamed from: f, reason: collision with root package name */
    public final long f805f;

    /* compiled from: AutoValue_CrashlyticsReport_Session_Event_Device.java */
    /* loaded from: classes2.dex */
    public static final class a extends f0.e.d.c.a {

        /* renamed from: a, reason: collision with root package name */
        public Double f806a;

        /* renamed from: b, reason: collision with root package name */
        public int f807b;

        /* renamed from: c, reason: collision with root package name */
        public boolean f808c;

        /* renamed from: d, reason: collision with root package name */
        public int f809d;

        /* renamed from: e, reason: collision with root package name */
        public long f810e;

        /* renamed from: f, reason: collision with root package name */
        public long f811f;

        /* renamed from: g, reason: collision with root package name */
        public byte f812g;

        public final u a() {
            if (this.f812g != 31) {
                StringBuilder sb2 = new StringBuilder();
                if ((this.f812g & 1) == 0) {
                    sb2.append(" batteryVelocity");
                }
                if ((this.f812g & 2) == 0) {
                    sb2.append(" proximityOn");
                }
                if ((this.f812g & 4) == 0) {
                    sb2.append(" orientation");
                }
                if ((this.f812g & 8) == 0) {
                    sb2.append(" ramUsed");
                }
                if ((this.f812g & 16) == 0) {
                    sb2.append(" diskUsed");
                }
                throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
            }
            return new u(this.f806a, this.f807b, this.f808c, this.f809d, this.f810e, this.f811f);
        }
    }

    public u(Double d5, int i10, boolean z10, int i11, long j10, long j11) {
        this.f800a = d5;
        this.f801b = i10;
        this.f802c = z10;
        this.f803d = i11;
        this.f804e = j10;
        this.f805f = j11;
    }

    @Override // af.f0.e.d.c
    public final Double a() {
        return this.f800a;
    }

    @Override // af.f0.e.d.c
    public final int b() {
        return this.f801b;
    }

    @Override // af.f0.e.d.c
    public final long c() {
        return this.f805f;
    }

    @Override // af.f0.e.d.c
    public final int d() {
        return this.f803d;
    }

    @Override // af.f0.e.d.c
    public final long e() {
        return this.f804e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e.d.c)) {
            return false;
        }
        f0.e.d.c cVar = (f0.e.d.c) obj;
        Double d5 = this.f800a;
        if (d5 != null ? d5.equals(cVar.a()) : cVar.a() == null) {
            if (this.f801b == cVar.b() && this.f802c == cVar.f() && this.f803d == cVar.d() && this.f804e == cVar.e() && this.f805f == cVar.c()) {
                return true;
            }
        }
        return false;
    }

    @Override // af.f0.e.d.c
    public final boolean f() {
        return this.f802c;
    }

    public final int hashCode() {
        int hashCode;
        int i10;
        Double d5 = this.f800a;
        if (d5 == null) {
            hashCode = 0;
        } else {
            hashCode = d5.hashCode();
        }
        int i11 = (((hashCode ^ 1000003) * 1000003) ^ this.f801b) * 1000003;
        if (this.f802c) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int i12 = (((i11 ^ i10) * 1000003) ^ this.f803d) * 1000003;
        long j10 = this.f804e;
        long j11 = this.f805f;
        return ((i12 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003) ^ ((int) (j11 ^ (j11 >>> 32)));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Device{batteryLevel=");
        sb2.append(this.f800a);
        sb2.append(", batteryVelocity=");
        sb2.append(this.f801b);
        sb2.append(", proximityOn=");
        sb2.append(this.f802c);
        sb2.append(", orientation=");
        sb2.append(this.f803d);
        sb2.append(", ramUsed=");
        sb2.append(this.f804e);
        sb2.append(", diskUsed=");
        return a2.p.j(sb2, this.f805f, "}");
    }
}
