package af;

import af.g0;

/* compiled from: AutoValue_StaticSessionData_OsData.java */
/* loaded from: classes2.dex */
public final class e0 extends g0.c {

    /* renamed from: a, reason: collision with root package name */
    public final String f678a;

    /* renamed from: b, reason: collision with root package name */
    public final String f679b;

    /* renamed from: c, reason: collision with root package name */
    public final boolean f680c;

    public e0(String str, String str2, boolean z10) {
        if (str != null) {
            this.f678a = str;
            if (str2 != null) {
                this.f679b = str2;
                this.f680c = z10;
                return;
            }
            throw new NullPointerException("Null osCodeName");
        }
        throw new NullPointerException("Null osRelease");
    }

    @Override // af.g0.c
    public final boolean a() {
        return this.f680c;
    }

    @Override // af.g0.c
    public final String b() {
        return this.f679b;
    }

    @Override // af.g0.c
    public final String c() {
        return this.f678a;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.c)) {
            return false;
        }
        g0.c cVar = (g0.c) obj;
        if (this.f678a.equals(cVar.c()) && this.f679b.equals(cVar.b()) && this.f680c == cVar.a()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (((this.f678a.hashCode() ^ 1000003) * 1000003) ^ this.f679b.hashCode()) * 1000003;
        if (this.f680c) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return hashCode ^ i10;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("OsData{osRelease=");
        sb2.append(this.f678a);
        sb2.append(", osCodeName=");
        sb2.append(this.f679b);
        sb2.append(", isRooted=");
        return a0.f.m(sb2, this.f680c, "}");
    }
}
