package af;

import af.f0;
import androidx.annotation.NonNull;

/* compiled from: AutoValue_CrashlyticsReport.java */
/* loaded from: classes2.dex */
public final class b extends f0 {

    /* renamed from: b, reason: collision with root package name */
    public final String f616b;

    /* renamed from: c, reason: collision with root package name */
    public final String f617c;

    /* renamed from: d, reason: collision with root package name */
    public final int f618d;

    /* renamed from: e, reason: collision with root package name */
    public final String f619e;

    /* renamed from: f, reason: collision with root package name */
    public final String f620f;

    /* renamed from: g, reason: collision with root package name */
    public final String f621g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f622i;

    /* renamed from: j, reason: collision with root package name */
    public final String f623j;

    /* renamed from: k, reason: collision with root package name */
    public final f0.e f624k;

    /* renamed from: l, reason: collision with root package name */
    public final f0.d f625l;

    /* renamed from: m, reason: collision with root package name */
    public final f0.a f626m;

    /* compiled from: AutoValue_CrashlyticsReport.java */
    /* loaded from: classes2.dex */
    public static final class a extends f0.b {

        /* renamed from: a, reason: collision with root package name */
        public String f627a;

        /* renamed from: b, reason: collision with root package name */
        public String f628b;

        /* renamed from: c, reason: collision with root package name */
        public int f629c;

        /* renamed from: d, reason: collision with root package name */
        public String f630d;

        /* renamed from: e, reason: collision with root package name */
        public String f631e;

        /* renamed from: f, reason: collision with root package name */
        public String f632f;

        /* renamed from: g, reason: collision with root package name */
        public String f633g;
        public String h;

        /* renamed from: i, reason: collision with root package name */
        public String f634i;

        /* renamed from: j, reason: collision with root package name */
        public f0.e f635j;

        /* renamed from: k, reason: collision with root package name */
        public f0.d f636k;

        /* renamed from: l, reason: collision with root package name */
        public f0.a f637l;

        /* renamed from: m, reason: collision with root package name */
        public byte f638m;

        public a() {
        }

