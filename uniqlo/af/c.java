package af;

import af.f0;
import androidx.annotation.NonNull;
import java.util.List;

/* compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
/* loaded from: classes2.dex */
public final class c extends f0.a {

    /* renamed from: a, reason: collision with root package name */
    public final int f642a;

    /* renamed from: b, reason: collision with root package name */
    public final String f643b;

    /* renamed from: c, reason: collision with root package name */
    public final int f644c;

    /* renamed from: d, reason: collision with root package name */
    public final int f645d;

    /* renamed from: e, reason: collision with root package name */
    public final long f646e;

    /* renamed from: f, reason: collision with root package name */
    public final long f647f;

    /* renamed from: g, reason: collision with root package name */
    public final long f648g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final List<f0.a.AbstractC0003a> f649i;

    /* compiled from: AutoValue_CrashlyticsReport_ApplicationExitInfo.java */
    /* loaded from: classes2.dex */
    public static final class a extends f0.a.b {

        /* renamed from: a, reason: collision with root package name */
        public int f650a;

        /* renamed from: b, reason: collision with root package name */
        public String f651b;

        /* renamed from: c, reason: collision with root package name */
        public int f652c;

        /* renamed from: d, reason: collision with root package name */
        public int f653d;

        /* renamed from: e, reason: collision with root package name */
        public long f654e;

        /* renamed from: f, reason: collision with root package name */
        public long f655f;

        /* renamed from: g, reason: collision with root package name */
        public long f656g;
        public String h;

        /* renamed from: i, reason: collision with root package name */
        public List<f0.a.AbstractC0003a> f657i;

        /* renamed from: j, reason: collision with root package name */
        public byte f658j;

        public final c a() {
            String str;
            if (this.f658j == 63 && (str = this.f651b) != null) {
                return new c(this.f650a, str, this.f652c, this.f653d, this.f654e, this.f655f, this.f656g, this.h, this.f657i);
            }
            StringBuilder sb2 = new StringBuilder();
            if ((this.f658j & 1) == 0) {
                sb2.append(" pid");
            }
            if (this.f651b == null) {
                sb2.append(" processName");
            }
            if ((this.f658j & 2) == 0) {
                sb2.append(" reasonCode");
            }
            if ((this.f658j & 4) == 0) {
                sb2.append(" importance");
            }
            if ((this.f658j & 8) == 0) {
                sb2.append(" pss");
            }
            if ((this.f658j & 16) == 0) {
                sb2.append(" rss");
            }
            if ((this.f658j & 32) == 0) {
                sb2.append(" timestamp");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }
    }

    public c() {
        throw null;
    }

    public c(int i10, String str, int i11, int i12, long j10, long j11, long j12, String str2, List list) {
        this.f642a = i10;
        this.f643b = str;
        this.f644c = i11;
        this.f645d = i12;
        this.f646e = j10;
        this.f647f = j11;
        this.f648g = j12;
        this.h = str2;
        this.f649i = list;
    }

    @Override // af.f0.a
    public final List<f0.a.AbstractC0003a> a() {
        return this.f649i;
    }

    @Override // af.f0.a
    @NonNull
    public final int b() {
        return this.f645d;
    }

    @Override // af.f0.a
    @NonNull
    public final int c() {
        return this.f642a;
    }

    @Override // af.f0.a
    @NonNull
    public final String d() {
        return this.f643b;
    }

    @Override // af.f0.a
    @NonNull
    public final long e() {
        return this.f646e;
    }

    public final boolean equals(Object obj) {
        String str;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof f0.a)) {
            return false;
        }
        f0.a aVar = (f0.a) obj;
        if (this.f642a == aVar.c() && this.f643b.equals(aVar.d()) && this.f644c == aVar.f() && this.f645d == aVar.b() && this.f646e == aVar.e() && this.f647f == aVar.g() && this.f648g == aVar.h() && ((str = this.h) != null ? str.equals(aVar.i()) : aVar.i() == null)) {
            List<f0.a.AbstractC0003a> list = this.f649i;
            if (list == null) {
                if (aVar.a() == null) {
                    return true;
                }
            } else if (list.equals(aVar.a())) {
                return true;
            }
        }
        return false;
    }

    @Override // af.f0.a
    @NonNull
    public final int f() {
        return this.f644c;
    }

    @Override // af.f0.a
    @NonNull
    public final long g() {
        return this.f647f;
    }

    @Override // af.f0.a
    @NonNull
    public final long h() {
        return this.f648g;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2 = (((((((this.f642a ^ 1000003) * 1000003) ^ this.f643b.hashCode()) * 1000003) ^ this.f644c) * 1000003) ^ this.f645d) * 1000003;
        long j10 = this.f646e;
        int i10 = (hashCode2 ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f647f;
        int i11 = (i10 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        long j12 = this.f648g;
        int i12 = (i11 ^ ((int) (j12 ^ (j12 >>> 32)))) * 1000003;
        int i13 = 0;
        String str = this.h;
        if (str == null) {
            hashCode = 0;
        } else {
            hashCode = str.hashCode();
        }
        int i14 = (i12 ^ hashCode) * 1000003;
        List<f0.a.AbstractC0003a> list = this.f649i;
        if (list != null) {
            i13 = list.hashCode();
        }
        return i14 ^ i13;
    }

    @Override // af.f0.a
    public final String i() {
        return this.h;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("ApplicationExitInfo{pid=");
        sb2.append(this.f642a);
        sb2.append(", processName=");
        sb2.append(this.f643b);
        sb2.append(", reasonCode=");
        sb2.append(this.f644c);
        sb2.append(", importance=");
        sb2.append(this.f645d);
        sb2.append(", pss=");
        sb2.append(this.f646e);
        sb2.append(", rss=");
        sb2.append(this.f647f);
        sb2.append(", timestamp=");
        sb2.append(this.f648g);
        sb2.append(", traceFile=");
        sb2.append(this.h);
        sb2.append(", buildIdMappingForArch=");
        return androidx.activity.b.i(sb2, this.f649i, "}");
    }
}
