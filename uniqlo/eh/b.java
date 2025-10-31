package eh;

import a2.p;
import androidx.annotation.NonNull;
import eh.d;

/* compiled from: AutoValue_RolloutAssignment.java */
/* loaded from: classes2.dex */
public final class b extends d {

    /* renamed from: b, reason: collision with root package name */
    public final String f12956b;

    /* renamed from: c, reason: collision with root package name */
    public final String f12957c;

    /* renamed from: d, reason: collision with root package name */
    public final String f12958d;

    /* renamed from: e, reason: collision with root package name */
    public final String f12959e;

    /* renamed from: f, reason: collision with root package name */
    public final long f12960f;

    /* compiled from: AutoValue_RolloutAssignment.java */
    /* loaded from: classes2.dex */
    public static final class a extends d.a {

        /* renamed from: a, reason: collision with root package name */
        public String f12961a;

        /* renamed from: b, reason: collision with root package name */
        public String f12962b;

        /* renamed from: c, reason: collision with root package name */
        public String f12963c;

        /* renamed from: d, reason: collision with root package name */
        public String f12964d;

        /* renamed from: e, reason: collision with root package name */
        public long f12965e;

        /* renamed from: f, reason: collision with root package name */
        public byte f12966f;

        public final b a() {
            if (this.f12966f == 1 && this.f12961a != null && this.f12962b != null && this.f12963c != null && this.f12964d != null) {
                return new b(this.f12961a, this.f12962b, this.f12963c, this.f12964d, this.f12965e);
            }
            StringBuilder sb2 = new StringBuilder();
            if (this.f12961a == null) {
                sb2.append(" rolloutId");
            }
            if (this.f12962b == null) {
                sb2.append(" variantId");
            }
            if (this.f12963c == null) {
                sb2.append(" parameterKey");
            }
            if (this.f12964d == null) {
                sb2.append(" parameterValue");
            }
            if ((1 & this.f12966f) == 0) {
                sb2.append(" templateVersion");
            }
            throw new IllegalStateException(a0.f.j("Missing required properties:", sb2));
        }
    }

    public b(String str, String str2, String str3, String str4, long j10) {
        this.f12956b = str;
        this.f12957c = str2;
        this.f12958d = str3;
        this.f12959e = str4;
        this.f12960f = j10;
    }

    @Override // eh.d
    @NonNull
    public final String a() {
        return this.f12958d;
    }

    @Override // eh.d
    @NonNull
    public final String b() {
        return this.f12959e;
    }

    @Override // eh.d
    @NonNull
    public final String c() {
        return this.f12956b;
    }

    @Override // eh.d
    public final long d() {
        return this.f12960f;
    }

    @Override // eh.d
    @NonNull
    public final String e() {
        return this.f12957c;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f12956b.equals(dVar.c()) && this.f12957c.equals(dVar.e()) && this.f12958d.equals(dVar.a()) && this.f12959e.equals(dVar.b()) && this.f12960f == dVar.d()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((((this.f12956b.hashCode() ^ 1000003) * 1000003) ^ this.f12957c.hashCode()) * 1000003) ^ this.f12958d.hashCode()) * 1000003) ^ this.f12959e.hashCode()) * 1000003;
        long j10 = this.f12960f;
        return hashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f12956b);
        sb2.append(", variantId=");
        sb2.append(this.f12957c);
        sb2.append(", parameterKey=");
        sb2.append(this.f12958d);
        sb2.append(", parameterValue=");
        sb2.append(this.f12959e);
        sb2.append(", templateVersion=");
        return p.j(sb2, this.f12960f, "}");
    }
}
