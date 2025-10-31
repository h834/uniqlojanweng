package af;

import af.f0;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: AutoValue_CrashlyticsReport_Session.java */
/* loaded from: classes2.dex */
public final class h extends f0.e {

    /* renamed from: a, reason: collision with root package name */
    public final String f686a;

    /* renamed from: b, reason: collision with root package name */
    public final String f687b;

    /* renamed from: c, reason: collision with root package name */
    public final String f688c;

    /* renamed from: d, reason: collision with root package name */
    public final long f689d;

    /* renamed from: e, reason: collision with root package name */
    public final Long f690e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f691f;

    /* renamed from: g, reason: collision with root package name */
    public final f0.e.a f692g;
    public final f0.e.f h;

    /* renamed from: i, reason: collision with root package name */
    public final f0.e.AbstractC0014e f693i;

    /* renamed from: j, reason: collision with root package name */
    public final f0.e.c f694j;

    /* renamed from: k, reason: collision with root package name */
    public final List<f0.e.d> f695k;

    /* renamed from: l, reason: collision with root package name */
    public final int f696l;

    /* compiled from: AutoValue_CrashlyticsReport_Session.java */
    /* loaded from: classes2.dex */
    public static final class a extends f0.e.b {

        /* renamed from: a, reason: collision with root package name */
        public String f697a;

        /* renamed from: b, reason: collision with root package name */
        public String f698b;

        /* renamed from: c, reason: collision with root package name */
        public String f699c;

        /* renamed from: d, reason: collision with root package name */
        public long f700d;

        /* renamed from: e, reason: collision with root package name */
        public Long f701e;

        /* renamed from: f, reason: collision with root package name */
        public boolean f702f;

        /* renamed from: g, reason: collision with root package name */
        public f0.e.a f703g;
        public f0.e.f h;

        /* renamed from: i, reason: collision with root package name */
        public f0.e.AbstractC0014e f704i;

        /* renamed from: j, reason: collision with root package name */
        public f0.e.c f705j;

        /* renamed from: k, reason: collision with root package name */
        public List<f0.e.d> f706k;

        /* renamed from: l, reason: collision with root package name */
        public int f707l;

        /* renamed from: m, reason: collision with root package name */
        public byte f708m;

        public a() {
        }

        public final h a() {
            String str;
            String str2;
            f0.e.a aVar;
            if (this.f708m == 7 && (str = this.f697a) != null && (str2 = this.f698b) != null && (aVar = this.f703g) != null) {
                return new h(str, str2, this.f699c, this.f700d, this.f701e, this.f702f, aVar, this.h, this.f704i, this.f705j, this.f706k, this.f707l);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f697a == null) {
                sb2.append(" generator");
            }
            if (this.f698b == null) {
                sb2.append(" identifier");
            }
            if ((this.f708m & 1) == 0) {
                sb2.append(" startedAt");
            }
            if ((this.f708m & 2) == 0) {
                sb2.append(" crashed");
            }
            if (this.f703g == null) {
                sb2.append(" app");
            }
            if ((this.f708m & 4) == 0) {
                sb2.append(" generatorType");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }

        public a(f0.e eVar) {
            this.f697a = eVar.f();
            this.f698b = eVar.h();
            this.f699c = eVar.b();
            this.f700d = eVar.j();
            this.f701e = eVar.d();
            this.f702f = eVar.l();
            this.f703g = eVar.a();
            this.h = eVar.k();
            this.f704i = eVar.i();
            this.f705j = eVar.c();
            this.f706k = eVar.e();
            this.f707l = eVar.g();
            this.f708m = (byte) 7;
        }
    }

    public h() {
        throw null;
    }

    public h(String str, String str2, String str3, long j10, Long l10, boolean z10, f0.e.a aVar, f0.e.f fVar, f0.e.AbstractC0014e abstractC0014e, f0.e.c cVar, List list, int i10) {
        this.f686a = str;
        this.f687b = str2;
        this.f688c = str3;
        this.f689d = j10;
        this.f690e = l10;
        this.f691f = z10;
        this.f692g = aVar;
        this.h = fVar;
        this.f693i = abstractC0014e;
        this.f694j = cVar;
        this.f695k = list;
        this.f696l = i10;
    }

    @Override // af.f0.e
    @NonNull
    public final f0.e.a a() {
        return this.f692g;
    }

    @Override // af.f0.e
    public final String b() {
        return this.f688c;
    }

    @Override // af.f0.e
    public final f0.e.c c() {
        return this.f694j;
    }

