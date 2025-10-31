package da;

import da.t;
import java.util.Arrays;

/* compiled from: AutoValue_LogEvent.java */
/* loaded from: classes.dex */
public final class j extends t {

    /* renamed from: a, reason: collision with root package name */
    public final long f11882a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f11883b;

    /* renamed from: c, reason: collision with root package name */
    public final p f11884c;

    /* renamed from: d, reason: collision with root package name */
    public final long f11885d;

    /* renamed from: e, reason: collision with root package name */
    public final byte[] f11886e;

    /* renamed from: f, reason: collision with root package name */
    public final String f11887f;

    /* renamed from: g, reason: collision with root package name */
    public final long f11888g;
    public final w h;

    /* renamed from: i, reason: collision with root package name */
    public final q f11889i;

    /* compiled from: AutoValue_LogEvent.java */
    /* loaded from: classes.dex */
    public static final class a extends t.a {

        /* renamed from: a, reason: collision with root package name */
        public Long f11890a;

        /* renamed from: b, reason: collision with root package name */
        public Integer f11891b;

        /* renamed from: c, reason: collision with root package name */
        public p f11892c;

        /* renamed from: d, reason: collision with root package name */
        public Long f11893d;

        /* renamed from: e, reason: collision with root package name */
        public byte[] f11894e;

        /* renamed from: f, reason: collision with root package name */
        public String f11895f;

        /* renamed from: g, reason: collision with root package name */
        public Long f11896g;
        public w h;

        /* renamed from: i, reason: collision with root package name */
        public q f11897i;
    }

    public j(long j10, Integer num, p pVar, long j11, byte[] bArr, String str, long j12, w wVar, q qVar) {
        this.f11882a = j10;
        this.f11883b = num;
        this.f11884c = pVar;
        this.f11885d = j11;
        this.f11886e = bArr;
        this.f11887f = str;
        this.f11888g = j12;
        this.h = wVar;
        this.f11889i = qVar;
    }

    @Override // da.t
    public final p a() {
        return this.f11884c;
    }

    @Override // da.t
    public final Integer b() {
        return this.f11883b;
    }

    @Override // da.t
    public final long c() {
        return this.f11882a;
    }

    @Override // da.t
    public final long d() {
        return this.f11885d;
    }

    @Override // da.t
    public final q e() {
        return this.f11889i;
    }

    public final boolean equals(Object obj) {
        Integer num;
        p pVar;
        byte[] g4;
        String str;
        w wVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof t)) {
            return false;
        }
        t tVar = (t) obj;
        if (this.f11882a == tVar.c() && ((num = this.f11883b) != null ? num.equals(tVar.b()) : tVar.b() == null) && ((pVar = this.f11884c) != null ? pVar.equals(tVar.a()) : tVar.a() == null) && this.f11885d == tVar.d()) {
            if (tVar instanceof j) {
                g4 = ((j) tVar).f11886e;
            } else {
                g4 = tVar.g();
            }
            if (Arrays.equals(this.f11886e, g4) && ((str = this.f11887f) != null ? str.equals(tVar.h()) : tVar.h() == null) && this.f11888g == tVar.i() && ((wVar = this.h) != null ? wVar.equals(tVar.f()) : tVar.f() == null)) {
                q qVar = this.f11889i;
                if (qVar == null) {
                    if (tVar.e() == null) {
                        return true;
                    }
                } else if (qVar.equals(tVar.e())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // da.t
    public final w f() {
        return this.h;
    }

    @Override // da.t
    public final byte[] g() {
        return this.f11886e;
    }

    @Override // da.t
    public final String h() {
        return this.f11887f;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        long j10 = this.f11882a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        int i11 = 0;
        Integer num = this.f11883b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int i12 = (i10 ^ hashCode) * 1000003;
        p pVar = this.f11884c;
        if (pVar == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = pVar.hashCode();
        }
        int i13 = (i12 ^ hashCode2) * 1000003;
        long j11 = this.f11885d;
        int hashCode5 = (((i13 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ Arrays.hashCode(this.f11886e)) * 1000003;
        String str = this.f11887f;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i14 = (hashCode5 ^ hashCode3) * 1000003;
        long j12 = this.f11888g;
        int i15 = (i14 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        w wVar = this.h;
        if (wVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = wVar.hashCode();
        }
        int i16 = (i15 ^ hashCode4) * 1000003;
        q qVar = this.f11889i;
        if (qVar != null) {
            i11 = qVar.hashCode();
        }
        return i16 ^ i11;
    }

    @Override // da.t
    public final long i() {
        return this.f11888g;
    }

    public final String toString() {
        return "LogEvent{eventTimeMs=" + this.f11882a + ", eventCode=" + this.f11883b + ", complianceData=" + this.f11884c + ", eventUptimeMs=" + this.f11885d + ", sourceExtension=" + Arrays.toString(this.f11886e) + ", sourceExtensionJsonProto3=" + this.f11887f + ", timezoneOffsetSeconds=" + this.f11888g + ", networkConnectionInfo=" + this.h + ", experimentIds=" + this.f11889i + "}";
    }
}
