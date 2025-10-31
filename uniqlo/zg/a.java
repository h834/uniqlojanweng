package zg;

/* compiled from: AutoValue_LibraryVersion.java */
/* loaded from: classes2.dex */
public final class a extends d {

    /* renamed from: a, reason: collision with root package name */
    public final String f38374a;

    /* renamed from: b, reason: collision with root package name */
    public final String f38375b;

    public a(String str, String str2) {
        if (str != null) {
            this.f38374a = str;
            if (str2 != null) {
                this.f38375b = str2;
                return;
            }
            throw new NullPointerException("Null version");
        }
        throw new NullPointerException("Null libraryName");
    }

    @Override // zg.d
    public final String a() {
        return this.f38374a;
    }

    @Override // zg.d
    public final String b() {
        return this.f38375b;
    }

    public final boolean equals(Object obj) {
        if (obj == this) {
            return true;
        }
        if (!(obj instanceof d)) {
            return false;
        }
        d dVar = (d) obj;
        if (this.f38374a.equals(dVar.a()) && this.f38375b.equals(dVar.b())) {
            return true;
        }
        return false;
    }

    public final int hashCode() {
        return ((this.f38374a.hashCode() ^ 1000003) * 1000003) ^ this.f38375b.hashCode();
    }

    public final String toString() {
        StringBuilder sb2 = new StringBuilder("LibraryVersion{libraryName=");
        sb2.append(this.f38374a);
        sb2.append(", version=");
        return a0.a.n(sb2, this.f38375b, "}");
    }
}