    @Override // af.f0.e
    public final Long d() {
        return this.f690e;
    }

    @Override // af.f0.e
    public final List<f0.e.d> e() {
        return this.f695k;
    }

    public final boolean equals(Object obj) {
        String str;
        Long l10;
        f0.e.f fVar;
        f0.e.AbstractC0014e abstractC0014e;
        f0.e.c cVar;
        List<f0.e.d> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.e)) {
            return false;
        }
        f0.e eVar = (f0.e) obj;
        if (this.f686a.equals(eVar.f()) && this.f687b.equals(eVar.h()) && ((str = this.f688c) != null ? str.equals(eVar.b()) : eVar.b() == null) && this.f689d == eVar.j() && ((l10 = this.f690e) != null ? l10.equals(eVar.d()) : eVar.d() == null) && this.f691f == eVar.l() && this.f692g.equals(eVar.a()) && ((fVar = this.h) != null ? fVar.equals(eVar.k()) : eVar.k() == null) && ((abstractC0014e = this.f693i) != null ? abstractC0014e.equals(eVar.i()) : eVar.i() == null) && ((cVar = this.f694j) != null ? cVar.equals(eVar.c()) : eVar.c() == null) && ((list = this.f695k) != null ? list.equals(eVar.e()) : eVar.e() == null) && this.f696l == eVar.g()) {
            return true;
        }
        return false;
    }

    @Override // af.f0.e
    @NonNull
    public final String f() {
        return this.f686a;
    }

    @Override // af.f0.e
    public final int g() {
        return this.f696l;
    }

    @Override // af.f0.e
    @NonNull
    public final String h() {
        return this.f687b;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int i10;
        int hashCode3;
        int hashCode4;
        int hashCode5;
        int hashCode6 = (((this.f686a.hashCode() ^ 1000003) * 1000003) ^ this.f687b.hashCode()) * 1000003;
        int i11 = 0;
        String str = this.f688c;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        long j10 = this.f689d;
        int i12 = (((hashCode6 ^ hashCode) * 1000003) ^ ((int) ((j10 >>> 32) ^ j10))) * 1000003;
        Long l10 = this.f690e;
        if (l10 == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = l10.hashCode();
        }
        int i13 = (i12 ^ hashCode2) * 1000003;
        if (this.f691f) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        int hashCode7 = (((i13 ^ i10) * 1000003) ^ this.f692g.hashCode()) * 1000003;
        f0.e.f fVar = this.h;
        if (fVar == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = fVar.hashCode();
        }
        int i14 = (hashCode7 ^ hashCode3) * 1000003;
        f0.e.AbstractC0014e abstractC0014e = this.f693i;
        if (abstractC0014e == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = abstractC0014e.hashCode();
        }
        int i15 = (i14 ^ hashCode4) * 1000003;
        f0.e.c cVar = this.f694j;
        if (cVar == null) {
            hashCode5 = 0;
        } else {
            hashCode5 = cVar.hashCode();
        }
        int i16 = (i15 ^ hashCode5) * 1000003;
        List<f0.e.d> list = this.f695k;
        if (list != null) {
            i11 = list.hashCode();
        }
        return ((i16 ^ i11) * 1000003) ^ this.f696l;
    }

    @Override // af.f0.e
    public final f0.e.AbstractC0014e i() {
        return this.f693i;
    }

    @Override // af.f0.e
    public final long j() {
        return this.f689d;
    }

    @Override // af.f0.e
    public final f0.e.f k() {
        return this.h;
    }

    @Override // af.f0.e
    public final boolean l() {
        return this.f691f;
    }

    @Override // af.f0.e
    public final a m() {
        return new a(this);
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("Session{generator=");
        sb2.append(this.f686a);
        sb2.append(", identifier=");
        sb2.append(this.f687b);
        sb2.append(", appQualitySessionId=");
        sb2.append(this.f688c);
        sb2.append(", startedAt=");
        sb2.append(this.f689d);
        sb2.append(", endedAt=");
        sb2.append(this.f690e);
        sb2.append(", crashed=");
        sb2.append(this.f691f);
        sb2.append(", app=");
        sb2.append(this.f692g);
        sb2.append(", user=");
        sb2.append(this.h);
        sb2.append(", os=");
        sb2.append(this.f693i);
        sb2.append(", device=");
        sb2.append(this.f694j);
        sb2.append(", events=");
        sb2.append(this.f695k);
        sb2.append(", generatorType=");
        return a0.f.k(sb2, this.f696l, "}");
    }
}
