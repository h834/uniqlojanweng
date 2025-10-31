package ig;

import a0.f;
import androidx.annotation.NonNull;
import ig.c;
import ig.d;

/* compiled from: AutoValue_PersistedInstallationEntry.java */
/* loaded from: classes2.dex */
public final class a extends d {

    /* renamed from: b, reason: collision with root package name */
    public final String f16980b;

    /* renamed from: c, reason: collision with root package name */
    public final c.a f16981c;

    /* renamed from: d, reason: collision with root package name */
    public final String f16982d;

    /* renamed from: e, reason: collision with root package name */
    public final String f16983e;

    /* renamed from: f, reason: collision with root package name */
    public final long f16984f;

    /* renamed from: g, reason: collision with root package name */
    public final long f16985g;
    public final String h;

    /* compiled from: AutoValue_PersistedInstallationEntry.java */
    /* renamed from: ig.a$a, reason: collision with other inner class name */
    /* loaded from: classes2.dex */
    public static final class C0236a extends d.a {

        /* renamed from: a, reason: collision with root package name */
        public String f16986a;

        /* renamed from: b, reason: collision with root package name */
        public c.a f16987b;

        /* renamed from: c, reason: collision with root package name */
        public String f16988c;

        /* renamed from: d, reason: collision with root package name */
        public String f16989d;

        /* renamed from: e, reason: collision with root package name */
        public Long f16990e;

        /* renamed from: f, reason: collision with root package name */
        public Long f16991f;

        /* renamed from: g, reason: collision with root package name */
        public String f16992g;

        public C0236a() {
        }

        public final a a() {
            String str;
            if (this.f16987b == null) {
                str = " registrationStatus";
            } else {
                str = "";
            }
            if (this.f16990e == null) {
                str = str.concat(" expiresInSecs");
            }
            if (this.f16991f == null) {
                str = f.h(str, " tokenCreationEpochInSecs");
            }
            if (str.isEmpty()) {
                return new a(this.f16986a, this.f16987b, this.f16988c, this.f16989d, this.f16990e.longValue(), this.f16991f.longValue(), this.f16992g);
            }
            throw new IllegalStateException("Missing required properties:".concat(str));
        }

        public final C0236a b(c.a aVar) {
            if (aVar != null) {
                this.f16987b = aVar;
                return this;
            }
            throw new NullPointerException("Null registrationStatus");
        }

        public C0236a(d dVar) {
            this.f16986a = dVar.c();
            this.f16987b = dVar.f();
            this.f16988c = dVar.a();
            this.f16989d = dVar.e();
            this.f16990e = Long.valueOf(dVar.b());
            this.f16991f = Long.valueOf(dVar.g());
            this.f16992g = dVar.d();
        }
    }

    public a(String str, c.a aVar, String str2, String str3, long j10, long j11, String str4) {
        this.f16980b = str;
        this.f16981c = aVar;
        this.f16982d = str2;
        this.f16983e = str3;
        this.f16984f = j10;
        this.f16985g = j11;
        this.h = str4;
    }

    @Override // ig.d
    public final String a() {
        return this.f16982d;
    }

    @Override // ig.d
    public final long b() {
        return this.f16984f;
    }

    @Override // ig.d
    public final String c() {
        return this.f16980b;
    }

    @Override // ig.d
    public final String d() {
        return this.h;
    }

    @Override // ig.d
    public final String e() {
        return this.f16983e;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        String str3 = this.f16980b;
        if (str3 != null ? str3.equals(dVar.c()) : dVar.c() == null) {
            if (this.f16981c.equals(dVar.f()) && ((str = this.f16982d) != null ? str.equals(dVar.a()) : dVar.a() == null) && ((str2 = this.f16983e) != null ? str2.equals(dVar.e()) : dVar.e() == null) && this.f16984f == dVar.b() && this.f16985g == dVar.g()) {
                String str4 = this.h;
                if (str4 == null) {
                    if (dVar.d() == null) {
                        return true;
                    }
                } else if (str4.equals(dVar.d())) {
                    return true;
                }
            }
        }
        return false;
    }

    @Override // ig.d
    @NonNull
    public final c.a f() {
        return this.f16981c;
    }

    @Override // ig.d
    public final long g() {
        return this.f16985g;
    }

    public final C0236a h() {
        return new C0236a(this);
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int i10 = 0;
        String str = this.f16980b;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int hashCode4 = (((hashCode ^ 1000003) * 1000003) ^ this.f16981c.hashCode()) * 1000003;
        String str2 = this.f16982d;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i11 = (hashCode4 ^ hashCode2) * 1000003;
        String str3 = this.f16983e;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int i12 = (i11 ^ hashCode3) * 1000003;
        long j10 = this.f16984f;
        int i13 = (i12 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f16985g;
        int i14 = (i13 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        String str4 = this.h;
        if (str4 != null) {
            i10 = str4.hashCode();
        }
        return i10 ^ i14;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("PersistedInstallationEntry{firebaseInstallationId=");
        sb2.append(this.f16980b);
        sb2.append(", registrationStatus=");
        sb2.append(this.f16981c);
        sb2.append(", authToken=");
        sb2.append(this.f16982d);
        sb2.append(", refreshToken=");
        sb2.append(this.f16983e);
        sb2.append(", expiresInSecs=");
        sb2.append(this.f16984f);
        sb2.append(", tokenCreationEpochInSecs=");
        sb2.append(this.f16985g);
        sb2.append(", fisError=");
        return a0.a.n(sb2, this.h, "}");
    }
}
