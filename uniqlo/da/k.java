package da;

import java.util.List;

/* compiled from: AutoValue_LogRequest.java */
/* loaded from: classes.dex */
public final class k extends u {

    /* renamed from: a, reason: collision with root package name */
    public final long f11898a;

    /* renamed from: b, reason: collision with root package name */
    public final long f11899b;

    /* renamed from: c, reason: collision with root package name */
    public final o f11900c;

    /* renamed from: d, reason: collision with root package name */
    public final Integer f11901d;

    /* renamed from: e, reason: collision with root package name */
    public final String f11902e;

    /* renamed from: f, reason: collision with root package name */
    public final List<t> f11903f;

    /* renamed from: g, reason: collision with root package name */
    public final x f11904g;

    public k() {
        throw null;
    }

    public k(long j10, long j11, o oVar, Integer num, String str, List list, x xVar) {
        this.f11898a = j10;
        this.f11899b = j11;
        this.f11900c = oVar;
        this.f11901d = num;
        this.f11902e = str;
        this.f11903f = list;
        this.f11904g = xVar;
    }

    @Override // da.u
    public final o a() {
        return this.f11900c;
    }

    @Override // da.u
    public final List<t> b() {
        return this.f11903f;
    }

    @Override // da.u
    public final Integer c() {
        return this.f11901d;
    }

    @Override // da.u
    public final String d() {
        return this.f11902e;
    }

    @Override // da.u
    public final x e() {
        return this.f11904g;
    }

    public final boolean equals(Object obj) {
        o oVar;
        Integer num;
        String str;
        List<t> list;
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof u)) {
            return false;
        }
        u uVar = (u) obj;
        if (this.f11898a == uVar.f() && this.f11899b == uVar.g() && ((oVar = this.f11900c) != null ? oVar.equals(uVar.a()) : uVar.a() == null) && ((num = this.f11901d) != null ? num.equals(uVar.c()) : uVar.c() == null) && ((str = this.f11902e) != null ? str.equals(uVar.d()) : uVar.d() == null) && ((list = this.f11903f) != null ? list.equals(uVar.b()) : uVar.b() == null)) {
            x xVar = this.f11904g;
            if (xVar == null) {
                if (uVar.e() == null) {
                    return true;
                }
            } else if (xVar.equals(uVar.e())) {
                return true;
            }
        }
        return false;
    }

    @Override // da.u
    public final long f() {
        return this.f11898a;
    }

    @Override // da.u
    public final long g() {
        return this.f11899b;
    }

    public final int hashCode() {
        int hashCode;
        int hashCode2;
        int hashCode3;
        int hashCode4;
        long j10 = this.f11898a;
        long j11 = this.f11899b;
        int i10 = (((((int) (j10 ^ (j10 >>> 32))) ^ 1000003) * 1000003) ^ ((int) ((j11 >>> 32) ^ j11))) * 1000003;
        int i11 = 0;
        o oVar = this.f11900c;
        if (oVar == null) {
            hashCode = 0;
        } else {
            hashCode = oVar.hashCode();
        }
        int i12 = (i10 ^ hashCode) * 1000003;
        Integer num = this.f11901d;
        if (num == null) {
            hashCode2 = 0;
        } else {
            hashCode2 = num.hashCode();
        }
        int i13 = (i12 ^ hashCode2) * 1000003;
        String str = this.f11902e;
        if (str == null) {
            hashCode3 = 0;
        } else {
            hashCode3 = str.hashCode();
        }
        int i14 = (i13 ^ hashCode3) * 1000003;
        List<t> list = this.f11903f;
        if (list == null) {
            hashCode4 = 0;
        } else {
            hashCode4 = list.hashCode();
        }
        int i15 = (i14 ^ hashCode4) * 1000003;
        x xVar = this.f11904g;
        if (xVar != null) {
            i11 = xVar.hashCode();
        }
        return i15 ^ i11;
    }

    public final String toString() {
        return "LogRequest{requestTimeMs=" + this.f11898a + ", requestUptimeMs=" + this.f11899b + ", clientInfo=" + this.f11900c + ", logSource=" + this.f11901d + ", logSourceName=" + this.f11902e + ", logEvents=" + this.f11903f + ", qosTier=" + this.f11904g + "}";
    }
}
