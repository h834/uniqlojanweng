package ka;

import java.util.Set;
import ka.d;

/* compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
/* loaded from: classes.dex */
public final class b extends d.a {

    /* renamed from: a, reason: collision with root package name */
    public final long f20747a;

    /* renamed from: b, reason: collision with root package name */
    public final long f20748b;

    /* renamed from: c, reason: collision with root package name */
    public final Set<d.b> f20749c;

    /* compiled from: AutoValue_SchedulerConfig_ConfigValue.java */
    /* loaded from: classes.dex */
    public static final class a extends d.a.AbstractC0271a {

        /* renamed from: a, reason: collision with root package name */
        public Long f20750a;

        /* renamed from: b, reason: collision with root package name */
        public Long f20751b;

        /* renamed from: c, reason: collision with root package name */
        public Set<d.b> f20752c;

        public final b a() {
            String str;
            if (this.f20750a == null) {
                str = " delta";
            } else {
                str = "";
            }
            if (this.f20751b == null) {
                str = str.concat(" maxAllowedDelay");
            }
            if (this.f20752c == null) {
                str = a0.f.h(str, " flags");
            }
            if (str.isEmpty()) {
                return new b(this.f20750a.longValue(), this.f20751b.longValue(), this.f20752c);
            }
            throw new IllegalStateException("Missing required properties:".concat(str));
        }
    }

    public b(long j10, long j11, Set set) {
        this.f20747a = j10;
        this.f20748b = j11;
        this.f20749c = set;
    }

    @Override // ka.d.a
    public final long a() {
        return this.f20747a;
    }

    @Override // ka.d.a
    public final Set<d.b> b() {
        return this.f20749c;
    }

    @Override // ka.d.a
    public final long c() {
        return this.f20748b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d.a)) {
            return false;
        }
        d.a aVar = (d.a) obj;
        if (this.f20747a == aVar.a() && this.f20748b == aVar.c() && this.f20749c.equals(aVar.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        long j10 = this.f20747a;
        int i10 = (((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003;
        long j11 = this.f20748b;
        return ((i10 ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003) ^ this.f20749c.hashCode();
    }

    public final String toString() {
        return "ConfigValue{delta=" + this.f20747a + ", maxAllowedDelay=" + this.f20748b + ", flags=" + this.f20749c + "}";
    }
}
