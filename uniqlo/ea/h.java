package ea;

import ea.n;
import java.util.Arrays;
import java.util.Map;

/* compiled from: AutoValue_EventInternal.java */
/* loaded from: classes.dex */
public final class h extends n {

    /* renamed from: a, reason: collision with root package name */
    public final String f12645a;

    /* renamed from: b, reason: collision with root package name */
    public final Integer f12646b;

    /* renamed from: c, reason: collision with root package name */
    public final m f12647c;

    /* renamed from: d, reason: collision with root package name */
    public final long f12648d;

    /* renamed from: e, reason: collision with root package name */
    public final long f12649e;

    /* renamed from: f, reason: collision with root package name */
    public final Map<String, String> f12650f;

    /* renamed from: g, reason: collision with root package name */
    public final Integer f12651g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final byte[] f12652i;

    /* renamed from: j, reason: collision with root package name */
    public final byte[] f12653j;

    /* compiled from: AutoValue_EventInternal.java */
    /* loaded from: classes.dex */
    public static final class a extends n.a {

        /* renamed from: a, reason: collision with root package name */
        public String f12654a;

        /* renamed from: b, reason: collision with root package name */
        public Integer f12655b;

        /* renamed from: c, reason: collision with root package name */
        public m f12656c;

        /* renamed from: d, reason: collision with root package name */
        public Long f12657d;

        /* renamed from: e, reason: collision with root package name */
        public Long f12658e;

        /* renamed from: f, reason: collision with root package name */
        public Map<String, String> f12659f;

        /* renamed from: g, reason: collision with root package name */
        public Integer f12660g;
        public String h;

        /* renamed from: i, reason: collision with root package name */
        public byte[] f12661i;

        /* renamed from: j, reason: collision with root package name */
        public byte[] f12662j;

        public final h b() {
            String str;
            if (this.f12654a == null) {
                str = " transportName";
            } else {
                str = "";
            }
            if (this.f12656c == null) {
                str = str.concat(" encodedPayload");
            }
            if (this.f12657d == null) {
                str = a0.f.h(str, " eventMillis");
            }
            if (this.f12658e == null) {
                str = a0.f.h(str, " uptimeMillis");
            }
            if (this.f12659f == null) {
                str = a0.f.h(str, " autoMetadata");
            }
            if (str.isEmpty()) {
                return new h(this.f12654a, this.f12655b, this.f12656c, this.f12657d.longValue(), this.f12658e.longValue(), this.f12659f, this.f12660g, this.h, this.f12661i, this.f12662j);
            }
            throw new IllegalStateException("Missing required properties:".concat(str));
        }

        public final a c(m mVar) {
            if (mVar != null) {
                this.f12656c = mVar;
                return this;
            }
            throw new NullPointerException("Null encodedPayload");
        }

        public final a d(String str) {
            if (str != null) {
                this.f12654a = str;
                return this;
            }
            throw new NullPointerException("Null transportName");
        }
    }

    public h() {
        throw null;
    }

    public h(String str, Integer num, m mVar, long j10, long j11, Map map, Integer num2, String str2, byte[] bArr, byte[] bArr2) {
        this.f12645a = str;
        this.f12646b = num;
        this.f12647c = mVar;
        this.f12648d = j10;
        this.f12649e = j11;
        this.f12650f = map;
        this.f12651g = num2;
        this.h = str2;
        this.f12652i = bArr;
        this.f12653j = bArr2;
    }

    @Override // ea.n
    public final Map<String, String> b() {
        return this.f12650f;
    }

    @Override // ea.n
    public final Integer c() {
        return this.f12646b;
    }

    @Override // ea.n
    public final m d() {
        return this.f12647c;
    }

    @Override // ea.n
    public final long e() {
        return this.f12648d;
    }

    public final boolean equals(Object obj) {
        Integer num;
        Integer num2;
        String str;
        byte[] f10;
        byte[] g4;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof n)) {
            return false;
        }
        n nVar = (n) obj;
        if (this.f12645a.equals(nVar.k()) && ((num = this.f12646b) != null ? num.equals(nVar.c()) : nVar.c() == null) && this.f12647c.equals(nVar.d()) && this.f12648d == nVar.e() && this.f12649e == nVar.l() && this.f12650f.equals(nVar.b()) && ((num2 = this.f12651g) != null ? num2.equals(nVar.i()) : nVar.i() == null) && ((str = this.h) != null ? str.equals(nVar.j()) : nVar.j() == null)) {
            boolean z10 = nVar instanceof h;
            if (z10) {
                f10 = ((h) nVar).f12652i;
            } else {
                f10 = nVar.f();
            }
            if (Arrays.equals(this.f12652i, f10)) {
                if (z10) {
                    g4 = ((h) nVar).f12653j;
                } else {
                    g4 = nVar.g();
                }
                if (Arrays.equals(this.f12653j, g4)) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ea.n
    public final byte[] f() {
        return this.f12652i;
    }

    @Override // ea.n
    public final byte[] g() {
        return this.f12653j;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3 = (this.f12645a.hashCode() ^ 1000003) * 1000003;
        int i10 = 0;
        Integer num = this.f12646b;
        if (num == null) {
            hashCode = 0;
        } else {
            hashCode = num.hashCode();
        }
        int hashCode4 = (((hashCode3 ^ hashCode) * 1000003) ^ this.f12647c.hashCode()) * 1000003;
        long j10 = this.f12648d;
        int i11 = (hashCode4 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f12649e;
        int hashCode5 = (((i11 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003) ^ this.f12650f.hashCode()) * 1000003;
        Integer num2 = this.f12651g;
        if (num2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num2.hashCode();
        }
        int i12 = (hashCode5 ^ hashCode2) * 1000003;
        String str = this.h;
        if (str != null) {
            i10 = str.hashCode();
        }
        return ((((i12 ^ i10) * 1000003) ^ Arrays.hashCode(this.f12652i)) * 1000003) ^ Arrays.hashCode(this.f12653j);
    }

    @Override // ea.n
    public final Integer i() {
        return this.f12651g;
    }

    @Override // ea.n
    public final String j() {
        return this.h;
    }

    @Override // ea.n
    public final String k() {
        return this.f12645a;
    }

    @Override // ea.n
    public final long l() {
        return this.f12649e;
    }

    public final String toString() {
        return "EventInternal{transportName=" + this.f12645a + ", code=" + this.f12646b + ", encodedPayload=" + this.f12647c + ", eventMillis=" + this.f12648d + ", uptimeMillis=" + this.f12649e + ", autoMetadata=" + this.f12650f + ", productId=" + this.f12651g + ", pseudonymousId=" + this.h + ", experimentIdsClear=" + Arrays.toString(this.f12652i) + ", experimentIdsEncrypted=" + Arrays.toString(this.f12653j) + "}";
    }
}
