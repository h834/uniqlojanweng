package af;

import af.g0;

/* compiled from: AutoValue_StaticSessionData_DeviceData.java */
/* loaded from: classes2.dex */
public final class d0 extends g0.b {

    /* renamed from: a, reason: collision with root package name */
    public final int f668a;

    /* renamed from: b, reason: collision with root package name */
    public final String f669b;

    /* renamed from: c, reason: collision with root package name */
    public final int f670c;

    /* renamed from: d, reason: collision with root package name */
    public final long f671d;

    /* renamed from: e, reason: collision with root package name */
    public final long f672e;

    /* renamed from: f, reason: collision with root package name */
    public final boolean f673f;

    /* renamed from: g, reason: collision with root package name */
    public final int f674g;
    public final String h;

    /* renamed from: i, reason: collision with root package name */
    public final String f675i;

    public d0(int i10, String str, int i11, long j10, long j11, boolean z10, int i12, String str2, String str3) {
        this.f668a = i10;
        if (str != null) {
            this.f669b = str;
            this.f670c = i11;
            this.f671d = j10;
            this.f672e = j11;
            this.f673f = z10;
            this.f674g = i12;
            if (str2 != null) {
                this.h = str2;
                if (str3 != null) {
                    this.f675i = str3;
                    return;
                }
                throw new NullPointerException("Null modelClass");
            }
            throw new NullPointerException("Null manufacturer");
        }
        throw new NullPointerException("Null model");
    }

    @Override // af.g0.b
    public final int a() {
        return this.f668a;
    }

    @Override // af.g0.b
    public final int b() {
        return this.f670c;
    }

    @Override // af.g0.b
    public final long c() {
        return this.f672e;
    }

    @Override // af.g0.b
    public final boolean d() {
        return this.f673f;
    }

    @Override // af.g0.b
    public final String e() {
        return this.h;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof g0.b)) {
            return false;
        }
        g0.b bVar = (g0.b) obj;
        if (this.f668a == bVar.a() && this.f669b.equals(bVar.f()) && this.f670c == bVar.b() && this.f671d == bVar.i() && this.f672e == bVar.c() && this.f673f == bVar.d() && this.f674g == bVar.h() && this.h.equals(bVar.e()) && this.f675i.equals(bVar.g())) {
            return true;
        }
        return false;
    }

    @Override // af.g0.b
    public final String f() {
        return this.f669b;
    }

    @Override // af.g0.b
    public final String g() {
        return this.f675i;
    }

    @Override // af.g0.b
    public final int h() {
        return this.f674g;
    }

    public final int hashCode() {
        int i10;
        int hashCode = (((((this.f668a ^ 1000003) * 1000003) ^ this.f669b.hashCode()) * 1000003) ^ this.f670c) * 1000003;
        long j10 = this.f671d;
        int i11 = (hashCode ^ ((int) (j10 ^ (j10 >>> 32)))) * 1000003;
        long j11 = this.f672e;
        int i12 = (i11 ^ ((int) (j11 ^ (j11 >>> 32)))) * 1000003;
        if (this.f673f) {
            i10 = 1231;
        } else {
            i10 = 1237;
        }
        return ((((((i12 ^ i10) * 1000003) ^ this.f674g) * 1000003) ^ this.h.hashCode()) * 1000003) ^ this.f675i.hashCode();
    }

    @Override // af.g0.b
    public final long i() {
        return this.f671d;
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("DeviceData{arch=");
        sb2.append(this.f668a);
        sb2.append(", model=");
        sb2.append(this.f669b);
        sb2.append(", availableProcessors=");
        sb2.append(this.f670c);
        sb2.append(", totalRam=");
        sb2.append(this.f671d);
        sb2.append(", diskSpace=");
        sb2.append(this.f672e);
        sb2.append(", isEmulator=");
        sb2.append(this.f673f);
        sb2.append(", state=");
        sb2.append(this.f674g);
        sb2.append(", manufacturer=");
        sb2.append(this.h);
        sb2.append(", modelClass=");
        return a0.a.n(sb2, this.f675i, "}");
    }
}