        public final b a() {
            if (this.f638m == 1 && this.f627a != null && this.f628b != null && this.f630d != null && this.h != null && this.f634i != null) {
                return new b(this.f627a, this.f628b, this.f629c, this.f630d, this.f631e, this.f632f, this.f633g, this.h, this.f634i, this.f635j, this.f636k, this.f637l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f627a == null) {
                sb2.append(" sdkVersion");
            }
            if (this.f628b == null) {
                sb2.append(" gmpAppId");
            }
            if ((1 & this.f638m) == 0) {
                sb2.append(" platform");
            }
            if (this.f630d == null) {
                sb2.append(" installationUuid");
            }
            if (this.h == null) {
                sb2.append(" buildVersion");
            }
            if (this.f634i == null) {
                sb2.append(" displayVersion");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }

        public a(f0 f0Var) {
            this.f627a = f0Var.k();
            this.f628b = f0Var.g();
            this.f629c = f0Var.j();
            this.f630d = f0Var.h();
            this.f631e = f0Var.f();
            this.f632f = f0Var.e();
            this.f633g = f0Var.b();
            this.h = f0Var.c();
            this.f634i = f0Var.d();
            this.f635j = f0Var.l();
            this.f636k = f0Var.i();
            this.f637l = f0Var.a();
            this.f638m = (byte) 1;
        }
    }

    public b(String str, String str2, int i10, String str3, String str4, String str5, String str6, String str7, String str8, f0.e eVar, f0.d dVar, f0.a aVar) {
        this.f616b = str;
        this.f617c = str2;
        this.f618d = i10;
        this.f619e = str3;
        this.f620f = str4;
        this.f621g = str5;
        this.h = str6;
        this.f622i = str7;
        this.f623j = str8;
        this.f624k = eVar;
        this.f625l = dVar;
        this.f626m = aVar;
    }

    @Override // af.f0
    public final f0.a a() {
        return this.f626m;
    }

    @Override // af.f0
    public final String b() {
        return this.h;
    }

    @Override // af.f0
    @NonNull
    public final String c() {
        return this.f622i;
    }

    @Override // af.f0
    @NonNull
    public final String d() {
        return this.f623j;
    }

    @Override // af.f0
    public final String e() {
        return this.f621g;
    }

    public final boolean equals(Object obj) {
        String str;
        String str2;
        String str3;
        f0.e eVar;
        f0.d dVar;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0)) {
            return false;
        }
        f0 f0Var = (f0) obj;
        if (this.f616b.equals(f0Var.k()) && this.f617c.equals(f0Var.g()) && this.f618d == f0Var.j() && this.f619e.equals(f0Var.h()) && ((str = this.f620f) != null ? str.equals(f0Var.f()) : f0Var.f() == null) && ((str2 = this.f621g) != null ? str2.equals(f0Var.e()) : f0Var.e() == null) && ((str3 = this.h) != null ? str3.equals(f0Var.b()) : f0Var.b() == null) && this.f622i.equals(f0Var.c()) && this.f623j.equals(f0Var.d()) && ((eVar = this.f624k) != null ? eVar.equals(f0Var.l()) : f0Var.l() == null) && ((dVar = this.f625l) != null ? dVar.equals(f0Var.i()) : f0Var.i() == null)) {
            f0.a aVar = this.f626m;
            if (aVar == null) {
                if (f0Var.a() == null) {
                    return true;
                }
            } else if (aVar.equals(f0Var.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // af.f0
    public final String f() {
        return this.f620f;
    }

    @Override // af.f0
    @NonNull
    public final String g() {
        return this.f617c;
    }

    @Override // af.f0
    @NonNull
    public final String h() {
        return this.f619e;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6 = (((((((this.f616b.hashCode() ^ 1000003) * 1000003) ^ this.f617c.hashCode()) * 1000003) ^ this.f618d) * 1000003) ^ this.f619e.hashCode()) * 1000003;
        int i10 = 0;
        String str = this.f620f;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i11 = (hashCode6 ^ hashCode) * 1000003;
        String str2 = this.f621g;
        if (str2 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = str2.hashCode();
        }
        int i12 = (i11 ^ hashCode2) * 1000003;
        String str3 = this.h;
        if (str3 == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str3.hashCode();
        }
        int hashCode7 = (((((i12 ^ hashCode3) * 1000003) ^ this.f622i.hashCode()) * 1000003) ^ this.f623j.hashCode()) * 1000003;
        f0.e eVar = this.f624k;
        if (eVar == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = eVar.hashCode();
        }
        int i13 = (hashCode7 ^ hashCode4) * 1000003;
        f0.d dVar = this.f625l;
        if (dVar == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = dVar.hashCode();
        }
        int i14 = (i13 ^ hashCode5) * 1000003;
        f0.a aVar = this.f626m;
        if (aVar != null) {
            i10 = aVar.hashCode();
        }
        return i14 ^ i10;
    }

    @Override // af.f0
    public final f0.d i() {
        return this.f625l;
    }

    @Override // af.f0
    public final int j() {
        return this.f618d;
    }

    @Override // af.f0
    @NonNull
    public final String k() {
        return this.f616b;
    }

    @Override // af.f0
    public final f0.e l() {
        return this.f624k;
    }

    @Override // af.f0
    public final a m() {
        return new a(this);
    }

    public final String toString() {
        return "CrashlyticsReport{sdkVersion=" + this.f616b + ", gmpAppId=" + this.f617c + ", platform=" + this.f618d + ", installationUuid=" + this.f619e + ", firebaseInstallationId=" + this.f620f + ", firebaseAuthenticationToken=" + this.f621g + ", appQualitySessionId=" + this.h + ", buildVersion=" + this.f622i + ", displayVersion=" + this.f623j + ", session=" + this.f624k + ", ndkPayload=" + this.f625l + ", appExitInfo=" + this.f626m + "}";
    }
}
