package ze;

import a2.p;

/* compiled from: AutoValue_RolloutAssignment.java */
/* loaded from: classes2.dex */
public final class b extends j {

    /* renamed from: b, reason: collision with root package name */
    public final String f38321b;

    /* renamed from: c, reason: collision with root package name */
    public final String f38322c;

    /* renamed from: d, reason: collision with root package name */
    public final String f38323d;

    /* renamed from: e, reason: collision with root package name */
    public final String f38324e;

    /* renamed from: f, reason: collision with root package name */
    public final long f38325f;

    public b(String str, String str2, String str3, String str4, long j10) {
        if (str != null) {
            this.f38321b = str;
            if (str2 != null) {
                this.f38322c = str2;
                if (str3 != null) {
                    this.f38323d = str3;
                    if (str4 != null) {
                        this.f38324e = str4;
                        this.f38325f = j10;
                        return;
                    }
                    throw new NullPointerException("Null variantId");
                }
                throw new NullPointerException("Null parameterValue");
            }
            throw new NullPointerException("Null parameterKey");
        }
        throw new NullPointerException("Null rolloutId");
    }

    @Override // ze.j
    public final String a() {
        return this.f38322c;
    }

    @Override // ze.j
    public final String b() {
        return this.f38323d;
    }

    @Override // ze.j
    public final String c() {
        return this.f38321b;
    }

    @Override // ze.j
    public final long d() {
        return this.f38325f;
    }

    @Override // ze.j
    public final String e() {
        return this.f38324e;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof j)) {
            return false;
        }
        j jVar = (j) obj;
        if (this.f38321b.equals(jVar.c()) && this.f38322c.equals(jVar.a()) && this.f38323d.equals(jVar.b()) && this.f38324e.equals(jVar.e()) && this.f38325f == jVar.d()) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int hashCode = (((((((this.f38321b.hashCode() ^ 1000003) * 1000003) ^ this.f38322c.hashCode()) * 1000003) ^ this.f38323d.hashCode()) * 1000003) ^ this.f38324e.hashCode()) * 1000003;
        long j10 = this.f38325f;
        return hashCode ^ ((int) ((j10 >>> 32) ^ j10));
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("RolloutAssignment{rolloutId=");
        sb2.append(this.f38321b);
        sb2.append(", parameterKey=");
        sb2.append(this.f38322c);
        sb2.append(", parameterValue=");
        sb2.append(this.f38323d);
        sb2.append(", variantId=");
        sb2.append(this.f38324e);
        sb2.append(", templateVersion=");
        return p.j(sb2, this.f38325f, "}");
    }
}
